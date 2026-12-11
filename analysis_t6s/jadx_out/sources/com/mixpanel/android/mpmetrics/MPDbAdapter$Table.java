package com.mixpanel.android.mpmetrics;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum MPDbAdapter$Table {
    EVENTS("events"),
    PEOPLE("people"),
    ANONYMOUS_PEOPLE("anonymous_people"),
    GROUPS("groups");

    private final String mTableName;

    MPDbAdapter$Table(String str) {
        this.mTableName = str;
    }

    public String getName() {
        return this.mTableName;
    }
}
