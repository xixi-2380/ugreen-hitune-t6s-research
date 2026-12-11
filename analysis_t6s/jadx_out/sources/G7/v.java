package G7;

import android.content.Context;
import android.view.GestureDetector;
import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G1.b f2278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2279b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f2285i;
    public long j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f2286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f2287m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2288n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2289o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final GestureDetector f2290p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2291q;

    public v(Context context, G1.b bVar) {
        this.f2278a = bVar;
        this.f2286l = ViewConfiguration.get(context).getScaledTouchSlop() * 2;
        int i3 = context.getApplicationInfo().targetSdkVersion;
        if (i3 > 18) {
            this.f2280d = true;
            if (this.f2290p == null) {
                this.f2290p = new GestureDetector(context, new u(this, 0), null);
            }
        }
        if (i3 > 22) {
            this.f2281e = true;
        }
    }

    public final boolean a() {
        return this.f2289o != 0;
    }
}
