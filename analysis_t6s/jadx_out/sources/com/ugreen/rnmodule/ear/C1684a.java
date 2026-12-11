package com.ugreen.rnmodule.ear;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1684a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29440b;

    public C1684a(int i3, int i10) {
        this.f29439a = i3;
        this.f29440b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1684a)) {
            return false;
        }
        C1684a c1684a = (C1684a) obj;
        return this.f29439a == c1684a.f29439a && this.f29440b == c1684a.f29440b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29440b) + (Integer.hashCode(this.f29439a) * 31);
    }

    public final String toString() {
        return d1.l(this.f29439a, this.f29440b, "AiLanguageMappingApiRequest(platform=", ", aiFunction=", ")");
    }
}
