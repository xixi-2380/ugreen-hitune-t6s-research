package G7;

import B4.RunnableC0163c;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.C;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f2207M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final float f2208N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public float f2209O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final int f2210P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f2211Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f2212R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public long f2213S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public long f2214T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Handler f2215U;
    public int V;

    public i(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        this.f2207M = 500L;
        this.f2189z = true;
        float f10 = context.getResources().getDisplayMetrics().density * 10.0f;
        this.f2208N = f10;
        this.f2209O = f10;
        this.f2210P = 1;
    }

    public static Pair J(MotionEvent motionEvent, boolean z10) {
        if (z10) {
            int pointerCount = motionEvent.getPointerCount();
            float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            float y6 = 0.0f;
            for (int i3 = 0; i3 < pointerCount; i3++) {
                if (i3 != motionEvent.getActionIndex()) {
                    float x = motionEvent.getX(i3) + f10;
                    y6 = motionEvent.getY(i3) + y6;
                    f10 = x;
                }
            }
            return new Pair(Float.valueOf(f10 / (motionEvent.getPointerCount() - 1)), Float.valueOf(y6 / (motionEvent.getPointerCount() - 1)));
        }
        p119ic.i iVarD0 = p000a.a.D0(0, motionEvent.getPointerCount());
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iVarD0));
        Iterator it = iVarD0.iterator();
        while (((p119ic.h) it).c) {
            arrayList.add(Float.valueOf(motionEvent.getX(((C) it).nextInt())));
        }
        float fV0 = (float) kotlin.collections.s.v0(arrayList);
        p119ic.i iVarD1 = p000a.a.D0(0, motionEvent.getPointerCount());
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(iVarD1));
        Iterator it2 = iVarD1.iterator();
        while (((p119ic.h) it2).c) {
            arrayList2.add(Float.valueOf(motionEvent.getY(((C) it2).nextInt())));
        }
        return new Pair(Float.valueOf(fV0), Float.valueOf((float) kotlin.collections.s.v0(arrayList2)));
    }

    @Override // G7.e
    public final void A() {
        super.A();
        this.f2207M = 500L;
        this.f2209O = this.f2208N;
        this.f2189z = true;
    }

    @Override // G7.e
    public final void g(MotionEvent motionEvent) {
        this.f2214T = SystemClock.uptimeMillis();
        super.g(motionEvent);
    }

    @Override // G7.e
    public final void h(int i3, int i10) {
        this.f2214T = SystemClock.uptimeMillis();
        super.h(i3, i10);
    }

    @Override // G7.e
    public final void v(MotionEvent motionEvent, MotionEvent sourceEvent) {
        kotlin.jvm.internal.h.g(sourceEvent, "sourceEvent");
        if (D(sourceEvent)) {
            if (this.f2173f == 0) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                this.f2214T = jUptimeMillis;
                this.f2213S = jUptimeMillis;
                d();
                Pair pairJ = J(sourceEvent, false);
                float fFloatValue = ((Number) pairJ.component1()).floatValue();
                float fFloatValue2 = ((Number) pairJ.component2()).floatValue();
                this.f2211Q = fFloatValue;
                this.f2212R = fFloatValue2;
                this.V++;
            }
            int actionMasked = sourceEvent.getActionMasked();
            int i3 = this.f2210P;
            if (actionMasked == 5) {
                this.V++;
                Pair pairJ2 = J(sourceEvent, false);
                float fFloatValue3 = ((Number) pairJ2.component1()).floatValue();
                float fFloatValue4 = ((Number) pairJ2.component2()).floatValue();
                this.f2211Q = fFloatValue3;
                this.f2212R = fFloatValue4;
                if (this.V > i3) {
                    m();
                    this.V = 0;
                }
            }
            if (this.f2173f == 2 && this.V == i3 && (sourceEvent.getActionMasked() == 0 || sourceEvent.getActionMasked() == 5)) {
                Handler handler = new Handler(Looper.getMainLooper());
                this.f2215U = handler;
                long j = this.f2207M;
                if (j > 0) {
                    handler.postDelayed(new RunnableC0163c(this, 5), j);
                } else if (j == 0) {
                    a(false);
                }
            }
            if (sourceEvent.getActionMasked() == 1 || sourceEvent.getActionMasked() == 12) {
                this.V--;
                Handler handler2 = this.f2215U;
                if (handler2 != null) {
                    handler2.removeCallbacksAndMessages(null);
                    this.f2215U = null;
                }
                if (this.f2173f == 4) {
                    k();
                    return;
                } else {
                    m();
                    return;
                }
            }
            if (sourceEvent.getActionMasked() == 6) {
                int i10 = this.V - 1;
                this.V = i10;
                if (i10 < i3 && this.f2173f != 4) {
                    m();
                    this.V = 0;
                    return;
                }
                Pair pairJ3 = J(sourceEvent, true);
                float fFloatValue5 = ((Number) pairJ3.component1()).floatValue();
                float fFloatValue6 = ((Number) pairJ3.component2()).floatValue();
                this.f2211Q = fFloatValue5;
                this.f2212R = fFloatValue6;
                return;
            }
            Pair pairJ4 = J(sourceEvent, false);
            float fFloatValue7 = ((Number) pairJ4.component1()).floatValue();
            float fFloatValue8 = ((Number) pairJ4.component2()).floatValue();
            float f10 = fFloatValue7 - this.f2211Q;
            float f11 = fFloatValue8 - this.f2212R;
            float f12 = (f11 * f11) + (f10 * f10);
            float f13 = this.f2209O;
            if (f12 > f13 * f13) {
                if (this.f2173f == 4) {
                    e();
                } else {
                    m();
                }
            }
        }
    }

    @Override // G7.e
    public final void y() {
        this.V = 0;
    }

    @Override // G7.e
    public final void z() {
        Handler handler = this.f2215U;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f2215U = null;
        }
    }
}
