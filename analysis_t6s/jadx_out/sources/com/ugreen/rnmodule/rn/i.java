package com.ugreen.rnmodule.rn;

import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29637a;

    static {
        int[] iArr = new int[BluetoothConnectionState.values().length];
        try {
            iArr[BluetoothConnectionState.DISCONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[BluetoothConnectionState.CONNECTING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[BluetoothConnectionState.CONNECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f29637a = iArr;
    }
}
