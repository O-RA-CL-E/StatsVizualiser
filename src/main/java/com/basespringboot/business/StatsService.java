package com.basespringboot.business;

import java.time.LocalDate;

import com.basespringboot.dto.GrowthResponse;
import com.basespringboot.dto.SummaryResponse;

public interface StatsService {

    GrowthResponse growth(Long accountId, LocalDate from, LocalDate to);

    SummaryResponse summary();
}