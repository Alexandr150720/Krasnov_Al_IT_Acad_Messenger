package by.it_academy.jd2.mk_jd2_111_25_7.core.model;

import java.time.LocalDateTime;

public class User {

    private String login;
    private String password;
    private String fullName;
    private LocalDateTime birthDate;
    private LocalDateTime regInDate;
    private UserRole role;

    public User(Builder builder) {
        this.login = builder.login;
        this.password = builder.password;
        this.fullName = builder.fullName;
        this.birthDate = builder.birthDate;
        this.regInDate = builder.regInDate;
        this.role = builder.role;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public LocalDateTime getBirthDate() {
        return birthDate;
    }

    public LocalDateTime getRegInDate() {
        return regInDate;
    }

    public UserRole getRole() {
        return role;
    }

    public static class Builder {

        private String login;
        private String password;
        private String fullName;
        private LocalDateTime birthDate;
        private LocalDateTime regInDate;
        private UserRole role;

        public Builder setLogin(String login) {
            this.login = login;
            return this;
        }

        public Builder setPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder setFullName(String fullName) {
            this.fullName = fullName;
            return this;
        }

        public Builder setBirthDate(LocalDateTime birthDate) {
            this.birthDate = birthDate;
            return this;
        }

        public Builder setRegInDate(LocalDateTime regInDate) {
            this.regInDate = regInDate;
            return this;
        }

        public Builder setRole(UserRole role) {
            this.role = role;
            return this;
        }

        public User build(){
            return new User(this);
        }
    }



}
