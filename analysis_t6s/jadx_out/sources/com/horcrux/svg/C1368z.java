package com.horcrux.svg;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.imagehelper.ImageSource;
import com.yalantis.ucrop.view.CropImageView;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.horcrux.svg.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1368z extends RenderableView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f22510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22511b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f22516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22517i;
    public final AtomicBoolean j;

    public C1368z(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.j = new AtomicBoolean(false);
    }

    public final void b(Canvas canvas, Paint paint, Bitmap bitmap, float f10) {
        if (this.f22514f == 0 || this.f22515g == 0) {
            this.f22514f = bitmap.getWidth();
            this.f22515g = bitmap.getHeight();
        }
        RectF rectFC = c();
        RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, this.f22514f, this.f22515g);
        F.e(rectF, rectFC, this.f22516h, this.f22517i).mapRect(rectF);
        canvas.clipPath(getPath(canvas, paint));
        Path clipPath = getClipPath(canvas, paint);
        if (clipPath != null) {
            canvas.clipPath(clipPath);
        }
        Paint paint2 = new Paint();
        paint2.setAlpha((int) (f10 * 255.0f));
        canvas.drawBitmap(bitmap, (Rect) null, rectF, paint2);
        this.mCTM.mapRect(rectF);
        setClientRect(rectF);
    }

    public final RectF c() {
        double dRelativeOnWidth = relativeOnWidth(this.f22510a);
        double dRelativeOnHeight = relativeOnHeight(this.f22511b);
        double dRelativeOnWidth2 = relativeOnWidth(this.c);
        double dRelativeOnHeight2 = relativeOnHeight(this.f22512d);
        if (dRelativeOnWidth2 == 0.0d) {
            dRelativeOnWidth2 = this.f22514f * this.mScale;
        }
        if (dRelativeOnHeight2 == 0.0d) {
            dRelativeOnHeight2 = this.f22515g * this.mScale;
        }
        return new RectF((float) dRelativeOnWidth, (float) dRelativeOnHeight, (float) (dRelativeOnWidth + dRelativeOnWidth2), (float) (dRelativeOnHeight + dRelativeOnHeight2));
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f10) {
        boolean zV;
        if (this.j.get()) {
            return;
        }
        U2.j jVar = U2.j.f5130o;
        p242t2.g.d(jVar, "ImagePipelineFactory was not initialized!");
        U2.g gVarE = jVar.e();
        com.facebook.imagepipeline.request.b imageRequest = com.facebook.imagepipeline.request.b.fromUri(new ImageSource(this.mContext, this.f22513e).getUri());
        if (imageRequest == null) {
            gVarE.getClass();
            zV = false;
        } else {
            p276x2.b bVar = gVarE.f5099f.get(gVarE.f5101h.h(imageRequest, null));
            try {
                zV = p276x2.b.v(bVar);
                p276x2.b.m(bVar);
            } catch (Throwable th) {
                p276x2.b.m(bVar);
                throw th;
            }
        }
        if (!zV) {
            this.j.set(true);
            com.facebook.datasource.b bVarA = gVarE.a(imageRequest, this.mContext, null, null, null);
            C1367y c1367y = new C1367y(this);
            if (p219r2.d.f37504b == null) {
                p219r2.d.f37504b = new p219r2.d(new Handler(Looper.getMainLooper()));
            }
            bVarA.k(c1367y, p219r2.d.f37504b);
            return;
        }
        float f11 = f10 * this.mOpacity;
        ReactContext reactContext = this.mContext;
        kotlin.jvm.internal.h.g(imageRequest, "imageRequest");
        ImageRequest$RequestLevel lowestPermittedRequestLevelOnSubmit = ImageRequest$RequestLevel.BITMAP_MEMORY_CACHE;
        kotlin.jvm.internal.h.g(lowestPermittedRequestLevelOnSubmit, "lowestPermittedRequestLevelOnSubmit");
        CancellationException cancellationException = U2.g.k;
        com.facebook.datasource.b bVarA2 = gVarE.a(imageRequest, reactContext, lowestPermittedRequestLevelOnSubmit, null, null);
        try {
            try {
                p276x2.b bVar2 = (p276x2.b) bVarA2.getResult();
                if (bVar2 == null) {
                    bVarA2.close();
                    return;
                }
                try {
                    try {
                        Z2.b bVar3 = (Z2.b) bVar2.n();
                        if (!(bVar3 instanceof Z2.c)) {
                            bVar2.close();
                            bVarA2.close();
                            return;
                        }
                        Bitmap bitmap = ((Z2.e) ((Z2.c) bVar3)).f6481e;
                        if (bitmap == null) {
                            bVar2.close();
                            bVarA2.close();
                            return;
                        } else {
                            b(canvas, paint, bitmap, f11);
                            bVar2.close();
                            bVarA2.close();
                            return;
                        }
                    } catch (Exception e10) {
                        throw new IllegalStateException(e10);
                    }
                } catch (Throwable th2) {
                    bVar2.close();
                    throw th2;
                }
                bVar2.close();
                throw th2;
            } catch (Exception e11) {
                throw new IllegalStateException(e11);
            }
        } catch (Throwable th3) {
            bVarA2.close();
            throw th3;
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        this.mPath = path;
        path.addRect(c(), Path.Direction.CW);
        return this.mPath;
    }
}
