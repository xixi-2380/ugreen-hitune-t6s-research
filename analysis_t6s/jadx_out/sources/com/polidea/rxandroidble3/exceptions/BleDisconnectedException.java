package com.polidea.rxandroidble3.exceptions;

import androidx.appcompat.widget.d1;
import e6.b;
import p136k6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class BleDisconnectedException extends BleException {
    public static final int UNKNOWN_STATUS = -1;
    public final String bluetoothDeviceAddress;
    public final int state;

    @Deprecated
    public BleDisconnectedException() {
        this("", -1);
    }

    public static BleDisconnectedException adapterDisabled(String str) {
        return new BleDisconnectedException(new BleAdapterDisabledException(), str, -1);
    }

    private static String createMessage(String str, int i3) {
        String str2 = (String) a.f33767a.get(Integer.valueOf(i3));
        if (str2 == null) {
            str2 = "UNKNOWN";
        }
        StringBuilder sb2 = new StringBuilder("Disconnected from ");
        sb2.append(b.c(str));
        sb2.append(" with status ");
        sb2.append(i3);
        sb2.append(" (");
        return d1.p(str2, ")", sb2);
    }

    @Deprecated
    public BleDisconnectedException(Throwable th, String str) {
        this(th, str, -1);
    }

    @Deprecated
    public BleDisconnectedException(String str) {
        this(str, -1);
    }

    public BleDisconnectedException(Throwable th, String str, int i3) {
        super(createMessage(str, i3), th);
        this.bluetoothDeviceAddress = str;
        this.state = i3;
    }

    public BleDisconnectedException(String str, int i3) {
        super(createMessage(str, i3));
        this.bluetoothDeviceAddress = str;
        this.state = i3;
    }
}
