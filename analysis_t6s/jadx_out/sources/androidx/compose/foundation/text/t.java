package androidx.compose.foundation.text;

import androidx.compose.ui.platform.C0803e0;
import androidx.compose.ui.platform.I0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I0 f9492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f9493b;
    public androidx.compose.ui.focus.g c;

    public t(I0 i3) {
        this.f9492a = i3;
    }

    @Override // androidx.compose.foundation.text.u
    public final void a(int i3) {
        I0 i10;
        if (i3 == 6) {
            androidx.compose.ui.focus.g gVar = this.c;
            if (gVar != null) {
                ((androidx.compose.ui.focus.l) gVar).c(1);
                return;
            } else {
                kotlin.jvm.internal.h.n("focusManager");
                throw null;
            }
        }
        if (i3 != 5) {
            if (i3 != 7 || (i10 = this.f9492a) == null) {
                return;
            }
            ((C0803e0) i10).f11945a.a();
            return;
        }
        androidx.compose.ui.focus.g gVar2 = this.c;
        if (gVar2 != null) {
            ((androidx.compose.ui.focus.l) gVar2).c(2);
        } else {
            kotlin.jvm.internal.h.n("focusManager");
            throw null;
        }
    }

    public final v b() {
        v vVar = this.f9493b;
        if (vVar != null) {
            return vVar;
        }
        kotlin.jvm.internal.h.n("keyboardActions");
        throw null;
    }
}
