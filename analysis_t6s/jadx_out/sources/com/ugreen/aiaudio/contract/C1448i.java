package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1448i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1446h f27070b;
    public final byte[] c;

    public C1448i(String deviceId, C1446h c1446h, byte[] payload) {
        kotlin.jvm.internal.h.g(deviceId, "deviceId");
        kotlin.jvm.internal.h.g(payload, "payload");
        this.f27069a = deviceId;
        this.f27070b = c1446h;
        this.c = payload;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1448i)) {
            return false;
        }
        C1448i c1448i = (C1448i) obj;
        return kotlin.jvm.internal.h.b(this.f27069a, c1448i.f27069a) && kotlin.jvm.internal.h.b(this.f27070b, c1448i.f27070b) && kotlin.jvm.internal.h.b(this.c, c1448i.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + ((this.f27070b.hashCode() + (this.f27069a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.c);
        StringBuilder sb2 = new StringBuilder("AiDevicePacket(deviceId=");
        sb2.append(this.f27069a);
        sb2.append(", endpoint=");
        sb2.append(this.f27070b);
        sb2.append(", payload=");
        return d1.p(string, ")", sb2);
    }
}
