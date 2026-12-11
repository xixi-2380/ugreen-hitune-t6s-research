package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/layout/v0;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class WrapContentElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Direction f8669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lambda f8670b;
    public final Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(Direction direction, Function2 function2, Object obj) {
        this.f8669a = direction;
        this.f8670b = (Lambda) function2;
        this.c = obj;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        v0 v0Var = new v0();
        v0Var.f8786n = this.f8669a;
        v0Var.f8787o = this.f8670b;
        return v0Var;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        v0 v0Var = (v0) oVar;
        v0Var.f8786n = this.f8669a;
        v0Var.f8787o = this.f8670b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f8669a == wrapContentElement.f8669a && kotlin.jvm.internal.h.b(this.c, wrapContentElement.c);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        return this.c.hashCode() + d1.e(this.f8669a.hashCode() * 31, 31, false);
    }
}
