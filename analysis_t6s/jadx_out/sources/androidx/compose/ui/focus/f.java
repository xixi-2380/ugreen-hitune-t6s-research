package androidx.compose.ui.focus;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0778j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f11071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f11072b = new LinkedHashSet();
    public final LinkedHashSet c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f11073d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p051dc.a f11074e = new p051dc.a() { // from class: androidx.compose.ui.focus.FocusInvalidationManager$invalidateNodes$1
        {
            super(0);
        }

        @Override // p051dc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m292invoke();
            return kotlin.m.f33901a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m292invoke() {
            char c;
            FocusStateImpl focusStateImplO0;
            f fVar = this.this$0;
            LinkedHashSet linkedHashSet = fVar.f11073d;
            LinkedHashSet linkedHashSet2 = fVar.f11072b;
            Iterator it = linkedHashSet.iterator();
            while (true) {
                char c10 = 16;
                int i3 = 1;
                if (!it.hasNext()) {
                    this.this$0.f11073d.clear();
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    f fVar2 = this.this$0;
                    LinkedHashSet<d> linkedHashSet4 = fVar2.c;
                    LinkedHashSet linkedHashSet5 = fVar2.f11072b;
                    for (d dVar : linkedHashSet4) {
                        androidx.compose.ui.o oVar = (androidx.compose.ui.o) dVar;
                        androidx.compose.ui.o oVarE = oVar.f11757a;
                        if (oVarE.f11766m) {
                            int i10 = i3;
                            w wVar = null;
                            androidx.compose.runtime.collection.d dVar2 = null;
                            int i11 = 0;
                            while (oVarE != null) {
                                if (oVarE instanceof w) {
                                    w wVar2 = (w) oVarE;
                                    if (wVar != null) {
                                        i11 = i3;
                                    }
                                    if (linkedHashSet5.contains(wVar2)) {
                                        linkedHashSet3.add(wVar2);
                                        i10 = 0;
                                    }
                                    wVar = wVar2;
                                } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar2 = ((AbstractC0779k) oVarE).f11733o;
                                    int i12 = 0;
                                    while (oVar2 != null) {
                                        if ((oVar2.c & 1024) != 0) {
                                            i12++;
                                            if (i12 == i3) {
                                                oVarE = oVar2;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (oVarE != null) {
                                                    dVar2.b(oVarE);
                                                    oVarE = null;
                                                }
                                                dVar2.b(oVar2);
                                            }
                                        }
                                        oVar2 = oVar2.f11761f;
                                        i3 = 1;
                                    }
                                    int i13 = i3;
                                    if (i12 == i13) {
                                        i3 = i13;
                                    }
                                }
                                oVarE = E.e(dVar2);
                                i3 = 1;
                            }
                            androidx.compose.ui.o oVar3 = oVar.f11757a;
                            if (!oVar3.f11766m) {
                                throw new IllegalStateException("visitChildren called on an unattached node");
                            }
                            androidx.compose.runtime.collection.d dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                            androidx.compose.ui.o oVar4 = oVar3.f11761f;
                            if (oVar4 == null) {
                                E.b(dVar3, oVar3);
                            } else {
                                dVar3.b(oVar4);
                            }
                            while (dVar3.k()) {
                                androidx.compose.ui.o oVarE2 = (androidx.compose.ui.o) dVar3.m(dVar3.c - 1);
                                if ((oVarE2.f11759d & 1024) == 0) {
                                    E.b(dVar3, oVarE2);
                                } else {
                                    while (true) {
                                        if (oVarE2 != null) {
                                            if ((oVarE2.c & 1024) != 0) {
                                                androidx.compose.runtime.collection.d dVar4 = null;
                                                while (oVarE2 != null) {
                                                    if (oVarE2 instanceof w) {
                                                        w wVar3 = (w) oVarE2;
                                                        if (wVar != null) {
                                                            i11 = 1;
                                                        }
                                                        if (linkedHashSet5.contains(wVar3)) {
                                                            linkedHashSet3.add(wVar3);
                                                            i10 = 0;
                                                        }
                                                        wVar = wVar3;
                                                    } else if ((oVarE2.c & 1024) != 0 && (oVarE2 instanceof AbstractC0779k)) {
                                                        int i14 = 0;
                                                        for (androidx.compose.ui.o oVar5 = ((AbstractC0779k) oVarE2).f11733o; oVar5 != null; oVar5 = oVar5.f11761f) {
                                                            if ((oVar5.c & 1024) != 0) {
                                                                i14++;
                                                                if (i14 == 1) {
                                                                    oVarE2 = oVar5;
                                                                } else {
                                                                    if (dVar4 == null) {
                                                                        dVar4 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                                    }
                                                                    if (oVarE2 != null) {
                                                                        dVar4.b(oVarE2);
                                                                        oVarE2 = null;
                                                                    }
                                                                    dVar4.b(oVar5);
                                                                }
                                                            }
                                                        }
                                                        if (i14 != 1) {
                                                            oVarE2 = E.e(dVar4);
                                                        }
                                                    }
                                                    oVarE2 = E.e(dVar4);
                                                }
                                                break;
                                            }
                                            oVarE2 = oVarE2.f11761f;
                                        }
                                    }
                                }
                            }
                            i3 = 1;
                            c = 16;
                            if (i10 != 0) {
                                if (i11 != 0) {
                                    focusStateImplO0 = AbstractC0716a.o(dVar);
                                } else if (wVar == null || (focusStateImplO0 = wVar.O0()) == null) {
                                    focusStateImplO0 = FocusStateImpl.Inactive;
                                }
                                dVar.H(focusStateImplO0);
                            }
                        } else {
                            dVar.H(FocusStateImpl.Inactive);
                            c = c10;
                        }
                        c10 = c;
                    }
                    this.this$0.c.clear();
                    for (w wVar4 : this.this$0.f11072b) {
                        if (wVar4.f11766m) {
                            FocusStateImpl focusStateImplO1 = wVar4.O0();
                            wVar4.P0();
                            if (focusStateImplO1 != wVar4.O0() || linkedHashSet3.contains(wVar4)) {
                                AbstractC0716a.B(wVar4);
                            }
                        }
                    }
                    this.this$0.f11072b.clear();
                    linkedHashSet3.clear();
                    if (!this.this$0.f11073d.isEmpty()) {
                        throw new IllegalStateException("Unprocessed FocusProperties nodes");
                    }
                    if (!this.this$0.c.isEmpty()) {
                        throw new IllegalStateException("Unprocessed FocusEvent nodes");
                    }
                    if (!this.this$0.f11072b.isEmpty()) {
                        throw new IllegalStateException("Unprocessed FocusTarget nodes");
                    }
                    return;
                }
                androidx.compose.ui.o oVar6 = (androidx.compose.ui.o) ((o) it.next());
                androidx.compose.ui.o oVarE3 = oVar6.f11757a;
                if (oVarE3.f11766m) {
                    androidx.compose.runtime.collection.d dVar5 = null;
                    while (oVarE3 != null) {
                        if (oVarE3 instanceof w) {
                            linkedHashSet2.add((w) oVarE3);
                        } else if ((oVarE3.c & 1024) != 0 && (oVarE3 instanceof AbstractC0779k)) {
                            int i15 = 0;
                            for (androidx.compose.ui.o oVar7 = ((AbstractC0779k) oVarE3).f11733o; oVar7 != null; oVar7 = oVar7.f11761f) {
                                if ((oVar7.c & 1024) != 0) {
                                    i15++;
                                    if (i15 == 1) {
                                        oVarE3 = oVar7;
                                    } else {
                                        if (dVar5 == null) {
                                            dVar5 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                        }
                                        if (oVarE3 != null) {
                                            dVar5.b(oVarE3);
                                            oVarE3 = null;
                                        }
                                        dVar5.b(oVar7);
                                    }
                                }
                            }
                            if (i15 == 1) {
                            }
                        }
                        oVarE3 = E.e(dVar5);
                    }
                    androidx.compose.ui.o oVar8 = oVar6.f11757a;
                    if (!oVar8.f11766m) {
                        throw new IllegalStateException("visitChildren called on an unattached node");
                    }
                    androidx.compose.runtime.collection.d dVar6 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                    androidx.compose.ui.o oVar9 = oVar8.f11761f;
                    if (oVar9 == null) {
                        E.b(dVar6, oVar8);
                    } else {
                        dVar6.b(oVar9);
                    }
                    while (dVar6.k()) {
                        androidx.compose.ui.o oVarE4 = (androidx.compose.ui.o) dVar6.m(dVar6.c - 1);
                        if ((oVarE4.f11759d & 1024) == 0) {
                            E.b(dVar6, oVarE4);
                        } else {
                            while (oVarE4 != null) {
                                if ((oVarE4.c & 1024) != 0) {
                                    androidx.compose.runtime.collection.d dVar7 = null;
                                    while (oVarE4 != null) {
                                        if (oVarE4 instanceof w) {
                                            linkedHashSet2.add((w) oVarE4);
                                        } else if ((oVarE4.c & 1024) != 0 && (oVarE4 instanceof AbstractC0779k)) {
                                            int i16 = 0;
                                            for (androidx.compose.ui.o oVar10 = ((AbstractC0779k) oVarE4).f11733o; oVar10 != null; oVar10 = oVar10.f11761f) {
                                                if ((oVar10.c & 1024) != 0) {
                                                    i16++;
                                                    if (i16 == 1) {
                                                        oVarE4 = oVar10;
                                                    } else {
                                                        if (dVar7 == null) {
                                                            dVar7 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                        }
                                                        if (oVarE4 != null) {
                                                            dVar7.b(oVarE4);
                                                            oVarE4 = null;
                                                        }
                                                        dVar7.b(oVar10);
                                                    }
                                                }
                                            }
                                            if (i16 == 1) {
                                            }
                                        }
                                        oVarE4 = E.e(dVar7);
                                    }
                                    break;
                                }
                                oVarE4 = oVarE4.f11761f;
                            }
                        }
                    }
                }
            }
        }
    };

    public f(Function1 function1) {
        this.f11071a = function1;
    }

    public final void a(LinkedHashSet linkedHashSet, InterfaceC0778j interfaceC0778j) {
        if (linkedHashSet.add(interfaceC0778j)) {
            if (this.f11073d.size() + this.c.size() + this.f11072b.size() == 1) {
                this.f11071a.invoke(this.f11074e);
            }
        }
    }
}
