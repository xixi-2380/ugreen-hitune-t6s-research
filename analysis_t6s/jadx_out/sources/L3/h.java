package L3;

import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends ScaleGestureDetector.SimpleOnScaleGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f3181a;

    public h(i iVar) {
        this.f3181a = iVar;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float[] fArr = new float[9];
        i iVar = this.f3181a;
        iVar.c.getValues(fArr);
        float f10 = fArr[0];
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (f10 >= iVar.f3188h && scaleFactor > 1.0f) {
            return false;
        }
        iVar.c.postScale(scaleFactor, scaleFactor, iVar.getWidth() / 2.0f, iVar.getHeight() / 2.0f);
        iVar.d();
        iVar.postInvalidateOnAnimation();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        super.onScaleEnd(scaleGestureDetector);
        float[] fArr = new float[9];
        i iVar = this.f3181a;
        iVar.c.getValues(fArr);
        iVar.f3184d.a(fArr[0]);
    }
}
