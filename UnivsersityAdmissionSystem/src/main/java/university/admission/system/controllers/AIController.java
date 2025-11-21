package university.admission.system.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;
import university.admission.system.Entities.ContentType;
import university.admission.system.Entities.Lecture;
import university.admission.system.Entities.Quiz;
import university.admission.system.Services.AIService;
import university.admission.system.Services.LectureService;
import university.admission.system.exception.LectureNotFoundException;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIController {

    private final AIService aiService;
    private final LectureService lectureService;

    public AIController(AIService aiService, LectureService lectureService) {
        this.aiService = aiService;
        this.lectureService = lectureService;
    }

    // 🎯 BASIC CHAT ENDPOINTS
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        try {
            if (request.getMessage() == null || request.getMessage().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ChatResponse("Message cannot be empty", "error"));
            }
            
            String response = aiService.chat(request.getMessage());
            return ResponseEntity.ok(new ChatResponse(response, "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ChatResponse("Sorry, I'm having trouble responding right now. Please try again later.", "error"));
        }
    }

    @PostMapping("/chat/stream")
    public Flux<String> streamChat(@RequestBody ChatRequest request) {
        try {
            if (request.getMessage() == null || request.getMessage().trim().isEmpty()) {
                return Flux.just("Error: Message cannot be empty");
            }
            return aiService.streamChat(request.getMessage());
        } catch (Exception e) {
            return Flux.just("Error: Unable to stream response - " + e.getMessage());
        }
    }

    @PostMapping("/chat/history")
    public ResponseEntity<ChatResponse> chatWithHistory(@RequestBody ChatHistoryRequest request) {
        try {
            if (request.getUserMessage() == null || request.getUserMessage().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ChatResponse("User message cannot be empty", "error"));
            }
            
            String response = aiService.chatWithHistory(request.getUserMessage(), request.getConversationHistory());
            return ResponseEntity.ok(new ChatResponse(response, "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ChatResponse("Error processing your message. Please try again.", "error"));
        }
    }

    // 📚 LECTURE-RELATED ENDPOINTS

    @PostMapping("/lectures/{lectureId}/ask")
    public ResponseEntity<ChatResponse> askAboutLecture(
            @PathVariable Long lectureId,
            @RequestBody QuestionRequest request) {
        try {
            if (request.getQuestion() == null || request.getQuestion().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ChatResponse("Question cannot be empty", "error"));
            }
            
            Lecture lecture = lectureService.getLectureById(lectureId);
            if (lecture == null) {
                throw new LectureNotFoundException("Lecture not found with id: " + lectureId);
            }
            
            String response = aiService.askAboutLecture(request.getQuestion(), lecture);
            return ResponseEntity.ok(new ChatResponse(response, "success"));
        } catch (LectureNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ChatResponse(e.getMessage(), "error"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ChatResponse("Error processing your question: " + e.getMessage(), "error"));
        }
    }

    @GetMapping("/lectures/{lectureId}/study-recommendations")
    public ResponseEntity<ChatResponse> getStudyRecommendations(@PathVariable Long lectureId) {
        try {
            Lecture lecture = lectureService.getLectureById(lectureId);
            if (lecture == null) {
                throw new LectureNotFoundException("Lecture not found with id: " + lectureId);
            }
            
            String recommendations = aiService.getStudyRecommendations(lecture);
            return ResponseEntity.ok(new ChatResponse(recommendations, "success"));
        } catch (LectureNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ChatResponse(e.getMessage(), "error"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ChatResponse("Error generating recommendations: " + e.getMessage(), "error"));
        }
    }

    @PostMapping("/lectures/{lectureId}/generate-quiz")
    public ResponseEntity<?> generateQuizFromLecture(@PathVariable Long lectureId) {
        try {
            Lecture lecture = lectureService.getLectureById(lectureId);
            if (lecture == null) {
                throw new LectureNotFoundException("Lecture not found with id: " + lectureId);
            }
            
            Quiz quiz = aiService.generateQuizFromLecture(lecture);
            return ResponseEntity.ok(quiz);
        } catch (LectureNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Error generating quiz: " + e.getMessage()));
        }
    }

    // 🎓 EDUCATIONAL TOOLS

    @PostMapping("/explain")
    public ResponseEntity<ChatResponse> explainConcept(@RequestBody ExplainRequest request) {
        try {
            if (request.getConcept() == null || request.getConcept().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ChatResponse("Concept cannot be empty", "error"));
            }
            
            String explanation = aiService.explainSimply(request.getConcept(), request.getContext());
            return ResponseEntity.ok(new ChatResponse(explanation, "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ChatResponse("Error generating explanation: " + e.getMessage(), "error"));
        }
    }

    @PostMapping("/generate-transcript")
    public ResponseEntity<ChatResponse> generateTranscript(@RequestBody TranscriptRequest request) {
        try {
            if (request.getContent() == null || request.getContent().trim().isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new ChatResponse("Content cannot be empty", "error"));
            }
            
            if (request.getContentType() == null) {
                return ResponseEntity.badRequest()
                    .body(new ChatResponse("Content type is required", "error"));
            }
            
            String transcript = aiService.generateTranscript(request.getContent(), request.getContentType());
            return ResponseEntity.ok(new ChatResponse(transcript, "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ChatResponse("Error generating transcript: " + e.getMessage(), "error"));
        }
    }

    // 🔧 HEALTH CHECK

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        return ResponseEntity.ok(Map.of(
            "status", "AI Service is running", 
            "timestamp", java.time.LocalDateTime.now().toString()
        ));
    }

    // 📦 REQUEST/RESPONSE DTOs

    public static class ChatRequest {
        private String message;
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    public static class ChatResponse {
        private String response;
        private String status;
        private String timestamp;
        public ChatResponse(String response, String status) {
            this.response = response;
            this.status = status;
            this.timestamp = java.time.LocalDateTime.now().toString();
        }
        public String getResponse() { return response; }
        public void setResponse(String response) { this.response = response; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    }

    public static class ChatHistoryRequest {
        private String userMessage;
        private List<Map<String, String>> conversationHistory;
        public String getUserMessage() { return userMessage; }
        public void setUserMessage(String userMessage) { this.userMessage = userMessage; }
        public List<Map<String, String>> getConversationHistory() { return conversationHistory; }
        public void setConversationHistory(List<Map<String, String>> conversationHistory) { this.conversationHistory = conversationHistory; }
    }

    public static class QuestionRequest {
        private String question;
        public String getQuestion() { return question; }
        public void setQuestion(String question) { this.question = question; }
    }

    public static class ExplainRequest {
        private String concept;
        private String context;
        public String getConcept() { return concept; }
        public void setConcept(String concept) { this.concept = concept; }
        public String getContext() { return context; }
        public void setContext(String context) { this.context = context; }
    }

    public static class TranscriptRequest {
        private String content;
        private ContentType contentType;
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
        public ContentType getContentType() { return contentType; }
        public void setContentType(ContentType contentType) { this.contentType = contentType; }
    }

    public static class ErrorResponse {
        private String error;
        private String timestamp;
        public ErrorResponse(String error) {
            this.error = error;
            this.timestamp = java.time.LocalDateTime.now().toString();
        }
        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
        public String getTimestamp() { return timestamp; }
        public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    }
}