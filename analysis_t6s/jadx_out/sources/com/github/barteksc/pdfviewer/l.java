package com.github.barteksc.pdfviewer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.github.barteksc.pdfviewer.exception.PageRenderingException;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f20573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f20574b;
    public Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f20575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20576e;

    public final void a(int i3, float f10, float f11, RectF rectF, boolean z10, int i10, boolean z11) {
        k kVar = new k();
        kVar.f20569d = i3;
        kVar.f20567a = f10;
        kVar.f20568b = f11;
        kVar.c = rectF;
        kVar.f20570e = z10;
        kVar.f20571f = i10;
        kVar.f20572g = z11;
        sendMessage(obtainMessage(1, kVar));
    }

    public final H3.b b(k kVar) {
        i iVar = this.f20573a.f20519g;
        int i3 = kVar.f20569d;
        int iA = iVar.a(i3);
        if (iA >= 0) {
            synchronized (i.f20546v) {
                try {
                    if (iVar.f20551f.indexOfKey(iA) < 0) {
                        try {
                            iVar.f20548b.openPage(iVar.f20547a, iA);
                            iVar.f20551f.put(iA, true);
                        } catch (Exception e10) {
                            iVar.f20551f.put(iA, false);
                            throw new PageRenderingException(i3, e10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int iRound = Math.round(kVar.f20567a);
        int iRound2 = Math.round(kVar.f20568b);
        if (iRound != 0 && iRound2 != 0) {
            if (iVar.f20551f.get(iVar.a(kVar.f20569d), false)) {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.RGB_565);
                    RectF rectF = kVar.c;
                    Matrix matrix = this.f20575d;
                    matrix.reset();
                    float f10 = iRound;
                    float f11 = iRound2;
                    matrix.postTranslate((-rectF.left) * f10, (-rectF.top) * f11);
                    matrix.postScale(1.0f / rectF.width(), 1.0f / rectF.height());
                    RectF rectF2 = this.f20574b;
                    rectF2.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f10, f11);
                    matrix.mapRect(rectF2);
                    rectF2.round(this.c);
                    int i10 = kVar.f20569d;
                    Rect rect = this.c;
                    iVar.f20548b.renderPageBitmap(iVar.f20547a, bitmapCreateBitmap, iVar.a(i10), rect.left, rect.top, rect.width(), rect.height(), kVar.f20572g);
                    return new H3.b(kVar.f20569d, bitmapCreateBitmap, kVar.c, kVar.f20570e, kVar.f20571f);
                } catch (IllegalArgumentException e11) {
                    Log.e("com.github.barteksc.pdfviewer.l", "Cannot create bitmap", e11);
                }
            }
        }
        return null;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        f fVar = this.f20573a;
        try {
            H3.b bVarB = b((k) message.obj);
            if (bVarB != null) {
                if (this.f20576e) {
                    fVar.post(new j(this, bVarB, 0));
                } else {
                    bVarB.f2413b.recycle();
                }
            }
        } catch (PageRenderingException e10) {
            fVar.post(new j(this, e10, 1));
        }
    }
}
