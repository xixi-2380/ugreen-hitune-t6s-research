package com.realsil.sdk.core.bluetooth.connection.le;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25843a;

    public g(String str) {
        this.f25843a = str;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GattConnParams {");
        sb2.append("\n\taddress=" + p058e3.a.j(this.f25843a) + ", isHid=false, a2dp=false, hfp=false");
        Locale locale = Locale.US;
        sb2.append("\n\tcreateBond=false,transport=2\n\tmtu=true(20)\n\tphy=false\n\tconnectionTransport=2\n\trefreshCache=false\n\treconnectTimes=1\n}");
        return sb2.toString();
    }
}
