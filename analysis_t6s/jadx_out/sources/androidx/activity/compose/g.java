package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.H;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.N;
import com.ugreen.iot.R;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f7451a = new H(new p051dc.a() { // from class: androidx.activity.compose.LocalOnBackPressedDispatcherOwner$LocalOnBackPressedDispatcherOwner$1
        @Override // p051dc.a
        public final androidx.activity.H invoke() {
            return null;
        }
    });

    public static androidx.activity.H a(InterfaceC0683j interfaceC0683j) throws Throwable {
        C0691n c0691n = (C0691n) interfaceC0683j;
        androidx.activity.H h10 = (androidx.activity.H) c0691n.k(f7451a);
        Object obj = null;
        if (h10 == null) {
            c0691n.T(544166745);
            View view = (View) c0691n.k(N.f11855f);
            kotlin.jvm.internal.h.g(view, "<this>");
            while (true) {
                if (view == null) {
                    h10 = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                androidx.activity.H h11 = tag instanceof androidx.activity.H ? (androidx.activity.H) tag : null;
                if (h11 != null) {
                    h10 = h11;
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
            c0691n.T(544164296);
            c0691n.q(false);
        }
        if (h10 != null) {
            c0691n.T(544164377);
            c0691n.q(false);
            return h10;
        }
        c0691n.T(544168748);
        for (Context baseContext = (Context) c0691n.k(N.f11852b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.activity.H) {
                obj = baseContext;
                break;
            }
        }
        androidx.activity.H h12 = (androidx.activity.H) obj;
        c0691n.q(false);
        return h12;
    }
}
