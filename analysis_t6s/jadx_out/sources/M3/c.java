package M3;

import com.google.android.exoplayer2.i0;
import com.google.common.base.y;
import java.util.Arrays;
import p146l4.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f3353b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f3354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f3356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f3358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3359i;
    public final long j;

    public c(long j, i0 i0Var, int i3, q qVar, long j2, i0 i0Var2, int i10, q qVar2, long j3, long j9) {
        this.f3352a = j;
        this.f3353b = i0Var;
        this.c = i3;
        this.f3354d = qVar;
        this.f3355e = j2;
        this.f3356f = i0Var2;
        this.f3357g = i10;
        this.f3358h = qVar2;
        this.f3359i = j3;
        this.j = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f3352a == cVar.f3352a && this.c == cVar.c && this.f3355e == cVar.f3355e && this.f3357g == cVar.f3357g && this.f3359i == cVar.f3359i && this.j == cVar.j && y.u(this.f3353b, cVar.f3353b) && y.u(this.f3354d, cVar.f3354d) && y.u(this.f3356f, cVar.f3356f) && y.u(this.f3358h, cVar.f3358h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3352a), this.f3353b, Integer.valueOf(this.c), this.f3354d, Long.valueOf(this.f3355e), this.f3356f, Integer.valueOf(this.f3357g), this.f3358h, Long.valueOf(this.f3359i), Long.valueOf(this.j)});
    }
}
