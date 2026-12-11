package androidx.recyclerview.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class J extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13324a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13325b = true;
    public final /* synthetic */ Object c;

    public J(SwipeRevealLayout swipeRevealLayout) {
        this.c = swipeRevealLayout;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        switch (this.f13324a) {
            case 0:
                break;
            default:
                ((SwipeRevealLayout) this.c).f19865i = false;
                this.f13325b = false;
                break;
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        switch (this.f13324a) {
            case 1:
                ((SwipeRevealLayout) this.c).f19865i = true;
                return false;
            default:
                return super.onFling(motionEvent, motionEvent2, f10, f11);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        View viewF;
        M0 childViewHolder;
        switch (this.f13324a) {
            case 0:
                K k = (K) this.c;
                I i3 = k.f13337m;
                if (this.f13325b && (viewF = k.f(motionEvent)) != null && (childViewHolder = k.f13342r.getChildViewHolder(viewF)) != null && i3.hasDragFlag(k.f13342r, childViewHolder)) {
                    int pointerId = motionEvent.getPointerId(0);
                    int i10 = k.f13336l;
                    if (pointerId == i10) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y6 = motionEvent.getY(iFindPointerIndex);
                        k.f13330d = x;
                        k.f13331e = y6;
                        k.f13335i = CropImageView.DEFAULT_ASPECT_RATIO;
                        k.f13334h = CropImageView.DEFAULT_ASPECT_RATIO;
                        if (i3.isLongPressDragEnabled()) {
                            k.k(childViewHolder, 2);
                        }
                    }
                }
                break;
            default:
                super.onLongPress(motionEvent);
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        switch (this.f13324a) {
            case 1:
                boolean z10 = true;
                ((SwipeRevealLayout) this.c).f19865i = true;
                if (((SwipeRevealLayout) this.c).getParent() != null) {
                    if (!this.f13325b) {
                        boolean z11 = ((SwipeRevealLayout) this.c).getDistToClosestEdge() >= ((SwipeRevealLayout) this.c).f19863g;
                        if (z11) {
                            this.f13325b = true;
                        }
                        z10 = z11;
                    }
                    ((SwipeRevealLayout) this.c).getParent().requestDisallowInterceptTouchEvent(z10);
                }
                return false;
            default:
                return super.onScroll(motionEvent, motionEvent2, f10, f11);
        }
    }

    public J(K k) {
        this.c = k;
    }
}
