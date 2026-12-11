package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.material3.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0619q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f10416b;
    public final p119ic.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0674e0 f10417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0674e0 f10418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function1 f10419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f10420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0674e0 f10421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0674e0 f10422i;
    public final C0676f0 j;
    public final C0674e0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0674e0 f10423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0682i0 f10424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Function1 f10425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0674e0 f10426o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0674e0 f10427p;

    public C0619q2(float f10, float f11, int i3, p051dc.a aVar, p119ic.f fVar) {
        float[] fArr;
        this.f10415a = i3;
        this.f10416b = aVar;
        this.c = fVar;
        this.f10417d = C0663c.H(f10);
        this.f10418e = C0663c.H(f11);
        if (i3 == 0) {
            fArr = new float[0];
        } else {
            int i10 = i3 + 2;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = i11 / (i3 + 1);
            }
            fArr = fArr2;
        }
        this.f10420g = fArr;
        this.f10421h = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f10422i = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.j = C0663c.I(0);
        this.k = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f10423l = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f10424m = C0663c.J(Boolean.FALSE, androidx.compose.runtime.T.f10671f);
        this.f10425n = new Function1() { // from class: androidx.compose.material3.RangeSliderState$gestureEndAction$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(boolean z10) {
                p051dc.a aVar2 = this.this$0.f10416b;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
            }
        };
        this.f10426o = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f10427p = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public final float a() {
        p119ic.e eVar = (p119ic.e) this.c;
        return R2.j(eVar.f31151a, eVar.f31152b, this.f10418e.k());
    }

    public final float b() {
        p119ic.e eVar = (p119ic.e) this.c;
        return R2.j(eVar.f31151a, eVar.f31152b, this.f10417d.k());
    }

    public final int c() {
        return (int) Math.floor((1.0f - b()) * this.f10415a);
    }

    public final int d() {
        return (int) Math.floor(a() * this.f10415a);
    }

    public final void e(float f10, boolean z10) {
        long jG;
        C0674e0 c0674e0 = this.f10417d;
        C0674e0 c0674e1 = this.f10418e;
        C0674e0 c0674e2 = this.f10423l;
        C0674e0 c0674e3 = this.k;
        C0674e0 c0674e4 = this.f10426o;
        C0674e0 c0674e5 = this.f10427p;
        float[] fArr = this.f10420g;
        if (z10) {
            c0674e3.l(c0674e3.k() + f10);
            c0674e2.l(f(c0674e5.k(), c0674e4.k(), c0674e1.k()));
            float fK = c0674e2.k();
            jG = R2.g(R2.i(p000a.a.o(c0674e3.k(), c0674e5.k(), fK), c0674e5.k(), c0674e4.k(), fArr), fK);
        } else {
            c0674e2.l(c0674e2.k() + f10);
            c0674e3.l(f(c0674e5.k(), c0674e4.k(), c0674e0.k()));
            float fK2 = c0674e3.k();
            jG = R2.g(fK2, R2.i(p000a.a.o(c0674e2.k(), fK2, c0674e4.k()), c0674e5.k(), c0674e4.k(), fArr));
        }
        float fK3 = c0674e5.k();
        float fK4 = c0674e4.k();
        p119ic.e eVar = (p119ic.e) this.c;
        float f11 = eVar.f31151a;
        float f12 = eVar.f31152b;
        long jG2 = R2.g(R2.k(fK3, fK4, T2.b(jG), f11, f12), R2.k(fK3, fK4, T2.a(jG), f11, f12));
        if (jG2 == R2.g(c0674e0.k(), c0674e1.k())) {
            return;
        }
        Function1 function1 = this.f10419f;
        if (function1 != null) {
            function1.invoke(new T2(jG2));
        } else {
            h(T2.b(jG2));
            g(T2.a(jG2));
        }
    }

    public final float f(float f10, float f11, float f12) {
        p119ic.f fVar = this.c;
        return R2.k(Float.valueOf(((p119ic.e) fVar).f31151a).floatValue(), Float.valueOf(((p119ic.e) fVar).f31152b).floatValue(), f12, f10, f11);
    }

    public final void g(float f10) {
        float fK = this.f10417d.k();
        p119ic.e eVar = (p119ic.e) this.c;
        this.f10418e.l(R2.i(p000a.a.o(f10, fK, eVar.f31152b), eVar.f31151a, eVar.f31152b, this.f10420g));
    }

    public final void h(float f10) {
        p119ic.e eVar = (p119ic.e) this.c;
        this.f10417d.l(R2.i(p000a.a.o(f10, eVar.f31151a, this.f10418e.k()), eVar.f31151a, eVar.f31152b, this.f10420g));
    }
}
