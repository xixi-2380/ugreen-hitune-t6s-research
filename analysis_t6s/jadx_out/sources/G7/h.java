package G7;

import B4.RunnableC0163c;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Handler f2204M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public RunnableC0163c f2205N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public w f2206O;

    public static Boolean L(View view, View view2, View view3) {
        View childAt;
        if (kotlin.jvm.internal.h.b(view3, view2)) {
            return Boolean.TRUE;
        }
        if (kotlin.jvm.internal.h.b(view3, view)) {
            return Boolean.FALSE;
        }
        if (!(view3 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view3;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (viewGroup instanceof ReactViewGroup) {
                childAt = viewGroup.getChildAt(((ReactViewGroup) viewGroup).getZIndexMappedChildIndex(i3));
                kotlin.jvm.internal.h.d(childAt);
            } else {
                childAt = viewGroup.getChildAt(i3);
                kotlin.jvm.internal.h.d(childAt);
            }
            Boolean boolL = L(view, view2, childAt);
            if (boolL != null) {
                return boolL;
            }
        }
        return null;
    }

    @Override // G7.e
    public final boolean E(e eVar) {
        if (!(eVar instanceof h) || ((h) eVar).K(this)) {
            return super.E(eVar);
        }
        View view = eVar.f2172e;
        kotlin.jvm.internal.h.d(view);
        View view2 = this.f2172e;
        kotlin.jvm.internal.h.d(view2);
        Boolean boolL = L(view, view2, view.getRootView());
        kotlin.jvm.internal.h.d(boolL);
        return boolL.booleanValue();
    }

    @Override // G7.e
    public final boolean F(e handler) {
        kotlin.jvm.internal.h.g(handler, "handler");
        if (((handler instanceof h) && (K(handler) || ((h) handler).K(this))) || (handler instanceof H7.j)) {
            return true;
        }
        return super.F(handler);
    }

    @Override // G7.e
    public final boolean G(e handler) {
        kotlin.jvm.internal.h.g(handler, "handler");
        if ((handler instanceof h) && !K(handler) && !((h) handler).K(this)) {
            View view = this.f2172e;
            kotlin.jvm.internal.h.d(view);
            View view2 = handler.f2172e;
            kotlin.jvm.internal.h.d(view2);
            Boolean boolL = L(view, view2, view.getRootView());
            if (boolL != null) {
                return boolL.booleanValue();
            }
        }
        return super.G(handler);
    }

    public final void J() {
        int i3 = this.f2173f;
        if (i3 == 0) {
            e();
        } else if (i3 == 2) {
            m();
        } else {
            if (i3 != 4) {
                return;
            }
            k();
        }
    }

    public final boolean K(e eVar) {
        View view = eVar.f2172e;
        while (view != null) {
            if (view.equals(this.f2172e)) {
                return true;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (motionEvent.getAction() == 0) {
            Handler handler = this.f2204M;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f2204M = null;
            return;
        }
        if (motionEvent.getAction() != 1 || this.f2176i) {
            return;
        }
        J();
    }

    @Override // G7.e
    public final void w(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (motionEvent.getAction() == 10) {
            if (this.f2204M == null) {
                this.f2204M = new Handler(Looper.getMainLooper());
            }
            Handler handler = this.f2204M;
            kotlin.jvm.internal.h.d(handler);
            handler.postDelayed(this.f2205N, 4L);
            return;
        }
        if (!this.f2176i) {
            J();
            return;
        }
        if (this.f2173f == 4 && motionEvent.getToolType(0) == 2) {
            this.f2206O = ve.a.z(motionEvent);
            return;
        }
        if (this.f2173f == 0) {
            if (motionEvent.getAction() == 7 || motionEvent.getAction() == 9) {
                d();
                a(false);
            }
        }
    }

    @Override // G7.e
    public final void y() {
        this.f2206O = new w();
    }
}
