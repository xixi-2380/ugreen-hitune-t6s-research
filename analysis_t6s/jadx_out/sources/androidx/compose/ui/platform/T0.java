package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T0 extends View implements androidx.compose.ui.node.d0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Function2 f11876p = new Function2() { // from class: androidx.compose.ui.platform.ViewLayer$Companion$getMatrix$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((View) obj, (Matrix) obj2);
            return kotlin.m.f33901a;
        }

        public final void invoke(View view, Matrix matrix) {
            matrix.set(view.getMatrix());
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final androidx.compose.material3.internal.e f11877q = new androidx.compose.material3.internal.e(1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Method f11878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Field f11879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f11880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f11881u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0813j0 f11883b;
    public Function1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p051dc.a f11884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0834u0 f11885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f11887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11889i;
    public final G1.d j;
    public final C0828r0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11890l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11891m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f11892n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11893o;

    public T0(r rVar, C0813j0 c0813j0, Function1 function1, p051dc.a aVar) {
        super(rVar.getContext());
        this.f11882a = rVar;
        this.f11883b = c0813j0;
        this.c = function1;
        this.f11884d = aVar;
        this.f11885e = new C0834u0(rVar.getDensity());
        this.j = new G1.d(23);
        this.k = new C0828r0(f11876p);
        this.f11890l = androidx.compose.ui.graphics.c0.f11162b;
        this.f11891m = true;
        setWillNotDraw(false);
        c0813j0.addView(this);
        this.f11892n = View.generateViewId();
    }

    private final androidx.compose.ui.graphics.M getManualClipPath() {
        if (!getClipToOutline()) {
            return null;
        }
        C0834u0 c0834u0 = this.f11885e;
        if (!c0834u0.f12069i) {
            return null;
        }
        c0834u0.e();
        return c0834u0.f12067g;
    }

    private final void setInvalidated(boolean z10) {
        if (z10 != this.f11888h) {
            this.f11888h = z10;
            this.f11882a.t(this, z10);
        }
    }

    @Override // androidx.compose.ui.node.d0
    public final void a(F.b bVar, boolean z10) {
        C0828r0 c0828r0 = this.k;
        if (!z10) {
            androidx.compose.ui.graphics.I.c(c0828r0.b(this), bVar);
            return;
        }
        float[] fArrA = c0828r0.a(this);
        if (fArrA != null) {
            androidx.compose.ui.graphics.I.c(fArrA, bVar);
            return;
        }
        bVar.f1547b = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.c = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.f1548d = CropImageView.DEFAULT_ASPECT_RATIO;
        bVar.f1549e = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    @Override // androidx.compose.ui.node.d0
    public final void b(float[] fArr) {
        androidx.compose.ui.graphics.I.e(fArr, this.k.b(this));
    }

    @Override // androidx.compose.ui.node.d0
    public final void c(androidx.compose.ui.graphics.T t3, LayoutDirection layoutDirection, T.b bVar) {
        p051dc.a aVar;
        int i3 = t3.f11131a | this.f11893o;
        if ((i3 & 4096) != 0) {
            long j = t3.k;
            this.f11890l = j;
            int i10 = androidx.compose.ui.graphics.c0.c;
            setPivotX(Float.intBitsToFloat((int) (j >> 32)) * getWidth());
            setPivotY(Float.intBitsToFloat((int) (this.f11890l & 4294967295L)) * getHeight());
        }
        if ((i3 & 1) != 0) {
            setScaleX(t3.f11132b);
        }
        if ((i3 & 2) != 0) {
            setScaleY(t3.c);
        }
        if ((i3 & 4) != 0) {
            setAlpha(t3.f11133d);
        }
        if ((i3 & 8) != 0) {
            setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        if ((i3 & 16) != 0) {
            setTranslationY(t3.f11134e);
        }
        if ((i3 & 32) != 0) {
            setElevation(t3.f11135f);
        }
        if ((i3 & 1024) != 0) {
            setRotation(t3.f11138i);
        }
        if ((i3 & 256) != 0) {
            setRotationX(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        if ((i3 & 512) != 0) {
            setRotationY(CropImageView.DEFAULT_ASPECT_RATIO);
        }
        if ((i3 & 2048) != 0) {
            setCameraDistancePx(t3.j);
        }
        boolean z10 = getManualClipPath() != null;
        boolean z11 = t3.f11140m;
        androidx.compose.ui.graphics.P p3 = androidx.compose.ui.graphics.C.f11108a;
        boolean z12 = z11 && t3.f11139l != p3;
        if ((i3 & 24576) != 0) {
            this.f11886f = z11 && t3.f11139l == p3;
            l();
            setClipToOutline(z12);
        }
        boolean zD = this.f11885e.d(t3.f11139l, t3.f11133d, z12, t3.f11135f, layoutDirection, bVar);
        C0834u0 c0834u0 = this.f11885e;
        if (c0834u0.f12068h) {
            setOutlineProvider(c0834u0.b() != null ? f11877q : null);
        }
        boolean z13 = getManualClipPath() != null;
        if (z10 != z13 || (z13 && zD)) {
            invalidate();
        }
        if (!this.f11889i && getElevation() > CropImageView.DEFAULT_ASPECT_RATIO && (aVar = this.f11884d) != null) {
            aVar.invoke();
        }
        if ((i3 & 7963) != 0) {
            this.k.c();
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            int i12 = i3 & 64;
            V0 v1 = V0.f11895a;
            if (i12 != 0) {
                v1.a(this, androidx.compose.ui.graphics.C.s(t3.f11136g));
            }
            if ((i3 & 128) != 0) {
                v1.b(this, androidx.compose.ui.graphics.C.s(t3.f11137h));
            }
        }
        if (i11 >= 31 && (131072 & i3) != 0) {
            W0.f11898a.a(this, t3.f11143p);
        }
        if ((i3 & 32768) != 0) {
            setLayerType(0, null);
            this.f11891m = true;
        }
        this.f11893o = t3.f11131a;
    }

    @Override // androidx.compose.ui.node.d0
    public final long d(long j, boolean z10) {
        C0828r0 c0828r0 = this.k;
        if (!z10) {
            return androidx.compose.ui.graphics.I.b(j, c0828r0.b(this));
        }
        float[] fArrA = c0828r0.a(this);
        return fArrA != null ? androidx.compose.ui.graphics.I.b(j, fArrA) : F.c.c;
    }

    @Override // androidx.compose.ui.node.d0
    public final void destroy() {
        androidx.compose.runtime.collection.d dVar;
        Reference referencePoll;
        setInvalidated(false);
        r rVar = this.f11882a;
        rVar.f12047v = true;
        this.c = null;
        this.f11884d = null;
        X1.b bVar = rVar.f12030m0;
        do {
            ReferenceQueue referenceQueue = (ReferenceQueue) bVar.c;
            dVar = (androidx.compose.runtime.collection.d) bVar.f5600b;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                dVar.l(referencePoll);
            }
        } while (referencePoll != null);
        dVar.b(new WeakReference(this, (ReferenceQueue) bVar.c));
        this.f11883b.removeViewInLayout(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z10;
        G1.d dVar = this.j;
        C0721d c0721d = (C0721d) dVar.f2105b;
        Canvas canvas2 = c0721d.f11234a;
        c0721d.f11234a = canvas;
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z10 = false;
        } else {
            c0721d.m();
            this.f11885e.a(c0721d);
            z10 = true;
        }
        Function1 function1 = this.c;
        if (function1 != null) {
            function1.invoke(c0721d);
        }
        if (z10) {
            c0721d.h();
        }
        ((C0721d) dVar.f2105b).f11234a = canvas2;
        setInvalidated(false);
    }

    @Override // androidx.compose.ui.node.d0
    public final void e(long j) {
        int i3 = (int) (j >> 32);
        int i10 = (int) (j & 4294967295L);
        if (i3 == getWidth() && i10 == getHeight()) {
            return;
        }
        long j2 = this.f11890l;
        int i11 = androidx.compose.ui.graphics.c0.c;
        float f10 = i3;
        setPivotX(Float.intBitsToFloat((int) (j2 >> 32)) * f10);
        float f11 = i10;
        setPivotY(Float.intBitsToFloat((int) (4294967295L & this.f11890l)) * f11);
        long jA = com.bumptech.glide.d.a(f10, f11);
        C0834u0 c0834u0 = this.f11885e;
        if (!F.f.a(c0834u0.f12064d, jA)) {
            c0834u0.f12064d = jA;
            c0834u0.f12068h = true;
        }
        setOutlineProvider(c0834u0.b() != null ? f11877q : null);
        layout(getLeft(), getTop(), getLeft() + i3, getTop() + i10);
        l();
        this.k.c();
    }

    @Override // androidx.compose.ui.node.d0
    public final void f(InterfaceC0735s interfaceC0735s) {
        boolean z10 = getElevation() > CropImageView.DEFAULT_ASPECT_RATIO;
        this.f11889i = z10;
        if (z10) {
            interfaceC0735s.i();
        }
        this.f11883b.a(interfaceC0735s, this, getDrawingTime());
        if (this.f11889i) {
            interfaceC0735s.n();
        }
    }

    @Override // androidx.compose.ui.node.d0
    public final boolean g(long j) {
        float fD = F.c.d(j);
        float fE = F.c.e(j);
        if (this.f11886f) {
            return CropImageView.DEFAULT_ASPECT_RATIO <= fD && fD < ((float) getWidth()) && CropImageView.DEFAULT_ASPECT_RATIO <= fE && fE < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.f11885e.c(j);
        }
        return true;
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    public final C0813j0 getContainer() {
        return this.f11883b;
    }

    public long getLayerId() {
        return this.f11892n;
    }

    public final r getOwnerView() {
        return this.f11882a;
    }

    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return S0.a(this.f11882a);
        }
        return -1L;
    }

    @Override // androidx.compose.ui.node.d0
    public final void h(p051dc.a aVar, Function1 function1) {
        this.f11883b.addView(this);
        this.f11886f = false;
        this.f11889i = false;
        int i3 = androidx.compose.ui.graphics.c0.c;
        this.f11890l = androidx.compose.ui.graphics.c0.f11162b;
        this.c = function1;
        this.f11884d = aVar;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f11891m;
    }

    @Override // androidx.compose.ui.node.d0
    public final void i(float[] fArr) {
        float[] fArrA = this.k.a(this);
        if (fArrA != null) {
            androidx.compose.ui.graphics.I.e(fArr, fArrA);
        }
    }

    @Override // android.view.View, androidx.compose.ui.node.d0
    public final void invalidate() {
        if (this.f11888h) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.f11882a.invalidate();
    }

    @Override // androidx.compose.ui.node.d0
    public final void j(long j) {
        int i3 = T.i.c;
        int i10 = (int) (j >> 32);
        int left = getLeft();
        C0828r0 c0828r0 = this.k;
        if (i10 != left) {
            offsetLeftAndRight(i10 - getLeft());
            c0828r0.c();
        }
        int i11 = (int) (j & 4294967295L);
        if (i11 != getTop()) {
            offsetTopAndBottom(i11 - getTop());
            c0828r0.c();
        }
    }

    @Override // androidx.compose.ui.node.d0
    public final void k() {
        if (!this.f11888h || f11881u) {
            return;
        }
        F.n(this);
        setInvalidated(false);
    }

    public final void l() {
        Rect rect;
        if (this.f11886f) {
            Rect rect2 = this.f11887g;
            if (rect2 == null) {
                this.f11887g = new Rect(0, 0, getWidth(), getHeight());
            } else {
                kotlin.jvm.internal.h.d(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.f11887g;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    public final void setCameraDistancePx(float f10) {
        setCameraDistance(f10 * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
    }
}
