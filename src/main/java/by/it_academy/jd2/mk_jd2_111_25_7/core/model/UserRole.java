package by.it_academy.jd2.mk_jd2_111_25_7.core.model;

public enum UserRole {

    USER("user"),
    ADMIN("admin");

    private String userRole;

    UserRole(String userRole) {
        this.userRole = userRole;
    }

    public String getUserRole() {
        return userRole;
    }
}
