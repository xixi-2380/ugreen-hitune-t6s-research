package androidx.compose.ui.focus;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.S;
import androidx.compose.ui.node.U;
import androidx.compose.ui.node.m0;
import androidx.compose.ui.unit.LayoutDirection;
import com.facebook.react.uimanager.ViewProps;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f11079b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayoutDirection f11081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.q f11082f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f11078a = new w();
    public final Z1.p c = new Z1.p(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FocusOwnerImpl$modifier$1 f11080d = new S() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        @Override // androidx.compose.ui.node.S
        public final androidx.compose.ui.o a() {
            return this.f11064a.f11078a;
        }

        @Override // androidx.compose.ui.node.S
        public final /* bridge */ /* synthetic */ void b(androidx.compose.ui.o oVar) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // androidx.compose.ui.node.S
        public final int hashCode() {
            return this.f11064a.f11078a.hashCode();
        }
    };

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public l(Function1 function1) {
        this.f11079b = new f(function1);
    }

    public final void b(boolean z10, boolean z11) {
        FocusStateImpl focusStateImpl;
        Z1.p pVar = this.c;
        try {
            if (pVar.f6472b) {
                Z1.p.b(pVar);
            }
            pVar.f6472b = true;
            w wVar = this.f11078a;
            if (!z10) {
                int i3 = j.f11075a[AbstractC0716a.v(wVar, 8).ordinal()];
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    Z1.p.c(pVar);
                    return;
                }
            }
            FocusStateImpl focusStateImplO0 = wVar.O0();
            if (AbstractC0716a.d(wVar, z10, z11)) {
                int i10 = j.f11076b[focusStateImplO0.ordinal()];
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    focusStateImpl = FocusStateImpl.Active;
                } else {
                    if (i10 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    focusStateImpl = FocusStateImpl.Inactive;
                }
                wVar.R0(focusStateImpl);
            }
            Z1.p.c(pVar);
        } catch (Throwable th) {
            Z1.p.c(pVar);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0204  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f8  */
    public final boolean c(final int i3) {
        p pVar;
        boolean zA;
        boolean zC;
        w wVar;
        U u3;
        Boolean boolJ;
        w wVar2 = this.f11078a;
        final w wVarF = AbstractC0716a.f(wVar2);
        if (wVarF == null) {
            return false;
        }
        LayoutDirection layoutDirection = this.f11081e;
        if (layoutDirection == null) {
            kotlin.jvm.internal.h.n(ViewProps.LAYOUT_DIRECTION);
            throw null;
        }
        n nVarM0 = wVarF.M0();
        p pVar2 = nVarM0.f11089h;
        p pVar3 = nVarM0.f11090i;
        int i10 = 4;
        if (i3 == 1) {
            pVar = nVarM0.f11084b;
        } else if (i3 == 2) {
            pVar = nVarM0.c;
        } else if (i3 == 5) {
            pVar = nVarM0.f11085d;
        } else if (i3 == 6) {
            pVar = nVarM0.f11086e;
        } else if (i3 == 3) {
            int i11 = y.f11101a[layoutDirection.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                pVar2 = pVar3;
            }
            pVar = pVar2 == p.f11091b ? null : pVar2;
            if (pVar == null) {
                pVar = nVarM0.f11087f;
            }
        } else if (i3 == 4) {
            int i12 = y.f11101a[layoutDirection.ordinal()];
            if (i12 == 1) {
                pVar2 = pVar3;
            } else if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            pVar = pVar2 == p.f11091b ? null : pVar2;
            if (pVar == null) {
                pVar = nVarM0.f11088g;
            }
        } else if (i3 == 7) {
            pVar = (p) nVarM0.j.invoke(new c(i3));
        } else {
            if (i3 != 8) {
                throw new IllegalStateException("invalid FocusDirection");
            }
            pVar = (p) nVarM0.k.invoke(new c(i3));
        }
        if (pVar == p.f11091b) {
            final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            LayoutDirection layoutDirection2 = this.f11081e;
            if (layoutDirection2 == null) {
                kotlin.jvm.internal.h.n(ViewProps.LAYOUT_DIRECTION);
                throw null;
            }
            Function1 function1 = new Function1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$foundNextItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(w wVar3) {
                    androidx.compose.ui.o oVar;
                    boolean zY;
                    U u5;
                    if (kotlin.jvm.internal.h.b(wVar3, wVarF)) {
                        return Boolean.FALSE;
                    }
                    androidx.compose.ui.o oVar2 = wVar3.f11757a;
                    if (!oVar2.f11766m) {
                        throw new IllegalStateException("visitAncestors called on an unattached node");
                    }
                    androidx.compose.ui.o oVar3 = oVar2.f11760e;
                    androidx.compose.ui.node.B bZ = E.z(wVar3);
                    loop0: while (true) {
                        oVar = null;
                        zY = true;
                        if (bZ == null) {
                            break;
                        }
                        if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                            while (oVar3 != null) {
                                if ((oVar3.c & 1024) != 0) {
                                    androidx.compose.ui.o oVarE = oVar3;
                                    androidx.compose.runtime.collection.d dVar = null;
                                    while (oVarE != null) {
                                        if (oVarE instanceof w) {
                                            oVar = oVarE;
                                            break loop0;
                                        }
                                        if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                            int i13 = 0;
                                            for (androidx.compose.ui.o oVar4 = ((AbstractC0779k) oVarE).f11733o; oVar4 != null; oVar4 = oVar4.f11761f) {
                                                if ((oVar4.c & 1024) != 0) {
                                                    i13++;
                                                    if (i13 == 1) {
                                                        oVarE = oVar4;
                                                    } else {
                                                        if (dVar == null) {
                                                            dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                        }
                                                        if (oVarE != null) {
                                                            dVar.b(oVarE);
                                                            oVarE = null;
                                                        }
                                                        dVar.b(oVar4);
                                                    }
                                                }
                                            }
                                            if (i13 == 1) {
                                            }
                                        }
                                        oVarE = E.e(dVar);
                                    }
                                }
                                oVar3 = oVar3.f11760e;
                            }
                        }
                        bZ = bZ.p();
                        oVar3 = (bZ == null || (u5 = bZ.f11577z) == null) ? null : (m0) u5.f11668e;
                    }
                    if (oVar == null) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    Z1.p pVar4 = this.c;
                    int i14 = i3;
                    Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                    try {
                        if (pVar4.f6472b) {
                            Z1.p.b(pVar4);
                        }
                        pVar4.f6472b = true;
                        int i15 = k.f11077a[AbstractC0716a.x(wVar3, i14).ordinal()];
                        if (i15 != 1) {
                            if (i15 == 2 || i15 == 3) {
                                ref$BooleanRef2.element = true;
                            } else {
                                if (i15 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                zY = AbstractC0716a.y(wVar3);
                            }
                        }
                        Boolean boolValueOf = Boolean.valueOf(zY);
                        Z1.p.c(pVar4);
                        return boolValueOf;
                    } catch (Throwable th) {
                        Z1.p.c(pVar4);
                        throw th;
                    }
                }
            };
            if (i3 == 1 || i3 == 2) {
                if (i3 == 1) {
                    zA = AbstractC0716a.k(wVar2, function1);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("This function should only be used for 1-D focus search");
                    }
                    zA = AbstractC0716a.a(wVar2, function1);
                }
            } else if (i3 == 3 || i3 == 4 || i3 == 5 || i3 == 6) {
                Boolean boolJ2 = AbstractC0716a.J(wVar2, i3, function1);
                if (boolJ2 != null) {
                    zA = boolJ2.booleanValue();
                } else {
                    zA = false;
                }
            } else if (i3 == 7) {
                int i13 = y.f11101a[layoutDirection2.ordinal()];
                if (i13 != 1) {
                    if (i13 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = 3;
                }
                w wVarF2 = AbstractC0716a.f(wVar2);
                if (wVarF2 == null || (boolJ = AbstractC0716a.J(wVarF2, i10, function1)) == null) {
                    zA = false;
                } else {
                    zA = boolJ.booleanValue();
                }
            } else {
                if (i3 != 8) {
                    throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) c.a(i3))).toString());
                }
                w wVarF3 = AbstractC0716a.f(wVar2);
                if (wVarF3 == null) {
                    wVar = null;
                    break;
                }
                androidx.compose.ui.o oVar = wVarF3.f11757a;
                if (!oVar.f11766m) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.o oVar2 = oVar.f11760e;
                androidx.compose.ui.node.B bZ = E.z(wVarF3);
                loop0: while (true) {
                    if (bZ == null) {
                        wVar = null;
                        break;
                    }
                    if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 1024) != 0) {
                        while (oVar2 != null) {
                            if ((oVar2.c & 1024) != 0) {
                                androidx.compose.ui.o oVarE = oVar2;
                                androidx.compose.runtime.collection.d dVar = null;
                                while (oVarE != null) {
                                    if (oVarE instanceof w) {
                                        w wVar3 = (w) oVarE;
                                        if (wVar3.M0().f11083a) {
                                            wVar = wVar3;
                                            break loop0;
                                        }
                                    } else if ((oVarE.c & 1024) != 0 && (oVarE instanceof AbstractC0779k)) {
                                        int i14 = 0;
                                        for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                            if ((oVar3.c & 1024) != 0) {
                                                i14++;
                                                if (i14 == 1) {
                                                    oVarE = oVar3;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                    }
                                                    if (oVarE != null) {
                                                        dVar.b(oVarE);
                                                        oVarE = null;
                                                    }
                                                    dVar.b(oVar3);
                                                }
                                            }
                                        }
                                        if (i14 == 1) {
                                        }
                                    }
                                    oVarE = E.e(dVar);
                                }
                            }
                            oVar2 = oVar2.f11760e;
                        }
                    }
                    bZ = bZ.p();
                    oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (m0) u3.f11668e;
                }
                if (wVar == null || wVar.equals(wVar2)) {
                    zA = false;
                } else {
                    zA = ((Boolean) function1.invoke(wVar)).booleanValue();
                }
            }
            if (ref$BooleanRef.element) {
                return false;
            }
            if (!zA) {
                if (wVar2.O0().getHasFocus() && !wVar2.O0().isFocused() && (i3 == 1 || i3 == 2)) {
                    b(false, true);
                    if (wVar2.O0().isFocused()) {
                        zC = c(i3);
                    } else {
                        zC = false;
                    }
                } else {
                    zC = false;
                }
                if (!zC) {
                    return false;
                }
            }
        } else if (pVar == p.c || !pVar.a()) {
            return false;
        }
        return true;
    }
}
