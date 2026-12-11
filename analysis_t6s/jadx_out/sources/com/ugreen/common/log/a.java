package com.ugreen.common.log;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27670b;
    public final int c;

    public a(int i3, int i10, long j) {
        this.f27669a = i3;
        this.f27670b = j;
        this.c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27669a == aVar.f27669a && this.f27670b == aVar.f27670b && this.c == aVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d1.d(Integer.hashCode(this.f27669a) * 31, 31, this.f27670b);
    }

    public final String toString() {
        return "Result(deletedCount=" + this.f27669a + ", freedBytes=" + this.f27670b + ", keptActive=" + this.c + ")";
    }
}
