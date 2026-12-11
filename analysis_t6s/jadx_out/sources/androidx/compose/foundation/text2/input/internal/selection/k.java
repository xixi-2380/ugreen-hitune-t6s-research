package androidx.compose.foundation.text2.input.internal.selection;

import android.content.ClipDescription;
import androidx.compose.foundation.text2.input.internal.C;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text2.input.o;
import androidx.compose.ui.platform.C0810i;
import androidx.compose.ui.platform.InterfaceC0795a0;
import androidx.compose.ui.platform.J0;
import androidx.compose.ui.text.A;
import kotlin.coroutines.Continuation;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f9661b;

    public /* synthetic */ k(l lVar, int i3) {
        this.f9660a = i3;
        this.f9661b = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        p051dc.a aVar;
        p051dc.a aVar2;
        InterfaceC0795a0 interfaceC0795a0;
        switch (this.f9660a) {
            case 0:
                F.d dVar = (F.d) obj;
                boolean zB = kotlin.jvm.internal.h.b(dVar, F.d.f1554e);
                final l lVar = this.f9661b;
                if (zB) {
                    lVar.r();
                } else {
                    C c = lVar.f9662a;
                    long j = ((androidx.compose.foundation.text2.input.j) c.c()).f9709b;
                    if (!lVar.f9664d || lVar.f9665e || (interfaceC0795a0 = lVar.f9669i) == null) {
                        aVar = null;
                    } else {
                        ClipDescription primaryClipDescription = ((C0810i) interfaceC0795a0).f11960a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            aVar = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$paste$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m190invoke();
                                    return m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m190invoke() {
                                    lVar.t();
                                    lVar.w(TextToolbarState.None);
                                }
                            };
                        } else {
                            aVar = null;
                        }
                    }
                    p051dc.a aVar3 = !A.c(j) ? new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$copy$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m188invoke();
                            return m.f33901a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m188invoke() {
                            lVar.g(true);
                            lVar.w(TextToolbarState.None);
                        }
                    } : null;
                    if (A.c(j)) {
                        aVar2 = null;
                    } else {
                        if (lVar.f9664d && !lVar.f9665e) {
                            aVar2 = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$cut$1
                                {
                                    super(0);
                                }

                                @Override // p051dc.a
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m189invoke();
                                    return m.f33901a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m189invoke() {
                                    lVar.i();
                                    lVar.w(TextToolbarState.None);
                                }
                            };
                        } else {
                            aVar2 = null;
                        }
                    }
                    p051dc.a aVar4 = A.d(j) != ((androidx.compose.foundation.text2.input.j) c.c()).f9708a.length() ? new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$selectAll$1
                        {
                            super(0);
                        }

                        @Override // p051dc.a
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m191invoke();
                            return m.f33901a;
                        }

                        /* JADX WARN: Code duplicated, block: B:9:0x004b  */
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m191invoke() {
                            C c10 = lVar.f9662a;
                            o oVar = c10.f9558a;
                            androidx.compose.foundation.text2.input.e eVar = c10.f9559b;
                            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
                            androidx.compose.foundation.text2.input.i iVarB = oVar.b();
                            oVar.f9713b.f9594b.t();
                            androidx.compose.foundation.text2.input.internal.h hVar = oVar.f9713b;
                            hVar.h(0, hVar.f9593a.length());
                            androidx.compose.foundation.text2.input.internal.h hVar2 = oVar.f9713b;
                            if (((androidx.compose.runtime.collection.d) hVar2.f9594b.f5600b).c == 0) {
                                androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) iVarB;
                                if (!A.b(jVar.f9709b, hVar2.e()) || !kotlin.jvm.internal.h.b(jVar.c, oVar.f9713b.d())) {
                                    o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
                                }
                            } else {
                                o.a(oVar, iVarB, eVar, true, textFieldEditUndoBehavior);
                            }
                            lVar.w(TextToolbarState.Selection);
                        }
                    } : null;
                    J0 j2 = lVar.f9668h;
                    if (j2 != null) {
                        j2.a(dVar, aVar3, aVar, aVar2, aVar4);
                    }
                }
                break;
            default:
                l lVar2 = this.f9661b;
                lVar2.v(false);
                lVar2.w(TextToolbarState.None);
                break;
        }
        return m.f33901a;
    }
}
