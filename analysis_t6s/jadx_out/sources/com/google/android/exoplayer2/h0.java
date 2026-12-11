package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.net.Uri;
import com.jieli.jl_rcsp.constant.Command;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f20810p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C f20811q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20813b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f20816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20819i;
    public A j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f20820l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f20821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f20822n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f20823o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f20812a = f20810p;
    public C c = f20811q;

    static {
        List list = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        f20811q = new C("com.google.android.exoplayer2.Timeline", new C1156z(Long.MIN_VALUE), uri != null ? new B(uri, null, null) : null, new A(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), E.f20610s);
    }

    public final boolean a() {
        AbstractC0166a.i(this.f20819i == (this.j != null));
        return this.j != null;
    }

    public final void b(C c, boolean z10, boolean z11, A a2, long j, long j2) {
        this.f20812a = f20810p;
        this.c = c != null ? c : f20811q;
        if (c != null) {
            B b10 = c.f20592b;
        }
        this.f20813b = null;
        this.f20814d = -9223372036854775807L;
        this.f20815e = -9223372036854775807L;
        this.f20816f = -9223372036854775807L;
        this.f20817g = z10;
        this.f20818h = z11;
        this.f20819i = a2 != null;
        this.j = a2;
        this.f20820l = j;
        this.f20821m = j2;
        this.f20822n = 0;
        this.f20823o = 0;
        this.k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !h0.class.equals(obj.getClass())) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return C4.G.a(this.f20812a, h0Var.f20812a) && C4.G.a(this.c, h0Var.c) && C4.G.a(this.j, h0Var.j) && this.f20814d == h0Var.f20814d && this.f20815e == h0Var.f20815e && this.f20816f == h0Var.f20816f && this.f20817g == h0Var.f20817g && this.f20818h == h0Var.f20818h && this.k == h0Var.k && this.f20820l == h0Var.f20820l && this.f20821m == h0Var.f20821m && this.f20822n == h0Var.f20822n && this.f20823o == h0Var.f20823o;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.f20812a.hashCode() + Command.CMD_GET_DEVICE_CONFIG_INFO) * 31)) * 961;
        A a2 = this.j;
        int iHashCode2 = a2 == null ? 0 : a2.hashCode();
        long j = this.f20814d;
        int i3 = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f20815e;
        int i10 = (i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f20816f;
        int i11 = (((((((i10 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f20817g ? 1 : 0)) * 31) + (this.f20818h ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        long j9 = this.f20820l;
        int i12 = (i11 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f20821m;
        return ((((((i12 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f20822n) * 31) + this.f20823o) * 31) + ((int) 0);
    }
}
