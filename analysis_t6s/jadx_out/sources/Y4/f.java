package Y4;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.provider.Settings;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f6192q = new e();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final l f6193l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p259v0.e f6194m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p259v0.d f6195n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f6196o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6197p;

    public f(Context context, p pVar, l lVar) {
        super(context, pVar);
        this.f6197p = false;
        this.f6193l = lVar;
        this.f6196o = new i();
        p259v0.e eVar = new p259v0.e();
        this.f6194m = eVar;
        eVar.f37923b = 1.0f;
        eVar.c = false;
        eVar.a(50.0f);
        p259v0.d dVar = new p259v0.d(this);
        this.f6195n = dVar;
        dVar.f37919m = eVar;
        if (this.f6206h != 1.0f) {
            this.f6206h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // Y4.h
    public final boolean d(boolean z10, boolean z11, boolean z12) {
        boolean zD = super.d(z10, z11, z12);
        a aVar = this.c;
        ContentResolver contentResolver = this.f6200a.getContentResolver();
        aVar.getClass();
        float f10 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            this.f6197p = true;
            return zD;
        }
        this.f6197p = false;
        this.f6194m.a(50.0f / f10);
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            Rect bounds = getBounds();
            float fB = b();
            ObjectAnimator objectAnimator = this.f6202d;
            boolean z10 = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f6203e;
            this.f6193l.a(canvas, bounds, fB, z10, objectAnimator2 != null && objectAnimator2.isRunning());
            Paint.Style style = Paint.Style.FILL;
            Paint paint = this.f6207i;
            paint.setStyle(style);
            paint.setAntiAlias(true);
            p pVar = this.f6201b;
            int i3 = pVar.c[0];
            i iVar = this.f6196o;
            iVar.c = i3;
            int iM = pVar.f6239g;
            if (iM > 0) {
                if (this.f6193l == null) {
                    iM = (int) ((com.facebook.imagepipeline.nativecode.b.m(iVar.f6209b, CropImageView.DEFAULT_ASPECT_RATIO, 0.01f) * iM) / 0.01f);
                }
                this.f6193l.d(canvas, paint, iVar.f6209b, 1.0f, pVar.f6236d, this.j, iM);
            } else {
                this.f6193l.d(canvas, paint, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, pVar.f6236d, this.j, 0);
            }
            int i10 = this.j;
            l lVar = this.f6193l;
            lVar.getClass();
            int iO = J.c.o(iVar.c, i10);
            float f10 = iVar.f6208a;
            float f11 = iVar.f6209b;
            int i11 = iVar.f6210d;
            lVar.b(canvas, paint, f10, f11, iO, i11, i11);
            int i12 = pVar.c[0];
            int i13 = this.j;
            l lVar2 = this.f6193l;
            lVar2.getClass();
            int iO2 = J.c.o(i12, i13);
            p pVar2 = lVar2.f6211a;
            if (pVar2.k > 0 && iO2 != 0) {
                paint.setStyle(style);
                paint.setColor(iO2);
                PointF pointF = new PointF((lVar2.f6214b / 2.0f) - (lVar2.c / 2.0f), CropImageView.DEFAULT_ASPECT_RATIO);
                float f12 = pVar2.k;
                lVar2.c(canvas, paint, pointF, null, f12, f12);
            }
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f6193l.f6211a.f6234a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.f6193l.getClass();
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f6195n.c();
        this.f6196o.f6209b = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i3) {
        boolean z10 = this.f6197p;
        i iVar = this.f6196o;
        p259v0.d dVar = this.f6195n;
        if (z10) {
            dVar.c();
            iVar.f6209b = i3 / 10000.0f;
            invalidateSelf();
        } else {
            dVar.f37911b = iVar.f6209b * 10000.0f;
            dVar.c = true;
            dVar.a(i3);
        }
        return true;
    }
}
