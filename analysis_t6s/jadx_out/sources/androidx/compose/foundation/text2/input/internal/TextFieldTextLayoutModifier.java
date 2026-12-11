package androidx.compose.foundation.text2.input.internal;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.node.S;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldTextLayoutModifier;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/text2/input/internal/z;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TextFieldTextLayoutModifier extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f9578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f9579b;
    public final androidx.compose.ui.text.B c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f9581e;

    public TextFieldTextLayoutModifier(A a2, C c, androidx.compose.ui.text.B b10, boolean z10, Function2 function2) {
        this.f9578a = a2;
        this.f9579b = c;
        this.c = b10;
        this.f9580d = z10;
        this.f9581e = function2;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        z zVar = new z();
        A a2 = this.f9578a;
        zVar.f9706n = a2;
        boolean z10 = this.f9580d;
        zVar.f9707o = z10;
        a2.f9551b = this.f9581e;
        x xVar = a2.f9550a;
        xVar.getClass();
        xVar.f9699a.setValue(new w(this.f9579b, this.c, z10, !z10));
        return zVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        z zVar = (z) oVar;
        A a2 = this.f9578a;
        zVar.f9706n = a2;
        a2.f9551b = this.f9581e;
        boolean z10 = this.f9580d;
        zVar.f9707o = z10;
        x xVar = a2.f9550a;
        xVar.getClass();
        xVar.f9699a.setValue(new w(this.f9579b, this.c, z10, !z10));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFieldTextLayoutModifier)) {
            return false;
        }
        TextFieldTextLayoutModifier textFieldTextLayoutModifier = (TextFieldTextLayoutModifier) obj;
        return kotlin.jvm.internal.h.b(this.f9578a, textFieldTextLayoutModifier.f9578a) && kotlin.jvm.internal.h.b(this.f9579b, textFieldTextLayoutModifier.f9579b) && kotlin.jvm.internal.h.b(this.c, textFieldTextLayoutModifier.c) && this.f9580d == textFieldTextLayoutModifier.f9580d && kotlin.jvm.internal.h.b(this.f9581e, textFieldTextLayoutModifier.f9581e);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int iE = d1.e((this.c.hashCode() + ((this.f9579b.hashCode() + (this.f9578a.hashCode() * 31)) * 31)) * 31, 31, this.f9580d);
        Function2 function2 = this.f9581e;
        return iE + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        return "TextFieldTextLayoutModifier(textLayoutState=" + this.f9578a + ", textFieldState=" + this.f9579b + ", textStyle=" + this.c + ", singleLine=" + this.f9580d + ", onTextLayout=" + this.f9581e + ')';
    }
}
