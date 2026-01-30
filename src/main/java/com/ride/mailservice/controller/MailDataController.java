package com.ride.mailservice.controller;

import com.ride.mailservice.dto.MailDataResponse;
import com.ride.mailservice.dto.PageResponse;
import com.ride.mailservice.service.MailDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/mail/mail-data")
@RequiredArgsConstructor
public class MailDataController {

    private final MailDataService mailDataService;

    /**
     * Get all mails with pagination
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sortBy Field to sort by (default: id)
     * @param sortDirection Sort direction (asc or desc, default: desc)
     * @return Paginated mail data
     */
    @GetMapping
    public ResponseEntity<PageResponse<MailDataResponse>> getAllMails(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection
    ) {
        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        PageResponse<MailDataResponse> response = mailDataService.getAllMails(pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Search mails by email address with pagination
     * @param email Email address to search for
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sortBy Field to sort by (default: id)
     * @param sortDirection Sort direction (asc or desc, default: desc)
     * @return Paginated mail data matching the email search
     */
    @GetMapping("/search")
    public ResponseEntity<PageResponse<MailDataResponse>> searchMailsByEmail(
            @RequestParam String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection
    ) {
        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        PageResponse<MailDataResponse> response = mailDataService.searchMailsByEmail(email, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get mails by user email (exact match) with pagination
     * @param email User email address (exact match)
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sortBy Field to sort by (default: id)
     * @param sortDirection Sort direction (asc or desc, default: desc)
     * @return Paginated mail data for the specific user email
     */
    @GetMapping("/user/email/{email}")
    public ResponseEntity<PageResponse<MailDataResponse>> getMailsByUserEmail(
            @PathVariable String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection
    ) {
        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        PageResponse<MailDataResponse> response = mailDataService.getMailsByUserEmail(email, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get mails by user ID with pagination
     * @param userId User UUID
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sortBy Field to sort by (default: id)
     * @param sortDirection Sort direction (asc or desc, default: desc)
     * @return Paginated mail data for the specific user ID
     */
    @GetMapping("/user/id/{userId}")
    public ResponseEntity<PageResponse<MailDataResponse>> getMailsByUserId(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection
    ) {
        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        PageResponse<MailDataResponse> response = mailDataService.getMailsByUserId(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get mails by subject with pagination
     * @param subject Mail subject (e.g., "booking-confirmation", "welcome-mail")
     * @param page Page number (default: 0)
     * @param size Page size (default: 10)
     * @param sortBy Field to sort by (default: id)
     * @param sortDirection Sort direction (asc or desc, default: desc)
     * @return Paginated mail data for the specific subject
     */
    @GetMapping("/subject/{subject}")
    public ResponseEntity<PageResponse<MailDataResponse>> getMailsBySubject(
            @PathVariable String subject,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection
    ) {
        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        PageResponse<MailDataResponse> response = mailDataService.getMailsBySubject(subject, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get a specific mail by ID
     * @param id Mail UUID
     * @return Mail data
     */
    @GetMapping("/{id}")
    public ResponseEntity<MailDataResponse> getMailById(@PathVariable UUID id) {
        MailDataResponse response = mailDataService.getMailById(id);
        return ResponseEntity.ok(response);
    }
}
