package com.basespringboot.business;

import java.time.LocalDate;

import com.basespringboot.dto.GrowthResponse;

public interface StatsService {

    GrowthResponse growth(Long accountId, LocalDate from, LocalDate to);
}