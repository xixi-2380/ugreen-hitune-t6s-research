package androidx.compose.ui.input.pointer;

import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.compose.foundation.lazy.layout.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.o f11396b;
    public final C4.n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.k f11397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Y f11398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f11399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11402i;

    public g(androidx.compose.ui.o oVar) {
        super(1);
        this.f11396b = oVar;
        C4.n nVar = new C4.n();
        nVar.f617b = new long[2];
        this.c = nVar;
        this.f11397d = new androidx.collection.k(2);
        this.f11401h = true;
        this.f11402i = true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x023d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.compose.foundation.lazy.layout.k
    public final boolean a(androidx.collection.k kVar, InterfaceC0759p interfaceC0759p, Z1.p pVar, boolean z10) {
        androidx.collection.k kVar2;
        C4.n nVar;
        Object obj;
        boolean z11;
        boolean z12;
        h hVar;
        int i3;
        boolean z13;
        int i10;
        boolean z14;
        int i11;
        boolean zA = super.a(kVar, interfaceC0759p, pVar, z10);
        ?? E6 = this.f11396b;
        boolean z15 = true;
        if (!E6.f11766m) {
            return true;
        }
        ?? dVar = 0;
        while (E6 != 0) {
            if (E6 instanceof j0) {
                this.f11398e = E.y((j0) E6, 16);
            } else if ((E6.c & 16) != 0 && (E6 instanceof AbstractC0779k)) {
                androidx.compose.ui.o oVar = ((AbstractC0779k) E6).f11733o;
                int i12 = 0;
                while (oVar != null) {
                    if ((oVar.c & 16) != 0) {
                        i12++;
                        if (i12 == 1) {
                            E6 = E6;
                            dVar = dVar;
                            dVar = dVar;
                            E6 = oVar;
                        } else {
                            if (dVar == 0) {
                                dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                            }
                            if (E6 != 0) {
                                dVar.b(E6);
                                E6 = 0;
                            }
                            dVar.b(oVar);
                        }
                    } else {
                        E6 = E6;
                        dVar = dVar;
                    }
                    oVar = oVar.f11761f;
                    E6 = E6;
                    dVar = dVar;
                }
                if (i12 == 1) {
                    E6 = E6;
                    dVar = dVar;
                } else {
                    E6 = E6;
                    dVar = dVar;
                }
            }
            E6 = E.e(dVar);
        }
        int i13 = kVar.i();
        int i14 = 0;
        while (true) {
            kVar2 = this.f11397d;
            nVar = this.c;
            if (i14 >= i13) {
                break;
            }
            long jF = kVar.f(i14);
            o oVar2 = (o) kVar.j(i14);
            int i15 = nVar.f616a;
            int i16 = 0;
            while (true) {
                if (i16 >= i15) {
                    z13 = zA;
                    i10 = i13;
                    z14 = z15;
                    i11 = i14;
                    break;
                }
                z14 = z15;
                if (nVar.f617b[i16] == jF) {
                    List list = oVar2.k;
                    if (list == null) {
                        list = EmptyList.INSTANCE;
                    }
                    ArrayList arrayList = new ArrayList(list.size());
                    List list2 = oVar2.k;
                    if (list2 == null) {
                        list2 = EmptyList.INSTANCE;
                    }
                    int size = list2.size();
                    int i17 = 0;
                    while (i17 < size) {
                        d dVar2 = (d) list2.get(i17);
                        boolean z16 = zA;
                        long j = dVar2.f11388a;
                        Y y6 = this.f11398e;
                        kotlin.jvm.internal.h.d(y6);
                        arrayList.add(new d(j, y6.e(interfaceC0759p, dVar2.f11389b), dVar2.c));
                        i17++;
                        i14 = i14;
                        list2 = list2;
                        zA = z16;
                        i13 = i13;
                    }
                    z13 = zA;
                    i10 = i13;
                    Y y10 = this.f11398e;
                    kotlin.jvm.internal.h.d(y10);
                    long jE = y10.e(interfaceC0759p, oVar2.f11416g);
                    Y y11 = this.f11398e;
                    kotlin.jvm.internal.h.d(y11);
                    i11 = i14;
                    o oVar3 = new o(oVar2.f11411a, oVar2.f11412b, y11.e(interfaceC0759p, oVar2.c), oVar2.f11413d, oVar2.f11414e, oVar2.f11415f, jE, oVar2.f11417h, oVar2.f11418i, arrayList, oVar2.j, oVar2.f11419l);
                    oVar3.f11420m = oVar2.f11420m;
                    kVar2.g(jF, oVar3);
                    break;
                }
                i16++;
                interfaceC0759p = interfaceC0759p;
                z15 = z14;
            }
            i14 = i11 + 1;
            z15 = z14;
            zA = z13;
            i13 = i10;
        }
        boolean z17 = zA;
        boolean z18 = z15;
        if (kVar2.e()) {
            nVar.f616a = 0;
            this.f8948a.f();
            return z18;
        }
        int i18 = nVar.f616a;
        while (true) {
            i18--;
            if (-1 >= i18) {
                break;
            }
            if (kVar.d(nVar.f617b[i18]) < 0) {
                nVar.d(i18);
            }
        }
        ArrayList arrayList2 = new ArrayList(kVar2.i());
        int i19 = kVar2.i();
        for (int i20 = 0; i20 < i19; i20++) {
            arrayList2.add(kVar2.j(i20));
        }
        h hVar2 = new h(arrayList2, pVar);
        int size2 = arrayList2.size();
        int i21 = 0;
        while (true) {
            if (i21 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i21);
            if (pVar.f(((o) obj).f11411a)) {
                break;
            }
            i21++;
        }
        o oVar4 = (o) obj;
        if (oVar4 != null) {
            boolean z19 = oVar4.f11413d;
            if (z10) {
                z11 = false;
                if (!this.f11401h && (z19 || oVar4.f11417h)) {
                    Y y12 = this.f11398e;
                    kotlin.jvm.internal.h.d(y12);
                    this.f11401h = !m.d(oVar4, y12.c);
                }
            } else {
                z11 = false;
                this.f11401h = false;
            }
            boolean z20 = this.f11401h;
            boolean z21 = this.f11400g;
            if (z20 == z21 || !((i3 = hVar2.f11405d) == 3 || i3 == 4 || i3 == 5)) {
                int i22 = hVar2.f11405d;
                if (i22 == 4 && z21 && !this.f11402i) {
                    hVar2.f11405d = 3;
                } else if (i22 == 5 && z20 && z19) {
                    hVar2.f11405d = 3;
                }
            } else {
                hVar2.f11405d = z20 ? 4 : 5;
            }
        } else {
            z11 = false;
        }
        if (!z17 && hVar2.f11405d == 3 && (hVar = this.f11399f) != null) {
            ?? r3 = hVar.f11403a;
            int size3 = r3.size();
            ?? r5 = hVar2.f11403a;
            if (size3 != r5.size()) {
                z12 = z18;
                break;
            }
            int size4 = r5.size();
            ?? r8 = z11;
            while (true) {
                if (r8 >= size4) {
                    z12 = z11;
                    break;
                }
                if (!F.c.b(((o) r3.get(r8)).c, ((o) r5.get(r8)).c)) {
                    z12 = z18;
                    break;
                }
                r8++;
            }
        } else {
            z12 = z18;
            break;
        }
        this.f11399f = hVar2;
        return z12;
    }

    @Override // androidx.compose.foundation.lazy.layout.k
    public final void b(Z1.p pVar) {
        super.b(pVar);
        h hVar = this.f11399f;
        if (hVar == null) {
            return;
        }
        this.f11400g = this.f11401h;
        List list = hVar.f11403a;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            o oVar = (o) list.get(i3);
            boolean z10 = oVar.f11413d;
            long j = oVar.f11411a;
            if (!z10 && (!pVar.f(j) || !this.f11401h)) {
                C4.n nVar = this.c;
                int i10 = nVar.f616a;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (j == nVar.f617b[i11]) {
                        nVar.d(i11);
                        break;
                    }
                }
            }
        }
        this.f11401h = false;
        this.f11402i = hVar.f11405d == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void d() {
        androidx.compose.runtime.collection.d dVar = this.f8948a;
        int i3 = dVar.c;
        if (i3 > 0) {
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            do {
                ((g) objArr[i10]).d();
                i10++;
            } while (i10 < i3);
        }
        ?? E6 = this.f11396b;
        ?? dVar2 = 0;
        while (E6 != 0) {
            if (E6 instanceof j0) {
                ((j0) E6).Z();
            } else if ((E6.c & 16) != 0 && (E6 instanceof AbstractC0779k)) {
                androidx.compose.ui.o oVar = ((AbstractC0779k) E6).f11733o;
                int i11 = 0;
                while (oVar != null) {
                    if ((oVar.c & 16) != 0) {
                        i11++;
                        if (i11 == 1) {
                            E6 = E6;
                            dVar2 = dVar2;
                            dVar2 = dVar2;
                            E6 = oVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                            }
                            if (E6 != 0) {
                                dVar2.b(E6);
                                E6 = 0;
                            }
                            dVar2.b(oVar);
                        }
                    } else {
                        E6 = E6;
                        dVar2 = dVar2;
                    }
                    oVar = oVar.f11761f;
                    E6 = E6;
                    dVar2 = dVar2;
                }
                if (i11 == 1) {
                    E6 = E6;
                    dVar2 = dVar2;
                } else {
                    E6 = E6;
                    dVar2 = dVar2;
                }
            }
            E6 = E.e(dVar2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean e(Z1.p pVar) {
        androidx.compose.runtime.collection.d dVar;
        int i3;
        androidx.collection.k kVar = this.f11397d;
        boolean z10 = false;
        int i10 = 0;
        z10 = false;
        if (!kVar.e()) {
            androidx.compose.ui.o oVar = this.f11396b;
            if (oVar.f11766m) {
                h hVar = this.f11399f;
                kotlin.jvm.internal.h.d(hVar);
                Y y6 = this.f11398e;
                kotlin.jvm.internal.h.d(y6);
                long j = y6.c;
                ?? E6 = oVar;
                ?? dVar2 = 0;
                while (E6 != 0) {
                    if (E6 instanceof j0) {
                        ((j0) E6).x(hVar, PointerEventPass.Final, j);
                    } else if ((E6.c & 16) != 0 && (E6 instanceof AbstractC0779k)) {
                        androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                        int i11 = 0;
                        while (oVar2 != null) {
                            if ((oVar2.c & 16) != 0) {
                                i11++;
                                if (i11 == 1) {
                                    E6 = E6;
                                    dVar2 = dVar2;
                                    dVar2 = dVar2;
                                    E6 = oVar2;
                                } else {
                                    if (dVar2 == 0) {
                                        dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                    }
                                    if (E6 != 0) {
                                        dVar2.b(E6);
                                        E6 = 0;
                                    }
                                    dVar2.b(oVar2);
                                }
                            } else {
                                E6 = E6;
                                dVar2 = dVar2;
                            }
                            oVar2 = oVar2.f11761f;
                            E6 = E6;
                            dVar2 = dVar2;
                        }
                        if (i11 == 1) {
                            E6 = E6;
                            dVar2 = dVar2;
                        } else {
                            E6 = E6;
                            dVar2 = dVar2;
                        }
                    }
                    E6 = E.e(dVar2);
                }
                if (oVar.f11766m && (i3 = (dVar = this.f8948a).c) > 0) {
                    Object[] objArr = dVar.f10719a;
                    do {
                        ((g) objArr[i10]).e(pVar);
                        i10++;
                    } while (i10 < i3);
                }
                z10 = true;
            }
        }
        b(pVar);
        kVar.b();
        this.f11398e = null;
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean f(Z1.p pVar, boolean z10) {
        androidx.compose.runtime.collection.d dVar;
        int i3;
        if (!this.f11397d.e()) {
            ?? E6 = this.f11396b;
            if (E6.f11766m) {
                h hVar = this.f11399f;
                kotlin.jvm.internal.h.d(hVar);
                Y y6 = this.f11398e;
                kotlin.jvm.internal.h.d(y6);
                long j = y6.c;
                ?? E10 = E6;
                ?? dVar2 = 0;
                while (E10 != 0) {
                    if (E10 instanceof j0) {
                        ((j0) E10).x(hVar, PointerEventPass.Initial, j);
                    } else if ((E10.c & 16) != 0 && (E10 instanceof AbstractC0779k)) {
                        androidx.compose.ui.o oVar = ((AbstractC0779k) E10).f11733o;
                        int i10 = 0;
                        while (oVar != null) {
                            if ((oVar.c & 16) != 0) {
                                i10++;
                                if (i10 == 1) {
                                    E10 = E10;
                                    dVar2 = dVar2;
                                    dVar2 = dVar2;
                                    E10 = oVar;
                                } else {
                                    if (dVar2 == 0) {
                                        dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                    }
                                    if (E10 != 0) {
                                        dVar2.b(E10);
                                        E10 = 0;
                                    }
                                    dVar2.b(oVar);
                                }
                            } else {
                                E10 = E10;
                                dVar2 = dVar2;
                            }
                            oVar = oVar.f11761f;
                            E10 = E10;
                            dVar2 = dVar2;
                        }
                        if (i10 == 1) {
                            E10 = E10;
                            dVar2 = dVar2;
                        } else {
                            E10 = E10;
                            dVar2 = dVar2;
                        }
                    }
                    E10 = E.e(dVar2);
                }
                if (E6.f11766m && (i3 = (dVar = this.f8948a).c) > 0) {
                    Object[] objArr = dVar.f10719a;
                    int i11 = 0;
                    do {
                        g gVar = (g) objArr[i11];
                        kotlin.jvm.internal.h.d(this.f11398e);
                        gVar.f(pVar, z10);
                        i11++;
                    } while (i11 < i3);
                }
                if (E6.f11766m) {
                    ?? dVar3 = 0;
                    while (E6 != 0) {
                        if (E6 instanceof j0) {
                            ((j0) E6).x(hVar, PointerEventPass.Main, j);
                        } else if ((E6.c & 16) != 0 && (E6 instanceof AbstractC0779k)) {
                            androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                            int i12 = 0;
                            while (oVar2 != null) {
                                if ((oVar2.c & 16) != 0) {
                                    i12++;
                                    if (i12 == 1) {
                                        E6 = E6;
                                        dVar3 = dVar3;
                                        dVar3 = dVar3;
                                        E6 = oVar2;
                                    } else {
                                        if (dVar3 == 0) {
                                            dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                        }
                                        if (E6 != 0) {
                                            dVar3.b(E6);
                                            E6 = 0;
                                        }
                                        dVar3.b(oVar2);
                                    }
                                } else {
                                    E6 = E6;
                                    dVar3 = dVar3;
                                }
                                oVar2 = oVar2.f11761f;
                                E6 = E6;
                                dVar3 = dVar3;
                            }
                            if (i12 == 1) {
                                E6 = E6;
                                dVar3 = dVar3;
                            } else {
                                E6 = E6;
                                dVar3 = dVar3;
                            }
                        }
                        E6 = E.e(dVar3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f11396b + ", children=" + this.f8948a + ", pointerIds=" + this.c + ')';
    }
}
