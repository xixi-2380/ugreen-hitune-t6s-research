package G7;

import B4.RunnableC0163c;
import android.content.Context;
import android.os.Handler;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends e {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f2227M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public float f2228N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final float f2229O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public float f2230P;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f2243d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f2244e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f2245f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f2246g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f2247h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f2248i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public VelocityTracker f2249j0;
    public boolean k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f2250l0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Handler f2252n0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f2231Q = Float.MAX_VALUE;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f2232R = Float.MIN_VALUE;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public float f2233S = Float.MIN_VALUE;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f2234T = Float.MAX_VALUE;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f2235U = Float.MAX_VALUE;
    public float V = Float.MIN_VALUE;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f2236W = Float.MIN_VALUE;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f2237X = Float.MAX_VALUE;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f2238Y = Float.MAX_VALUE;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f2239Z = Float.MAX_VALUE;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f2240a0 = Float.MAX_VALUE;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f2241b0 = 1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f2242c0 = 10;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final RunnableC0163c f2251m0 = new RunnableC0163c(this, 6);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public w f2253o0 = new w();

    public q(Context context) {
        this.f2230P = Float.MIN_VALUE;
        kotlin.jvm.internal.h.d(context);
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f2229O = scaledTouchSlop;
        this.f2230P = scaledTouchSlop;
    }

    @Override // G7.e
    public final void A() {
        super.A();
        this.f2231Q = Float.MAX_VALUE;
        this.f2232R = Float.MIN_VALUE;
        this.f2233S = Float.MIN_VALUE;
        this.f2234T = Float.MAX_VALUE;
        this.f2235U = Float.MAX_VALUE;
        this.V = Float.MIN_VALUE;
        this.f2236W = Float.MIN_VALUE;
        this.f2237X = Float.MAX_VALUE;
        this.f2238Y = Float.MAX_VALUE;
        this.f2239Z = Float.MAX_VALUE;
        this.f2240a0 = Float.MAX_VALUE;
        this.f2230P = this.f2229O;
        this.f2241b0 = 1;
        this.f2242c0 = 10;
        this.f2250l0 = 0L;
        this.k0 = false;
    }

    @Override // G7.e
    public final void B() {
        this.f2243d0 = this.f2247h0;
        this.f2244e0 = this.f2248i0;
    }

    @Override // G7.e
    public final void a(boolean z10) {
        if (this.f2173f != 4) {
            B();
        }
        super.a(z10);
    }

    @Override // G7.e
    public final void t() {
        Handler handler = this.f2252n0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0194  */
    /* JADX WARN: Code duplicated, block: B:105:0x019e  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:120:0x01be  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:147:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x014d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159  */
    /* JADX WARN: Code duplicated, block: B:81:0x0168  */
    /* JADX WARN: Code duplicated, block: B:84:0x016e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:90:0x017b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0182  */
    /* JADX WARN: Code duplicated, block: B:96:0x0188  */
    /* JADX WARN: Code duplicated, block: B:99:0x018f  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Iterative traversal limit reached: limit: 620, visitor: jadx.core.dex.visitors.regions.IfRegionVisitor$RemoveRedundantElseVisitor, blocks count: 124
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:51)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:46)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // G7.e
    public final void v(android.view.MotionEvent r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G7.q.v(android.view.MotionEvent, android.view.MotionEvent):void");
    }

    @Override // G7.e
    public final void y() {
        Handler handler = this.f2252n0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        VelocityTracker velocityTracker = this.f2249j0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2249j0 = null;
        }
        this.f2253o0 = new w();
    }
}
