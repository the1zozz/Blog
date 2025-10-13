package springBoot.study.blog.enums;

public enum UserRole {
    USER,
    ADMIN;

    @Override
    public String toString() {
        return name();
    }
}