package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeMessageRequest;
import com.example.dashboard.employee.dto.response.EmployeeMessageResponse;
import com.example.dashboard.employee.entity.EmployeeMessage;
import com.example.dashboard.employee.entity.EmployeeMessageStatus;
import com.example.dashboard.employee.repository.EmployeeMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeMessageService {

    private final EmployeeMessageRepository repository;

    // ✅ Send a message
    public EmployeeMessageResponse sendMessage(EmployeeMessageRequest request) {
        EmployeeMessage message = EmployeeMessage.builder()
                .senderId(request.getSenderId())
                .receiverId(request.getReceiverId())
                .message(request.getMessage())
                .sentAt(LocalDateTime.now())
                .status(EmployeeMessageStatus.SENT)
                .build();

        EmployeeMessage saved = repository.save(message);
        return toResponse(saved);
    }

    // ✅ Get chat between two users (both directions)
    public List<EmployeeMessageResponse> getChat(Long senderId, Long receiverId) {
        List<EmployeeMessage> sentMessages = repository.findBySenderIdAndReceiverId(senderId, receiverId);
        List<EmployeeMessage> receivedMessages = repository.findByReceiverIdAndSenderId(senderId, receiverId);

        // Combine and sort messages by timestamp
        sentMessages.addAll(receivedMessages);
        return sentMessages.stream()
                .sorted((m1, m2) -> m1.getSentAt().compareTo(m2.getSentAt()))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get all messages for a user
    public List<EmployeeMessageResponse> getAllMessagesForUser(Long userId) {
        return repository.findAll().stream()
                .filter(msg -> msg.getSenderId().equals(userId) || msg.getReceiverId().equals(userId))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ✅ Update message status (e.g., mark as READ)
    public EmployeeMessageResponse updateMessageStatus(Long id, EmployeeMessageStatus status) {
        EmployeeMessage msg = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found with ID: " + id));

        msg.setStatus(status);
        EmployeeMessage updated = repository.save(msg);
        return toResponse(updated);
    }

    // ✅ Convert Entity → Response DTO
    private EmployeeMessageResponse toResponse(EmployeeMessage message) {
        return EmployeeMessageResponse.builder()
                .id(message.getId())
                .senderId(message.getSenderId())
                .receiverId(message.getReceiverId())
                .message(message.getMessage())
                .sentAt(message.getSentAt())
                .status(message.getStatus())
                .build();
    }
}
