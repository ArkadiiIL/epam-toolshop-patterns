package com.epam.training.student_arkadii_ilinov.data;

import com.epam.training.student_arkadii_ilinov.config.TestDataReader;

public final class ProductFilterFactory {
    private ProductFilterFactory() {
    }

    public static ProductFilter createFilter() {
        TestDataReader reader = TestDataReader.getInstance();
        return new ProductFilter(
                reader.readProperty("filter.sort"),
                Integer.parseInt(reader.readProperty("filter.maxPrice")),
                reader.readProperty("filter.category")
        );
    }
}
