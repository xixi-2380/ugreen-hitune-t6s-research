package com.google.android.exoplayer2;

import com.jieli.jl_rcsp.constant.Command;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f20796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f20797b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f20798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p157m4.b f20801g = p157m4.b.c;

    public final long a(int i3, int i10) {
        p157m4.a aVarA = this.f20801g.a(i3);
        if (aVarA.f35856a != -1) {
            return aVarA.f35858d[i10];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        p157m4.a aVarA;
        int i3;
        p157m4.b bVar = this.f20801g;
        long j2 = this.f20798d;
        int i10 = bVar.f35860a;
        if (j != Long.MIN_VALUE && (j2 == -9223372036854775807L || j < j2)) {
            int i11 = 0;
            while (i11 < i10) {
                bVar.a(i11).getClass();
                bVar.a(i11).getClass();
                if (0 > j && ((i3 = (aVarA = bVar.a(i11)).f35856a) == -1 || aVarA.a(-1) < i3)) {
                    break;
                }
                i11++;
            }
            if (i11 < i10) {
                return i11;
            }
        }
        return -1;
    }

    public final int c(int i3) {
        return this.f20801g.a(i3).a(-1);
    }

    public final boolean d(int i3) {
        this.f20801g.a(i3).getClass();
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !g0.class.equals(obj.getClass())) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return C4.G.a(this.f20796a, g0Var.f20796a) && C4.G.a(this.f20797b, g0Var.f20797b) && this.c == g0Var.c && this.f20798d == g0Var.f20798d && this.f20799e == g0Var.f20799e && this.f20800f == g0Var.f20800f && C4.G.a(this.f20801g, g0Var.f20801g);
    }

    public final int hashCode() {
        Object obj = this.f20796a;
        int iHashCode = (Command.CMD_GET_DEVICE_CONFIG_INFO + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f20797b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.f20798d;
        int i3 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f20799e;
        return this.f20801g.hashCode() + ((((i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f20800f ? 1 : 0)) * 31);
    }
}
