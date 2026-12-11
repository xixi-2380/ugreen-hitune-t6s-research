package androidx.compose.ui.draganddrop;

import android.view.DragEvent;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.node.n0;
import androidx.compose.ui.o;
import androidx.compose.ui.platform.ViewOnDragListenerC0811i0;
import androidx.compose.ui.platform.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends o implements n0, d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Function1 f11033n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f11034o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public g f11035p;

    public f(Function1 function1) {
        this.f11033n = function1;
    }

    @Override // androidx.compose.ui.o
    public final void G0() {
        this.f11035p = null;
        this.f11034o = null;
    }

    public final boolean M0(final b bVar) {
        if (!this.f11766m) {
            return false;
        }
        if (this.f11035p != null) {
            throw new IllegalStateException("DragAndDropTarget self reference must be null at the start of a drag and drop session");
        }
        this.f11035p = (g) this.f11033n.invoke(bVar);
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        E.D(this, new Function1() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$acceptDragAndDropTransfer$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(f fVar) {
                Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                boolean z10 = ref$BooleanRef2.element;
                boolean zM0 = fVar.M0(bVar);
                f fVar2 = this;
                if (zM0) {
                    ((ViewOnDragListenerC0811i0) ((r) E.A(fVar2)).getDragAndDropManager()).f11962b.add(fVar);
                }
                ref$BooleanRef2.element = z10 | zM0;
                return Boolean.TRUE;
            }
        });
        return ref$BooleanRef.element || this.f11035p != null;
    }

    public final boolean O0(b bVar) {
        d dVar = this.f11034o;
        if (dVar != null) {
            return ((f) dVar).O0(bVar);
        }
        g gVar = this.f11035p;
        if (gVar != null) {
            return ((f) gVar).O0(bVar);
        }
        return false;
    }

    public final void P0(final b bVar) {
        if (this.f11757a.f11766m) {
            E.D(this, new Function1() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onEnded$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(f fVar) {
                    fVar.P0(bVar);
                    return Boolean.TRUE;
                }
            });
            g gVar = this.f11035p;
            if (gVar != null) {
                ((f) gVar).P0(bVar);
            }
            this.f11035p = null;
            this.f11034o = null;
        }
    }

    public final void Q0(b bVar) {
        g gVar = this.f11035p;
        if (gVar != null) {
            ((f) gVar).Q0(bVar);
            return;
        }
        d dVar = this.f11034o;
        if (dVar != null) {
            ((f) dVar).Q0(bVar);
        }
    }

    public final void R0(b bVar) {
        g gVar = this.f11035p;
        if (gVar != null) {
            ((f) gVar).R0(bVar);
        }
        d dVar = this.f11034o;
        if (dVar != null) {
            ((f) dVar).R0(bVar);
        }
        this.f11034o = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v8 */
    public final void S0(final b bVar) {
        d dVar;
        DragEvent dragEvent = bVar.f11031a;
        d dVar2 = this.f11034o;
        if (dVar2 != null && kotlin.reflect.full.a.c(dVar2, p000a.a.b(dragEvent.getX(), dragEvent.getY()))) {
            dVar = dVar2;
        } else if (this.f11757a.f11766m) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Function1 function1 = new Function1() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onMoved$$inlined$firstChildOrNull$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public final TraversableNode$Companion$TraverseDescendantsAction invoke(n0 n0Var) {
                    if (n0Var instanceof d) {
                        d dVar3 = (d) n0Var;
                        if (((ViewOnDragListenerC0811i0) ((r) E.A(this)).getDragAndDropManager()).f11962b.contains(dVar3)) {
                            b bVar2 = bVar;
                            if (kotlin.reflect.full.a.c(dVar3, p000a.a.b(bVar2.f11031a.getX(), bVar2.f11031a.getY()))) {
                                ref$ObjectRef.element = n0Var;
                                return TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal;
                            }
                        }
                    }
                    return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                }
            };
            o oVar = this.f11757a;
            if (!oVar.f11766m) {
                throw new IllegalStateException("visitSubtreeIf called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar3 = new androidx.compose.runtime.collection.d(new o[16]);
            o oVar2 = oVar.f11761f;
            if (oVar2 == null) {
                E.b(dVar3, oVar);
            } else {
                dVar3.b(oVar2);
            }
            loop0: while (dVar3.k()) {
                o oVar3 = (o) dVar3.m(dVar3.c - 1);
                if ((oVar3.f11759d & 262144) != 0) {
                    o oVar4 = oVar3;
                    while (true) {
                        if (oVar4 != null) {
                            if ((oVar4.c & 262144) != 0) {
                                ?? E6 = oVar4;
                                ?? dVar4 = 0;
                                while (E6 != 0) {
                                    if (E6 instanceof n0) {
                                        n0 n0Var = (n0) E6;
                                        TraversableNode$Companion$TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction = e.f11032a.equals(n0Var.e()) ? (TraversableNode$Companion$TraverseDescendantsAction) function1.invoke(n0Var) : TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                                        if (traversableNode$Companion$TraverseDescendantsAction != TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal) {
                                            if (traversableNode$Companion$TraverseDescendantsAction == TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                                break;
                                            }
                                        } else {
                                            break loop0;
                                        }
                                    } else if ((E6.c & 262144) != 0 && (E6 instanceof AbstractC0779k)) {
                                        o oVar5 = ((AbstractC0779k) E6).f11733o;
                                        int i3 = 0;
                                        while (oVar5 != null) {
                                            if ((oVar5.c & 262144) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    E6 = E6;
                                                    dVar4 = dVar4;
                                                    dVar4 = dVar4;
                                                    E6 = oVar5;
                                                } else {
                                                    if (dVar4 == 0) {
                                                        dVar4 = new androidx.compose.runtime.collection.d(new o[16]);
                                                    }
                                                    if (E6 != 0) {
                                                        dVar4.b(E6);
                                                        E6 = 0;
                                                    }
                                                    dVar4.b(oVar5);
                                                }
                                            } else {
                                                E6 = E6;
                                                dVar4 = dVar4;
                                            }
                                            oVar5 = oVar5.f11761f;
                                            E6 = E6;
                                            dVar4 = dVar4;
                                        }
                                        if (i3 == 1) {
                                            E6 = E6;
                                            dVar4 = dVar4;
                                        } else {
                                            E6 = E6;
                                            dVar4 = dVar4;
                                        }
                                    }
                                    E6 = E.e(dVar4);
                                }
                            }
                            oVar4 = oVar4.f11761f;
                        }
                    }
                }
                E.b(dVar3, oVar3);
            }
            dVar = (d) ref$ObjectRef.element;
        } else {
            dVar = null;
        }
        if (dVar != null && dVar2 == null) {
            g gVar = this.f11035p;
            if (gVar != null) {
                ((f) gVar).R0(bVar);
            }
            f fVar = (f) dVar;
            fVar.Q0(bVar);
            fVar.S0(bVar);
        } else if (dVar == null && dVar2 != null) {
            ((f) dVar2).R0(bVar);
            g gVar2 = this.f11035p;
            if (gVar2 != null) {
                f fVar2 = (f) gVar2;
                fVar2.Q0(bVar);
                fVar2.S0(bVar);
            }
        } else if (!kotlin.jvm.internal.h.b(dVar, dVar2)) {
            if (dVar2 != null) {
                ((f) dVar2).R0(bVar);
            }
            if (dVar != null) {
                f fVar3 = (f) dVar;
                fVar3.Q0(bVar);
                fVar3.S0(bVar);
            }
        } else if (dVar != null) {
            ((f) dVar).S0(bVar);
        } else {
            g gVar3 = this.f11035p;
            if (gVar3 != null) {
                ((f) gVar3).S0(bVar);
            }
        }
        this.f11034o = dVar;
    }

    public final void T0(b bVar) {
        g gVar = this.f11035p;
        if (gVar != null) {
            ((f) gVar).T0(bVar);
            return;
        }
        d dVar = this.f11034o;
        if (dVar != null) {
            ((f) dVar).T0(bVar);
        }
    }

    @Override // androidx.compose.ui.node.n0
    public final Object e() {
        return e.f11032a;
    }
}
