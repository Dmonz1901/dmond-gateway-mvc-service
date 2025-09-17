package krungthai.gm.rcm.gateway.service.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

    // ----------------- Validate -----------------
    EC0000("EC0000"), // %s
    EC0001("EC0001"), // %s is required.
    EC0002("EC0002"), // %s format invalid.
    EC0005("EC0005"), // %s not found.
    EC0008("EC0008"), // Authentication Fail with username %s.
    EC0011("EC0011"), // %s exceeds the maximum size of %s.

    // ----------------- Topic -----------------
    EC8003("EC8003"), // Not Found.
    EC8004("EC8004"), // Invalid Request.
    EC8006("EC8006"), // Database Access Error.
    EC8007("EC8007"), // Unable to Access External API.
    EC8010("EC8010"), // Connect Redis Fail.
    EC8011("EC8011"), // Access Denied.
    EC8012("EC8012"), // Authentication Fail.
    EC8013("EC8013"), // No Permission To Access.
    EC8017("EC8017"), // Decrypt Error.

    // ----------------- Http Status -----------------
    EC9400("EC9400"), // Bad Request
    EC9401("EC9401"), // Unauthorized
    EC9403("EC9403"), // Forbidden
    EC9409("EC9409"), // Conflict
    EC9422("EC9422"), // Unprocessable Entity
    EC9500("EC9500"), // Internal Server Error
    EC9998("EC9998"); // Unhandled error

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }
}
