package G7;

import android.graphics.PointF;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public s f2270M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public double f2271N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public double f2272O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f2273P = Float.NaN;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f2274Q = Float.NaN;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final G1.d f2275R = new G1.d(this, 7);

    @Override // G7.e
    public final void B() {
        this.f2272O = 0.0d;
        this.f2271N = 0.0d;
    }

    @Override // G7.e
    public final void a(boolean z10) {
        if (this.f2173f != 4) {
            B();
        }
        super.a(z10);
    }

    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (this.f2173f == 0) {
            B();
            this.f2270M = new s(this.f2275R);
            this.f2273P = motionEvent.getX();
            this.f2274Q = motionEvent.getY();
            d();
        }
        s sVar = this.f2270M;
        if (sVar != null) {
            G1.d dVar = sVar.f2262a;
            int[] iArr = sVar.f2269i;
            int actionMasked = sourceEvent.getActionMasked();
            if (actionMasked == 0) {
                sVar.f2268h = false;
                iArr[0] = sourceEvent.getPointerId(sourceEvent.getActionIndex());
                iArr[1] = -1;
            } else if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 5) {
                        if (!sVar.f2268h || sVar.j) {
                            iArr[1] = sourceEvent.getPointerId(sourceEvent.getActionIndex());
                            sVar.a(sourceEvent);
                        }
                        if (!sVar.f2268h) {
                            sVar.f2268h = true;
                            sVar.c = sourceEvent.getEventTime();
                            sVar.f2264d = Double.NaN;
                        }
                    } else if (actionMasked == 6 && sVar.f2268h) {
                        int pointerId = sourceEvent.getPointerId(sourceEvent.getActionIndex());
                        if (pointerId == iArr[0]) {
                            iArr[0] = iArr[1];
                            iArr[1] = -1;
                            if (!sVar.j) {
                                sVar.j = true;
                            }
                        } else if (pointerId == iArr[1]) {
                            iArr[1] = -1;
                            if (!sVar.j) {
                                sVar.j = true;
                            }
                        }
                    }
                } else if (sVar.f2268h) {
                    sVar.a(sourceEvent);
                    if (!sVar.j && dVar != null) {
                        t tVar = (t) dVar.f2105b;
                        double d10 = tVar.f2271N;
                        double d11 = sVar.f2265e + d10;
                        tVar.f2271N = d11;
                        long j = sVar.f2263b - sVar.c;
                        if (j > 0) {
                            tVar.f2272O = (d11 - d10) / j;
                        }
                        if (Math.abs(d11) >= 0.08726646259971647d && tVar.f2173f == 2) {
                            tVar.a(false);
                        }
                    }
                }
            } else if (sVar.f2268h) {
                sVar.j = false;
                sVar.f2268h = false;
                if (dVar != null) {
                    ((t) dVar.f2105b).k();
                }
            }
        }
        s sVar2 = this.f2270M;
        if (sVar2 != null) {
            PointF pointF = new PointF(sVar2.f2266f, sVar2.f2267g);
            g gVar = this.f2160A;
            if (gVar != null) {
                gVar.g(this.f2172e, pointF);
            } else {
                pointF.x = Float.NaN;
                pointF.y = Float.NaN;
            }
            this.f2273P = pointF.x;
            this.f2274Q = pointF.y;
        }
        if (sourceEvent.getActionMasked() == 1) {
            if (this.f2173f == 4) {
                k();
            } else {
                m();
            }
        }
    }

    @Override // G7.e
    public final void y() {
        this.f2270M = null;
        this.f2273P = Float.NaN;
        this.f2274Q = Float.NaN;
        B();
    }
}
