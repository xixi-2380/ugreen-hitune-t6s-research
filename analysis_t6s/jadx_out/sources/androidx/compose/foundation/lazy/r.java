package androidx.compose.foundation.lazy;

import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.y1;
import androidx.compose.animation.core.AbstractC0374b;
import androidx.compose.animation.core.AbstractC0385m;
import androidx.compose.animation.core.C0380h;
import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.b0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.C0438t;
import androidx.compose.foundation.gestures.Z;
import androidx.compose.foundation.lazy.layout.C;
import androidx.compose.foundation.lazy.layout.C0478a;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.X;
import androidx.compose.ui.node.B;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final X1.b f9004A = androidx.compose.runtime.saveable.a.b(new Function1() { // from class: androidx.compose.foundation.lazy.LazyListState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        public final r invoke(List<Integer> list) {
            return new r(list.get(0).intValue(), list.get(1).intValue());
        }
    }, new Function2() { // from class: androidx.compose.foundation.lazy.LazyListState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        public final List<Integer> invoke(androidx.compose.runtime.saveable.l lVar, r rVar) {
            return kotlin.collections.t.b0(Integer.valueOf(rVar.g()), Integer.valueOf(rVar.c.c.k()));
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f9006b;
    public final p c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9010g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C f9013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public X f9015n;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0682i0 f9022u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0682i0 f9023v;
    public final InterfaceC0662b0 w;
    public final D x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public kotlinx.coroutines.internal.e f9024y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public C0380h f9025z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ac.e f9007d = new Ac.e(this, 21);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9008e = C0663c.J(t.f9071b, T.c);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.n f9009f = new androidx.compose.foundation.interaction.n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T.b f9011h = new T.c(1.0f, 1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0438t f9012i = new C0438t(new Function1() { // from class: androidx.compose.foundation.lazy.LazyListState$scrollableState$1
        {
            super(1);
        }

        public final Float invoke(float f10) {
            r rVar = this.this$0;
            float f11 = -f10;
            if ((f11 < CropImageView.DEFAULT_ASPECT_RATIO && !rVar.a()) || (f11 > CropImageView.DEFAULT_ASPECT_RATIO && !rVar.c())) {
                f11 = 0.0f;
            } else {
                if (Math.abs(rVar.f9010g) > 0.5f) {
                    throw new IllegalStateException(("entered drag with non-zero pending scroll: " + rVar.f9010g).toString());
                }
                float f12 = rVar.f9010g + f11;
                rVar.f9010g = f12;
                if (Math.abs(f12) > 0.5f) {
                    m mVar = (m) rVar.f9008e.getValue();
                    float f13 = rVar.f9010g;
                    int iX = p078fc.b.X(f13);
                    m mVar2 = rVar.f9006b;
                    boolean zC = mVar.c(iX, !rVar.f9005a);
                    if (zC && mVar2 != null) {
                        zC = mVar2.c(iX, true);
                    }
                    if (zC) {
                        rVar.f(mVar, rVar.f9005a, true);
                        rVar.w.setValue(kotlin.m.f33901a);
                        rVar.i(f13 - rVar.f9010g, mVar);
                    } else {
                        X x = rVar.f9015n;
                        if (x != null) {
                            ((B) x).i();
                        }
                        rVar.i(f13 - rVar.f9010g, rVar.h());
                    }
                }
                if (Math.abs(rVar.f9010g) > 0.5f) {
                    f11 -= rVar.f9010g;
                    rVar.f9010g = CropImageView.DEFAULT_ASPECT_RATIO;
                }
            }
            return Float.valueOf(-f11);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    });
    public final boolean j = true;
    public int k = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f9016o = new q(this, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0478a f9017p = new C0478a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y1 f9018q = new y1(2);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.k f9019r = new androidx.compose.foundation.lazy.layout.k(0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f9020s = kotlin.reflect.full.a.b(0, 0, 15);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.B f9021t = new androidx.compose.foundation.lazy.layout.B();

    public r(int i3, int i10) {
        this.c = new p(i3, i10, 0);
        Boolean bool = Boolean.FALSE;
        T t3 = T.f10671f;
        this.f9022u = C0663c.J(bool, t3);
        this.f9023v = C0663c.J(bool, t3);
        this.w = androidx.compose.foundation.lazy.layout.t.j();
        this.x = new D();
        a0 a0Var = b0.f8220a;
        Float fValueOf = Float.valueOf(CropImageView.DEFAULT_ASPECT_RATIO);
        this.f9025z = new C0380h(a0Var, fValueOf, (AbstractC0385m) a0Var.f8211a.invoke(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static Object j(r rVar, int i3, SuspendLambda suspendLambda) {
        rVar.getClass();
        Object objD = rVar.d(MutatePriority.Default, new LazyListState$scrollToItem$2(rVar, i3, 0, null), suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean a() {
        return ((Boolean) this.f9022u.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean b() {
        return this.f9012i.b();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean c() {
        return ((Boolean) this.f9023v.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r8.d(r6, r7, r0) == r1) goto L22;
     */
    @Override // androidx.compose.foundation.gestures.Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(androidx.compose.foundation.MutatePriority r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.LazyListState$scroll$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = (androidx.compose.foundation.lazy.LazyListState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.LazyListState$scroll$1 r0 = new androidx.compose.foundation.lazy.LazyListState$scroll$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r8)
            goto L6a
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            java.lang.Object r6 = r0.L$2
            r7 = r6
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r6 = r0.L$1
            androidx.compose.foundation.MutatePriority r6 = (androidx.compose.foundation.MutatePriority) r6
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.lazy.r r2 = (androidx.compose.foundation.lazy.r) r2
            kotlin.f.b(r8)
            goto L58
        L43:
            kotlin.f.b(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            androidx.compose.foundation.lazy.layout.a r8 = r5.f9017p
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L57
            goto L69
        L57:
            r2 = r5
        L58:
            androidx.compose.foundation.gestures.t r8 = r2.f9012i
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r8.d(r6, r7, r0)
            if (r6 != r1) goto L6a
        L69:
            return r1
        L6a:
            kotlin.m r6 = kotlin.m.f33901a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.r.d(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final float e(float f10) {
        return this.f9012i.e(f10);
    }

    public final void f(m mVar, boolean z10, boolean z11) {
        n nVar = mVar.f8970a;
        if (!z10 && this.f9005a) {
            this.f9006b = mVar;
            return;
        }
        boolean z12 = true;
        if (z10) {
            this.f9005a = true;
        }
        p pVar = this.c;
        if (z11) {
            int i3 = mVar.f8971b;
            if (i3 < CropImageView.DEFAULT_ASPECT_RATIO) {
                pVar.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i3 + ')').toString());
            }
            pVar.c.l(i3);
        } else {
            pVar.getClass();
            List list = mVar.f8975g;
            pVar.f9000e = nVar != null ? nVar.j : null;
            if (pVar.f8999d || mVar.j > 0) {
                pVar.f8999d = true;
                int i10 = mVar.f8971b;
                if (i10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    throw new IllegalStateException(d1.o("scrollOffset should be non-negative (", i10, ')').toString());
                }
                pVar.a(nVar != null ? nVar.f8981a : 0, i10);
            }
            if (this.k != -1 && !list.isEmpty()) {
                if (this.k != (this.f9014m ? ((n) kotlin.collections.s.K0(list)).f8981a + 1 : ((n) kotlin.collections.s.C0(list)).f8981a - 1)) {
                    this.k = -1;
                    C c = this.f9013l;
                    if (c != null) {
                        c.cancel();
                    }
                    this.f9013l = null;
                }
            }
        }
        if ((nVar != null ? nVar.f8981a : 0) == 0 && mVar.f8971b == 0) {
            z12 = false;
        }
        this.f9023v.setValue(Boolean.valueOf(z12));
        this.f9022u.setValue(Boolean.valueOf(mVar.c));
        this.f9010g -= mVar.f8972d;
        this.f9008e.setValue(mVar);
        if (z10) {
            float f10 = mVar.f8973e;
            if (f10 <= this.f9011h.k0(t.f9070a)) {
                return;
            }
            androidx.compose.runtime.snapshots.g gVarH = androidx.compose.runtime.snapshots.l.h((androidx.compose.runtime.snapshots.g) androidx.compose.runtime.snapshots.l.f10937b.get(), null, false);
            try {
                androidx.compose.runtime.snapshots.g gVarJ = gVarH.j();
                try {
                    float fFloatValue = ((Number) this.f9025z.f8246b.getValue()).floatValue();
                    C0380h c0380h = this.f9025z;
                    if (c0380h.f8249f) {
                        this.f9025z = AbstractC0374b.n(c0380h, fFloatValue - f10, CropImageView.DEFAULT_ASPECT_RATIO, 30);
                        kotlinx.coroutines.internal.e eVar = this.f9024y;
                        if (eVar != null) {
                            kotlinx.coroutines.D.A(eVar, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$1(this, null), 3);
                        }
                    } else {
                        this.f9025z = new C0380h(b0.f8220a, Float.valueOf(-f10), null, 60);
                        kotlinx.coroutines.internal.e eVar2 = this.f9024y;
                        if (eVar2 != null) {
                            kotlinx.coroutines.D.A(eVar2, null, null, new LazyListState$updateScrollDeltaForPostLookahead$2$2(this, null), 3);
                        }
                    }
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    gVarH.c();
                } catch (Throwable th) {
                    androidx.compose.runtime.snapshots.g.p(gVarJ);
                    throw th;
                }
            } catch (Throwable th2) {
                gVarH.c();
                throw th2;
            }
        }
    }

    public final int g() {
        return this.c.f8998b.k();
    }

    public final m h() {
        return (m) this.f9008e.getValue();
    }

    public final void i(float f10, m mVar) {
        C c;
        if (this.j && !mVar.f8975g.isEmpty()) {
            boolean z10 = f10 < CropImageView.DEFAULT_ASPECT_RATIO;
            int i3 = z10 ? ((n) kotlin.collections.s.K0(mVar.f8975g)).f8981a + 1 : ((n) kotlin.collections.s.C0(mVar.f8975g)).f8981a - 1;
            if (i3 == this.k || i3 < 0 || i3 >= mVar.j) {
                return;
            }
            if (this.f9014m != z10 && (c = this.f9013l) != null) {
                c.cancel();
            }
            this.f9014m = z10;
            this.k = i3;
            this.f9013l = this.x.a(i3, this.f9020s);
        }
    }
}
