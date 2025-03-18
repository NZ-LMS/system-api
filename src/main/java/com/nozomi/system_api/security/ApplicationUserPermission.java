package com.nozomi.system_api.security;

public enum ApplicationUserPermission {
    COURSE_READ("course:read"),
    COURSE_WRITE("course:write"),
    COURSE_REGISTRATION_READ("course_registration:read"),
    COURSE_REGISTRATION_WRITE("course_registration:write"),
    STUDENT_WRITE("student:write"),
    STUDENT_READ("student:read"),
    TRAINER_WRITE("trainer:write"),
    TRAINER_READ("trainer:read"),
    LECTURE_READ("lecture:read"),
    LECTURE_WRITE("lecture:write"),
    EXAM_READ("exam:read"),
    EXAM_WRITE("exam:write"),
    ASSIGNMENT_READ("assignment:read"),
    ASSIGNMENT_WRITE("assignment:write"),
    ASSIGNMENT_SUBMISSION_READ("assignment_submission:read"),
    ASSIGNMENT_SUBMISSION_WRITE("assignment_submission:write"),
    PAYMENT_READ("payment:read"),
    PAYMENT_WRITE("payment:write"),
    VIVA_READ("viva:read"),
    VIVA_WRITE("viva:write");



    private final String permission;

    ApplicationUserPermission(String permission) {
        this.permission = permission;
    }

    public String getPermission() {
        return permission;
    }
}
