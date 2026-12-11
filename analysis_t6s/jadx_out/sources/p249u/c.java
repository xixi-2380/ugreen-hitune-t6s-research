package p249u;

import F.f;
import T.b;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.J;
import androidx.compose.ui.graphics.W;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.h;
import p051dc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f37763a;

    public c(o oVar) {
        this.f37763a = oVar;
    }

    @Override // androidx.compose.ui.graphics.W
    public final C a(long j, LayoutDirection layoutDirection, b bVar) {
        C0726i c0726iG = C.g();
        this.f37763a.invoke(c0726iG, new f(j), layoutDirection);
        c0726iG.f11241a.close();
        return new J(c0726iG);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        c cVar = obj instanceof c ? (c) obj : null;
        return h.b(cVar != null ? cVar.f37763a : null, this.f37763a);
    }

    public final int hashCode() {
        return this.f37763a.hashCode();
    }
}
