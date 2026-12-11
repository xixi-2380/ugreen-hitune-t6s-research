package com.topstep.fitcloud.sdk.v2.ota;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum a {
    OTA_FILE_NONE(0),
    OTA_FILE_FIRMWARE(1),
    OTA_FILE_MFT(2),
    OTA_FILE_UI(3),
    OTA_FILE_FONT(4),
    OTA_FILE_WF(5),
    OTA_FILE_WF_BUNDLE(6),
    OTA_FILE_GAME(7),
    OTA_FILE_GAME_BUNDLE(8),
    OTA_FILE_SPORT(9),
    OTA_FILE_SPORT_BUNDLE(10),
    OTA_FILE_SUM(11);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26927a;

    a(int i3) {
        this.f26927a = i3;
    }

    public final int b() {
        return this.f26927a;
    }
}
