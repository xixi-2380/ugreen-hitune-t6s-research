package com.ugreen.aiaudio.vendor.joygem;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f27312b;

    public l(String str, ArrayList arrayList) {
        this.f27311a = str;
        this.f27312b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f27311a.equals(lVar.f27311a) && this.f27312b.equals(lVar.f27312b);
    }

    public final int hashCode() {
        return this.f27312b.hashCode() + (this.f27311a.hashCode() * 31);
    }

    public final String toString() {
        return "JoyGemDeviceProtocol(serviceId=" + this.f27311a + ", notificationCharacteristicIds=" + this.f27312b + ")";
    }
}
