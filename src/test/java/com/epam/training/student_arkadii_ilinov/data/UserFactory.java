package com.epam.training.student_arkadii_ilinov.data;

import com.epam.training.student_arkadii_ilinov.config.TestDataReader;
import com.epam.training.student_arkadii_ilinov.util.RandomGeneratorUtil;

import java.time.LocalDate;

public final class UserFactory {
    private UserFactory() {
    }

    public static User createNewUser() {
        TestDataReader reader = TestDataReader.getInstance();
        return User.builder()
                .firstName(reader.readProperty("user.firstName"))
                .lastName(reader.readProperty("user.lastName"))
                .dateOfBirth(getDateOfBirth(reader))
                .country(reader.readProperty("user.country"))
                .postalCode(reader.readProperty("user.postalCode"))
                .houseNumber(reader.readProperty("user.houseNumber"))
                .phone(reader.readProperty("user.phone"))
                .email(RandomGeneratorUtil.generateEmail())
                .password(RandomGeneratorUtil.generatePassword())
                .build();
    }

    private static LocalDate getDateOfBirth(TestDataReader reader) {
        return LocalDate.parse(reader.readProperty("user.dateOfBirth"));
    }
}
