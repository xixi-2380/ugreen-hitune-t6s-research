package com.google.android.exoplayer2;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class N {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p146l4.q f20672t = new p146l4.q(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0 f20673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p146l4.q f20674b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f20675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f20677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f20678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p146l4.L f20679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p301z4.o f20680i;
    public final List j;
    public final p146l4.q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f20681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20682m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final O f20683n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f20684o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f20685p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f20686q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f20687r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f20688s;

    public N(i0 i0Var, p146l4.q qVar, long j, long j2, int i3, ExoPlaybackException exoPlaybackException, boolean z10, p146l4.L l3, p301z4.o oVar, List list, p146l4.q qVar2, boolean z11, int i10, O o3, long j3, long j9, long j10, boolean z12, boolean z13) {
        this.f20673a = i0Var;
        this.f20674b = qVar;
        this.c = j;
        this.f20675d = j2;
        this.f20676e = i3;
        this.f20677f = exoPlaybackException;
        this.f20678g = z10;
        this.f20679h = l3;
        this.f20680i = oVar;
        this.j = list;
        this.k = qVar2;
        this.f20681l = z11;
        this.f20682m = i10;
        this.f20683n = o3;
        this.f20686q = j3;
        this.f20687r = j9;
        this.f20688s = j10;
        this.f20684o = z12;
        this.f20685p = z13;
    }

    public static N h(p301z4.o oVar) {
        p146l4.L l3 = p146l4.L.f35556d;
        ImmutableList immutableListOf = ImmutableList.of();
        O o3 = O.f20689d;
        f0 f0Var = i0.f20829a;
        p146l4.q qVar = f20672t;
        return new N(f0Var, qVar, -9223372036854775807L, 0L, 1, null, false, l3, oVar, immutableListOf, qVar, false, 0, o3, 0L, 0L, 0L, false, false);
    }

    public final N a(p146l4.q qVar) {
        return new N(this.f20673a, this.f20674b, this.c, this.f20675d, this.f20676e, this.f20677f, this.f20678g, this.f20679h, this.f20680i, this.j, qVar, this.f20681l, this.f20682m, this.f20683n, this.f20686q, this.f20687r, this.f20688s, this.f20684o, this.f20685p);
    }

    public final N b(p146l4.q qVar, long j, long j2, long j3, long j9, p146l4.L l3, p301z4.o oVar, List list) {
        return new N(this.f20673a, qVar, j2, j3, this.f20676e, this.f20677f, this.f20678g, l3, oVar, list, this.k, this.f20681l, this.f20682m, this.f20683n, this.f20686q, j9, j, this.f20684o, this.f20685p);
    }

    public final N c(boolean z10) {
        return new N(this.f20673a, this.f20674b, this.c, this.f20675d, this.f20676e, this.f20677f, this.f20678g, this.f20679h, this.f20680i, this.j, this.k, this.f20681l, this.f20682m, this.f20683n, this.f20686q, this.f20687r, this.f20688s, z10, this.f20685p);
    }

    public final N d(int i3, boolean z10) {
        return new N(this.f20673a, this.f20674b, this.c, this.f20675d, this.f20676e, this.f20677f, this.f20678g, this.f20679h, this.f20680i, this.j, this.k, z10, i3, this.f20683n, this.f20686q, this.f20687r, this.f20688s, this.f20684o, this.f20685p);
    }

    public final N e(ExoPlaybackException exoPlaybackException) {
        return new N(this.f20673a, this.f20674b, this.c, this.f20675d, this.f20676e, exoPlaybackException, this.f20678g, this.f20679h, this.f20680i, this.j, this.k, this.f20681l, this.f20682m, this.f20683n, this.f20686q, this.f20687r, this.f20688s, this.f20684o, this.f20685p);
    }

    public final N f(int i3) {
        return new N(this.f20673a, this.f20674b, this.c, this.f20675d, i3, this.f20677f, this.f20678g, this.f20679h, this.f20680i, this.j, this.k, this.f20681l, this.f20682m, this.f20683n, this.f20686q, this.f20687r, this.f20688s, this.f20684o, this.f20685p);
    }

    public final N g(i0 i0Var) {
        return new N(i0Var, this.f20674b, this.c, this.f20675d, this.f20676e, this.f20677f, this.f20678g, this.f20679h, this.f20680i, this.j, this.k, this.f20681l, this.f20682m, this.f20683n, this.f20686q, this.f20687r, this.f20688s, this.f20684o, this.f20685p);
    }
}
