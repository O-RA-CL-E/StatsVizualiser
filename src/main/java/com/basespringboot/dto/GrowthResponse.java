package com.basespringboot.dto;

import java.time.LocalDate;

public record GrowthResponse(
    Long accountId,
    int snapshotCount,
    LocalDate startDate,
    LocalDate endDate,
    Long startFollowers,
    Long endFollowers,
    Long absoluteGain,
    Double growthPercent,
    Double averageDailyGain
) {
}