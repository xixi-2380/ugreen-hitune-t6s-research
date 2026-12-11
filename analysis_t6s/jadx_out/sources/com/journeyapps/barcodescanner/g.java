package com.journeyapps.barcodescanner;

import C4.u;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.android.exoplayer2.P;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends ViewGroup {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f23629z = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P5.f f23630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WindowManager f23631b;
    public final Handler c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SurfaceView f23633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextureView f23634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23635g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f23636h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f23637i;
    public final ArrayList j;
    public B5.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public P5.i f23638l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public r f23639m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r f23640n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f23641o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r f23642p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Rect f23643q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f23644r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f23645s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public double f23646t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public P5.l f23647u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f23648v;
    public final e w;
    public final P x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f23649y;

    public g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23632d = false;
        this.f23635g = false;
        this.f23637i = -1;
        this.j = new ArrayList();
        this.f23638l = new P5.i();
        this.f23643q = null;
        this.f23644r = null;
        this.f23645s = null;
        this.f23646t = 0.1d;
        this.f23647u = null;
        this.f23648v = false;
        BarcodeView barcodeView = (BarcodeView) this;
        this.w = new e(barcodeView);
        P5.a aVar = new P5.a(barcodeView, 2);
        this.x = new P(barcodeView, 1);
        this.f23649y = new f(barcodeView, 0);
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        b(attributeSet);
        this.f23631b = (WindowManager) context.getSystemService("window");
        this.c = new Handler(aVar);
        this.f23636h = new u(7, false);
    }

    public static void a(BarcodeView barcodeView) {
        if (barcodeView.f23630a == null || barcodeView.getDisplayRotation() == barcodeView.f23637i) {
            return;
        }
        barcodeView.g();
        barcodeView.c();
    }

    private int getDisplayRotation() {
        return this.f23631b.getDefaultDisplay().getRotation();
    }

    public final void b(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p158m5.f.f35867a);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.f23645s = new r(dimension, dimension2);
        }
        this.f23632d = typedArrayObtainStyledAttributes.getBoolean(3, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(2, -1);
        if (integer == 1) {
            this.f23647u = new P5.j(0);
        } else if (integer == 2) {
            this.f23647u = new P5.j(1);
        } else if (integer == 3) {
            this.f23647u = new P5.j(2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void c() {
        G2.a.X();
        Log.d("g", "resume()");
        if (this.f23630a != null) {
            Log.w("g", "initCamera called twice");
        } else {
            Context context = getContext();
            P5.f fVar = new P5.f();
            fVar.f4048f = false;
            fVar.f4049g = true;
            fVar.f4051i = new P5.i();
            P5.e eVar = new P5.e(fVar, 0);
            fVar.j = new P5.e(fVar, 1);
            fVar.k = new P5.e(fVar, 2);
            fVar.f4052l = new P5.e(fVar, 3);
            G2.a.X();
            if (u.f636g == null) {
                u.f636g = new u(1);
            }
            u uVar = u.f636g;
            fVar.f4044a = uVar;
            P5.h hVar = new P5.h(context);
            fVar.c = hVar;
            hVar.f4061g = fVar.f4051i;
            fVar.f4050h = new Handler();
            P5.i iVar = this.f23638l;
            if (!fVar.f4048f) {
                fVar.f4051i = iVar;
                hVar.f4061g = iVar;
            }
            this.f23630a = fVar;
            fVar.f4046d = this.c;
            G2.a.X();
            fVar.f4048f = true;
            fVar.f4049g = false;
            synchronized (uVar.f639d) {
                uVar.c++;
                uVar.f(eVar);
            }
            this.f23637i = getDisplayRotation();
        }
        if (this.f23642p != null) {
            e();
        } else {
            SurfaceView surfaceView = this.f23633e;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.w);
            } else {
                TextureView textureView = this.f23634f;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        this.f23634f.getSurfaceTexture();
                        this.f23642p = new r(this.f23634f.getWidth(), this.f23634f.getHeight());
                        e();
                    } else {
                        this.f23634f.setSurfaceTextureListener(new d(this));
                    }
                }
            }
        }
        requestLayout();
        u uVar2 = this.f23636h;
        Context context2 = getContext();
        P p3 = this.x;
        q qVar = (q) uVar2.f640e;
        if (qVar != null) {
            qVar.disable();
        }
        uVar2.f640e = null;
        uVar2.f638b = null;
        uVar2.f639d = null;
        Context applicationContext = context2.getApplicationContext();
        uVar2.f639d = p3;
        uVar2.f638b = (WindowManager) applicationContext.getSystemService("window");
        q qVar2 = new q(uVar2, applicationContext);
        uVar2.f640e = qVar2;
        qVar2.enable();
        uVar2.c = ((WindowManager) uVar2.f638b).getDefaultDisplay().getRotation();
    }

    public final void d(A3.a aVar) {
        if (this.f23635g || this.f23630a == null) {
            return;
        }
        Log.i("g", "Starting preview");
        P5.f fVar = this.f23630a;
        fVar.f4045b = aVar;
        G2.a.X();
        if (!fVar.f4048f) {
            throw new IllegalStateException("CameraInstance is not open");
        }
        fVar.f4044a.f(fVar.k);
        this.f23635g = true;
        ((BarcodeView) this).h();
        this.f23649y.g();
    }

    public final void e() {
        Rect rect;
        float f10;
        r rVar = this.f23642p;
        if (rVar == null || this.f23640n == null || (rect = this.f23641o) == null) {
            return;
        }
        if (this.f23633e != null && rVar.equals(new r(rect.width(), this.f23641o.height()))) {
            SurfaceHolder holder = this.f23633e.getHolder();
            A3.a aVar = new A3.a(22, false);
            if (holder == null) {
                throw new IllegalArgumentException("surfaceHolder may not be null");
            }
            aVar.f49b = holder;
            d(aVar);
            return;
        }
        TextureView textureView = this.f23634f;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.f23640n != null) {
            int width = this.f23634f.getWidth();
            int height = this.f23634f.getHeight();
            r rVar2 = this.f23640n;
            float f11 = height;
            float f12 = width / f11;
            float f13 = rVar2.f23670a / rVar2.f23671b;
            float f14 = 1.0f;
            if (f12 < f13) {
                float f15 = f13 / f12;
                f10 = 1.0f;
                f14 = f15;
            } else {
                f10 = f12 / f13;
            }
            Matrix matrix = new Matrix();
            matrix.setScale(f14, f10);
            float f16 = width;
            matrix.postTranslate((f16 - (f14 * f16)) / 2.0f, (f11 - (f10 * f11)) / 2.0f);
            this.f23634f.setTransform(matrix);
        }
        SurfaceTexture surfaceTexture = this.f23634f.getSurfaceTexture();
        A3.a aVar2 = new A3.a(22, false);
        if (surfaceTexture == null) {
            throw new IllegalArgumentException("surfaceTexture may not be null");
        }
        aVar2.c = surfaceTexture;
        d(aVar2);
    }

    public P5.f getCameraInstance() {
        return this.f23630a;
    }

    public P5.i getCameraSettings() {
        return this.f23638l;
    }

    public Rect getFramingRect() {
        return this.f23643q;
    }

    public r getFramingRectSize() {
        return this.f23645s;
    }

    public double getMarginFraction() {
        return this.f23646t;
    }

    public Rect getPreviewFramingRect() {
        return this.f23644r;
    }

    public P5.l getPreviewScalingStrategy() {
        P5.l lVar = this.f23647u;
        if (lVar != null) {
            return lVar;
        }
        return this.f23634f != null ? new P5.j(0) : new P5.j(1);
    }

    public r getPreviewSize() {
        return this.f23640n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f23632d) {
            TextureView textureView = new TextureView(getContext());
            this.f23634f = textureView;
            textureView.setSurfaceTextureListener(new d(this));
            addView(this.f23634f);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f23633e = surfaceView;
        surfaceView.getHolder().addCallback(this.w);
        addView(this.f23633e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        r rVar = new r(i11 - i3, i12 - i10);
        this.f23639m = rVar;
        P5.f fVar = this.f23630a;
        if (fVar != null && fVar.f4047e == null) {
            int displayRotation = getDisplayRotation();
            B5.b bVar = new B5.b();
            bVar.c = new P5.j(1);
            bVar.f319a = displayRotation;
            bVar.f320b = rVar;
            this.k = bVar;
            bVar.c = getPreviewScalingStrategy();
            P5.f fVar2 = this.f23630a;
            B5.b bVar2 = this.k;
            fVar2.f4047e = bVar2;
            fVar2.c.f4062h = bVar2;
            G2.a.X();
            if (!fVar2.f4048f) {
                throw new IllegalStateException("CameraInstance is not open");
            }
            fVar2.f4044a.f(fVar2.j);
            boolean z11 = this.f23648v;
            if (z11) {
                P5.f fVar3 = this.f23630a;
                fVar3.getClass();
                G2.a.X();
                if (fVar3.f4048f) {
                    fVar3.f4044a.f(new N3.h(fVar3, z11, 1));
                }
            }
        }
        SurfaceView surfaceView = this.f23633e;
        if (surfaceView == null) {
            TextureView textureView = this.f23634f;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.f23641o;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.f23648v);
        return bundle;
    }

    public void setCameraSettings(P5.i iVar) {
        this.f23638l = iVar;
    }

    public void setFramingRectSize(r rVar) {
        this.f23645s = rVar;
    }

    public void setMarginFraction(double d10) {
        if (d10 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.f23646t = d10;
    }

    public void setPreviewScalingStrategy(P5.l lVar) {
        this.f23647u = lVar;
    }

    public void setTorch(boolean z10) {
        this.f23648v = z10;
        P5.f fVar = this.f23630a;
        if (fVar != null) {
            G2.a.X();
            if (fVar.f4048f) {
                fVar.f4044a.f(new N3.h(fVar, z10, 1));
            }
        }
    }

    public void setUseTextureView(boolean z10) {
        this.f23632d = z10;
    }
}
