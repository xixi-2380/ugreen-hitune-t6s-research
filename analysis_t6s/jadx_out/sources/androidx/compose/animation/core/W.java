package androidx.compose.animation.core;

import androidx.compose.runtime.AbstractC0659a;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0678g0;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.H0;
import androidx.compose.runtime.InterfaceC0683j;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ac.c f8189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8190b;
    public final C0682i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f8191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0678g0 f8192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0678g0 f8193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0682i0 f8194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.p f8195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.snapshots.p f8196i;
    public final C0682i0 j;
    public final androidx.compose.runtime.D k;

    public W(I i3, String str, int i10) {
        this.f8189a = i3;
        this.f8190b = str;
        Object objB = b();
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.c = C0663c.J(objB, t3);
        this.f8191d = C0663c.J(new U(b(), b()), t3);
        Lazy lazy = AbstractC0659a.f10673a;
        this.f8192e = new C0678g0(0L);
        this.f8193f = new C0678g0(Long.MIN_VALUE);
        this.f8194g = C0663c.J(Boolean.TRUE, t3);
        this.f8195h = new androidx.compose.runtime.snapshots.p();
        this.f8196i = new androidx.compose.runtime.snapshots.p();
        this.j = C0663c.J(Boolean.FALSE, t3);
        this.k = C0663c.A(new p051dc.a() { // from class: androidx.compose.animation.core.Transition$totalDurationNanos$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Long invoke() {
                androidx.compose.runtime.snapshots.p pVar = this.this$0.f8195h;
                int size = pVar.size();
                long jMax = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    jMax = Math.max(jMax, ((V) pVar.get(i11)).b().f8172h);
                }
                androidx.compose.runtime.snapshots.p pVar2 = this.this$0.f8196i;
                int size2 = pVar2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    jMax = Math.max(jMax, ((Number) ((W) pVar2.get(i12)).k.getValue()).longValue());
                }
                return Long.valueOf(jMax);
            }
        });
        i3.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0083  */
    public final void a(final Object obj, InterfaceC0683j interfaceC0683j, final int i3) {
        int i10;
        boolean zF;
        Object objJ;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-1493585151);
        if ((i3 & 14) == 0) {
            i10 = (c0691n.f(obj) ? 4 : 2) | i3;
        } else {
            i10 = i3;
        }
        if ((i3 & 112) == 0) {
            i10 |= c0691n.f(this) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && c0691n.z()) {
            c0691n.N();
        } else if (!d()) {
            h(obj, c0691n, i10 & 126);
            if (kotlin.jvm.internal.h.b(obj, b())) {
                C0678g0 c0678g0 = this.f8193f;
                if (((H0) androidx.compose.runtime.snapshots.l.t(c0678g0.f10637b, c0678g0)).c != Long.MIN_VALUE || ((Boolean) this.f8194g.getValue()).booleanValue()) {
                    c0691n.U(1951115890);
                    zF = c0691n.f(this);
                    objJ = c0691n.J();
                    if (zF || objJ == C0681i.f10754a) {
                        objJ = new Transition$animateTo$1$1(this, null);
                        c0691n.d0(objJ);
                    }
                    c0691n.q(false);
                    C0663c.e(c0691n, this, (Function2) objJ);
                }
            } else {
                c0691n.U(1951115890);
                zF = c0691n.f(this);
                objJ = c0691n.J();
                if (zF) {
                    objJ = new Transition$animateTo$1$1(this, null);
                    c0691n.d0(objJ);
                } else {
                    objJ = new Transition$animateTo$1$1(this, null);
                    c0691n.d0(objJ);
                }
                c0691n.q(false);
                C0663c.e(c0691n, this, (Function2) objJ);
            }
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.animation.core.Transition$animateTo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i11) {
                    this.$tmp0_rcvr.a(obj, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public final Object b() {
        return ((I) this.f8189a).c.getValue();
    }

    public final T c() {
        return (T) this.f8191d.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final void e(float f10, long j) {
        long j2;
        C0678g0 c0678g0 = this.f8193f;
        if (((H0) androidx.compose.runtime.snapshots.l.t(c0678g0.f10637b, c0678g0)).c == Long.MIN_VALUE) {
            c0678g0.k(j);
            ((C0682i0) this.f8189a.f158b).setValue(Boolean.TRUE);
        }
        this.f8194g.setValue(Boolean.FALSE);
        long j3 = j - ((H0) androidx.compose.runtime.snapshots.l.t(c0678g0.f10637b, c0678g0)).c;
        C0678g0 c0678g1 = this.f8192e;
        c0678g1.k(j3);
        androidx.compose.runtime.snapshots.p pVar = this.f8195h;
        int size = pVar.size();
        boolean z10 = true;
        for (int i3 = 0; i3 < size; i3++) {
            V v3 = (V) pVar.get(i3);
            C0682i0 c0682i0 = v3.f8184e;
            C0682i0 c0682i1 = v3.f8184e;
            C0678g0 c0678g2 = v3.f8185f;
            if (!((Boolean) c0682i0.getValue()).booleanValue()) {
                long j9 = ((H0) androidx.compose.runtime.snapshots.l.t(c0678g1.f10637b, c0678g1)).c;
                if (f10 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    float f11 = (j9 - ((H0) androidx.compose.runtime.snapshots.l.t(c0678g2.f10637b, c0678g2)).c) / f10;
                    if (Float.isNaN(f11)) {
                        throw new IllegalStateException(("Duration scale adjusted time is NaN. Duration scale: " + f10 + ",playTimeNanos: " + j9 + ", offsetTimeNanos: " + ((H0) androidx.compose.runtime.snapshots.l.t(c0678g2.f10637b, c0678g2)).c).toString());
                    }
                    j2 = (long) f11;
                } else {
                    j2 = v3.b().f8172h;
                }
                v3.f8187h.setValue(v3.b().f(j2));
                v3.f8188i = v3.b().b(j2);
                if (v3.b().c(j2)) {
                    c0682i1.setValue(Boolean.TRUE);
                    c0678g2.k(0L);
                }
            }
            if (!((Boolean) c0682i1.getValue()).booleanValue()) {
                z10 = false;
            }
        }
        androidx.compose.runtime.snapshots.p pVar2 = this.f8196i;
        int size2 = pVar2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            W w = (W) pVar2.get(i10);
            if (!kotlin.jvm.internal.h.b(w.c.getValue(), w.b())) {
                w.e(f10, ((H0) androidx.compose.runtime.snapshots.l.t(c0678g1.f10637b, c0678g1)).c);
            }
            if (!kotlin.jvm.internal.h.b(w.c.getValue(), w.b())) {
                z10 = false;
            }
        }
        if (z10) {
            f();
        }
    }

    public final void f() {
        this.f8193f.k(Long.MIN_VALUE);
        Ac.c cVar = this.f8189a;
        if (cVar instanceof I) {
            ((I) cVar).c.setValue(this.c.getValue());
        }
        this.f8192e.k(0L);
        ((C0682i0) cVar.f158b).setValue(Boolean.FALSE);
    }

    public final void g(Object obj, Object obj2) {
        this.f8193f.k(Long.MIN_VALUE);
        Ac.c cVar = this.f8189a;
        ((C0682i0) cVar.f158b).setValue(Boolean.FALSE);
        boolean zD = d();
        C0682i0 c0682i0 = this.c;
        if (!zD || !kotlin.jvm.internal.h.b(b(), obj) || !kotlin.jvm.internal.h.b(c0682i0.getValue(), obj2)) {
            if (!kotlin.jvm.internal.h.b(b(), obj) && (cVar instanceof I)) {
                ((I) cVar).c.setValue(obj);
            }
            c0682i0.setValue(obj2);
            this.j.setValue(Boolean.TRUE);
            this.f8191d.setValue(new U(obj, obj2));
        }
        androidx.compose.runtime.snapshots.p pVar = this.f8196i;
        int size = pVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            W w = (W) pVar.get(i3);
            kotlin.jvm.internal.h.e(w, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (w.d()) {
                w.g(w.b(), w.c.getValue());
            }
        }
        androidx.compose.runtime.snapshots.p pVar2 = this.f8195h;
        int size2 = pVar2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            V v3 = (V) pVar2.get(i10);
            v3.f8187h.setValue(v3.b().f(0L));
            v3.f8188i = v3.b().b(0L);
        }
    }

    public final void h(final Object obj, InterfaceC0683j interfaceC0683j, final int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.V(-583974681);
        int i10 = (i3 & 14) == 0 ? (c0691n.f(obj) ? 4 : 2) | i3 : i3;
        if ((i3 & 112) == 0) {
            i10 |= c0691n.f(this) ? 32 : 16;
        }
        if ((i10 & 91) == 18 && c0691n.z()) {
            c0691n.N();
        } else if (!d()) {
            C0682i0 c0682i0 = this.c;
            if (!kotlin.jvm.internal.h.b(c0682i0.getValue(), obj)) {
                this.f8191d.setValue(new U(c0682i0.getValue(), obj));
                if (!kotlin.jvm.internal.h.b(b(), c0682i0.getValue())) {
                    Ac.c cVar = this.f8189a;
                    if (!(cVar instanceof I)) {
                        throw new IllegalStateException("Can only update the current state with MutableTransitionState");
                    }
                    ((I) cVar).c.setValue(c0682i0.getValue());
                }
                c0682i0.setValue(obj);
                C0678g0 c0678g0 = this.f8193f;
                if (((H0) androidx.compose.runtime.snapshots.l.t(c0678g0.f10637b, c0678g0)).c == Long.MIN_VALUE) {
                    this.f8194g.setValue(Boolean.TRUE);
                }
                androidx.compose.runtime.snapshots.p pVar = this.f8195h;
                int size = pVar.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((V) pVar.get(i11)).f8186g.setValue(Boolean.TRUE);
                }
            }
        }
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new Function2() { // from class: androidx.compose.animation.core.Transition$updateTarget$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((InterfaceC0683j) obj2, ((Number) obj3).intValue());
                    return kotlin.m.f33901a;
                }

                public final void invoke(InterfaceC0683j interfaceC0683j2, int i12) {
                    this.$tmp0_rcvr.h(obj, interfaceC0683j2, C0663c.V(i3 | 1));
                }
            };
        }
    }

    public final String toString() {
        androidx.compose.runtime.snapshots.p pVar = this.f8195h;
        int size = pVar.size();
        String str = "Transition animation values: ";
        for (int i3 = 0; i3 < size; i3++) {
            str = str + ((V) pVar.get(i3)) + ", ";
        }
        return str;
    }
}
