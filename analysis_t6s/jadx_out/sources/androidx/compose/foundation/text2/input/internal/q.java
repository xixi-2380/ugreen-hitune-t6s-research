package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.node.E;
import androidx.compose.ui.platform.AbstractC0801d0;
import androidx.compose.ui.platform.C0803e0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements androidx.compose.foundation.text.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f9627a;

    public q(r rVar) {
        this.f9627a = rVar;
    }

    @Override // androidx.compose.foundation.text.u
    public final void a(int i3) {
        r rVar = this.f9627a;
        if (i3 == 6) {
            ((androidx.compose.ui.focus.l) ((androidx.compose.ui.focus.g) E.o(rVar, AbstractC0801d0.f11933f))).c(1);
        } else if (i3 == 5) {
            ((androidx.compose.ui.focus.l) ((androidx.compose.ui.focus.g) E.o(rVar, AbstractC0801d0.f11933f))).c(2);
        } else if (i3 == 7) {
            ((C0803e0) rVar.P0()).f11945a.a();
        }
    }
}
