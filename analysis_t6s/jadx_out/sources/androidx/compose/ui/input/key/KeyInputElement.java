package androidx.compose.ui.input.key;

import J.e;
import androidx.compose.ui.node.S;
import androidx.compose.ui.o;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/key/KeyInputElement;", "Landroidx/compose/ui/node/S;", "LJ/e;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class KeyInputElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f11365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f11366b;

    public KeyInputElement(Function1 function1, Function1 function2) {
        this.f11365a = function1;
        this.f11366b = function2;
    }

    @Override // androidx.compose.ui.node.S
    public final o a() {
        e eVar = new e();
        eVar.f2844n = this.f11365a;
        eVar.f2845o = this.f11366b;
        return eVar;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(o oVar) {
        e eVar = (e) oVar;
        eVar.f2844n = this.f11365a;
        eVar.f2845o = this.f11366b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return h.b(this.f11365a, keyInputElement.f11365a) && h.b(this.f11366b, keyInputElement.f11366b);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        Function1 function1 = this.f11365a;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1 function2 = this.f11366b;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f11365a + ", onPreKeyEvent=" + this.f11366b + ')';
    }
}
