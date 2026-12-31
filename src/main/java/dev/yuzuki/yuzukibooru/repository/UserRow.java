package dev.yuzuki.yuzukibooru.repository;

import java.time.Instant;
import java.util.List;

public record UserRow (
    Long id,
    String handle,
    String displayName,
    String passwordHash,
    String icon,
    List<String> permissions,
    Instant createdAt,
    Instant updatedAt
) {}


