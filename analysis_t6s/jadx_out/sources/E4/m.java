package E4;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, d {
    public final k c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GestureDetector f1298e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f1295a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f1296b = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1297d = 25.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile float f1299f = 3.1415927f;

    public m(Context context, k kVar) {
        this.c = kVar;
        this.f1298e = new GestureDetector(context, this);
    }

    @Override // E4.d
    public final void a(float f10, float[] fArr) {
        this.f1299f = -f10;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f1295a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        float x = (motionEvent2.getX() - this.f1295a.x) / this.f1297d;
        float y6 = motionEvent2.getY();
        PointF pointF = this.f1295a;
        float f12 = (y6 - pointF.y) / this.f1297d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d10 = this.f1299f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        PointF pointF2 = this.f1296b;
        pointF2.x -= (fCos * x) - (fSin * f12);
        float f13 = (fCos * f12) + (fSin * x) + pointF2.y;
        pointF2.y = f13;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f13));
        k kVar = this.c;
        PointF pointF3 = this.f1296b;
        synchronized (kVar) {
            float f14 = pointF3.y;
            kVar.f1284g = f14;
            Matrix.setRotateM(kVar.f1282e, 0, -f14, (float) Math.cos(kVar.f1285h), (float) Math.sin(kVar.f1285h), CropImageView.DEFAULT_ASPECT_RATIO);
            Matrix.setRotateM(kVar.f1283f, 0, -pointF3.x, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.c.k.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f1298e.onTouchEvent(motionEvent);
    }
}
