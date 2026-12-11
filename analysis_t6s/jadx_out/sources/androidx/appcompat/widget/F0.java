package androidx.appcompat.widget;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G0 f7631a;

    public F0(G0 g3) {
        this.f7631a = g3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        G0 g3 = this.f7631a;
        C0 c10 = g3.f7654r;
        Handler handler = g3.f7658v;
        B b10 = g3.f7660z;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (action == 0 && b10 != null && b10.isShowing() && x >= 0 && x < b10.getWidth() && y6 >= 0 && y6 < b10.getHeight()) {
            handler.postDelayed(c10, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(c10);
        return false;
    }
}
