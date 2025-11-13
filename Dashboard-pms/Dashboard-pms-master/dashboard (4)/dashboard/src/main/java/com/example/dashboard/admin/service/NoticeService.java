package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.NoticeRequest;
import com.example.dashboard.admin.dto.response.NoticeResponse;
import com.example.dashboard.admin.entity.Notice;
import com.example.dashboard.admin.entity.NoticeStatus;
import com.example.dashboard.admin.repository.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeResponse createNotice(NoticeRequest request) {
        Notice notice = Notice.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .postedBy(request.getPostedBy())
                .priority(request.getPriority())
                .status(request.getStatus() != null ? request.getStatus() : NoticeStatus.ACTIVE)
                .expiryDate(request.getExpiryDate())
                .build();

        noticeRepository.save(notice);
        return mapToResponse(notice);
    }

    public List<NoticeResponse> getAllNotices() {
        return noticeRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public NoticeResponse getNoticeById(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with ID: " + id));
        return mapToResponse(notice);
    }

    public List<NoticeResponse> searchNotices(String keyword) {
        return noticeRepository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public NoticeResponse updateNotice(Long id, NoticeRequest request) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found with ID: " + id));

        notice.setTitle(request.getTitle());
        notice.setDescription(request.getDescription());
        notice.setPostedBy(request.getPostedBy());
        notice.setPriority(request.getPriority());
        notice.setStatus(request.getStatus());
        notice.setExpiryDate(request.getExpiryDate());

        noticeRepository.save(notice);
        return mapToResponse(notice);
    }

    public void deleteNotice(Long id) {
        noticeRepository.deleteById(id);
    }

    private NoticeResponse mapToResponse(Notice notice) {
        return NoticeResponse.builder()
                .id(notice.getId())
                .title(notice.getTitle())
                .description(notice.getDescription())
                .postedBy(notice.getPostedBy())
                .priority(notice.getPriority())
                .status(notice.getStatus())
                .expiryDate(notice.getExpiryDate())
                .createdAt(notice.getCreatedAt())
                .updatedAt(notice.getUpdatedAt())
                .build();
    }
}
