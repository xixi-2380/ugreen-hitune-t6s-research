package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.C0438t;
import androidx.compose.foundation.gestures.Z;
import androidx.compose.foundation.lazy.layout.B;
import androidx.compose.foundation.lazy.layout.C0478a;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.X;
import com.yalantis.ucrop.view.CropImageView;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Z {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final X1.b f9053t = androidx.compose.runtime.saveable.a.b(new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        public final r invoke(List<int[]> list) {
            return new r(list.get(0), list.get(1));
        }
    }, new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        public final List<int[]> invoke(androidx.compose.runtime.saveable.l lVar, r rVar) {
            return kotlin.collections.t.b0((int[]) ((C0682i0) rVar.f9054a.c).getValue(), (int[]) ((C0682i0) rVar.f9054a.f9046d).getValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f9055b = C0663c.J(l.f9043a, T.c);
    public final B5.b c = new B5.b(7);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f9056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public X f9058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.q f9059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0478a f9060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.k f9061i;
    public final boolean j;
    public final D k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0438t f9062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9063m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9064n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public org.bouncycastle.jcajce.util.a f9065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f9066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.n f9067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final B f9068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final InterfaceC0662b0 f9069s;

    public r(int[] iArr, int[] iArr2) {
        this.f9054a = new n(iArr, iArr2, new LazyStaggeredGridState$scrollPosition$1(this));
        Boolean bool = Boolean.FALSE;
        T t3 = T.f10671f;
        this.f9056d = C0663c.J(bool, t3);
        this.f9057e = C0663c.J(bool, t3);
        this.f9059g = new androidx.compose.foundation.lazy.q(this, 2);
        this.f9060h = new C0478a();
        this.f9061i = new androidx.compose.foundation.lazy.layout.k(0);
        this.j = true;
        this.k = new D();
        this.f9062l = new C0438t(new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollableState$1
            {
                super(1);
            }

            public final Float invoke(float f10) {
                r rVar = this.this$0;
                float f11 = -f10;
                C0682i0 c0682i0 = rVar.f9055b;
                if ((f11 < CropImageView.DEFAULT_ASPECT_RATIO && !rVar.a()) || (f11 > CropImageView.DEFAULT_ASPECT_RATIO && !rVar.c())) {
                    f11 = 0.0f;
                } else {
                    if (Math.abs(rVar.f9063m) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + rVar.f9063m).toString());
                    }
                    float f12 = rVar.f9063m + f11;
                    rVar.f9063m = f12;
                    if (Math.abs(f12) > 0.5f) {
                        k kVar = (k) c0682i0.getValue();
                        float f13 = rVar.f9063m;
                        int iX = p078fc.b.X(f13);
                        int i3 = kVar.f9042h;
                        int[] iArr3 = kVar.f9037b;
                        List list = kVar.f9041g;
                        if (list.isEmpty() || kVar.f9036a.length == 0 || iArr3.length == 0) {
                            X x = rVar.f9058f;
                            if (x != null) {
                                ((androidx.compose.ui.node.B) x).i();
                            }
                            rVar.f(f13 - rVar.f9063m, (k) c0682i0.getValue());
                        } else {
                            if (list.size() > 0) {
                                throw null;
                            }
                            int length = iArr3.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                iArr3[i10] = iArr3[i10] - iX;
                            }
                            if (list.size() > 0) {
                                ((m) list.get(0)).getClass();
                                throw null;
                            }
                            kVar.c = iX;
                            if (!kVar.f9039e && iX > 0) {
                                kVar.f9039e = true;
                            }
                            n nVar = rVar.f9054a;
                            float f14 = rVar.f9063m;
                            float f15 = kVar.c;
                            List list2 = kVar.f9041g;
                            int[] iArr4 = kVar.f9036a;
                            int[] iArr5 = kVar.f9037b;
                            rVar.f9063m = f14 - f15;
                            rVar.f9055b.setValue(kVar);
                            ((C0682i0) nVar.f9046d).setValue(iArr5);
                            ((C0676f0) nVar.f9048f).l(n.c((int[]) ((C0682i0) nVar.c).getValue(), iArr5));
                            rVar.f9057e.setValue(Boolean.valueOf(iArr4[0] != 0 || iArr5[0] > 0));
                            rVar.f9056d.setValue(Boolean.valueOf(kVar.f9039e));
                            rVar.f9064n++;
                            rVar.f9069s.setValue(kotlin.m.f33901a);
                            rVar.f(f13 - rVar.f9063m, kVar);
                        }
                    }
                    if (Math.abs(rVar.f9063m) > 0.5f) {
                        f11 -= rVar.f9063m;
                        rVar.f9063m = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                }
                return Float.valueOf(-f11);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }
        });
        this.f9066p = -1;
        new LinkedHashMap();
        this.f9067q = new androidx.compose.foundation.interaction.n();
        this.f9068r = new B();
        new p183o6.a();
        this.f9069s = androidx.compose.foundation.lazy.layout.t.j();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean a() {
        return ((Boolean) this.f9056d.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean b() {
        return this.f9062l.b();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean c() {
        return ((Boolean) this.f9057e.getValue()).booleanValue();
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scroll$1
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
            androidx.compose.foundation.lazy.staggeredgrid.r r2 = (androidx.compose.foundation.lazy.staggeredgrid.r) r2
            kotlin.f.b(r8)
            goto L58
        L43:
            kotlin.f.b(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            androidx.compose.foundation.lazy.layout.a r8 = r5.f9060h
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L57
            goto L69
        L57:
            r2 = r5
        L58:
            androidx.compose.foundation.gestures.t r8 = r2.f9062l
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.r.d(androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final float e(float f10) {
        return this.f9062l.e(f10);
    }

    public final void f(float f10, k kVar) {
        if (!this.j || kVar.f9041g.isEmpty()) {
            return;
        }
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            throw null;
        }
        throw null;
    }
}
