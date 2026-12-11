package G7;

import B4.RunnableC0163c;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final double f2142U = Math.cos(Math.toRadians(30.0d / 2.0d));
    public static final double V = Math.cos(Math.toRadians(60.0d / 2.0d));

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Handler f2147Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f2148R;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public VelocityTracker f2150T;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f2143M = 1;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f2144N = 1;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final long f2145O = 800;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final long f2146P = 2000;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final RunnableC0163c f2149S = new RunnableC0163c(this, 3);

    public static final boolean K(b bVar, y yVar, int i3, double d10) {
        y vector;
        if ((bVar.f2144N & i3) != i3) {
            return false;
        }
        y yVar2 = y.f2312d;
        switch (i3) {
            case 1:
                vector = y.f2313e;
                break;
            case 2:
                vector = y.f2312d;
                break;
            case 3:
            case 7:
            default:
                vector = y.f2318l;
                break;
            case 4:
                vector = y.f2314f;
                break;
            case 5:
                vector = y.f2316h;
                break;
            case 6:
                vector = y.j;
                break;
            case 8:
                vector = y.f2315g;
                break;
            case 9:
                vector = y.f2317i;
                break;
            case 10:
                vector = y.k;
                break;
        }
        kotlin.jvm.internal.h.g(vector, "vector");
        return (yVar.f2320b * vector.f2320b) + (yVar.f2319a * vector.f2319a) > d10;
    }

    @Override // G7.e
    public final void A() {
        super.A();
        this.f2143M = 1;
        this.f2144N = 1;
    }

    public final boolean J(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        VelocityTracker velocityTracker = this.f2150T;
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        kotlin.jvm.internal.h.d(velocityTracker);
        velocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
        y yVar = y.f2312d;
        VelocityTracker velocityTracker2 = this.f2150T;
        kotlin.jvm.internal.h.d(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        y yVar2 = new y(velocityTracker2.getXVelocity(), velocityTracker2.getYVelocity());
        Integer[] numArr = {2, 1, 4, 8};
        ArrayList arrayList = new ArrayList(4);
        for (int i3 = 0; i3 < 4; i3++) {
            arrayList.add(Boolean.valueOf(K(this, yVar2, numArr[i3].intValue(), f2142U)));
        }
        Integer[] numArr2 = {5, 9, 6, 10};
        ArrayList arrayList2 = new ArrayList(4);
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList2.add(Boolean.valueOf(K(this, yVar2, numArr2[i10].intValue(), V)));
        }
        if (arrayList.isEmpty()) {
            z10 = false;
            break;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (((Boolean) it.next()).booleanValue()) {
                z10 = true;
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            z11 = false;
            break;
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z11 = false;
                break;
            }
            if (((Boolean) it2.next()).booleanValue()) {
                z11 = true;
                break;
            }
        }
        boolean z12 = z10 | z11;
        boolean z13 = yVar2.c > ((double) this.f2146P);
        if (this.f2148R != this.f2143M || !z12 || !z13) {
            return false;
        }
        Handler handler = this.f2147Q;
        kotlin.jvm.internal.h.d(handler);
        handler.removeCallbacksAndMessages(null);
        a(false);
        return true;
    }

    @Override // G7.e
    public final void a(boolean z10) {
        super.a(z10);
        k();
    }

    @Override // G7.e
    public final void t() {
        Handler handler = this.f2147Q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (D(sourceEvent)) {
            int i3 = this.f2173f;
            if (i3 == 0) {
                this.f2150T = VelocityTracker.obtain();
                d();
                this.f2148R = 1;
                Handler handler = this.f2147Q;
                if (handler == null) {
                    this.f2147Q = new Handler(Looper.getMainLooper());
                } else {
                    handler.removeCallbacksAndMessages(null);
                }
                Handler handler2 = this.f2147Q;
                kotlin.jvm.internal.h.d(handler2);
                handler2.postDelayed(this.f2149S, this.f2145O);
            }
            if (i3 == 2) {
                J(sourceEvent);
                if (sourceEvent.getPointerCount() > this.f2148R) {
                    this.f2148R = sourceEvent.getPointerCount();
                }
                if (sourceEvent.getActionMasked() != 1 || J(sourceEvent)) {
                    return;
                }
                m();
            }
        }
    }

    @Override // G7.e
    public final void y() {
        VelocityTracker velocityTracker = this.f2150T;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f2150T = null;
        Handler handler = this.f2147Q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
