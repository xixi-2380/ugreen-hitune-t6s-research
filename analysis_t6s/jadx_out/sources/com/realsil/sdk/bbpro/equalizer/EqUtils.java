package com.realsil.sdk.bbpro.equalizer;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EqUtils {
    public static ArrayList<EqIndex> getSupportedIndexs(int i3) {
        ArrayList<EqIndex> arrayList = new ArrayList<>();
        if ((i3 & 1) == 1) {
            arrayList.add(new EqIndex(0, 1, "EQ_OFF", false, (byte) 3, null));
        }
        if ((i3 & 2) == 2) {
            arrayList.add(new EqIndex(0, 2, "CUSTOMER_EQ_1", false, (byte) 3, null));
        }
        if ((i3 & 4) == 4) {
            arrayList.add(new EqIndex(0, 4, "CUSTOMER_EQ_2", false, (byte) 3, null));
        }
        if ((i3 & 8) == 8) {
            arrayList.add(new EqIndex(0, 8, "CUSTOMER_EQ_3", false, (byte) 3, null));
        }
        if ((i3 & 16) == 16) {
            arrayList.add(new EqIndex(0, 16, "BUILD_IN_EQ_1", false, (byte) 3, null));
        }
        if ((i3 & 32) == 32) {
            arrayList.add(new EqIndex(0, 32, "BUILD_IN_EQ_2", false, (byte) 3, null));
        }
        if ((i3 & 64) == 64) {
            arrayList.add(new EqIndex(0, 64, "BUILD_IN_EQ_3", false, (byte) 3, null));
        }
        if ((i3 & 128) == 128) {
            arrayList.add(new EqIndex(0, 128, "BUILD_IN_EQ_4", false, (byte) 3, null));
        }
        if ((i3 & 256) == 256) {
            arrayList.add(new EqIndex(0, 256, "BUILD_IN_EQ_5", false, (byte) 3, null));
        }
        if ((i3 & 512) == 512) {
            arrayList.add(new EqIndex(0, 512, "REALTIME_EQ_1", true, (byte) 3, null));
        }
        if ((i3 & 1024) == 1024) {
            arrayList.add(new EqIndex(0, 1024, "REALTIME_EQ_2", true, (byte) 3, null));
        }
        if ((i3 & 2048) == 2048) {
            arrayList.add(new EqIndex(1, 2048, "GAMING_MODE_EQ", true, (byte) 3, null));
        }
        return arrayList;
    }

    public static boolean isEditable(int i3) {
        return (i3 & 512) == 512 || (i3 & 1024) == 1024 || (i3 & 2048) == 2048;
    }

    public static double wrapperFs(byte b10) {
        if (b10 == 1) {
            return 16000.0d;
        }
        if (b10 == 2) {
            return 32000.0d;
        }
        if (b10 != 4) {
            return b10 != 6 ? 44100.0d : 96000.0d;
        }
        return 48000.0d;
    }
}
