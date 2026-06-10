package com.portfolio.model;

/**
 * Standard API Response wrapper model.
 *
 * Used to return consistent JSON structures from all API endpoints.
 * Example success response:
 * {
 *   "success": true,
 *   "message": "Your message has been received!",
 *   "data": { ... }
 * }
 */
public class ApiResponse {

    private boolean success;
    private String message;
    private Object data;

    // ===== Constructors =====

    public ApiResponse() {}

    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public ApiResponse(boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    // ===== Static Factory Methods =====

    /**
     * Creates a successful ApiResponse with a message and optional data.
     *
     * @param message success description
     * @param data    the payload (entity, list, etc.)
     * @return ApiResponse with success=true
     */
    public static ApiResponse success(String message, Object data) {
        return new ApiResponse(true, message, data);
    }

    /**
     * Creates an error ApiResponse with a message.
     *
     * @param message error description
     * @return ApiResponse with success=false
     */
    public static ApiResponse error(String message) {
        return new ApiResponse(false, message);
    }

    // ===== Getters =====

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }

    // ===== Setters =====

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setData(Object data) {
        this.data = data;
    }
}
