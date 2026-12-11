package p156m1;

import Y4.c;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import coil.decode.w;
import coil.p039size.Scale;
import coil.transform.PixelOpacity;
import coil.util.a;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.h;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Movie f35835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f35836b;
    public final Scale c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Canvas f35841h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bitmap f35842i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f35843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f35844m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f35845n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f35846o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f35847p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Picture f35849r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f35851t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f35837d = new Paint(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f35838e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f35839f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f35840g = new Rect();
    public float j = 1.0f;
    public float k = 1.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f35848q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PixelOpacity f35850s = PixelOpacity.UNCHANGED;

    public b(Movie movie, Bitmap.Config config, Scale scale) {
        this.f35835a = movie;
        this.f35836b = config;
        this.c = scale;
        if (a.c(config)) {
            throw new IllegalArgumentException("Bitmap config must not be hardware.");
        }
    }

    public final void a(Canvas canvas) {
        Paint paint = this.f35837d;
        Canvas canvas2 = this.f35841h;
        Bitmap bitmap = this.f35842i;
        if (canvas2 == null || bitmap == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        int iSave = canvas2.save();
        try {
            float f10 = this.j;
            canvas2.scale(f10, f10);
            this.f35835a.draw(canvas2, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
            Picture picture = this.f35849r;
            if (picture != null) {
                picture.draw(canvas2);
            }
            canvas2.restoreToCount(iSave);
            int iSave2 = canvas.save();
            try {
                canvas.translate(this.f35843l, this.f35844m);
                float f11 = this.k;
                canvas.scale(f11, f11);
                canvas.drawBitmap(bitmap, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
            } finally {
                canvas.restoreToCount(iSave2);
            }
        } catch (Throwable th) {
            canvas2.restoreToCount(iSave);
            throw th;
        }
    }

    public final void b(Rect rect) {
        Rect rect2 = this.f35839f;
        if (h.b(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        Movie movie = this.f35835a;
        int iWidth2 = movie.width();
        int iHeight2 = movie.height();
        if (iWidth2 <= 0 || iHeight2 <= 0) {
            return;
        }
        Scale scale = this.c;
        double dA = w.a(iWidth2, iHeight2, iWidth, iHeight, scale);
        if (!this.f35851t && dA > 1.0d) {
            dA = 1.0d;
        }
        float f10 = (float) dA;
        this.j = f10;
        int i3 = (int) (iWidth2 * f10);
        int i10 = (int) (f10 * iHeight2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i10, this.f35836b);
        Bitmap bitmap = this.f35842i;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f35842i = bitmapCreateBitmap;
        this.f35841h = new Canvas(bitmapCreateBitmap);
        if (this.f35851t) {
            this.k = 1.0f;
            this.f35843l = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f35844m = CropImageView.DEFAULT_ASPECT_RATIO;
            return;
        }
        float fA = (float) w.a(i3, i10, iWidth, iHeight, scale);
        this.k = fA;
        float f11 = iWidth - (i3 * fA);
        float f12 = 2;
        this.f35843l = (f11 / f12) + rect.left;
        this.f35844m = ((iHeight - (fA * i10)) / f12) + rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Movie movie = this.f35835a;
        int iDuration = movie.duration();
        if (iDuration == 0) {
            iDuration = 0;
            z10 = false;
        } else {
            if (this.f35845n) {
                this.f35847p = SystemClock.uptimeMillis();
            }
            int i3 = (int) (this.f35847p - this.f35846o);
            int i10 = i3 / iDuration;
            int i11 = this.f35848q;
            z10 = i11 == -1 || i10 <= i11;
            if (z10) {
                iDuration = i3 - (i10 * iDuration);
            }
        }
        movie.setTime(iDuration);
        if (this.f35851t) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            Rect rect = this.f35840g;
            rect.set(0, 0, width, height);
            b(rect);
            int iSave = canvas.save();
            try {
                float f10 = 1 / this.j;
                canvas.scale(f10, f10);
                a(canvas);
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        } else {
            b(getBounds());
            a(canvas);
        }
        if (this.f35845n && z10) {
            invalidateSelf();
        } else {
            stop();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f35835a.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f35835a.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.f35837d.getAlpha() != 255) {
            return -3;
        }
        PixelOpacity pixelOpacity = this.f35850s;
        if (pixelOpacity != PixelOpacity.OPAQUE) {
            return (pixelOpacity == PixelOpacity.UNCHANGED && this.f35835a.isOpaque()) ? -1 : -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f35845n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        if (i3 < 0 || i3 >= 256) {
            throw new IllegalArgumentException(B.b(i3, "Invalid alpha: ").toString());
        }
        this.f35837d.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f35837d.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f35845n) {
            return;
        }
        this.f35845n = true;
        this.f35846o = SystemClock.uptimeMillis();
        ArrayList arrayList = this.f35838e;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((c) arrayList.get(i3)).b(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f35845n) {
            this.f35845n = false;
            ArrayList arrayList = this.f35838e;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((c) arrayList.get(i3)).a(this);
            }
        }
    }
}
