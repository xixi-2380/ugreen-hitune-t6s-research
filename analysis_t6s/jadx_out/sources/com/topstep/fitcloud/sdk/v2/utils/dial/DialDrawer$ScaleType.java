package com.topstep.fitcloud.sdk.v2.utils.dial;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public enum DialDrawer$ScaleType {
    CENTER,
    CENTER_CROP,
    AUTO_CROP;

    public static DialDrawer$ScaleType fromOrdinal(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? CENTER : AUTO_CROP;
        }
        return CENTER_CROP;
    }
}
