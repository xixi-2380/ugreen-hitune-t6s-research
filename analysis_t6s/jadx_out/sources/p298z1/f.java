package p298z1;

import F1.b;
import U2.a;
import android.graphics.Color;
import android.graphics.Matrix;
import com.airbnb.lottie.C1031g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f39441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f39442b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f39443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f39444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f39445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f39446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Matrix f39447h;

    public f(b bVar, b bVar2, a aVar) {
        this.f39442b = bVar;
        this.f39441a = bVar2;
        d dVarL0 = ((D1.a) aVar.f5075b).L0();
        this.c = (e) dVarL0;
        dVarL0.a(this);
        bVar2.g(dVarL0);
        g gVarL0 = ((D1.b) aVar.c).L0();
        this.f39443d = gVarL0;
        gVarL0.a(this);
        bVar2.g(gVarL0);
        g gVarL1 = ((D1.b) aVar.f5076d).L0();
        this.f39444e = gVarL1;
        gVarL1.a(this);
        bVar2.g(gVarL1);
        g gVarL2 = ((D1.b) aVar.f5077e).L0();
        this.f39445f = gVarL2;
        gVarL2.a(this);
        bVar2.g(gVarL2);
        g gVarL3 = ((D1.b) aVar.f5078f).L0();
        this.f39446g = gVarL3;
        gVarL3.a(this);
        bVar2.g(gVarL3);
    }

    @Override // p298z1.a
    public final void a() {
        this.f39442b.a();
    }

    public final I1.b b(Matrix matrix, int i3) {
        float fM = this.f39444e.m() * 0.017453292f;
        float fFloatValue = ((Float) this.f39445f.f()).floatValue();
        double d10 = fM;
        float fSin = ((float) Math.sin(d10)) * fFloatValue;
        float fCos = ((float) Math.cos(d10 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.f39446g.f()).floatValue();
        int iIntValue = ((Integer) this.c.f()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.f39443d.f()).floatValue() * i3) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        I1.b bVar = new I1.b();
        bVar.f2562a = fFloatValue2 * 0.33f;
        bVar.f2563b = fSin;
        bVar.c = fCos;
        bVar.f2564d = iArgb;
        bVar.f2565e = null;
        bVar.c(matrix);
        if (this.f39447h == null) {
            this.f39447h = new Matrix();
        }
        this.f39441a.w.e().invert(this.f39447h);
        bVar.c(this.f39447h);
        return bVar;
    }

    public final void c(A3.a aVar) {
        this.f39443d.k(new C1031g(aVar, 1));
    }
}
