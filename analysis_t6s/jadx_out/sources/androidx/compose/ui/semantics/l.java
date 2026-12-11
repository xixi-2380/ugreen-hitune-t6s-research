package androidx.compose.ui.semantics;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0778j;
import androidx.compose.ui.node.l0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final p a(B b10, boolean z10) {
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
        androidx.compose.ui.o oVar3 = ((androidx.compose.ui.o) ((l0) interfaceC0778j)).f11757a;
        k kVarM = b10.m();
        kotlin.jvm.internal.h.d(kVarM);
        return new p(oVar3, z10, b10, kVarM);
    }

    public static final B b(B b10, Function1 function1) {
        for (B bP = b10.p(); bP != null; bP = bP.p()) {
            if (((Boolean) function1.invoke(bP)).booleanValue()) {
                return bP;
            }
        }
        return null;
    }

    public static final Object c(k kVar, u uVar) {
        SemanticsConfigurationKt$getOrNull$1 semanticsConfigurationKt$getOrNull$1 = new p051dc.a() { // from class: androidx.compose.ui.semantics.SemanticsConfigurationKt$getOrNull$1
            @Override // p051dc.a
            public final Object invoke() {
                return null;
            }
        };
        Object obj = kVar.f12126a.get(uVar);
        return obj == null ? semanticsConfigurationKt$getOrNull$1.invoke() : obj;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final l0 d(B b10) {
        androidx.compose.ui.o oVar = (androidx.compose.ui.o) b10.f11577z.f11669f;
        Object obj = null;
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
                            if (((l0) oVarE).y0()) {
                                obj = oVarE;
                                break loop0;
                            }
                        } else if ((oVarE.c & 8) != 0 && (oVarE instanceof AbstractC0779k)) {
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
        return (l0) obj;
    }
}
