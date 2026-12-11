package Y3;

import C4.w;
import com.google.android.exoplayer2.ParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6061b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f6063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f6064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f6065g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6067i;

    public c(w wVar, w wVar2, boolean z10) throws ParserException {
        this.f6065g = wVar;
        this.f6064f = wVar2;
        this.f6063e = z10;
        wVar2.A(12);
        this.f6060a = wVar2.t();
        wVar.A(12);
        this.f6067i = wVar.t();
        ve.a.p("first_chunk must be 1", wVar.f() == 1);
        this.f6061b = -1;
    }

    public final boolean a() {
        int i3 = this.f6061b + 1;
        this.f6061b = i3;
        if (i3 == this.f6060a) {
            return false;
        }
        boolean z10 = this.f6063e;
        w wVar = this.f6064f;
        this.f6062d = z10 ? wVar.u() : wVar.r();
        if (this.f6061b == this.f6066h) {
            w wVar2 = this.f6065g;
            this.c = wVar2.t();
            wVar2.B(4);
            int i10 = this.f6067i - 1;
            this.f6067i = i10;
            this.f6066h = i10 > 0 ? wVar2.t() - 1 : -1;
        }
        return true;
    }
}
