package com.retail.backend.dto;

import java.util.Date;
import java.util.List;

/**
 * Standard error response DTO for API error handling.
 * Contains error details, timestamp, and request ID for debugging.
 */
public class ErrorResponseDto {

    private Integer status;

    private String error;

    private String message;

    private String path;

    private Long timestamp;

    private String requestId;

    private List<String> details;

    public ErrorResponseDto() {
    }

    public ErrorResponseDto(Integer status, String error, String message, String path, Long timestamp) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
        this.timestamp = timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public List<String> getDetails() {
        return details;
    }

    public void setDetails(List<String> details) {
        this.details = details;
    }
}
