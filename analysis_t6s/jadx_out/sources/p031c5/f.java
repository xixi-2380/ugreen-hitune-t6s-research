package p031c5;

import U4.a;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f14066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f14067b;
    public ColorStateList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f14068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f14069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f14070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f14071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f14072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f14073i;
    public float j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f14074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f14075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint.Style f14078p;

    public f(k kVar) {
        this.c = null;
        this.f14068d = null;
        this.f14069e = null;
        this.f14070f = PorterDuff.Mode.SRC_IN;
        this.f14071g = null;
        this.f14072h = 1.0f;
        this.f14073i = 1.0f;
        this.k = 255;
        this.f14074l = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f14075m = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f14076n = 0;
        this.f14077o = 0;
        this.f14078p = Paint.Style.FILL_AND_STROKE;
        this.f14066a = kVar;
        this.f14067b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f14082e = true;
        return gVar;
    }

    public f(f fVar) {
        this.c = null;
        this.f14068d = null;
        this.f14069e = null;
        this.f14070f = PorterDuff.Mode.SRC_IN;
        this.f14071g = null;
        this.f14072h = 1.0f;
        this.f14073i = 1.0f;
        this.k = 255;
        this.f14074l = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f14075m = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f14076n = 0;
        this.f14077o = 0;
        this.f14078p = Paint.Style.FILL_AND_STROKE;
        this.f14066a = fVar.f14066a;
        this.f14067b = fVar.f14067b;
        this.j = fVar.j;
        this.c = fVar.c;
        this.f14068d = fVar.f14068d;
        this.f14070f = fVar.f14070f;
        this.f14069e = fVar.f14069e;
        this.k = fVar.k;
        this.f14072h = fVar.f14072h;
        this.f14077o = fVar.f14077o;
        this.f14073i = fVar.f14073i;
        this.f14074l = fVar.f14074l;
        this.f14075m = fVar.f14075m;
        this.f14076n = fVar.f14076n;
        this.f14078p = fVar.f14078p;
        if (fVar.f14071g != null) {
            this.f14071g = new Rect(fVar.f14071g);
        }
    }
}
