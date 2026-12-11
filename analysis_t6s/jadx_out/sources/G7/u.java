package G7;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2277b;

    public /* synthetic */ u(Object obj, int i3) {
        this.f2276a = i3;
        this.f2277b = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.f2276a) {
            case 0:
                v vVar = (v) this.f2277b;
                vVar.f2287m = motionEvent.getX();
                vVar.f2288n = motionEvent.getY();
                vVar.f2289o = 1;
                return true;
            default:
                L3.i iVar = (L3.i) this.f2277b;
                if (motionEvent.getPointerCount() > 1) {
                    return false;
                }
                float[] fArr = new float[9];
                iVar.c.getValues(fArr);
                float f10 = fArr[0] <= 1.0f ? iVar.f3188h : 1.0f;
                float width = iVar.getWidth() / 2.0f;
                float height = iVar.getHeight() / 2.0f;
                iVar.c.setScale(f10, f10, width, height);
                iVar.c.postTranslate(width - motionEvent.getX(), height - motionEvent.getY());
                iVar.d();
                iVar.postInvalidateOnAnimation();
                iVar.f3184d.a(f10);
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        switch (this.f2276a) {
            case 1:
                L3.i iVar = (L3.i) this.f2277b;
                iVar.c.postTranslate(-f10, -f11);
                iVar.d();
                iVar.postInvalidateOnAnimation();
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f10, f11);
        }
    }
}
