package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: com.ugreen.aiaudio.contract.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1441e0 implements InterfaceC1443f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27055b;
    public final String c;

    public C1441e0(int i3, int i10, String str) {
        this.f27054a = i3;
        this.f27055b = i10;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1441e0)) {
            return false;
        }
        C1441e0 c1441e0 = (C1441e0) obj;
        return this.f27054a == c1441e0.f27054a && this.f27055b == c1441e0.f27055b && kotlin.jvm.internal.h.b(this.c, c1441e0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + androidx.compose.foundation.text.o.c(this.f27055b, Integer.hashCode(this.f27054a) * 31, 31);
    }

    public final String toString() {
        return d1.p(this.c, ")", androidx.media3.common.d.l(this.f27054a, this.f27055b, "Translated(channel=", ", index=", ", text="));
    }
}
