package com.google.android.exoplayer2.util;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PriorityTaskManager$PriorityTooLowException extends IOException {
    public PriorityTaskManager$PriorityTooLowException(int i3, int i10) {
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("Priority too low [priority=");
        sb2.append(i3);
        sb2.append(", highest=");
        sb2.append(i10);
        sb2.append("]");
        super(sb2.toString());
    }
}
