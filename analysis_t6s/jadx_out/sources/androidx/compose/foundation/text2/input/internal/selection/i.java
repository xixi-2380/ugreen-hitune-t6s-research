package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.text2.input.internal.C;
import androidx.compose.ui.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f9657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f9658b;
    public final /* synthetic */ p051dc.a c;

    public i(p051dc.a aVar, l lVar, p051dc.a aVar2) {
        this.f9657a = aVar;
        this.f9658b = lVar;
        this.c = aVar2;
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.c
    public final void a(long j) {
        TextFieldSelectionState$detectTextFieldTapGestures$2$1 textFieldSelectionState$detectTextFieldTapGestures$2$1 = new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2$1
            @Override // p051dc.a
            public final String invoke() {
                return "onTapTextField";
            }
        };
        this.f9657a.invoke();
        l lVar = this.f9658b;
        boolean z10 = lVar.f9664d;
        C c = lVar.f9662a;
        if (z10 && !lVar.f9665e && lVar.f9666f) {
            this.c.invoke();
            if (((androidx.compose.foundation.text2.input.j) c.c()).f9708a.length() > 0) {
                lVar.v(true);
            }
            lVar.w(TextToolbarState.None);
            int iC = lVar.f9663b.c(j, true);
            if (iC >= 0) {
                c.getClass();
                c.g(x.b(iC, iC));
            }
        }
    }
}
