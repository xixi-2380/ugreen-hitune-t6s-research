package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12502a = new d();

    public static final void a(View view, B b10) {
        long jO = AbstractC0760q.o((r) b10.f11577z.c);
        int iX = p078fc.b.X(F.c.d(jO));
        int iX2 = p078fc.b.X(F.c.e(jO));
        view.layout(iX, iX2, view.getMeasuredWidth() + iX, view.getMeasuredHeight() + iX2);
    }
}
