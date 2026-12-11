package androidx.compose.material3;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class U2 implements androidx.compose.foundation.gestures.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f10027b;
    public final p119ic.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0674e0 f10028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function1 f10029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f10030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0676f0 f10031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0674e0 f10033i;
    public final C0682i0 j;
    public final p051dc.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0674e0 f10034l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0674e0 f10035m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0591l f10036n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.compose.foundation.Y f10037o;

    public U2(float f10, int i3, p051dc.a aVar, p119ic.f fVar) {
        float[] fArr;
        this.f10026a = i3;
        this.f10027b = aVar;
        this.c = fVar;
        this.f10028d = C0663c.H(f10);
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
        this.f10030f = fArr;
        this.f10031g = C0663c.I(0);
        this.f10033i = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.j = C0663c.J(Boolean.FALSE, androidx.compose.runtime.T.f10671f);
        this.k = new p051dc.a() { // from class: androidx.compose.material3.SliderState$gestureEndAction$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m251invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m251invoke() {
                if (((Boolean) this.this$0.j.getValue()).booleanValue()) {
                    return;
                }
                this.this$0.f10027b.invoke();
            }
        };
        p119ic.e eVar = (p119ic.e) fVar;
        this.f10034l = C0663c.H(R2.k(eVar.f31151a, eVar.f31152b, f10, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO));
        this.f10035m = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f10036n = new C0591l(this, 1);
        this.f10037o = new androidx.compose.foundation.Y();
    }

    public final void a(float f10) {
        float fK = this.f10031g.k();
        C0674e0 c0674e0 = this.f10033i;
        float f11 = 2;
        float fMax = Math.max(fK - (c0674e0.k() / f11), CropImageView.DEFAULT_ASPECT_RATIO);
        float fMin = Math.min(c0674e0.k() / f11, fMax);
        C0674e0 c0674e1 = this.f10034l;
        float fK2 = c0674e1.k() + f10;
        C0674e0 c0674e2 = this.f10035m;
        c0674e1.l(c0674e2.k() + fK2);
        c0674e2.l(CropImageView.DEFAULT_ASPECT_RATIO);
        float fI = R2.i(c0674e1.k(), fMin, fMax, this.f10030f);
        p119ic.e eVar = (p119ic.e) this.c;
        float fK3 = R2.k(fMin, fMax, fI, eVar.f31151a, eVar.f31152b);
        if (fK3 == this.f10028d.k()) {
            return;
        }
        Function1 function1 = this.f10029e;
        if (function1 != null) {
            function1.invoke(Float.valueOf(fK3));
        } else {
            d(fK3);
        }
    }

    @Override // androidx.compose.foundation.gestures.I
    public final Object b(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        Object objL = kotlinx.coroutines.D.l(new SliderState$drag$2(this, mutatePriority, function2, null), continuation);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : kotlin.m.f33901a;
    }

    public final float c() {
        p119ic.e eVar = (p119ic.e) this.c;
        return R2.j(eVar.f31151a, eVar.f31152b, p000a.a.o(this.f10028d.k(), eVar.f31151a, eVar.f31152b));
    }

    public final void d(float f10) {
        p119ic.e eVar = (p119ic.e) this.c;
        this.f10028d.l(R2.i(p000a.a.o(f10, eVar.f31151a, eVar.f31152b), eVar.f31151a, eVar.f31152b, this.f10030f));
    }
}
