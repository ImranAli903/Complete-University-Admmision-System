package university.admission.system.Services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.annotation.PostConstruct;
import reactor.core.publisher.Flux;
import university.admission.system.Entities.ContentType;
import university.admission.system.Entities.Lecture;
import university.admission.system.Entities.Quiz;

@Service
public class AIService {

    @Value("${deepseek.api.key}")
    private String apiKey;

    @Value("${deepseek.api.url}")
    private String apiUrl;

    private WebClient webClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostConstruct
    public void initWebClient() {
        this.webClient = WebClient.builder()
                .baseUrl(apiUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
        System.out.println("✅ DeepSeek WebClient initialized with URL: " + apiUrl);
    }

    public String chat(String message) {
        return callDeepSeekAPI(message);
    }

    public String chatWithHistory(String userMessage, List<Map<String, String>> conversationHistory) {
        List<Map<String, String>> messages = new ArrayList<>();
        
        if (conversationHistory != null) {
            messages.addAll(conversationHistory);
        }
        
        messages.add(Map.of("role", "user", "content", userMessage));
        
        return callDeepSeekAPIWithMessages(messages);
    }

    public Flux<String> streamChat(String message) {
        List<Map<String, String>> messages = List.of(
            Map.of("role", "user", "content", message)
        );
        
        return streamDeepSeekAPI(messages);
    }

    public String askAboutLecture(String question, Lecture lecture) {
        String lectureContent = getLectureContent(lecture);
        
        String context = String.format("""
            LECTURE TITLE: %s
            LECTURE CONTENT: %s
            
            Based on the above lecture content, please answer the following question:
            QUESTION: %s
            
            Provide a clear, educational response that helps with understanding the material.
            """, 
            lecture.getTitle(), 
            lectureContent,
            question);
        
        return callDeepSeekAPI(context);
    }

    public String getStudyRecommendations(Lecture lecture) {
        String lectureContent = getLectureContent(lecture);
        
        String prompt = String.format("""
            Analyze this lecture content and provide study recommendations:
            
            LECTURE TITLE: %s
            CONTENT: %s
            
            Please provide:
            1. Key topics to focus on
            2. Suggested study techniques
            3. Potential difficult concepts to review
            4. Practice exercise ideas
            5. Related topics to explore
            
            Format the response in a helpful, structured way for students.
            """, 
            lecture.getTitle(), 
            lectureContent);
        
        return callDeepSeekAPI(prompt);
    }

    public String explainSimply(String concept, String context) {
        String prompt = String.format("""
            Please explain the following concept in simple, easy-to-understand terms:
            CONCEPT: %s
            CONTEXT: %s
            
            Requirements:
            - Use analogies and examples
            - Break down complex ideas
            - Keep it concise but comprehensive
            - Target audience: university students
            """, concept, context);
        
        return callDeepSeekAPI(prompt);
    }

    public String generateTranscript(String content, ContentType type) {
        String prompt = String.format("""
            Extract and summarize the key educational content from this %s material. 
            Provide a comprehensive transcript that covers all main concepts and topics.

            CONTENT:
            %s

            Respond with a clear, well-structured educational transcript.
            """, type.toString().toLowerCase(), content);

        return callDeepSeekAPI(prompt);
    }

    public Quiz generateQuizFromLecture(Lecture lecture) {
        String lectureContent = getLectureContent(lecture);
        
        String prompt = String.format("""
            Generate a comprehensive MCQ quiz based on the following lecture content.

            LECTURE TITLE: %s
            CONTENT: %s

            REQUIREMENTS:
            1. Generate 10 multiple choice questions with 4 options each
            2. Focus on key concepts from the lecture
            3. Mark the correct answers clearly (provide index 0-3)
            4. Make questions educational and challenging
            5. Cover different aspects of the content
            6. Include brief explanations for correct answers

            Respond in this exact JSON format:
            {
              "title": "Quiz for [Lecture Title]",
              "description": "AI-generated quiz based on lecture content",
              "questions": [
                {
                  "type": "MCQ",
                  "questionText": "Question here?",
                  "options": ["Option A", "Option B", "Option C", "Option D"],
                  "correctAnswer": 0,
                  "explanation": "Brief explanation of correct answer",
                  "marks": 1
                }
              ]
            }
            """, lecture.getTitle(), lectureContent);

        String aiResponse = callDeepSeekAPI(prompt);
        return parseAIResponseToQuiz(aiResponse, lecture);
    }

    private String getLectureContent(Lecture lecture) {
        try {
            if (lecture.getTranscript() != null && !lecture.getTranscript().isEmpty()) {
                return lecture.getTranscript();
            }
            
            return "Lecture: " + lecture.getTitle();
            
        } catch (Exception e) {
            System.err.println("Error accessing lecture content: " + e.getMessage());
            return "Content not available for: " + lecture.getTitle();
        }
    }

    private String callDeepSeekAPIWithMessages(List<Map<String, String>> messages) {
        try {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "deepseek-chat");
            requestBody.put("messages", messages);
            requestBody.put("max_tokens", 4000);
            requestBody.put("temperature", 0.7);

            Map<String, Object> response = webClient.post()
                    .uri("/chat/completions")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            return extractContentFromResponse(response);
        } catch (Exception e) {
            System.err.println("Error calling DeepSeek API: " + e.getMessage());
            return "I apologize, but I'm having trouble connecting right now. Please try again later.";
        }
    }

