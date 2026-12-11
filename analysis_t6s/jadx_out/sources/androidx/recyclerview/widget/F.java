package androidx.recyclerview.widget;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements InterfaceC1012w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K f13283a;

    public F(K k) {
        this.f13283a = k;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int iFindPointerIndex;
        K k = this.f13283a;
        k.x.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        G g3 = null;
        if (actionMasked == 0) {
            k.f13336l = motionEvent.getPointerId(0);
            k.f13330d = motionEvent.getX();
            k.f13331e = motionEvent.getY();
            VelocityTracker velocityTracker = k.f13344t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            k.f13344t = VelocityTracker.obtain();
            if (k.c == null) {
                ArrayList arrayList = k.f13340p;
                if (!arrayList.isEmpty()) {
                    View viewF = k.f(motionEvent);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        G g10 = (G) arrayList.get(size);
                        if (g10.f13293e.itemView == viewF) {
                            g3 = g10;
                            break;
                        }
                    }
                }
                if (g3 != null) {
                    M0 m2 = g3.f13293e;
                    k.f13330d -= g3.f13297i;
                    k.f13331e -= g3.j;
                    k.e(m2, true);
                    if (k.f13328a.remove(m2.itemView)) {
                        k.f13337m.clearView(k.f13342r, m2);
                    }
                    k.k(m2, g3.f13294f);
                    k.m(k.f13339o, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            k.f13336l = -1;
            k.k(null, 0);
        } else {
            int i3 = k.f13336l;
            if (i3 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i3)) >= 0) {
                k.c(actionMasked, iFindPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = k.f13344t;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return k.c != null;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public final void onRequestDisallowInterceptTouchEvent(boolean z10) {
        if (z10) {
            this.f13283a.k(null, 0);
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        K k = this.f13283a;
        RunnableC1011w runnableC1011w = k.f13343s;
        k.x.onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = k.f13344t;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (k.f13336l == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int iFindPointerIndex = motionEvent.findPointerIndex(k.f13336l);
        if (iFindPointerIndex >= 0) {
            k.c(actionMasked, iFindPointerIndex, motionEvent);
        }
        M0 m2 = k.c;
        if (m2 == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (iFindPointerIndex >= 0) {
                    k.m(k.f13339o, iFindPointerIndex, motionEvent);
                    k.i(m2);
                    k.f13342r.removeCallbacks(runnableC1011w);
                    runnableC1011w.run();
                    k.f13342r.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == k.f13336l) {
                    k.f13336l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    k.m(k.f13339o, actionIndex, motionEvent);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = k.f13344t;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        k.k(null, 0);
        k.f13336l = -1;
    }
}
