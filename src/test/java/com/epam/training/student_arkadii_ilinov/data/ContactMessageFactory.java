package com.epam.training.student_arkadii_ilinov.data;

import com.epam.training.student_arkadii_ilinov.config.TestDataReader;

public final class ContactMessageFactory {
    private ContactMessageFactory() {
    }

    public static ContactMessage createNewMessage() {
        TestDataReader reader = TestDataReader.getInstance();
        return new ContactMessage(
                reader.readProperty("contact.subject"),
                reader.readProperty("contact.message")
        );
    }
}
