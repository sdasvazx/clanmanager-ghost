package com.clanmanager.clanmanager.entity;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ActivityTypeClanScopeTest {

    @Test
    void blankScopeAppliesToEveryClan() {
        ActivityType activity = ActivityType.builder().applicableClans(null).build();

        assertThat(activity.appliesToClan("귀신")).isTrue();
        assertThat(activity.appliesToClan("감각")).isTrue();
    }

    @Test
    void selectedScopeOnlyAppliesToSelectedClans() {
        ActivityType activity = ActivityType.builder().applicableClans("귀신\n귀신Z").build();

        assertThat(activity.appliesToClan("귀신")).isTrue();
        assertThat(activity.appliesToClan("귀신z")).isTrue();
        assertThat(activity.appliesToClan("감각")).isFalse();
    }
}
