package com.basespringboot.business;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.basespringboot.dto.GrowthResponse;
import com.basespringboot.dto.StatSnapshotResponse;
import com.basespringboot.dto.AccountResponse;
import com.basespringboot.dto.SummaryResponse;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class StatsServiceImpl implements StatsService {

    private final StatSnapshotService snapshotService;
    private final AccountService accountService;

    @Override
    public GrowthResponse growth(Long accountId, LocalDate from, LocalDate to) {
        List<StatSnapshotResponse> snapshots = snapshotService.findByAccount(accountId, from, to);

        if (snapshots.size() < 2) {
            return new GrowthResponse(accountId, snapshots.size(),
                    null, null, null, null, null, null, null);
        }

        StatSnapshotResponse first = snapshots.get(0);
        StatSnapshotResponse last = snapshots.get(snapshots.size() - 1);

        long gain = last.followers() - first.followers();
        long days = ChronoUnit.DAYS.between(first.date(), last.date());

        Double growthPercent = (first.followers() == 0)
                ? null
                : round(gain * 100.0 / first.followers());
        double averageDailyGain = round((double) gain / days);

        return new GrowthResponse(
                accountId,
                snapshots.size(),
                first.date(),
                last.date(),
                first.followers(),
                last.followers(),
                gain,
                growthPercent,
                averageDailyGain
        );
    }

        @Override
    public SummaryResponse summary() {
        List<AccountResponse> accounts = accountService.findAll();

        long totalFollowers = 0;
        int trackedAccounts = 0;

        for (AccountResponse account : accounts) {
            if (account.latestFollowers() != null) {
                totalFollowers += account.latestFollowers();
                trackedAccounts++;
            }
        }

        return new SummaryResponse(accounts.size(), trackedAccounts, totalFollowers);
    }

    private static double round(double value) {
        return Math.round(value * 100) / 100.0;
    }
}