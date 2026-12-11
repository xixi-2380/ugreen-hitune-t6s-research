package p026c0;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ugreen.uikit.dialog.S;
import p049da.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13965b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f13964a = i3;
        this.f13965b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        switch (this.f13964a) {
            case 0:
                ((CoordinatorLayout) this.f13965b).j(0);
                return true;
            default:
                S s10 = (S) this.f13965b;
                ViewTreeObserver viewTreeObserver = ((b) s10.n()).f30124h.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                int iC = s10.C();
                if (iC == -1 || ((b) s10.n()).f30124h.getHeight() <= iC) {
                    return true;
                }
                LinearLayout linearLayout = ((b) s10.n()).f30124h;
                ViewGroup.LayoutParams layoutParams = ((b) s10.n()).f30124h.getLayoutParams();
                layoutParams.height = iC;
                linearLayout.setLayoutParams(layoutParams);
                ((b) s10.n()).f30124h.requestLayout();
                return false;
        }
    }
}
