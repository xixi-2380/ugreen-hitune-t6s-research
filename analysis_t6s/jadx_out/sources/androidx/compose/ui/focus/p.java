package androidx.compose.ui.focus;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.E;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f11091b = new p();
    public static final p c = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11092a = new androidx.compose.runtime.collection.d(new q[16]);

    public final boolean a() {
        if (this == f11091b) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == c) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        androidx.compose.runtime.collection.d dVar = this.f11092a;
        if (!dVar.k()) {
            throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
        }
        int i3 = dVar.c;
        if (i3 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f10719a;
        int i10 = 0;
        boolean z10 = false;
        do {
            androidx.compose.ui.o oVar = ((androidx.compose.ui.o) ((q) objArr[i10])).f11757a;
            if (!oVar.f11766m) {
                throw new IllegalStateException("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
            androidx.compose.ui.o oVar2 = oVar.f11761f;
            if (oVar2 == null) {
                E.b(dVar2, oVar);
            } else {
                dVar2.b(oVar2);
            }
            while (dVar2.k()) {
                androidx.compose.ui.o oVarE = (androidx.compose.ui.o) dVar2.m(dVar2.c - 1);
                if ((oVarE.f11759d & 1024) == 0) {
                    E.b(dVar2, oVarE);
                } else {
                    while (oVarE != null) {
                        if ((oVarE.c & 1024) != 0) {
                            androidx.compose.runtime.collection.d dVar3 = null;
                            while (oVarE != null) {
                                if (oVarE instanceof w) {
                                    w wVar = (w) oVarE;
                                    if (wVar.M0().f11083a ? AbstractC0716a.D(wVar) : AbstractC0716a.h(wVar, 7, new Function1() { // from class: androidx.compose.ui.focus.FocusRequester$focus$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Boolean invoke(w wVar2) {
                                            return Boolean.valueOf(AbstractC0716a.D(wVar2));
                                        }
                                    })) {
                                        z10 = true;
                                        break;
                                    }
                                } else if (((oVarE.c & 1024) != 0) && (oVarE instanceof AbstractC0779k)) {
                                    int i11 = 0;
                                    for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                        if ((oVar3.c & 1024) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                oVarE = oVar3;
                                            } else {
                                                if (dVar3 == null) {
                                                    dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (oVarE != null) {
                                                    dVar3.b(oVarE);
                                                    oVarE = null;
                                                }
                                                dVar3.b(oVar3);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                oVarE = E.e(dVar3);
                            }
                            break;
                        }
                        oVarE = oVarE.f11761f;
                    }
                }
            }
            i10++;
        } while (i10 < i3);
        return z10;
    }
}
