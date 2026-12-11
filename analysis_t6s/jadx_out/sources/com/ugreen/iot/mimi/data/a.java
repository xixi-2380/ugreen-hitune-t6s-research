package com.ugreen.iot.mimi.data;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U9.g f28399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28400b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28405h;

    public a(U9.g gVar, String str, long j, String str2, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f28399a = gVar;
        this.f28400b = str;
        this.c = j;
        this.f28401d = str2;
        this.f28402e = z10;
        this.f28403f = z11;
        this.f28404g = z12;
        this.f28405h = z13;
    }

    public static a a(a aVar, U9.g gVar, String str, boolean z10, boolean z11, boolean z12, boolean z13, int i3) {
        if ((i3 & 1) != 0) {
            gVar = aVar.f28399a;
        }
        U9.g gVar2 = gVar;
        String str2 = aVar.f28400b;
        long j = aVar.c;
        if ((i3 & 8) != 0) {
            str = aVar.f28401d;
        }
        String str3 = str;
        if ((i3 & 16) != 0) {
            z10 = aVar.f28402e;
        }
        boolean z14 = z10;
        boolean z15 = (i3 & 32) != 0 ? aVar.f28403f : z11;
        boolean z16 = (i3 & 64) != 0 ? aVar.f28404g : z12;
        boolean z17 = (i3 & 128) != 0 ? aVar.f28405h : z13;
        aVar.getClass();
        return new a(gVar2, str2, j, str3, z14, z15, z16, z17);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.h.b(this.f28399a, aVar.f28399a) && kotlin.jvm.internal.h.b(this.f28400b, aVar.f28400b) && this.c == aVar.c && kotlin.jvm.internal.h.b(this.f28401d, aVar.f28401d) && this.f28402e == aVar.f28402e && this.f28403f == aVar.f28403f && this.f28404g == aVar.f28404g && this.f28405h == aVar.f28405h;
    }

    public final int hashCode() {
        int iD = d1.d(o.d(this.f28399a.hashCode() * 31, 31, this.f28400b), 31, this.c);
        String str = this.f28401d;
        return Boolean.hashCode(this.f28405h) + d1.e(d1.e(d1.e((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.f28402e), 31, this.f28403f), 31, this.f28404g);
    }

    public final String toString() {
        return "ActiveSession(request=" + this.f28399a + ", sessionId=" + this.f28400b + ", revision=" + this.c + ", presetHash=" + this.f28401d + ", hasHearingData=" + this.f28402e + ", isHearingTestActive=" + this.f28403f + ", parametersAvailable=" + this.f28404g + ", forceNextIntensitySync=" + this.f28405h + ")";
    }
}
