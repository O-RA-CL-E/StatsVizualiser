package com.basespringboot.dto;

public record SummaryResponse(
    int totalAccounts,
    int trackedAccounts,
    long totalFollowers
) {
}