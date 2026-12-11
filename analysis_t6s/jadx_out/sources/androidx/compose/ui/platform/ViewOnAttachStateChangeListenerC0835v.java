package androidx.compose.ui.platform;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.compose.ui.platform.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0835v implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12077b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0835v(Object obj, int i3) {
        this.f12076a = i3;
        this.f12077b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ContentCaptureSession contentCaptureSessionA;
        int i3 = this.f12076a;
        Object obj = this.f12077b;
        switch (i3) {
            case 0:
                E e10 = (E) obj;
                AccessibilityManager accessibilityManager = e10.f11812d;
                accessibilityManager.addAccessibilityStateChangeListener(e10.f11813e);
                accessibilityManager.addTouchExplorationStateChangeListener(e10.f11814f);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30) {
                    N.h.a(view, 1);
                }
                e10.w = (i10 < 29 || (contentCaptureSessionA = N.g.a(view)) == null) ? null : new N.e(contentCaptureSessionA, view);
                break;
            case 2:
                p085g5.n nVar = (p085g5.n) obj;
                AccessibilityManager accessibilityManager2 = nVar.f30537t;
                if (nVar.f30538u != null && accessibilityManager2 != null) {
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    if (nVar.isAttachedToWindow()) {
                        accessibilityManager2.addTouchExplorationStateChangeListener(new o0.b(nVar.f30538u));
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f12076a) {
            case 0:
                E e10 = (E) this.f12077b;
                e10.f11817i.removeCallbacks(e10.f11807K);
                AccessibilityManager accessibilityManager2 = e10.f11812d;
                accessibilityManager2.removeAccessibilityStateChangeListener(e10.f11813e);
                accessibilityManager2.removeTouchExplorationStateChangeListener(e10.f11814f);
                e10.w = null;
                break;
            case 1:
                view.removeOnAttachStateChangeListener(this);
                ((kotlinx.coroutines.x0) this.f12077b).a(null);
                break;
            case 2:
                p085g5.n nVar = (p085g5.n) this.f12077b;
                p085g5.j jVar = nVar.f30538u;
                if (jVar != null && (accessibilityManager = nVar.f30537t) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new o0.b(jVar));
                    break;
                }
                break;
            case 3:
                p167n.d dVar = (p167n.d) this.f12077b;
                ViewTreeObserver viewTreeObserver = dVar.x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        dVar.x = view.getViewTreeObserver();
                    }
                    dVar.x.removeGlobalOnLayoutListener(dVar.f36001i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                p167n.A a2 = (p167n.A) this.f12077b;
                ViewTreeObserver viewTreeObserver2 = a2.f35972o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        a2.f35972o = view.getViewTreeObserver();
                    }
                    a2.f35972o.removeGlobalOnLayoutListener(a2.f35968i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
