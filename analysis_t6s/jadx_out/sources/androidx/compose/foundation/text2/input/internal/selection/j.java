package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text.selection.C0523p;
import androidx.compose.ui.text.A;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f9659a;

    public j(l lVar) {
        this.f9659a = lVar;
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.c
    public final void a(long j) {
        TextFieldSelectionState$detectTextFieldTapGestures$3$1 textFieldSelectionState$detectTextFieldTapGestures$3$1 = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3$1
            @Override // p051dc.a
            public final String invoke() {
                return "onDoubleTapTextField";
            }
        };
        l lVar = this.f9659a;
        lVar.v(false);
        lVar.w(TextToolbarState.Selection);
        int iC = lVar.f9663b.c(j, true);
        lVar.f9662a.g(lVar.y(new androidx.compose.foundation.text2.input.j(lVar.f9662a.c(), A.f12167b, null), iC, iC, false, C0523p.f9467f));
    }
}
