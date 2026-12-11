package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewParent;
import androidx.activity.x;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.H;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.N;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f7450a = new H(new p051dc.a() { // from class: androidx.activity.compose.LocalFullyDrawnReporterOwner$LocalFullyDrawnReporterOwner$1
        @Override // p051dc.a
        public final x invoke() {
            return null;
        }
    });

    public static x a(InterfaceC0683j interfaceC0683j) throws Throwable {
        C0691n c0691n = (C0691n) interfaceC0683j;
        x xVar = (x) c0691n.k(f7450a);
        Object obj = null;
        if (xVar == null) {
            c0691n.T(-1738308180);
            View view = (View) c0691n.k(N.f11855f);
            kotlin.jvm.internal.h.g(view, "<this>");
            while (true) {
                if (view == null) {
                    xVar = null;
                    break;
                }
                Object tag = view.getTag(R.id.report_drawn);
                x xVar2 = tag instanceof x ? (x) tag : null;
                if (xVar2 != null) {
                    xVar = xVar2;
                    break;
                }
                Object parent = view.getParent();
                if (parent == null) {
                    Object tag2 = view.getTag(R.id.view_tree_disjoint_parent);
                    parent = tag2 instanceof ViewParent ? (ViewParent) tag2 : null;
                }
                view = parent instanceof View ? (View) parent : null;
            }
            c0691n.q(false);
        } else {
            c0691n.T(-1738310474);
            c0691n.q(false);
        }
        if (xVar != null) {
            c0691n.T(-1738310398);
            c0691n.q(false);
            return xVar;
        }
        c0691n.T(-1738306337);
        for (Context baseContext = (Context) c0691n.k(N.f11852b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof x) {
                obj = baseContext;
                break;
            }
        }
        x xVar3 = (x) obj;
        c0691n.q(false);
        return xVar3;
    }
}
