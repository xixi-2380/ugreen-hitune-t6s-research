package com.aliyun.alink.linksdk.alcs.lpbs.data;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PalInitData {
    public static final int ALCS_ROLE_BOTH = 3;
    public static final int ALCS_ROLE_CLIENT = 1;
    public static final int ALCS_ROLE_SERVER = 2;
    public PalDeviceInfo deviceInfo;
    public int role;

    public PalInitData(String str, String str2) {
        this.deviceInfo = new PalDeviceInfo(str, str2);
    }

    public PalInitData(int i3) {
        this.role = i3;
    }
}
