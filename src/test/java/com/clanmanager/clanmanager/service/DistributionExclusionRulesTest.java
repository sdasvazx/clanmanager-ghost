package com.clanmanager.clanmanager.service;

import com.clanmanager.clanmanager.dto.DistributionResponseDto;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class DistributionExclusionRulesTest {

    @Test
    void excludedMemberIsRemovedFromBothDistributionPools() {
        DistributionResponseDto.ResultItemDto row = DistributionResponseDto.ResultItemDto.builder()
                .memberId(7L)
                .participationEligible(true)
                .powerEligible(true)
                .build();

        assertThat(DistributionService.isDistributionEligible(row, Set.of(), false)).isTrue();
        assertThat(DistributionService.isDistributionEligible(row, Set.of(), true)).isTrue();
        assertThat(DistributionService.isDistributionEligible(row, Set.of(7L), false)).isFalse();
        assertThat(DistributionService.isDistributionEligible(row, Set.of(7L), true)).isFalse();
    }
}
