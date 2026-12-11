package G7;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G1.d f2262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2263b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f2264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f2265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f2269i = new int[2];
    public boolean j;

    public s(G1.d dVar) {
        this.f2262a = dVar;
    }

    public final void a(MotionEvent motionEvent) {
        this.c = this.f2263b;
        this.f2263b = motionEvent.getEventTime();
        int[] iArr = this.f2269i;
        int iFindPointerIndex = motionEvent.findPointerIndex(iArr[0]);
        int iFindPointerIndex2 = motionEvent.findPointerIndex(iArr[1]);
        if (iFindPointerIndex == -1 || iFindPointerIndex2 == -1) {
            return;
        }
        float x = motionEvent.getX(iFindPointerIndex);
        float y6 = motionEvent.getY(iFindPointerIndex);
        float x8 = motionEvent.getX(iFindPointerIndex2);
        float y10 = motionEvent.getY(iFindPointerIndex2);
        this.f2266f = (x + x8) * 0.5f;
        this.f2267g = (y6 + y10) * 0.5f;
        double d10 = -Math.atan2(y10 - y6, x8 - x);
        if (this.j) {
            this.f2264d = d10;
            this.j = false;
        }
        double d11 = Double.isNaN(this.f2264d) ? 0.0d : this.f2264d - d10;
        this.f2265e = d11;
        this.f2264d = d10;
        if (d11 > 3.141592653589793d) {
            this.f2265e = d11 - 3.141592653589793d;
        } else if (d11 < -3.141592653589793d) {
            this.f2265e = d11 + 3.141592653589793d;
        }
        double d12 = this.f2265e;
        if (d12 > 1.5707963267948966d) {
            this.f2265e = d12 - 3.141592653589793d;
        } else if (d12 < -1.5707963267948966d) {
            this.f2265e = d12 + 3.141592653589793d;
        }
    }
}
