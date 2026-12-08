package com.epam.training.student_arkadii_ilinov.data;

import java.time.LocalDate;

public record User(
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        String country,
        String postalCode,
        String houseNumber,
        String phone,
        String email,
        String password
) {
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String country;
        private String postalCode;
        private String houseNumber;
        private String phone;
        private String email;
        private String password;

        private Builder() {
        }

        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder dateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public Builder country(String country) {
            this.country = country;
            return this;
        }

        public Builder postalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
        }

        public Builder houseNumber(String houseNumber) {
            this.houseNumber = houseNumber;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public User build() {
            return new User(
                    firstName,
                    lastName,
                    dateOfBirth,
                    country,
                    postalCode,
                    houseNumber,
                    phone,
                    email,
                    password
            );
        }
    }
}