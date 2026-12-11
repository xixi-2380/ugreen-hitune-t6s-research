package androidx.swiperefreshlayout.widget;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f13691a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f13692b;
    public final Paint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f13693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f13694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f13695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f13698i;
    public int j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f13699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f13700m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13701n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Path f13702o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f13703p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f13704q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13705r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13706s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13707t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13708u;

    public d() {
        Paint paint = new Paint();
        this.f13692b = paint;
        Paint paint2 = new Paint();
        this.c = paint2;
        Paint paint3 = new Paint();
        this.f13693d = paint3;
        this.f13694e = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f13695f = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f13696g = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f13697h = 5.0f;
        this.f13703p = 1.0f;
        this.f13707t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    public final void a(int i3) {
        this.j = i3;
        this.f13708u = this.f13698i[i3];
    }
}
