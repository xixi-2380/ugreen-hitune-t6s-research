package com.google.android.exoplayer2;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f20590f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f20592b;
    public final A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E f20593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1156z f20594e;

    static {
        List list = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        E e10 = E.f20610s;
    }

    public C(String str, C1156z c1156z, B b10, A a2, E e10) {
        this.f20591a = str;
        this.f20592b = b10;
        this.c = a2;
        this.f20593d = e10;
        this.f20594e = c1156z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c = (C) obj;
        return C4.G.a(this.f20591a, c.f20591a) && this.f20594e.equals(c.f20594e) && C4.G.a(this.f20592b, c.f20592b) && C4.G.a(this.c, c.c) && C4.G.a(this.f20593d, c.f20593d);
    }

    public final int hashCode() {
        int iHashCode = this.f20591a.hashCode() * 31;
        B b10 = this.f20592b;
        return this.f20593d.hashCode() + ((this.f20594e.hashCode() + ((this.c.hashCode() + ((iHashCode + (b10 != null ? b10.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
