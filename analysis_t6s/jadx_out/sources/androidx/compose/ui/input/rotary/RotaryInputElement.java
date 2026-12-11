package androidx.compose.ui.input.rotary;

import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/rotary/RotaryInputElement;", "Landroidx/compose/ui/node/S;", "LL/a;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class RotaryInputElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f11449a;

    public RotaryInputElement(Function1 function1) {
        this.f11449a = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        L.a aVar = new L.a();
        aVar.f3141n = this.f11449a;
        return aVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        ((L.a) oVar).f3141n = this.f11449a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RotaryInputElement) && h.b(this.f11449a, ((RotaryInputElement) obj).f11449a);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        Function1 function1 = this.f11449a;
        return (function1 == null ? 0 : function1.hashCode()) * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + this.f11449a + ", onPreRotaryScrollEvent=null)";
    }
}
