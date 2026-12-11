package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f12785e = new PathInterpolator(CropImageView.DEFAULT_ASPECT_RATIO, 1.1f, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final B0.a f12786f = new B0.a(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f12787g = new DecelerateInterpolator(1.5f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AccelerateInterpolator f12788h = new AccelerateInterpolator(1.5f);

    public static void e(View view, w0 w0Var) {
        AbstractC0888n0 abstractC0888n0J = j(view);
        if (abstractC0888n0J != null) {
            abstractC0888n0J.onEnd(w0Var);
            if (abstractC0888n0J.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                e(viewGroup.getChildAt(i3), w0Var);
            }
        }
    }

    public static void f(View view, w0 w0Var, L0 l3, boolean z10) {
        AbstractC0888n0 abstractC0888n0J = j(view);
        if (abstractC0888n0J != null) {
            abstractC0888n0J.mDispachedInsets = l3;
            if (!z10) {
                abstractC0888n0J.onPrepare(w0Var);
                z10 = abstractC0888n0J.getDispatchMode() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                f(viewGroup.getChildAt(i3), w0Var, l3, z10);
            }
        }
    }

    public static void g(View view, L0 l3, List list) {
        AbstractC0888n0 abstractC0888n0J = j(view);
        if (abstractC0888n0J != null) {
            l3 = abstractC0888n0J.onProgress(l3, list);
            if (abstractC0888n0J.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                g(viewGroup.getChildAt(i3), l3, list);
            }
        }
    }

    public static void h(View view, w0 w0Var, C0886m0 c0886m0) {
        AbstractC0888n0 abstractC0888n0J = j(view);
        if (abstractC0888n0J != null) {
            abstractC0888n0J.onStart(w0Var, c0886m0);
            if (abstractC0888n0J.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                h(viewGroup.getChildAt(i3), w0Var, c0886m0);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static AbstractC0888n0 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof ViewOnApplyWindowInsetsListenerC0894q0) {
            return ((ViewOnApplyWindowInsetsListenerC0894q0) tag).f12781a;
        }
        return null;
    }
}
