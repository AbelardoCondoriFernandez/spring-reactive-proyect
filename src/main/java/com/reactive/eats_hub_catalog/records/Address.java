package com.reactive.eats_hub_catalog.records;

import lombok.Builder;

@Builder // Kotlin -> tiene muchos metodos embebidos y son inmutables. Solo tienen getters. Se utilizan mas para lectura
public record Address(
        String street,
        String city,
        String postalCode
) {
}
