package com.wwhy.security;

public class CurrentPrincipal {
    public enum Role { STUDENT, TEACHER, ANONYMOUS }

    private final Long id;
    private final Role role;

    private CurrentPrincipal(Long id, Role role) {
        this.id = id;
        this.role = role;
    }

    public static CurrentPrincipal anonymous() { return new CurrentPrincipal(null, Role.ANONYMOUS); }
    public static CurrentPrincipal student(Long id) { return new CurrentPrincipal(id, Role.STUDENT); }
    public static CurrentPrincipal teacher(Long id) { return new CurrentPrincipal(id, Role.TEACHER); }
    public Long getId() { return id; }
    public Role getRole() { return role; }
    public boolean isStudent() { return role == Role.STUDENT; }
    public boolean isTeacher() { return role == Role.TEACHER; }
}
