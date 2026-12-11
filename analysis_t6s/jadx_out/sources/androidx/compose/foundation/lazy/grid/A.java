package androidx.compose.foundation.lazy.grid;

import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.y1;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.C0438t;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.Z;
import androidx.compose.foundation.lazy.layout.C0478a;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.X;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements Z {
    public static final X1.b w = androidx.compose.runtime.saveable.a.b(new Function1() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        public final A invoke(List<Integer> list) {
            return new A(list.get(0).intValue(), list.get(1).intValue());
        }
    }, new Function2() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        public final List<Integer> invoke(androidx.compose.runtime.saveable.l lVar, A a2) {
            return kotlin.collections.t.b0(Integer.valueOf(a2.g()), Integer.valueOf(a2.f8803a.c.k()));
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.p f8803a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8805d;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public X f8811l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0682i0 f8814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y1 f8815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.k f8816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.B f8817r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC0662b0 f8818s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0682i0 f8819t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0682i0 f8820u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final D f8821v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8804b = C0663c.J(B.f8822a, T.c);
    public final androidx.compose.foundation.interaction.n c = new androidx.compose.foundation.interaction.n();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0676f0 f8806e = C0663c.I(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8807f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0438t f8808g = new C0438t(new Function1() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$scrollableState$1
        {
            super(1);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0091  */
        /* JADX WARN: Code duplicated, block: B:57:0x0137  */
        public final Float invoke(float f10) {
            float f11;
            X x;
            s sVar;
            int i3;
            A a2 = this.this$0;
            float f12 = -f10;
            C0682i0 c0682i0 = a2.f8804b;
            if ((f12 >= CropImageView.DEFAULT_ASPECT_RATIO || a2.a()) && (f12 <= CropImageView.DEFAULT_ASPECT_RATIO || a2.c())) {
                float f13 = 0.5f;
                if (Math.abs(a2.f8805d) > 0.5f) {
                    throw new IllegalStateException(("entered drag with non-zero pending scroll: " + a2.f8805d).toString());
                }
                float f14 = a2.f8805d + f12;
                a2.f8805d = f14;
                if (Math.abs(f14) > 0.5f) {
                    q qVar = (q) c0682i0.getValue();
                    float f15 = a2.f8805d;
                    int iX = p078fc.b.X(f15);
                    int i10 = qVar.f8859h;
                    int i11 = qVar.f8858g;
                    Orientation orientation = qVar.j;
                    List list = qVar.f8857f;
                    if (qVar.f8856e || list.isEmpty() || (sVar = qVar.f8853a) == null) {
                        f11 = 0.5f;
                        x = a2.f8811l;
                        if (x != null) {
                            ((androidx.compose.ui.node.B) x).i();
                        }
                        a2.h(f15 - a2.f8805d, (q) c0682i0.getValue());
                    } else {
                        int i12 = sVar.f8880h;
                        int i13 = qVar.f8854b - iX;
                        if (i13 < 0 || i13 >= i12) {
                            f11 = 0.5f;
                            x = a2.f8811l;
                            if (x != null) {
                                ((androidx.compose.ui.node.B) x).i();
                            }
                            a2.h(f15 - a2.f8805d, (q) c0682i0.getValue());
                        } else {
                            r rVar = (r) kotlin.collections.s.C0(list);
                            r rVar2 = (r) kotlin.collections.s.K0(list);
                            rVar.getClass();
                            rVar2.getClass();
                            if (iX >= 0 ? Math.min(i11 - p000a.b.N(rVar, orientation), i10 - p000a.b.N(rVar2, orientation)) <= iX : Math.min((p000a.b.N(rVar, orientation) + rVar.f8869l) - i11, (p000a.b.N(rVar2, orientation) + rVar2.f8869l) - i10) <= (-iX)) {
                                f11 = 0.5f;
                                x = a2.f8811l;
                                if (x != null) {
                                    ((androidx.compose.ui.node.B) x).i();
                                }
                                a2.h(f15 - a2.f8805d, (q) c0682i0.getValue());
                            } else {
                                qVar.f8854b -= iX;
                                int size = list.size();
                                int i14 = 0;
                                while (i14 < size) {
                                    r rVar3 = (r) list.get(i14);
                                    boolean z10 = rVar3.c;
                                    long j = rVar3.f8871n;
                                    if (z10) {
                                        int i15 = T.i.c;
                                        i3 = (int) (j >> 32);
                                    } else {
                                        int i16 = T.i.c;
                                        i3 = ((int) (j >> 32)) + iX;
                                    }
                                    rVar3.f8871n = ve.a.k(i3, z10 ? ((int) (j & 4294967295L)) + iX : (int) (j & 4294967295L));
                                    int size2 = rVar3.f8866g.size();
                                    for (int i17 = 0; i17 < size2; i17++) {
                                        y1 y1Var = rVar3.j;
                                        Object obj = rVar3.f8862b;
                                        androidx.collection.t tVar = (androidx.collection.t) y1Var.f8007a;
                                        if (tVar.f8096e != 0) {
                                        }
                                    }
                                    i14++;
                                    f13 = f13;
                                    f15 = f15;
                                }
                                f11 = f13;
                                float f16 = f15;
                                qVar.f8855d = iX;
                                if (!qVar.c && iX > 0) {
                                    qVar.c = true;
                                }
                                a2.f(qVar, true);
                                a2.f8818s.setValue(kotlin.m.f33901a);
                                a2.h(f16 - a2.f8805d, qVar);
                            }
                        }
                    }
                } else {
                    f11 = 0.5f;
                }
                if (Math.abs(a2.f8805d) > f11) {
                    f12 -= a2.f8805d;
                    a2.f8805d = CropImageView.DEFAULT_ASPECT_RATIO;
                }
            } else {
                f12 = 0.0f;
            }
            return Float.valueOf(-f12);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8809h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8810i = -1;
    public final androidx.compose.runtime.collection.d j = new androidx.compose.runtime.collection.d(new androidx.compose.foundation.lazy.layout.C[16]);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.q f8812m = new androidx.compose.foundation.lazy.q(this, 1);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0478a f8813n = new C0478a();

    public A(int i3, int i10) {
        this.f8803a = new androidx.compose.foundation.lazy.p(i3, i10, 1);
        LazyGridState$prefetchInfoRetriever$2 lazyGridState$prefetchInfoRetriever$2 = new Function1() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$prefetchInfoRetriever$2
            public final List<Pair<Integer, T.a>> invoke(int i11) {
                return EmptyList.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }
        };
        T t3 = T.f10671f;
        this.f8814o = C0663c.J(lazyGridState$prefetchInfoRetriever$2, t3);
        this.f8815p = new y1(3);
        this.f8816q = new androidx.compose.foundation.lazy.layout.k(0);
        this.f8817r = new androidx.compose.foundation.lazy.layout.B();
        this.f8818s = androidx.compose.foundation.lazy.layout.t.j();
        Boolean bool = Boolean.FALSE;
        this.f8819t = C0663c.J(bool, t3);
        this.f8820u = C0663c.J(bool, t3);
        this.f8821v = new D();
    }

    public static Object i(A a2, int i3, SuspendLambda suspendLambda) {
        a2.getClass();
        Object objD = a2.d(MutatePriority.Default, new LazyGridState$scrollToItem$2(a2, i3, 0, null), suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean a() {
        return ((Boolean) this.f8819t.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean b() {
        return this.f8808g.b();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean c() {
        return ((Boolean) this.f8820u.getValue()).booleanValue();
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$scroll$1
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
            androidx.compose.foundation.lazy.grid.A r2 = (androidx.compose.foundation.lazy.grid.A) r2
            kotlin.f.b(r8)
            goto L58
        L43:
            kotlin.f.b(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            androidx.compose.foundation.lazy.layout.a r8 = r5.f8813n
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L57
            goto L69
        L57:
            r2 = r5
        L58:
            androidx.compose.foundation.gestures.t r8 = r2.f8808g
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.A.d(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final float e(float f10) {
        return this.f8808g.e(f10);
    }

    public final void f(q qVar, boolean z10) {
        r rVar;
        int i3;
        r rVar2;
        float f10 = this.f8805d;
        float f11 = qVar.f8855d;
        List list = qVar.f8857f;
        s sVar = qVar.f8853a;
        this.f8805d = f10 - f11;
        this.f8804b.setValue(qVar);
        androidx.compose.foundation.lazy.p pVar = this.f8803a;
        if (z10) {
            int i10 = qVar.f8854b;
            if (i10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                pVar.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i10 + ')').toString());
            }
            pVar.c.l(i10);
        } else {
            pVar.getClass();
            pVar.f9000e = (sVar == null || (rVar2 = (r) kotlin.collections.p.v0(sVar.f8875b)) == null) ? null : rVar2.f8862b;
            if (pVar.f8999d || qVar.f8860i > 0) {
                pVar.f8999d = true;
                int i11 = qVar.f8854b;
                if (i11 < CropImageView.DEFAULT_ASPECT_RATIO) {
                    throw new IllegalStateException(d1.o("scrollOffset should be non-negative (", i11, ')').toString());
                }
                pVar.a((sVar == null || (rVar = (r) kotlin.collections.p.v0(sVar.f8875b)) == null) ? 0 : rVar.f8861a, i11);
            }
            if (this.f8810i != -1 && !list.isEmpty()) {
                if (this.k) {
                    r rVar3 = (r) kotlin.collections.s.K0(list);
                    i3 = (this.f8807f ? rVar3.f8872o : rVar3.f8873p) + 1;
                } else {
                    r rVar4 = (r) kotlin.collections.s.C0(list);
                    i3 = (this.f8807f ? rVar4.f8872o : rVar4.f8873p) - 1;
                }
                if (this.f8810i != i3) {
                    this.f8810i = -1;
                    androidx.compose.runtime.collection.d dVar = this.j;
                    int i12 = dVar.c;
                    if (i12 > 0) {
                        Object[] objArr = dVar.f10719a;
                        int i13 = 0;
                        do {
                            ((androidx.compose.foundation.lazy.layout.C) objArr[i13]).cancel();
                            i13++;
                        } while (i13 < i12);
                    }
                    dVar.f();
                }
            }
        }
        this.f8820u.setValue(Boolean.valueOf(((sVar != null ? sVar.f8874a : 0) == 0 && qVar.f8854b == 0) ? false : true));
        this.f8819t.setValue(Boolean.valueOf(qVar.c));
    }

    public final int g() {
        return this.f8803a.f8998b.k();
    }

    public final void h(float f10, q qVar) {
        int i3;
        int i10;
        int i11;
        if (this.f8809h && !qVar.f8857f.isEmpty()) {
            boolean z10 = f10 < CropImageView.DEFAULT_ASPECT_RATIO;
            if (z10) {
                List list = qVar.f8857f;
                r rVar = (r) kotlin.collections.s.K0(list);
                i3 = (this.f8807f ? rVar.f8872o : rVar.f8873p) + 1;
                i10 = ((r) kotlin.collections.s.K0(list)).f8861a + 1;
            } else {
                List list2 = qVar.f8857f;
                r rVar2 = (r) kotlin.collections.s.C0(list2);
                i3 = (this.f8807f ? rVar2.f8872o : rVar2.f8873p) - 1;
                i10 = ((r) kotlin.collections.s.C0(list2)).f8861a - 1;
            }
            if (i3 == this.f8810i || i10 < 0 || i10 >= qVar.f8860i) {
                return;
            }
            boolean z11 = this.k;
            androidx.compose.runtime.collection.d dVar = this.j;
            if (z11 != z10 && (i11 = dVar.c) > 0) {
                Object[] objArr = dVar.f10719a;
                int i12 = 0;
                do {
                    ((androidx.compose.foundation.lazy.layout.C) objArr[i12]).cancel();
                    i12++;
                } while (i12 < i11);
            }
            this.k = z10;
            this.f8810i = i3;
            dVar.f();
            List list3 = (List) ((Function1) this.f8814o.getValue()).invoke(Integer.valueOf(i3));
            int size = list3.size();
            for (int i13 = 0; i13 < size; i13++) {
                Pair pair = (Pair) list3.get(i13);
                dVar.b(this.f8821v.a(((Number) pair.getFirst()).intValue(), ((T.a) pair.getSecond()).f4778a));
            }
        }
    }
}
