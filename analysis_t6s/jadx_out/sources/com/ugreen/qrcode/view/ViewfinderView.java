package com.ugreen.qrcode.view;

import N9.d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ViewfinderView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f29418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f29419b;
    public Bitmap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f29420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f29421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f29422f;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29422f = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f29419b = new Paint(1);
        this.f29420d = BitmapFactory.decodeResource(getResources(), R.mipmap.icon_scan_line);
        this.f29421e = new ArrayList(5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d dVar = this.f29418a;
        if (dVar == null) {
            return;
        }
        Rect rectA = dVar.a();
        Rect rectB = this.f29418a.b();
        if (rectA == null || rectB == null) {
            return;
        }
        int width = canvas.getWidth();
        canvas.getHeight();
        float f10 = this.f29422f + 60.0f;
        this.f29422f = f10;
        if (f10 > rectA.height() - rectA.top) {
            this.f29422f = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        Bitmap bitmap = this.f29420d;
        canvas.drawBitmap(bitmap, (width / 2.0f) - (bitmap.getWidth() / 2.0f), (rectA.top - (rectA.height() / 6.0f)) + this.f29422f, this.f29419b);
        postInvalidateDelayed(80L, rectA.left - 6, rectA.top - 6, rectA.right + 6, rectA.bottom + 6);
    }

    public void setCameraManager(d dVar) {
        this.f29418a = dVar;
    }
}
