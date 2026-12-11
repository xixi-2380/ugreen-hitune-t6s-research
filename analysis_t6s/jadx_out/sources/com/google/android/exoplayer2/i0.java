package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.util.Pair;
import com.jieli.jl_rcsp.constant.Command;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f20829a = new f0();

    public int a(boolean z10) {
        return o() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z10) {
        if (o()) {
            return -1;
        }
        return n() - 1;
    }

    public final int d(int i3, g0 g0Var, h0 h0Var, int i10, boolean z10) {
        int i11 = f(i3, g0Var, false).c;
        if (m(i11, h0Var, 0L).f20823o != i3) {
            return i3 + 1;
        }
        int iE = e(i11, i10, z10);
        if (iE == -1) {
            return -1;
        }
        return m(iE, h0Var, 0L).f20822n;
    }

    public int e(int i3, int i10, boolean z10) {
        if (i10 == 0) {
            if (i3 == c(z10)) {
                return -1;
            }
            return i3 + 1;
        }
        if (i10 == 1) {
            return i3;
        }
        if (i10 == 2) {
            return i3 == c(z10) ? a(z10) : i3 + 1;
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i0) {
                i0 i0Var = (i0) obj;
                if (i0Var.n() == n() && i0Var.h() == h()) {
                    h0 h0Var = new h0();
                    g0 g0Var = new g0();
                    h0 h0Var2 = new h0();
                    g0 g0Var2 = new g0();
                    for (int i3 = 0; i3 < n(); i3++) {
                        if (m(i3, h0Var, 0L).equals(i0Var.m(i3, h0Var2, 0L))) {
                        }
                    }
                    for (int i10 = 0; i10 < h(); i10++) {
                        if (f(i10, g0Var, true).equals(i0Var.f(i10, g0Var2, true))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract g0 f(int i3, g0 g0Var, boolean z10);

    public g0 g(Object obj, g0 g0Var) {
        return f(b(obj), g0Var, true);
    }

    public abstract int h();

    public final int hashCode() {
        h0 h0Var = new h0();
        g0 g0Var = new g0();
        int iN = n() + Command.CMD_GET_DEVICE_CONFIG_INFO;
        for (int i3 = 0; i3 < n(); i3++) {
            iN = (iN * 31) + m(i3, h0Var, 0L).hashCode();
        }
        int iH = h() + (iN * 31);
        for (int i10 = 0; i10 < h(); i10++) {
            iH = (iH * 31) + f(i10, g0Var, true).hashCode();
        }
        return iH;
    }

    public final Pair i(h0 h0Var, g0 g0Var, int i3, long j) {
        Pair pairJ = j(h0Var, g0Var, i3, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(h0 h0Var, g0 g0Var, int i3, long j, long j2) {
        AbstractC0166a.h(i3, n());
        m(i3, h0Var, j2);
        if (j == -9223372036854775807L) {
            j = h0Var.f20820l;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i10 = h0Var.f20822n;
        f(i10, g0Var, false);
        while (i10 < h0Var.f20823o && g0Var.f20799e != j) {
            int i11 = i10 + 1;
            if (f(i11, g0Var, false).f20799e > j) {
                break;
            }
            i10 = i11;
        }
        f(i10, g0Var, true);
        long j3 = j - g0Var.f20799e;
        Object obj = g0Var.f20797b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(j3));
    }

    public int k(int i3, int i10, boolean z10) {
        if (i10 == 0) {
            if (i3 == a(z10)) {
                return -1;
            }
            return i3 - 1;
        }
        if (i10 == 1) {
            return i3;
        }
        if (i10 == 2) {
            return i3 == a(z10) ? c(z10) : i3 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i3);

    public abstract h0 m(int i3, h0 h0Var, long j);

    public abstract int n();

    public final boolean o() {
        return n() == 0;
    }
}
