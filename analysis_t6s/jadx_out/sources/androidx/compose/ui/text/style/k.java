package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.Y;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static m a(AbstractC0734q abstractC0734q, float f10) {
        l lVar = l.f12418a;
        if (abstractC0734q == null) {
            return lVar;
        }
        if (!(abstractC0734q instanceof Y)) {
            if (abstractC0734q instanceof U) {
                return new b((U) abstractC0734q, f10);
            }
            throw new NoWhenBranchMatchedException();
        }
        long jB = ((Y) abstractC0734q).f11159a;
        if (!Float.isNaN(f10) && f10 < 1.0f) {
            jB = C0737u.b(C0737u.d(jB) * f10, jB);
        }
        return jB != C0737u.f11263f ? new c(jB) : lVar;
    }
}
