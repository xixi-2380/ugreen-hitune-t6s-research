package com.quick.qt.commonsdk.statistics.proto;

import com.quick.qt.analytics.pro.bo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum Gender implements bo {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);

    private final int value;

    Gender(int i3) {
        this.value = i3;
    }

    public static Gender findByValue(int i3) {
        if (i3 == 0) {
            return MALE;
        }
        if (i3 == 1) {
            return FEMALE;
        }
        if (i3 != 2) {
            return null;
        }
        return UNKNOWN;
    }

    @Override // com.quick.qt.analytics.pro.bo
    public int getValue() {
        return this.value;
    }
}
