package androidx.compose.foundation.pager;

import B4.C0165e;
import androidx.compose.animation.core.InterfaceC0379g;
import androidx.compose.animation.core.O;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.C0438t;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.Z;
import androidx.compose.foundation.lazy.layout.B;
import androidx.compose.foundation.lazy.layout.C;
import androidx.compose.foundation.lazy.layout.C0478a;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.foundation.lazy.layout.t;
import androidx.compose.foundation.lazy.layout.z;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.layout.X;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o implements Z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final B f9122A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final InterfaceC0662b0 f9123B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0682i0 f9124C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0682i0 f9125D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0682i0 f9126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0674e0 f9127b;
    public final C0165e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f9128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Oe.b f9129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9133i;
    public float j;
    public final C0438t k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f9134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C f9136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0682i0 f9138p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public T.b f9139q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.n f9140r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0676f0 f9141s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0676f0 f9142t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final D f9143u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.k f9144v;
    public final C0478a w;
    public final C0682i0 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.q f9145y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f9146z;

    public o(int i3, float f10) {
        double d10 = f10;
        if (-0.5d > d10 || d10 > 0.5d) {
            throw new IllegalArgumentException(("initialPageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5").toString());
        }
        F.c cVar = new F.c(F.c.f1550b);
        T t3 = T.f10671f;
        this.f9126a = C0663c.J(cVar, t3);
        this.f9127b = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
        this.c = new C0165e(this, 19);
        Boolean bool = Boolean.FALSE;
        this.f9128d = C0663c.J(bool, t3);
        this.f9129e = new Oe.b(i3, f10, this);
        this.f9130f = i3;
        this.f9132h = Integer.MAX_VALUE;
        this.k = new C0438t(new Function1() { // from class: androidx.compose.foundation.pager.PagerState$scrollableState$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:60:0x0120  */
            /* JADX WARN: Code duplicated, block: B:62:0x0126  */
            /* JADX WARN: Code duplicated, block: B:63:0x0128  */
            /* JADX WARN: Code duplicated, block: B:66:0x0142  */
            public final Float invoke(float f11) {
                float fL;
                X x;
                int i10;
                boolean z10;
                o oVar = this.this$0;
                Oe.b bVar = oVar.f9129e;
                float fK = ((C0676f0) bVar.c).k();
                C0674e0 c0674e0 = (C0674e0) bVar.f3956d;
                float fK2 = c0674e0.k() + fK;
                o oVar2 = (o) bVar.f3955b;
                float fX = p078fc.b.X(fK2 * oVar2.l());
                float f12 = fX + f11 + oVar.f9133i;
                float fO = p000a.a.o(f12, CropImageView.DEFAULT_ASPECT_RATIO, oVar.f9132h);
                boolean z11 = f12 == fO;
                float f13 = fO - fX;
                oVar.j = f13;
                if (Math.abs(f13) != CropImageView.DEFAULT_ASPECT_RATIO) {
                    oVar.f9128d.setValue(Boolean.valueOf(f13 > CropImageView.DEFAULT_ASPECT_RATIO));
                }
                int iX = p078fc.b.X(f13);
                m mVar = (m) oVar.f9138p.getValue();
                int i11 = -iX;
                int i12 = mVar.f9115g;
                int i13 = mVar.f9114f;
                List list = mVar.f9110a;
                int i14 = mVar.f9111b + mVar.c;
                if (mVar.f9120n || list.isEmpty() || mVar.f9117i == null || (i10 = mVar.f9118l - i11) < 0 || i10 >= i14) {
                    if (oVar2.l() == 0) {
                        fL = CropImageView.DEFAULT_ASPECT_RATIO;
                    } else {
                        fL = iX / oVar2.l();
                    }
                    c0674e0.l(c0674e0.k() + fL);
                    x = (X) oVar.x.getValue();
                    if (x != null) {
                        ((androidx.compose.ui.node.B) x).i();
                    }
                } else {
                    float f14 = i14 != 0 ? i11 / i14 : CropImageView.DEFAULT_ASPECT_RATIO;
                    float f15 = mVar.k - f14;
                    if (mVar.j == null || f15 >= 0.5f || f15 <= -0.5f) {
                        if (oVar2.l() == 0) {
                            fL = CropImageView.DEFAULT_ASPECT_RATIO;
                        } else {
                            fL = iX / oVar2.l();
                        }
                        c0674e0.l(c0674e0.k() + fL);
                        x = (X) oVar.x.getValue();
                        if (x != null) {
                            ((androidx.compose.ui.node.B) x).i();
                        }
                    } else {
                        d dVar = (d) kotlin.collections.s.C0(list);
                        d dVar2 = (d) kotlin.collections.s.K0(list);
                        if (i11 >= 0 ? Math.min(i13 - dVar.f9095m, i12 - dVar2.f9095m) <= i11 : Math.min((dVar.f9095m + i14) - i13, (dVar2.f9095m + i14) - i12) <= (-i11)) {
                            if (oVar2.l() == 0) {
                                fL = CropImageView.DEFAULT_ASPECT_RATIO;
                            } else {
                                fL = iX / oVar2.l();
                            }
                            c0674e0.l(c0674e0.k() + fL);
                            x = (X) oVar.x.getValue();
                            if (x != null) {
                                ((androidx.compose.ui.node.B) x).i();
                            }
                        } else {
                            mVar.k -= f14;
                            mVar.f9118l -= i11;
                            int size = list.size();
                            for (int i15 = 0; i15 < size; i15++) {
                                d dVar3 = (d) list.get(i15);
                                dVar3.f9095m += i11;
                                int[] iArr = dVar3.f9094l;
                                int length = iArr.length;
                                for (int i16 = 0; i16 < length; i16++) {
                                    boolean z12 = dVar3.j;
                                    if ((z12 && i16 % 2 == 1) || (!z12 && i16 % 2 == 0)) {
                                        iArr[i16] = iArr[i16] + i11;
                                    }
                                }
                            }
                            if (mVar.f9119m || i11 <= 0) {
                                z10 = true;
                            } else {
                                z10 = true;
                                mVar.f9119m = true;
                            }
                            oVar.g(mVar, z10);
                            oVar.f9123B.setValue(kotlin.m.f33901a);
                        }
                    }
                }
                oVar.f9133i = f13 - iX;
                if (z11) {
                    f13 = f11;
                }
                return Float.valueOf(f13);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }
        });
        this.f9134l = true;
        this.f9135m = -1;
        this.f9138p = C0663c.J(r.f9149b, T.c);
        this.f9139q = r.c;
        this.f9140r = new androidx.compose.foundation.interaction.n();
        this.f9141s = C0663c.I(-1);
        this.f9142t = C0663c.I(i3);
        C0663c.z(t3, new p051dc.a() { // from class: androidx.compose.foundation.pager.PagerState$settledPage$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Integer invoke() {
                return Integer.valueOf(this.this$0.k.b() ? this.this$0.f9142t.k() : ((C0676f0) this.this$0.f9129e.c).k());
            }
        });
        C0663c.z(t3, new p051dc.a() { // from class: androidx.compose.foundation.pager.PagerState$targetPage$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Integer invoke() {
                int iX;
                if (!this.this$0.k.b()) {
                    iX = ((C0676f0) this.this$0.f9129e.c).k();
                } else if (this.this$0.f9141s.k() != -1) {
                    iX = this.this$0.f9141s.k();
                } else if (this.this$0.f9127b.k() == CropImageView.DEFAULT_ASPECT_RATIO) {
                    float fAbs = Math.abs(((C0674e0) this.this$0.f9129e.f3956d).k());
                    o oVar = this.this$0;
                    if (fAbs >= Math.abs(Math.min(oVar.f9139q.k0(r.f9148a), oVar.k() / 2.0f) / oVar.k())) {
                        iX = ((Boolean) this.this$0.f9128d.getValue()).booleanValue() ? this.this$0.f9130f + 1 : this.this$0.f9130f;
                    } else {
                        iX = ((C0676f0) this.this$0.f9129e.c).k();
                    }
                } else {
                    iX = p078fc.b.X(this.this$0.f9127b.k() / this.this$0.l()) + ((C0676f0) this.this$0.f9129e.c).k();
                }
                return Integer.valueOf(this.this$0.h(iX));
            }
        });
        this.f9143u = new D();
        this.f9144v = new androidx.compose.foundation.lazy.layout.k(0);
        this.w = new C0478a();
        this.x = C0663c.J(null, t3);
        this.f9145y = new androidx.compose.foundation.lazy.q(this, 3);
        this.f9146z = kotlin.reflect.full.a.b(0, 0, 15);
        this.f9122A = new B();
        this.f9123B = t.j();
        this.f9124C = C0663c.J(bool, t3);
        this.f9125D = C0663c.J(bool, t3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
    
        if (r9.d(r7, r8, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object q(androidx.compose.foundation.pager.o r6, androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function2 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.pager.PagerState$scroll$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = (androidx.compose.foundation.pager.PagerState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.PagerState$scroll$1 r0 = new androidx.compose.foundation.pager.PagerState$scroll$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.m r3 = kotlin.m.f33901a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.pager.o r6 = (androidx.compose.foundation.pager.o) r6
            kotlin.f.b(r9)
            goto L8b
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$2
            r8 = r6
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            androidx.compose.foundation.MutatePriority r7 = (androidx.compose.foundation.MutatePriority) r7
            java.lang.Object r6 = r0.L$0
            androidx.compose.foundation.pager.o r6 = (androidx.compose.foundation.pager.o) r6
            kotlin.f.b(r9)
            goto L62
        L4a:
            kotlin.f.b(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r5
            androidx.compose.foundation.lazy.layout.a r9 = r6.w
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r1) goto L5e
            goto L5f
        L5e:
            r9 = r3
        L5f:
            if (r9 != r1) goto L62
            goto L8a
        L62:
            androidx.compose.foundation.gestures.t r9 = r6.k
            boolean r9 = r9.b()
            if (r9 != 0) goto L79
            Oe.b r9 = r6.f9129e
            java.lang.Object r9 = r9.c
            androidx.compose.runtime.f0 r9 = (androidx.compose.runtime.C0676f0) r9
            int r9 = r9.k()
            androidx.compose.runtime.f0 r2 = r6.f9142t
            r2.l(r9)
        L79:
            androidx.compose.foundation.gestures.t r9 = r6.k
            r0.L$0 = r6
            r2 = 0
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r4
            java.lang.Object r7 = r9.d(r7, r8, r0)
            if (r7 != r1) goto L8b
        L8a:
            return r1
        L8b:
            r7 = -1
            androidx.compose.runtime.f0 r6 = r6.f9141s
            r6.l(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.o.q(androidx.compose.foundation.pager.o, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean a() {
        return ((Boolean) this.f9124C.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean b() {
        return this.k.b();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean c() {
        return ((Boolean) this.f9125D.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final Object d(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        return q(this, mutatePriority, function2, continuation);
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final float e(float f10) {
        return this.k.e(f10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(int i3, O o3, ContinuationImpl continuationImpl) {
        PagerState$animateScrollToPage$1 pagerState$animateScrollToPage$1;
        float f10;
        InterfaceC0379g interfaceC0379g;
        o oVar;
        int i10 = i3;
        if (continuationImpl instanceof PagerState$animateScrollToPage$1) {
            pagerState$animateScrollToPage$1 = (PagerState$animateScrollToPage$1) continuationImpl;
            int i11 = pagerState$animateScrollToPage$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                pagerState$animateScrollToPage$1.label = i11 - Integer.MIN_VALUE;
            } else {
                pagerState$animateScrollToPage$1 = new PagerState$animateScrollToPage$1(this, continuationImpl);
            }
        } else {
            pagerState$animateScrollToPage$1 = new PagerState$animateScrollToPage$1(this, continuationImpl);
        }
        Object obj = pagerState$animateScrollToPage$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = pagerState$animateScrollToPage$1.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i12 == 0) {
            kotlin.f.b(obj);
            Oe.b bVar = this.f9129e;
            int iK = ((C0676f0) bVar.c).k();
            f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            if ((i10 != iK || ((C0674e0) bVar.f3956d).k() != CropImageView.DEFAULT_ASPECT_RATIO) && j() != 0) {
                pagerState$animateScrollToPage$1.L$0 = this;
                pagerState$animateScrollToPage$1.L$1 = o3;
                pagerState$animateScrollToPage$1.I$0 = i10;
                pagerState$animateScrollToPage$1.F$0 = CropImageView.DEFAULT_ASPECT_RATIO;
                pagerState$animateScrollToPage$1.label = 1;
                Object objA = this.w.a(pagerState$animateScrollToPage$1);
                if (objA != coroutineSingletons) {
                    objA = mVar;
                }
                if (objA != coroutineSingletons) {
                    interfaceC0379g = o3;
                    oVar = this;
                }
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        float f11 = pagerState$animateScrollToPage$1.F$0;
        int i13 = pagerState$animateScrollToPage$1.I$0;
        InterfaceC0379g interfaceC0379g2 = (InterfaceC0379g) pagerState$animateScrollToPage$1.L$1;
        o oVar2 = (o) pagerState$animateScrollToPage$1.L$0;
        kotlin.f.b(obj);
        interfaceC0379g = interfaceC0379g2;
        oVar = oVar2;
        f10 = f11;
        i10 = i13;
        double d10 = f10;
        if (-0.5d > d10 || d10 > 0.5d) {
            throw new IllegalArgumentException(("pageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5").toString());
        }
        int iH = oVar.h(i10);
        int iX = p078fc.b.X(f10 * oVar.l());
        C0165e c0165e = oVar.c;
        PagerState$animateScrollToPage$3$1 pagerState$animateScrollToPage$3$1 = new PagerState$animateScrollToPage$3$1(oVar, iH, c0165e, iX, interfaceC0379g, null);
        pagerState$animateScrollToPage$1.L$0 = null;
        pagerState$animateScrollToPage$1.L$1 = null;
        pagerState$animateScrollToPage$1.label = 2;
        return c0165e.t(pagerState$animateScrollToPage$3$1, pagerState$animateScrollToPage$1) == coroutineSingletons ? coroutineSingletons : mVar;
    }

    public final void g(m mVar, boolean z10) {
        I i3 = mVar.f9121o;
        d dVar = mVar.j;
        Oe.b bVar = this.f9129e;
        boolean z11 = true;
        if (z10) {
            ((C0674e0) bVar.f3956d).l(mVar.k);
        } else {
            bVar.getClass();
            int i10 = mVar.f9116h;
            List list = mVar.f9110a;
            bVar.f3957e = dVar != null ? dVar.f9089e : null;
            if (bVar.f3954a || !list.isEmpty()) {
                bVar.f3954a = true;
                int i11 = dVar != null ? dVar.f9086a : 0;
                float f10 = mVar.k;
                ((C0676f0) bVar.c).l(i11);
                ((z) bVar.f3958f).b(i11);
                if (Math.abs(f10) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    f10 = 0.0f;
                }
                ((C0674e0) bVar.f3956d).l(f10);
            }
            if (this.f9135m != -1 && !list.isEmpty()) {
                if (this.f9135m != (this.f9137o ? ((d) kotlin.collections.s.K0(list)).f9086a + i10 + 1 : (((d) kotlin.collections.s.C0(list)).f9086a - i10) - 1)) {
                    this.f9135m = -1;
                    C c = this.f9136n;
                    if (c != null) {
                        c.cancel();
                    }
                    this.f9136n = null;
                }
            }
        }
        this.f9138p.setValue(mVar);
        boolean z12 = mVar.f9119m;
        d dVar2 = mVar.f9117i;
        this.f9124C.setValue(Boolean.valueOf(z12));
        if ((dVar2 != null ? dVar2.f9086a : 0) == 0 && mVar.f9118l == 0) {
            z11 = false;
        }
        this.f9125D.setValue(Boolean.valueOf(z11));
        if (dVar2 != null) {
            this.f9130f = dVar2.f9086a;
        }
        this.f9131g = mVar.f9118l;
        androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
        try {
            androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
            try {
                if (Math.abs(this.j) > 0.5f && this.f9134l && o(this.j)) {
                    p(this.j, mVar);
                }
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                gVarH.c();
                int iJ = j();
                float f11 = r.f9148a;
                int i12 = -mVar.f9114f;
                int i13 = mVar.c;
                int iA = (((((mVar.f9111b + i13) * iJ) + i12) + mVar.f9112d) - i13) - ((int) (mVar.f9113e == Orientation.Vertical ? F0.a.a(i3.e(), i3.getHeight()) & 4294967295L : F0.a.a(i3.e(), i3.getHeight()) >> 32));
                this.f9132h = iA >= 0 ? iA : 0;
            } catch (Throwable th) {
                androidx.compose.runtime.snapshots.g.p(gVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            gVarH.c();
            throw th2;
        }
    }

    public final int h(int i3) {
        if (j() > 0) {
            return p000a.a.p(i3, 0, j() - 1);
        }
        return 0;
    }

    public final m i() {
        return (m) this.f9138p.getValue();
    }

    public abstract int j();

    public final int k() {
        return ((m) this.f9138p.getValue()).f9111b;
    }

    public final int l() {
        return m() + k();
    }

    public final int m() {
        return ((m) this.f9138p.getValue()).c;
    }

    public final long n() {
        return ((F.c) this.f9126a.getValue()).f1553a;
    }

    public final boolean o(float f10) {
        if (i().f9113e == Orientation.Vertical) {
            if (Math.signum(f10) == Math.signum(-F.c.e(n()))) {
                return true;
            }
        } else if (Math.signum(f10) == Math.signum(-F.c.d(n()))) {
            return true;
        }
        return ((int) F.c.d(n())) == 0 && ((int) F.c.e(n())) == 0;
    }

    public final void p(float f10, m mVar) {
        C c;
        int i3 = mVar.f9116h;
        List list = mVar.f9110a;
        if (this.f9134l && !list.isEmpty()) {
            boolean z10 = f10 > CropImageView.DEFAULT_ASPECT_RATIO;
            int i10 = z10 ? ((d) kotlin.collections.s.K0(list)).f9086a + i3 + 1 : (((d) kotlin.collections.s.C0(list)).f9086a - i3) - 1;
            if (i10 == this.f9135m || i10 < 0 || i10 >= j()) {
                return;
            }
            if (this.f9137o != z10 && (c = this.f9136n) != null) {
                c.cancel();
            }
            this.f9137o = z10;
            this.f9135m = i10;
            this.f9136n = this.f9143u.a(i10, this.f9146z);
        }
    }
}
