package p018b5;

import android.graphics.Paint;
import android.graphics.Path;
import com.yalantis.ucrop.view.CropImageView;
import p093h0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f13873i = new int[3];
    public static final float[] j = {CropImageView.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};
    public static final int[] k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f13874l = {CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f13875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f13876b;
    public final Paint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f13880g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f13881h;

    public a() {
        Paint paint = new Paint();
        this.f13881h = paint;
        Paint paint2 = new Paint();
        this.f13875a = paint2;
        this.f13877d = b.i(-16777216, 68);
        this.f13878e = b.i(-16777216, 20);
        this.f13879f = b.i(-16777216, 0);
        paint2.setColor(this.f13877d);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        this.f13876b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.c = new Paint(paint3);
    }
}
