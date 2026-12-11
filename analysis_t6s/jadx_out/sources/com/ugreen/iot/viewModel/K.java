package com.ugreen.iot.viewModel;

import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29145b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29147e;

    public K(String str, String str2, String str3, boolean z10, boolean z11) {
        this.f29144a = str;
        this.f29145b = str2;
        this.c = str3;
        this.f29146d = z10;
        this.f29147e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k = (K) obj;
        return this.f29144a.equals(k.f29144a) && this.f29145b.equals(k.f29145b) && this.c.equals(k.c) && this.f29146d == k.f29146d && this.f29147e == k.f29147e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29147e) + d1.e(androidx.compose.foundation.text.o.d(androidx.compose.foundation.text.o.d(this.f29144a.hashCode() * 31, 31, this.f29145b), 31, this.c), 31, this.f29146d);
    }

    public final String toString() {
        StringBuilder sbO = androidx.media3.common.d.o("WaitingAppUpdateDialog(versionName=", this.f29144a, ", changeList=", this.f29145b, ", fileUrl=");
        sbO.append(this.c);
        sbO.append(", dismissOnPositive=");
        sbO.append(this.f29146d);
        sbO.append(", showCancel=");
        return AbstractC1141j.q(sbO, this.f29147e, ")");
    }
}
