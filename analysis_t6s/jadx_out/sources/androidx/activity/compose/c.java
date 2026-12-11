package androidx.activity.compose;

import androidx.activity.w;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.lazy.layout.A;
import androidx.compose.foundation.lazy.layout.r;
import androidx.compose.foundation.text.selection.C;
import androidx.compose.foundation.text2.input.internal.selection.l;
import androidx.compose.runtime.F;
import androidx.compose.runtime.snapshots.u;
import androidx.compose.ui.platform.C0807g0;
import androidx.compose.ui.window.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7448b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f7447a = i3;
        this.f7448b = obj;
    }

    @Override // androidx.compose.runtime.F
    public final void dispose() {
        boolean z10;
        switch (this.f7447a) {
            case 0:
                ((d) this.f7448b).remove();
                return;
            case 1:
                ((i) this.f7448b).remove();
                return;
            case 2:
                j jVar = (j) this.f7448b;
                jVar.c.c(jVar.f7458b);
                w wVar = jVar.f7457a;
                synchronized (wVar.c) {
                    z10 = wVar.f7508f;
                }
                if (!z10) {
                    wVar.b();
                }
                u uVar = jVar.c;
                uVar.b();
                androidx.compose.runtime.snapshots.f fVar = uVar.f10970g;
                if (fVar != null) {
                    fVar.a();
                    return;
                }
                return;
            case 3:
                ((t0) this.f7448b).c();
                return;
            case 4:
                ((r) this.f7448b).f8959d = null;
                return;
            case 5:
                A a2 = (A) this.f7448b;
                int iK = a2.f8916d.k();
                for (int i3 = 0; i3 < iK; i3++) {
                    a2.b();
                }
                return;
            case 6:
                C c = (C) this.f7448b;
                c.h();
                c.f9374i.setValue(Boolean.FALSE);
                return;
            case 7:
                l lVar = (l) this.f7448b;
                lVar.r();
                lVar.f9668h = null;
                lVar.f9669i = null;
                lVar.f9667g = null;
                return;
            case 8:
                androidx.compose.material3.internal.g gVar = (androidx.compose.material3.internal.g) this.f7448b;
                gVar.c();
                gVar.getClass();
                androidx.p011lifecycle.A.m(gVar, null);
                gVar.j.getViewTreeObserver().removeOnGlobalLayoutListener(gVar);
                gVar.f10284l.removeViewImmediate(gVar);
                return;
            case 9:
                ((C0807g0) this.f7448b).f11952a.invoke();
                return;
            case 10:
                androidx.compose.ui.window.l lVar2 = (androidx.compose.ui.window.l) this.f7448b;
                lVar2.dismiss();
                lVar2.f12524g.c();
                return;
            default:
                o oVar = (o) this.f7448b;
                oVar.c();
                oVar.getClass();
                androidx.p011lifecycle.A.m(oVar, null);
                oVar.f12532n.removeViewImmediate(oVar);
                return;
        }
    }
}
