package androidx.compose.ui.semantics;

import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0778j;
import androidx.compose.ui.node.Y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.o f12130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12131b;
    public final B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f12132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f12134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12135g;

    public p(androidx.compose.ui.o oVar, boolean z10, B b10, k kVar) {
        this.f12130a = oVar;
        this.f12131b = z10;
        this.c = b10;
        this.f12132d = kVar;
        this.f12135g = b10.f11558b;
    }

    public final p a(h hVar, Function1 function1) {
        k kVar = new k();
        kVar.f12127b = false;
        kVar.c = false;
        function1.invoke(kVar);
        p pVar = new p(new o(function1), false, new B(true, this.f12135g + (hVar != null ? 1000000000 : 2000000000)), kVar);
        pVar.f12133e = true;
        pVar.f12134f = this;
        return pVar;
    }

    public final void b(B b10, ArrayList arrayList) {
        androidx.compose.runtime.collection.d dVarR = b10.r();
        int i3 = dVarR.c;
        if (i3 > 0) {
            Object[] objArr = dVarR.f10719a;
            int i10 = 0;
            do {
                B b11 = (B) objArr[i10];
                if (b11.A()) {
                    if (b11.f11577z.h(8)) {
                        arrayList.add(l.a(b11, this.f12131b));
                    } else {
                        b(b11, arrayList);
                    }
                }
                i10++;
            } while (i10 < i3);
        }
    }

    public final Y c() {
        if (this.f12133e) {
            p pVarI = i();
            if (pVarI != null) {
                return pVarI.c();
            }
            return null;
        }
        InterfaceC0778j interfaceC0778jD = l.d(this.c);
        if (interfaceC0778jD == null) {
            interfaceC0778jD = this.f12130a;
        }
        return E.y(interfaceC0778jD, 8);
    }

    public final void d(ArrayList arrayList) {
        List listM = m(false);
        int size = listM.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) listM.get(i3);
            if (pVar.j()) {
                arrayList.add(pVar);
            } else if (!pVar.f12132d.c) {
                pVar.d(arrayList);
            }
        }
    }

    public final F.d e() {
        Y yC = c();
        if (yC != null) {
            if (!yC.O0().f11766m) {
                yC = null;
            }
            if (yC != null) {
                return AbstractC0760q.g(yC).y(yC, true);
            }
        }
        return F.d.f1554e;
    }

    public final F.d f() {
        Y yC = c();
        if (yC != null) {
            if (!yC.O0().f11766m) {
                yC = null;
            }
            if (yC != null) {
                return AbstractC0760q.e(yC);
            }
        }
        return F.d.f1554e;
    }

    public final List g(boolean z10, boolean z11) {
        if (!z10 && this.f12132d.c) {
            return EmptyList.INSTANCE;
        }
        if (!j()) {
            return m(z11);
        }
        ArrayList arrayList = new ArrayList();
        d(arrayList);
        return arrayList;
    }

    public final k h() {
        boolean zJ = j();
        k kVar = this.f12132d;
        if (!zJ) {
            return kVar;
        }
        k kVar2 = new k();
        kVar2.f12127b = kVar.f12127b;
        kVar2.c = kVar.c;
        kVar2.f12126a.putAll(kVar.f12126a);
        l(kVar2);
        return kVar2;
    }

    public final p i() {
        p pVar = this.f12134f;
        if (pVar != null) {
            return pVar;
        }
        B b10 = this.c;
        boolean z10 = this.f12131b;
        B b11 = z10 ? l.b(b10, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(B b12) {
                k kVarM = b12.m();
                boolean z11 = false;
                if (kVarM != null && kVarM.f12127b) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            }
        }) : null;
        if (b11 == null) {
            b11 = l.b(b10, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$2
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(B b12) {
                    return Boolean.valueOf(b12.f11577z.h(8));
                }
            });
        }
        if (b11 == null) {
            return null;
        }
        return l.a(b11, z10);
    }

    public final boolean j() {
        return this.f12131b && this.f12132d.f12127b;
    }

    public final boolean k() {
        return !this.f12133e && g(false, true).isEmpty() && l.b(this.c, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsNode$isUnmergedLeafNode$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(B b10) {
                k kVarM = b10.m();
                boolean z10 = false;
                if (kVarM != null && kVarM.f12127b) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }
        }) == null;
    }

    public final void l(k kVar) {
        if (this.f12132d.c) {
            return;
        }
        List listM = m(false);
        int size = listM.size();
        for (int i3 = 0; i3 < size; i3++) {
            p pVar = (p) listM.get(i3);
            if (!pVar.j()) {
                k kVar2 = pVar.f12132d;
                LinkedHashMap linkedHashMap = kVar.f12126a;
                for (Map.Entry entry : kVar2.f12126a.entrySet()) {
                    u uVar = (u) entry.getKey();
                    Object value = entry.getValue();
                    Object obj = linkedHashMap.get(uVar);
                    kotlin.jvm.internal.h.e(uVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                    Object objInvoke = uVar.f12166b.invoke(obj, value);
                    if (objInvoke != null) {
                        linkedHashMap.put(uVar, objInvoke);
                    }
                }
                pVar.l(kVar);
            }
        }
    }

    public final List m(boolean z10) {
        if (this.f12133e) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        b(this.c, arrayList);
        if (z10) {
            u uVar = r.f12157s;
            k kVar = this.f12132d;
            final h hVar = (h) l.c(kVar, uVar);
            if (hVar != null && kVar.f12127b && !arrayList.isEmpty()) {
                arrayList.add(a(hVar, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((v) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(v vVar) {
                        t.p(vVar, hVar.f12103a);
                    }
                }));
            }
            u uVar2 = r.f12142a;
            if (kVar.f12126a.containsKey(uVar2) && !arrayList.isEmpty() && kVar.f12127b) {
                List list = (List) l.c(kVar, uVar2);
                final String str = list != null ? (String) kotlin.collections.s.E0(list) : null;
                if (str != null) {
                    arrayList.add(0, a(null, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((v) obj);
                            return kotlin.m.f33901a;
                        }

                        public final void invoke(v vVar) {
                            t.k(vVar, str);
                        }
                    }));
                }
            }
        }
        return arrayList;
    }
}
