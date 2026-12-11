package androidx.compose.ui.modifier;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0778j;
import androidx.compose.ui.node.U;
import androidx.compose.ui.node.m0;
import androidx.compose.ui.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface e extends g, InterfaceC0778j {
    default p195p6.a C() {
        return b.f11534e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.ui.modifier.e, androidx.compose.ui.node.j] */
    @Override // androidx.compose.ui.modifier.g
    default Object a(h hVar) {
        U u3;
        o oVar = ((o) this).f11757a;
        boolean z10 = oVar.f11766m;
        if (!z10) {
            throw new IllegalArgumentException("ModifierLocal accessed from an unattached node");
        }
        if (!z10) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        o oVar2 = oVar.f11760e;
        B bZ = E.z(this);
        while (bZ != null) {
            if ((((o) bZ.f11577z.f11669f).f11759d & 32) != 0) {
                while (oVar2 != null) {
                    if ((oVar2.c & 32) != 0) {
                        ?? E6 = oVar2;
                        ?? dVar = 0;
                        while (E6 != 0) {
                            if (E6 instanceof e) {
                                e eVar = (e) E6;
                                if (eVar.C().k(hVar)) {
                                    return eVar.C().r(hVar);
                                }
                            } else if ((E6.c & 32) != 0 && (E6 instanceof AbstractC0779k)) {
                                o oVar3 = ((AbstractC0779k) E6).f11733o;
                                int i3 = 0;
                                E6 = E6;
                                dVar = dVar;
                                while (oVar3 != null) {
                                    if ((oVar3.c & 32) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            dVar = dVar;
                                            E6 = oVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new androidx.compose.runtime.collection.d(new o[16]);
                                            }
                                            if (E6 != 0) {
                                                dVar.b(E6);
                                                E6 = 0;
                                            }
                                            dVar.b(oVar3);
                                        }
                                    }
                                    oVar3 = oVar3.f11761f;
                                    E6 = E6;
                                    dVar = dVar;
                                }
                                if (i3 == 1) {
                                }
                            }
                            E6 = E.e(dVar);
                        }
                    }
                    oVar2 = oVar2.f11760e;
                }
            }
            bZ = bZ.p();
            oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
        }
        return hVar.f11540a.invoke();
    }
}
