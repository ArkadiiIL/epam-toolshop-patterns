package com.epam.training.student_arkadii_ilinov.data;

import com.epam.training.student_arkadii_ilinov.config.TestDataReader;
import com.epam.training.student_arkadii_ilinov.util.RandomGeneratorUtil;

import java.time.LocalDate;

public final class UserFactory {
    private UserFactory() {
    }

    public static User createNewUser() {
        TestDataReader reader = TestDataReader.getInstance();
        return new User(
                reader.readProperty("user.firstName"),
                reader.readProperty("user.lastName"),
                getDateOfBirth(reader),
                reader.readProperty("user.country"),
                reader.readProperty("user.postalCode"),
                reader.readProperty("user.houseNumber"),
                reader.readProperty("user.phone"),
                RandomGeneratorUtil.generateEmail(),
                RandomGeneratorUtil.generatePassword()
        );
    }

    private static LocalDate getDateOfBirth(TestDataReader reader) {
        return LocalDate.parse(reader.readProperty("user.dateOfBirth"));
    }
}
