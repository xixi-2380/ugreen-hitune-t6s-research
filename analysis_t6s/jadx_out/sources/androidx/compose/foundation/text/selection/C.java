package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text2.input.internal.AbstractC0529c;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.platform.C0810i;
import androidx.compose.ui.platform.InterfaceC0795a0;
import androidx.compose.ui.platform.J0;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.C0848d;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f9367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f9368b;
    public final C0682i0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lambda f9369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public H.a f9370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0795a0 f9371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J0 f9372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.focus.p f9373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0682i0 f9374i;
    public F.c j;
    public InterfaceC0759p k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0682i0 f9375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0682i0 f9376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0682i0 f9377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0682i0 f9378o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0682i0 f9379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0682i0 f9380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public u f9381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9382s;

    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$1, kotlin.jvm.internal.Lambda] */
    public C(G g3) {
        this.f9367a = g3;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f9368b = C0663c.J(null, t3);
        this.c = C0663c.J(Boolean.TRUE, t3);
        this.f9369d = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C0521n) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(C0521n c0521n) {
                this.this$0.k(c0521n);
            }
        };
        this.f9373h = new androidx.compose.ui.focus.p();
        this.f9374i = C0663c.J(Boolean.FALSE, t3);
        long j = F.c.f1550b;
        this.f9375l = C0663c.J(new F.c(j), t3);
        this.f9376m = C0663c.J(new F.c(j), t3);
        this.f9377n = C0663c.J(null, t3);
        this.f9378o = C0663c.J(null, t3);
        this.f9379p = C0663c.J(null, t3);
        this.f9380q = C0663c.J(null, t3);
        g3.f9389e = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(long j2) {
                if (this.this$0.f9367a.a().containsKey(Long.valueOf(j2))) {
                    this.this$0.m();
                    this.this$0.o();
                }
            }
        };
        g3.f9390f = new p051dc.p() { // from class: androidx.compose.foundation.text.selection.SelectionManager$2
            {
                super(4);
            }

            @Override // p051dc.p
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                m142invokeRg1IO4c(((Boolean) obj).booleanValue(), (InterfaceC0759p) obj2, ((F.c) obj3).f1553a, (InterfaceC0524q) obj4);
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke-Rg1IO4c, reason: not valid java name */
            public final void m142invokeRg1IO4c(boolean z10, InterfaceC0759p interfaceC0759p, long j2, InterfaceC0524q interfaceC0524q) {
                long jK = interfaceC0759p.k();
                F.d dVar = new F.d(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (int) (jK >> 32), (int) (jK & 4294967295L));
                if (!AbstractC0508a.o(dVar, j2)) {
                    j2 = AbstractC0529c.b(j2, dVar);
                }
                long jA = C.a(this.this$0, interfaceC0759p, j2);
                if (p000a.a.Y(jA)) {
                    this.this$0.j(z10);
                    C c = this.this$0;
                    c.f9381r = null;
                    c.n(jA, F.c.f1551d, false, interfaceC0524q);
                    this.this$0.f9373h.a();
                    this.this$0.l(false);
                }
            }
        };
        new Function2() { // from class: androidx.compose.foundation.text.selection.SelectionManager$3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Boolean) obj).booleanValue(), ((Number) obj2).longValue());
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Type inference failed for: r1v9, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
            public final void invoke(boolean z10, long j2) {
                H.a aVar;
                C0521n c0521n;
                androidx.compose.ui.text.z zVar;
                C c = this.this$0;
                C0521n c0521nF = c.f();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayListC = c.f9367a.c(c.i());
                int i3 = 0;
                C0521n c0521n2 = null;
                for (int size = arrayListC.size(); i3 < size; size = size) {
                    C0516i c0516i = (C0516i) ((InterfaceC0518k) arrayListC.get(i3));
                    long j3 = c0516i.f9450a;
                    if (j3 != j2 || (zVar = (androidx.compose.ui.text.z) c0516i.c.invoke()) == null) {
                        c0521n = null;
                    } else {
                        int length = zVar.f12468a.f12460a.f12237a.length();
                        c0521n = new C0521n(new C0520m(zVar.a(0), 0, j3), new C0520m(zVar.a(Math.max(length - 1, 0)), length, j3), false);
                    }
                    if (c0521n != null) {
                        linkedHashMap.put(Long.valueOf(c0516i.f9450a), c0521n);
                    }
                    if (c0521n2 == null) {
                        c0521n2 = c0521n;
                    } else if (c0521n != null) {
                        C0520m c0520m = c0521n.f9462b;
                        boolean z11 = c0521n.c;
                        boolean z12 = c0521n2.c;
                        if (z12 || z11) {
                            if (z11) {
                                c0520m = c0521n.f9461a;
                            }
                            c0521n2 = new C0521n(c0520m, z12 ? c0521n2.f9462b : c0521n2.f9461a, true);
                        } else {
                            c0521n2 = C0521n.a(c0521n2, null, c0520m, false, 5);
                        }
                    }
                    i3++;
                    arrayListC = arrayListC;
                }
                if (c.g() && !kotlin.jvm.internal.h.b(c0521n2, c0521nF) && (aVar = c.f9370e) != null) {
                    ((H.b) aVar).a();
                }
                Pair pair = new Pair(c0521n2, linkedHashMap);
                C0521n c0521n3 = (C0521n) pair.component1();
                Map map = (Map) pair.component2();
                if (!kotlin.jvm.internal.h.b(c0521n3, this.this$0.f())) {
                    this.this$0.f9367a.j.setValue(map);
                    this.this$0.f9369d.invoke(c0521n3);
                }
                this.this$0.j(z10);
                this.this$0.f9373h.a();
                this.this$0.l(false);
            }
        };
        g3.f9391g = new p051dc.r() { // from class: androidx.compose.foundation.text.selection.SelectionManager$4
            {
                super(6);
            }

            @Override // p051dc.r
            public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return m143invokepGV3PM0(((Boolean) obj).booleanValue(), (InterfaceC0759p) obj2, ((F.c) obj3).f1553a, ((F.c) obj4).f1553a, ((Boolean) obj5).booleanValue(), (InterfaceC0524q) obj6);
            }

            /* JADX INFO: renamed from: invoke-pGV3PM0, reason: not valid java name */
            public final Boolean m143invokepGV3PM0(boolean z10, InterfaceC0759p interfaceC0759p, long j2, long j3, boolean z11, InterfaceC0524q interfaceC0524q) {
                long jA = C.a(this.this$0, interfaceC0759p, j2);
                long jA2 = C.a(this.this$0, interfaceC0759p, j3);
                this.this$0.j(z10);
                C c = this.this$0;
                c.getClass();
                return Boolean.valueOf(c.n(jA, jA2, z11, interfaceC0524q));
            }
        };
        g3.f9392h = new p051dc.a() { // from class: androidx.compose.foundation.text.selection.SelectionManager$5
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m144invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m144invoke() {
                this.this$0.l(true);
                this.this$0.f9379p.setValue(null);
                this.this$0.f9380q.setValue(null);
            }
        };
        new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(long j2) {
                if (this.this$0.f9367a.a().containsKey(Long.valueOf(j2))) {
                    this.this$0.h();
                    this.this$0.k(null);
                }
            }
        };
        g3.f9393i = new Function1() { // from class: androidx.compose.foundation.text.selection.SelectionManager$7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(long j2) {
                C0520m c0520m;
                C0520m c0520m2;
                C0521n c0521nF = this.this$0.f();
                if (c0521nF != null && (c0520m2 = c0521nF.f9461a) != null && j2 == c0520m2.c) {
                    this.this$0.f9377n.setValue(null);
                }
                C0521n c0521nF2 = this.this$0.f();
                if (c0521nF2 != null && (c0520m = c0521nF2.f9462b) != null && j2 == c0520m.c) {
                    this.this$0.f9378o.setValue(null);
                }
                if (this.this$0.f9367a.a().containsKey(Long.valueOf(j2))) {
                    this.this$0.o();
                }
            }
        };
    }

    public static final long a(C c, InterfaceC0759p interfaceC0759p, long j) {
        InterfaceC0759p interfaceC0759p2 = c.k;
        return (interfaceC0759p2 == null || !interfaceC0759p2.j()) ? F.c.f1551d : c.i().e(interfaceC0759p, j);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    public final void b() {
        androidx.compose.ui.text.f fVarC;
        InterfaceC0795a0 interfaceC0795a0;
        if (f() != null) {
            G g3 = this.f9367a;
            if (g3.a().isEmpty()) {
                fVarC = null;
            } else {
                C0848d c0848d = new C0848d();
                ArrayList arrayListC = g3.c(i());
                int size = arrayListC.size();
                for (int i3 = 0; i3 < size; i3++) {
                    C0516i c0516i = (C0516i) ((InterfaceC0518k) arrayListC.get(i3));
                    C0521n c0521n = (C0521n) g3.a().get(Long.valueOf(c0516i.f9450a));
                    if (c0521n != null) {
                        C0520m c0520m = c0521n.f9461a;
                        C0520m c0520m2 = c0521n.f9462b;
                        androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) c0516i.c.invoke();
                        androidx.compose.ui.text.f fVar = zVar == null ? new androidx.compose.ui.text.f(6, "", null) : zVar.f12468a.f12460a;
                        c0848d.b(c0521n.c ? fVar.subSequence(c0520m2.f9460b, c0520m.f9460b) : fVar.subSequence(c0520m.f9460b, c0520m2.f9460b));
                    }
                }
                fVarC = c0848d.c();
            }
        } else {
            fVarC = null;
        }
        if (fVarC != null) {
            androidx.compose.ui.text.f fVar2 = fVarC.f12237a.length() > 0 ? fVarC : null;
            if (fVar2 == null || (interfaceC0795a0 = this.f9371f) == null) {
                return;
            }
            ((C0810i) interfaceC0795a0).b(fVar2);
        }
    }

    public final InterfaceC0518k c(C0520m c0520m) {
        return (InterfaceC0518k) this.f9367a.c.get(Long.valueOf(c0520m.c));
    }

    public final Handle d() {
        return (Handle) this.f9379p.getValue();
    }

    public final boolean e() {
        return ((Boolean) this.f9374i.getValue()).booleanValue();
    }

    public final C0521n f() {
        return (C0521n) this.f9368b.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void h() {
        H.a aVar;
        this.f9367a.j.setValue(kotlin.collections.E.J());
        l(false);
        if (f() != null) {
            this.f9369d.invoke(null);
            if (!g() || (aVar = this.f9370e) == null) {
                return;
            }
            ((H.b) aVar).a();
        }
    }

    public final InterfaceC0759p i() {
        InterfaceC0759p interfaceC0759p = this.k;
        if (interfaceC0759p == null) {
            throw new IllegalArgumentException("null coordinates");
        }
        if (interfaceC0759p.j()) {
            return interfaceC0759p;
        }
        throw new IllegalArgumentException("unattached coordinates");
    }

    public final void j(boolean z10) {
        C0682i0 c0682i0 = this.c;
        if (((Boolean) c0682i0.getValue()).booleanValue() != z10) {
            c0682i0.setValue(Boolean.valueOf(z10));
            o();
        }
    }

    public final void k(C0521n c0521n) {
        this.f9368b.setValue(c0521n);
        if (c0521n != null) {
            m();
        }
    }

    public final void l(boolean z10) {
        this.f9382s = z10;
        o();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    public final void m() {
        F.c cVar;
        C0520m c0520m;
        C0520m c0520m2;
        C0521n c0521nF = f();
        InterfaceC0759p interfaceC0759p = this.k;
        F.c cVar2 = null;
        InterfaceC0518k interfaceC0518kC = (c0521nF == null || (c0520m2 = c0521nF.f9461a) == null) ? null : c(c0520m2);
        InterfaceC0518k interfaceC0518kC2 = (c0521nF == null || (c0520m = c0521nF.f9462b) == null) ? null : c(c0520m);
        InterfaceC0759p interfaceC0759pC = interfaceC0518kC != null ? ((C0516i) interfaceC0518kC).c() : null;
        InterfaceC0759p interfaceC0759pC2 = interfaceC0518kC2 != null ? ((C0516i) interfaceC0518kC2).c() : null;
        C0682i0 c0682i0 = this.f9378o;
        C0682i0 c0682i1 = this.f9377n;
        if (c0521nF == null || interfaceC0759p == null || !interfaceC0759p.j() || (interfaceC0759pC == null && interfaceC0759pC2 == null)) {
            c0682i1.setValue(null);
            c0682i0.setValue(null);
            return;
        }
        F.d dVarC = AbstractC0508a.C(interfaceC0759p);
        if (interfaceC0759pC != null) {
            long jA = ((C0516i) interfaceC0518kC).a(c0521nF, true);
            if (p000a.a.Z(jA)) {
                cVar = null;
            } else {
                long jE = interfaceC0759p.e(interfaceC0759pC, jA);
                cVar = new F.c(jE);
                if (d() != Handle.SelectionStart && !AbstractC0508a.o(dVarC, jE)) {
                    cVar = null;
                }
            }
        } else {
            cVar = null;
        }
        c0682i1.setValue(cVar);
        if (interfaceC0759pC2 != null) {
            long jA2 = ((C0516i) interfaceC0518kC2).a(c0521nF, false);
            if (!p000a.a.Z(jA2)) {
                long jE2 = interfaceC0759p.e(interfaceC0759pC2, jA2);
                F.c cVar3 = new F.c(jE2);
                if (d() == Handle.SelectionEnd || AbstractC0508a.o(dVarC, jE2)) {
                    cVar2 = cVar3;
                }
            }
        }
        c0682i0.setValue(cVar2);
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final boolean n(long j, long j2, boolean z10, InterfaceC0524q interfaceC0524q) {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        u j3;
        G g3;
        androidx.compose.ui.text.z zVar;
        Direction direction;
        Direction directionM;
        Direction direction2;
        Direction direction3;
        Direction direction4;
        Direction direction5;
        LinkedHashMap linkedHashMap2;
        int iS;
        int iS2;
        C0520m c0520m;
        C0520m c0520m2;
        this.f9379p.setValue(z10 ? Handle.SelectionStart : Handle.SelectionEnd);
        this.f9380q.setValue(new F.c(j));
        InterfaceC0759p interfaceC0759pI = i();
        G g10 = this.f9367a;
        ArrayList arrayListC = g10.c(interfaceC0759pI);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int size = arrayListC.size();
        for (int i3 = 0; i3 < size; i3++) {
            linkedHashMap3.put(Long.valueOf(((C0516i) ((InterfaceC0518k) arrayListC.get(i3))).f9450a), Integer.valueOf(i3));
        }
        w wVar = new w(j, j2, interfaceC0759pI, z10, p000a.a.Z(j2) ? null : f(), new A(linkedHashMap3, 0));
        int size2 = arrayListC.size();
        int i10 = 0;
        while (true) {
            arrayList = wVar.f9484h;
            linkedHashMap = wVar.f9483g;
            if (i10 >= size2) {
                break;
            }
            C0516i c0516i = (C0516i) ((InterfaceC0518k) arrayListC.get(i10));
            InterfaceC0759p interfaceC0759pC = c0516i.c();
            if (interfaceC0759pC == null || (zVar = (androidx.compose.ui.text.z) c0516i.c.invoke()) == null) {
                g10 = g10;
                size2 = size2;
                i10 = i10;
                arrayListC = arrayListC;
            } else {
                long jE = wVar.c.e(interfaceC0759pC, F.c.f1550b);
                long jF = F.c.f(wVar.f9478a, jE);
                long j9 = wVar.f9479b;
                long jF2 = p000a.a.Z(j9) ? F.c.f1551d : F.c.f(j9, jE);
                long j10 = c0516i.f9450a;
                long j11 = zVar.c;
                float f10 = (int) (j11 >> 32);
                float f11 = (int) (j11 & 4294967295L);
                Direction direction6 = F.c.d(jF) < CropImageView.DEFAULT_ASPECT_RATIO ? Direction.BEFORE : F.c.d(jF) > f10 ? Direction.AFTER : Direction.ON;
                Direction direction7 = F.c.e(jF) < CropImageView.DEFAULT_ASPECT_RATIO ? Direction.BEFORE : F.c.e(jF) > f11 ? Direction.AFTER : Direction.ON;
                boolean z11 = wVar.f9480d;
                C0521n c0521n = wVar.f9481e;
                if (z11) {
                    w wVar2 = wVar;
                    direction = direction6;
                    directionM = AbstractC0508a.m(direction, direction7, wVar2, j10, c0521n != null ? c0521n.f9462b : null);
                    direction3 = directionM;
                    direction4 = direction;
                    wVar = wVar2;
                    direction2 = direction3;
                    direction5 = direction7;
                } else {
                    w wVar3 = wVar;
                    direction = direction6;
                    directionM = AbstractC0508a.m(direction, direction7, wVar3, j10, c0521n != null ? c0521n.f9461a : null);
                    wVar = wVar3;
                    direction2 = direction;
                    direction3 = direction7;
                    direction4 = directionM;
                    direction5 = direction4;
                }
                Direction directionY = AbstractC0508a.y(direction, direction7);
                if (directionY == Direction.ON || directionY != directionM) {
                    int length = zVar.f12468a.f12460a.f12237a.length();
                    A a2 = wVar.f9482f;
                    if (z11) {
                        iS2 = AbstractC0508a.s(jF, zVar);
                        if (c0521n == null || (c0520m2 = c0521n.f9462b) == null) {
                            linkedHashMap2 = linkedHashMap;
                            iS = iS2;
                        } else {
                            linkedHashMap2 = linkedHashMap;
                            int iCompare = a2.compare(Long.valueOf(c0520m2.c), Long.valueOf(j10));
                            iS = iCompare < 0 ? 0 : iCompare > 0 ? length : c0520m2.f9460b;
                        }
                    } else {
                        linkedHashMap2 = linkedHashMap;
                        int i11 = length;
                        iS = AbstractC0508a.s(jF, zVar);
                        if (c0521n == null || (c0520m = c0521n.f9461a) == null) {
                            iS2 = iS;
                        } else {
                            int iCompare2 = a2.compare(Long.valueOf(c0520m.c), Long.valueOf(j10));
                            if (iCompare2 < 0) {
                                i11 = 0;
                            } else if (iCompare2 <= 0) {
                                i11 = c0520m.f9460b;
                            }
                            iS2 = i11;
                        }
                    }
                    int i12 = iS;
                    int iS3 = p000a.a.Z(jF2) ? -1 : AbstractC0508a.s(jF2, zVar);
                    int i13 = wVar.k + 2;
                    wVar.k = i13;
                    C0519l c0519l = new C0519l(j10, i13, iS2, i12, iS3, zVar);
                    wVar.f9485i = wVar.a(wVar.f9485i, direction4, direction5);
                    wVar.j = wVar.a(wVar.j, direction2, direction3);
                    linkedHashMap2.put(Long.valueOf(j10), Integer.valueOf(r9.size()));
                    arrayList.add(c0519l);
                }
            }
            i10++;
            size2 = size2;
            arrayListC = arrayListC;
            g10 = g10;
        }
        G g11 = g10;
        int i14 = wVar.k + 1;
        int size3 = arrayList.size();
        if (size3 == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size3 != 1) {
            int i15 = wVar.f9485i;
            int i16 = i15 == -1 ? i14 : i15;
            int i17 = wVar.j;
            j3 = new C0515h(linkedHashMap, arrayList, i16, i17 == -1 ? i14 : i17, wVar.f9480d, wVar.f9481e);
        } else {
            C0519l c0519l2 = (C0519l) kotlin.collections.s.T0(arrayList);
            int i18 = wVar.f9485i;
            int i19 = i18 == -1 ? i14 : i18;
            int i20 = wVar.j;
            j3 = new J(wVar.f9480d, i19, i20 == -1 ? i14 : i20, wVar.f9481e, c0519l2);
        }
        if (!j3.j(this.f9381r)) {
            return false;
        }
        C0521n c0521nA = interfaceC0524q.a(j3);
        if (!kotlin.jvm.internal.h.b(c0521nA, f())) {
            if (g()) {
                g3 = g11;
                ArrayList arrayList2 = g3.f9387b;
                int size4 = arrayList2.size();
                for (int i21 = 0; i21 < size4; i21++) {
                    androidx.compose.ui.text.z zVar2 = (androidx.compose.ui.text.z) ((C0516i) ((InterfaceC0518k) arrayList2.get(i21))).c.invoke();
                    if ((zVar2 == null ? new androidx.compose.ui.text.f(6, "", null) : zVar2.f12468a.f12460a).f12237a.length() > 0) {
                        H.a aVar = this.f9370e;
                        if (aVar == null) {
                            break;
                        }
                        ((H.b) aVar).a();
                        break;
                    }
                }
            } else {
                g3 = g11;
            }
            g3.j.setValue(j3.i(c0521nA));
            this.f9369d.invoke(c0521nA);
        }
        this.f9381r = j3;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    public final void o() {
        J0 j2;
        C0521n c0521nF;
        InterfaceC0759p interfaceC0759p;
        List list;
        J0 j3;
        F.d dVar;
        int[] iArr;
        C0516i c0516i;
        int i3;
        int i10;
        F.d dVarA;
        if (e() && (j2 = this.f9372g) != null) {
            if (this.f9382s && g() && (c0521nF = f()) != null) {
                C0520m c0520m = c0521nF.f9462b;
                C0520m c0520m2 = c0521nF.f9461a;
                if (!kotlin.jvm.internal.h.b(c0520m2, c0520m)) {
                    long j = c0520m2.c;
                    long j9 = c0520m.c;
                    G g3 = this.f9367a;
                    if (j != j9) {
                        ArrayList arrayListC = g3.c(i());
                        int size = arrayListC.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size) {
                                C0521n c0521n = (C0521n) g3.a().get(Long.valueOf(((C0516i) ((InterfaceC0518k) arrayListC.get(i11))).f9450a));
                                if (c0521n == null || c0521n.f9461a.f9460b == c0521n.f9462b.f9460b) {
                                    i11++;
                                }
                            }
                        }
                    }
                    if (f() == null || (interfaceC0759p = this.k) == null || !interfaceC0759p.j()) {
                        j3 = j2;
                        dVarA = null;
                    } else {
                        ArrayList arrayListC2 = g3.c(i());
                        ArrayList arrayList = new ArrayList(arrayListC2.size());
                        int size2 = arrayListC2.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            InterfaceC0518k interfaceC0518k = (InterfaceC0518k) arrayListC2.get(i12);
                            C0521n c0521n2 = (C0521n) g3.a().get(Long.valueOf(((C0516i) interfaceC0518k).f9450a));
                            Pair pair = c0521n2 != null ? new Pair(interfaceC0518k, c0521n2) : null;
                            if (pair != null) {
                                arrayList.add(pair);
                            }
                        }
                        int size3 = arrayList.size();
                        int i13 = 1;
                        List listB0 = arrayList;
                        listB0 = arrayList;
                        if (size3 != 0 && size3 != 1) {
                            listB0 = kotlin.collections.t.b0(kotlin.collections.s.C0(arrayList), kotlin.collections.s.K0(arrayList));
                        }
                        if (listB0.isEmpty()) {
                            j3 = j2;
                        } else {
                            boolean zIsEmpty = listB0.isEmpty();
                            F.d dVar2 = AbstractC0508a.f9436a;
                            if (zIsEmpty) {
                                j3 = j2;
                                dVar = dVar2;
                            } else {
                                int size4 = listB0.size();
                                int i14 = 0;
                                float fMin = Float.POSITIVE_INFINITY;
                                float fMin2 = Float.POSITIVE_INFINITY;
                                float fMax = Float.NEGATIVE_INFINITY;
                                float fMax2 = Float.NEGATIVE_INFINITY;
                                while (i14 < size4) {
                                    Pair pair2 = (Pair) list.get(i14);
                                    InterfaceC0518k interfaceC0518k2 = (InterfaceC0518k) pair2.component1();
                                    C0521n c0521n3 = (C0521n) pair2.component2();
                                    int i15 = c0521n3.f9461a.f9460b;
                                    int i16 = c0521n3.f9462b.f9460b;
                                    if (i15 != i16) {
                                        C0516i c0516i2 = (C0516i) interfaceC0518k2;
                                        int i17 = 0;
                                        InterfaceC0759p interfaceC0759pC = c0516i2.c();
                                        if (interfaceC0759pC == null) {
                                            list = listB0;
                                        } else {
                                            int i18 = i13;
                                            int iMin = Math.min(i15, i16);
                                            int iMax = Math.max(i15, i16) - 1;
                                            if (iMin == iMax) {
                                                list = listB0;
                                                iArr = new int[i18];
                                                iArr[0] = iMin;
                                            } else {
                                                list = listB0;
                                                int[] iArr2 = new int[2];
                                                iArr2[0] = iMin;
                                                iArr2[i18] = iMax;
                                                iArr = iArr2;
                                            }
                                            int length = iArr.length;
                                            int[] iArr3 = iArr;
                                            int i19 = 0;
                                            float fMin3 = Float.POSITIVE_INFINITY;
                                            float fMin4 = Float.POSITIVE_INFINITY;
                                            float fMax3 = Float.NEGATIVE_INFINITY;
                                            float fMax4 = Float.NEGATIVE_INFINITY;
                                            while (i19 < length) {
                                                int i20 = length;
                                                int i21 = iArr3[i19];
                                                int i22 = i19;
                                                androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) c0516i2.c.invoke();
                                                F.d dVarB = F.d.f1554e;
                                                if (zVar == null) {
                                                    c0516i = c0516i2;
                                                    i3 = i14;
                                                } else {
                                                    c0516i = c0516i2;
                                                    int length2 = zVar.f12468a.f12460a.f12237a.length();
                                                    i3 = i14;
                                                    if (length2 >= 1) {
                                                        i10 = i17;
                                                        dVarB = zVar.b(p000a.a.p(i21, i10, length2 - 1));
                                                    }
                                                    F.d dVar3 = dVarB;
                                                    fMin3 = Math.min(fMin3, dVar3.f1555a);
                                                    fMin4 = Math.min(fMin4, dVar3.f1556b);
                                                    fMax3 = Math.max(fMax3, dVar3.c);
                                                    fMax4 = Math.max(fMax4, dVar3.f1557d);
                                                    i19 = i22 + 1;
                                                    i17 = i10;
                                                    length = i20;
                                                    c0516i2 = c0516i;
                                                    i14 = i3;
                                                }
                                                i10 = i17;
                                                F.d dVar4 = dVarB;
                                                fMin3 = Math.min(fMin3, dVar4.f1555a);
                                                fMin4 = Math.min(fMin4, dVar4.f1556b);
                                                fMax3 = Math.max(fMax3, dVar4.c);
                                                fMax4 = Math.max(fMax4, dVar4.f1557d);
                                                i19 = i22 + 1;
                                                i17 = i10;
                                                length = i20;
                                                c0516i2 = c0516i;
                                                i14 = i3;
                                            }
                                            i14 = i14;
                                            long jB = p000a.a.b(fMin3, fMin4);
                                            long jB2 = p000a.a.b(fMax3, fMax4);
                                            long jE = interfaceC0759p.e(interfaceC0759pC, jB);
                                            long jE2 = interfaceC0759p.e(interfaceC0759pC, jB2);
                                            fMin = Math.min(fMin, F.c.d(jE));
                                            fMin2 = Math.min(fMin2, F.c.e(jE));
                                            fMax = Math.max(fMax, F.c.d(jE2));
                                            fMax2 = Math.max(fMax2, F.c.e(jE2));
                                        }
                                        i14++;
                                        j2 = j2;
                                        size4 = size4;
                                        list = list;
                                        i13 = 1;
                                    } else {
                                        list = listB0;
                                    }
                                    i14++;
                                    j2 = j2;
                                    size4 = size4;
                                    list = list;
                                    i13 = 1;
                                }
                                list = listB0;
                                j3 = j2;
                                dVar = new F.d(fMin, fMin2, fMax, fMax2);
                            }
                            if (!dVar.equals(dVar2)) {
                                F.d dVarH = AbstractC0508a.C(interfaceC0759p).h(dVar);
                                if (dVarH.g() >= CropImageView.DEFAULT_ASPECT_RATIO && dVarH.d() >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                    dVarA = F.d.a(dVarH.k(AbstractC0760q.o(interfaceC0759p)), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, (AbstractC0526t.f9476b * 4) + dVarH.f1557d, 7);
                                }
                            }
                        }
                        dVarA = null;
                    }
                    if (dVarA == null) {
                        return;
                    }
                    j3.a(dVarA, new SelectionManager$updateSelectionToolbar$1(this), null, null, null);
                    return;
                }
            }
            if (j2.getStatus() == TextToolbarStatus.Shown) {
                j2.hide();
            }
        }
    }
}
