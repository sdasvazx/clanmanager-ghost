package com.clanmanager.clanmanager.service;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DistributionPenaltyRulesTest {
    @Test
    void appliesRequestedActivitiesAndAmounts() {
        assertThat(DistributionService.isAutomaticPenaltyActivityName("클랜임무")).isTrue();
        assertThat(DistributionService.isAutomaticPenaltyActivityName("클랜수호")).isTrue();
        assertThat(DistributionService.isAutomaticPenaltyActivityName("클랜점령전")).isTrue();
        assertThat(DistributionService.absencePenaltyDiamonds("클랜임무")).isEqualTo(1_000L);
        assertThat(DistributionService.absencePenaltyDiamonds("쟁탈결승전")).isEqualTo(2_000L);
    }
}
