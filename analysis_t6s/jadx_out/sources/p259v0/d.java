package p259v0;

import Y0.D;
import Y0.t;
import Y4.e;
import Y4.f;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import androidx.compose.foundation.layout.C0455f;
import com.swmansion.rnscreens.ChoreographerFrameCallbackC1383b;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import p000a.b;
import p082g1.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f37904p = new b(1);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f37905q = new b(2);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f37906r = new b(3);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f37907s = new b(4);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b f37908t = new b(5);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b f37909u = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f37910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f37911b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f37912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f37913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f37915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f37916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f37917i;
    public float j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f37918l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f37919m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f37920n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37921o;

    public d(C0455f c0455f) {
        this.f37910a = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f37911b = Float.MAX_VALUE;
        this.c = false;
        this.f37914f = false;
        this.f37915g = Float.MAX_VALUE;
        this.f37916h = -3.4028235E38f;
        this.f37917i = 0L;
        this.k = new ArrayList();
        this.f37918l = new ArrayList();
        this.f37912d = null;
        this.f37913e = new c(c0455f);
        this.j = 1.0f;
        this.f37919m = null;
        this.f37920n = Float.MAX_VALUE;
        this.f37921o = false;
    }

    public final void a(float f10) {
        if (this.f37914f) {
            this.f37920n = f10;
            return;
        }
        if (this.f37919m == null) {
            this.f37919m = new e(f10);
        }
        e eVar = this.f37919m;
        double d10 = f10;
        eVar.f37929i = d10;
        double d11 = (float) d10;
        if (d11 > this.f37915g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d11 < this.f37916h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.j * 0.75f);
        eVar.f37924d = dAbs;
        eVar.f37925e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z10 = this.f37914f;
        if (z10 || z10) {
            return;
        }
        this.f37914f = true;
        if (!this.c) {
            this.f37911b = this.f37913e.H(this.f37912d);
        }
        float f11 = this.f37911b;
        if (f11 > this.f37915g || f11 < this.f37916h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = a.f37899f;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        a aVar = (a) threadLocal.get();
        ArrayList arrayList = aVar.f37901b;
        if (arrayList.size() == 0) {
            if (aVar.f37902d == null) {
                aVar.f37902d = new c(aVar.c);
            }
            c cVar = aVar.f37902d;
            ((Choreographer) cVar.f30465b).postFrameCallback((ChoreographerFrameCallbackC1383b) cVar.c);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void b(float f10) {
        ArrayList arrayList;
        this.f37913e.Q(this.f37912d, f10);
        int i3 = 0;
        while (true) {
            arrayList = this.f37918l;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i3) != null) {
                t tVar = (t) arrayList.get(i3);
                float f11 = this.f37911b;
                D d10 = tVar.f6019g;
                long jMax = Math.max(-1L, Math.min(d10.x + 1, Math.round(f11)));
                d10.F(jMax, tVar.f6014a);
                tVar.f6014a = jMax;
            }
            i3++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void c() {
        if (this.f37919m.f37923b <= 0.0d) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f37914f) {
            this.f37921o = true;
        }
    }

    public d(f fVar) {
        e eVar = f.f6192q;
        this.f37910a = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f37911b = Float.MAX_VALUE;
        this.c = false;
        this.f37914f = false;
        this.f37915g = Float.MAX_VALUE;
        this.f37916h = -3.4028235E38f;
        this.f37917i = 0L;
        this.k = new ArrayList();
        this.f37918l = new ArrayList();
        this.f37912d = fVar;
        this.f37913e = eVar;
        if (eVar != f37906r && eVar != f37907s && eVar != f37908t) {
            if (eVar != f37909u && eVar != f37904p && eVar != f37905q) {
                this.j = 1.0f;
            } else {
                this.j = 0.00390625f;
            }
        } else {
            this.j = 0.1f;
        }
        this.f37919m = null;
        this.f37920n = Float.MAX_VALUE;
        this.f37921o = false;
    }
}
