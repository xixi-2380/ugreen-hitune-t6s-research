package androidx.compose.foundation;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.C0737u;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Landroidx/compose/ui/node/S;", "Landroidx/compose/foundation/j;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BackgroundElement extends androidx.compose.ui.node.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8323b = 1.0f;
    public final androidx.compose.ui.graphics.W c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f8324d;

    public BackgroundElement(long j, androidx.compose.ui.graphics.W w, Function1 function1) {
        this.f8322a = j;
        this.c = w;
        this.f8324d = function1;
    }

    @Override // androidx.compose.ui.node.S
    public final androidx.compose.ui.o a() {
        C0447j c0447j = new C0447j();
        c0447j.f8577n = this.f8322a;
        c0447j.f8578o = this.c;
        return c0447j;
    }

    @Override // androidx.compose.ui.node.S
    public final void b(androidx.compose.ui.o oVar) {
        C0447j c0447j = (C0447j) oVar;
        c0447j.f8577n = this.f8322a;
        c0447j.f8578o = this.c;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C0737u.c(this.f8322a, backgroundElement.f8322a) && this.f8323b == backgroundElement.f8323b && kotlin.jvm.internal.h.b(this.c, backgroundElement.c);
    }

    @Override // androidx.compose.ui.node.S
    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return this.c.hashCode() + d1.b(Long.hashCode(this.f8322a) * 961, this.f8323b, 31);
    }
}
