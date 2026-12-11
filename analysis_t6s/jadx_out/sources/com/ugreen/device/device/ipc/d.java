package com.ugreen.device.device.ipc;

import java.util.function.IntUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements IntUnaryOperator {
    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i3) {
        if (i3 >= 255) {
            return 1;
        }
        return i3 + 1;
    }
}
