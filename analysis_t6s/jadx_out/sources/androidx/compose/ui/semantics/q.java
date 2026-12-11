package androidx.compose.ui.semantics;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0778j;
import androidx.compose.ui.node.l0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f12136a;

    public q(B b10) {
        this.f12136a = b10;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0066 A[LOOP:0: B:4:0x0010->B:35:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0069 A[EDGE_INSN: B:40:0x0069->B:36:0x0069 BREAK  A[LOOP:0: B:4:0x0010->B:35:0x0066], SYNTHETIC] */
    public final p a() {
        B b10 = this.f12136a;
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) b10.f11577z.f11669f;
        InterfaceC0778j interfaceC0778j = null;
        if ((oVar.f11759d & 8) != 0) {
            loop0: while (oVar != null) {
                if ((oVar.c & 8) == 0) {
                    if ((oVar.f11759d & 8) != 0) {
                        break;
                        break;
                    }
                    oVar = oVar.f11761f;
                } else {
                    androidx.compose.ui.o oVarE = oVar;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (oVarE != null) {
                        if (oVarE instanceof l0) {
                            interfaceC0778j = oVarE;
                            break loop0;
                        }
                        if ((oVarE.c & 8) != 0 && (oVarE instanceof AbstractC0779k)) {
                            int i3 = 0;
                            for (androidx.compose.ui.o oVar2 = ((AbstractC0779k) oVarE).f11733o; oVar2 != null; oVar2 = oVar2.f11761f) {
                                if ((oVar2.c & 8) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        oVarE = oVar2;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                        }
                                        if (oVarE != null) {
                                            dVar.b(oVarE);
                                            oVarE = null;
                                        }
                                        dVar.b(oVar2);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        oVarE = E.e(dVar);
                    }
                    if ((oVar.f11759d & 8) != 0) {
                        break;
                    }
                    oVar = oVar.f11761f;
                }
            }
        }
        kotlin.jvm.internal.h.d(interfaceC0778j);
        return new p(((androidx.compose.ui.o) ((l0) interfaceC0778j)).f11757a, false, b10, new k());
    }
}
