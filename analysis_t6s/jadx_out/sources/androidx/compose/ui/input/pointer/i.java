package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.text.AbstractC0498e;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.InterfaceC0777i;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.node.j0;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.C0824p;
import androidx.compose.ui.platform.J;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.compose.ui.o implements n0, j0, InterfaceC0777i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11406n;

    @Override // androidx.compose.ui.o
    public final void G0() {
        this.f11406n = false;
        O0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0() {
        C0743a c0743a = AbstractC0498e.f9234b;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        E.C(this, new Function1() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$findOverridingAncestorNode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(i iVar) {
                iVar.getClass();
                return Boolean.TRUE;
            }
        });
        l lVar = (l) E.o(this, AbstractC0801d0.f11943r);
        if (lVar != null) {
            J.f11845a.a(((C0824p) lVar).f11981a, c0743a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0() {
        kotlin.m mVar;
        l lVar;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        E.C(this, new Function1() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(i iVar) {
                Ref$ObjectRef<i> ref$ObjectRef2 = ref$ObjectRef;
                i iVar2 = ref$ObjectRef2.element;
                if (iVar2 == null && iVar.f11406n) {
                    ref$ObjectRef2.element = iVar;
                } else if (iVar2 != null) {
                    iVar.getClass();
                }
                return Boolean.TRUE;
            }
        });
        i iVar = (i) ref$ObjectRef.element;
        if (iVar != null) {
            iVar.M0();
            mVar = kotlin.m.f33901a;
        } else {
            mVar = null;
        }
        if (mVar != null || (lVar = (l) E.o(this, AbstractC0801d0.f11943r)) == null) {
            return;
        }
        k.f11408a.getClass();
        J.f11845a.a(((C0824p) lVar).f11981a, m.f11409a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    public final void P0() {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        Function1 function1 = new Function1() { // from class: androidx.compose.ui.input.pointer.PointerHoverIconModifierNode$displayIconIfDescendantsDoNotHavePriority$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final TraversableNode$Companion$TraverseDescendantsAction invoke(i iVar) {
                if (!iVar.f11406n) {
                    return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                }
                ref$BooleanRef.element = false;
                return TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal;
            }
        };
        androidx.compose.ui.o oVar = this.f11757a;
        if (!oVar.f11766m) {
            throw new IllegalStateException("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
        androidx.compose.ui.o oVar2 = oVar.f11761f;
        if (oVar2 == null) {
            E.b(dVar, oVar);
        } else {
            dVar.b(oVar2);
        }
        loop0: while (dVar.k()) {
            androidx.compose.ui.o oVar3 = (androidx.compose.ui.o) dVar.m(dVar.c - 1);
            if ((oVar3.f11759d & 262144) != 0) {
                androidx.compose.ui.o oVar4 = oVar3;
                while (true) {
                    if (oVar4 != null) {
                        if ((oVar4.c & 262144) != 0) {
                            ?? E6 = oVar4;
                            ?? dVar2 = 0;
                            while (E6 != 0) {
                                if (E6 instanceof n0) {
                                    n0 n0Var = (n0) E6;
                                    TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(n0Var.e()) && androidx.compose.ui.a.a(this, n0Var)) ? (TraversableNode$Companion$TraverseDescendantsAction) function1.invoke(n0Var) : TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                                    if (traversableNode$Companion$TraverseDescendantsAction != TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal) {
                                        if (traversableNode$Companion$TraverseDescendantsAction == TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        break loop0;
                                    }
                                } else if ((E6.c & 262144) != 0 && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar5 = ((AbstractC0779k) E6).f11733o;
                                    int i3 = 0;
                                    while (oVar5 != null) {
                                        if ((oVar5.c & 262144) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                E6 = E6;
                                                dVar2 = dVar2;
                                                dVar2 = dVar2;
                                                E6 = oVar5;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (E6 != 0) {
                                                    dVar2.b(E6);
                                                    E6 = 0;
                                                }
                                                dVar2.b(oVar5);
                                            }
                                        } else {
                                            E6 = E6;
                                            dVar2 = dVar2;
                                        }
                                        oVar5 = oVar5.f11761f;
                                        E6 = E6;
                                        dVar2 = dVar2;
                                    }
                                    if (i3 == 1) {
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
                        oVar4 = oVar4.f11761f;
                    }
                }
            }
            E.b(dVar, oVar3);
        }
        if (ref$BooleanRef.element) {
            M0();
        }
    }

    @Override // androidx.compose.ui.node.n0
    public final /* bridge */ /* synthetic */ Object e() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // androidx.compose.ui.node.j0
    public final void x(h hVar, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.Main) {
            int i3 = hVar.f11405d;
            if (i3 == 4) {
                this.f11406n = true;
                P0();
            } else if (i3 == 5) {
                this.f11406n = false;
                O0();
            }
        }
    }

    @Override // androidx.compose.ui.node.j0
    public final void Z() {
    }
}