    private Flux<String> streamDeepSeekAPI(List<Map<String, String>> messages) {
        try {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "deepseek-chat");
            requestBody.put("messages", messages);
            requestBody.put("stream", true);
            requestBody.put("max_tokens", 4000);
            requestBody.put("temperature", 0.7);

            return webClient.post()
                    .uri("/chat/completions")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToFlux(String.class)
                    .map(this::parseStreamResponse);
        } catch (Exception e) {
            System.err.println("Error in streaming API call: " + e.getMessage());
            return Flux.just("Error: Unable to stream response");
        }
    }

    private String callDeepSeekAPI(String prompt) {
        List<Map<String, String>> messages = List.of(
            Map.of("role", "user", "content", prompt)
        );
        return callDeepSeekAPIWithMessages(messages);
    }

    private String extractContentFromResponse(Map<String, Object> response) {
        if (response != null && response.containsKey("choices")) {
            var choices = (java.util.List<Map<String, Object>>) response.get("choices");
            if (!choices.isEmpty()) {
                var message = (Map<String, Object>) choices.get(0).get("message");
                return (String) message.get("content");
            }
        }
        return getMockAIResponse();
    }

    private String parseStreamResponse(String line) {
        try {
            if (line.startsWith("data: ") && !line.equals("data: [DONE]")) {
                String jsonStr = line.substring(6);
                Map<String, Object> data = objectMapper.readValue(jsonStr, Map.class);
                var choices = (java.util.List<Map<String, Object>>) data.get("choices");
                if (choices != null && !choices.isEmpty()) {
                    var delta = (Map<String, Object>) choices.get(0).get("delta");
                    if (delta != null && delta.containsKey("content")) {
                        return (String) delta.get("content");
                    }
                }
            }
        } catch (Exception e) {
            // Ignore parsing errors for streaming
        }
        return "";
    }

    private Quiz parseAIResponseToQuiz(String aiResponse, Lecture lecture) {
        Quiz quiz = new Quiz();
        quiz.setTitle("AI Generated Quiz - " + lecture.getTitle());
        quiz.setDescription("Automatically generated quiz based on lecture content");
        quiz.setTimeLimit(30);
        quiz.setLecture(lecture);
        return quiz;
    }

    private String getMockAIResponse() {
        return "I'm here to help with your educational needs! How can I assist you today?";
    }
}