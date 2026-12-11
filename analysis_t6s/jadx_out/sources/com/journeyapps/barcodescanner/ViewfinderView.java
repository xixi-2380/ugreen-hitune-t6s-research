package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ViewfinderView extends View {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f23613l = {0, 64, 128, 192, 255, 192, 128, 64};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f23614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23615b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f23616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f23619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f23620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f23621i;
    public Rect j;
    public r k;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23614a = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p158m5.f.f35868b);
        this.f23615b = typedArrayObtainStyledAttributes.getColor(4, resources.getColor(R.color.zxing_viewfinder_mask));
        typedArrayObtainStyledAttributes.getColor(1, resources.getColor(R.color.zxing_result_view));
        this.c = typedArrayObtainStyledAttributes.getColor(2, resources.getColor(R.color.zxing_viewfinder_laser));
        this.f23616d = typedArrayObtainStyledAttributes.getColor(0, resources.getColor(R.color.zxing_possible_result_points));
        this.f23617e = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f23618f = 0;
        this.f23619g = new ArrayList(20);
        this.f23620h = new ArrayList(20);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        r rVar;
        g gVar = this.f23621i;
        if (gVar != null) {
            Rect framingRect = gVar.getFramingRect();
            r previewSize = this.f23621i.getPreviewSize();
            if (framingRect != null && previewSize != null) {
                this.j = framingRect;
                this.k = previewSize;
            }
        }
        Rect rect = this.j;
        if (rect == null || (rVar = this.k) == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        int i3 = this.f23615b;
        Paint paint = this.f23614a;
        paint.setColor(i3);
        float f10 = width;
        canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f10, rect.top, paint);
        canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, rect.top, rect.left, rect.bottom + 1, paint);
        canvas.drawRect(rect.right + 1, rect.top, f10, rect.bottom + 1, paint);
        canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, rect.bottom + 1, f10, height, paint);
        if (this.f23617e) {
            paint.setColor(this.c);
            paint.setAlpha(f23613l[this.f23618f]);
            this.f23618f = (this.f23618f + 1) % 8;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, paint);
        }
        float width2 = getWidth() / rVar.f23670a;
        float height2 = getHeight() / rVar.f23671b;
        boolean zIsEmpty = this.f23620h.isEmpty();
        int i10 = this.f23616d;
        if (!zIsEmpty) {
            paint.setAlpha(80);
            paint.setColor(i10);
            for (com.google.zxing.g gVar2 : this.f23620h) {
                canvas.drawCircle((int) (gVar2.f22156a * width2), (int) (gVar2.f22157b * height2), 3.0f, paint);
            }
            this.f23620h.clear();
        }
        if (!this.f23619g.isEmpty()) {
            paint.setAlpha(160);
            paint.setColor(i10);
            for (com.google.zxing.g gVar3 : this.f23619g) {
                canvas.drawCircle((int) (gVar3.f22156a * width2), (int) (gVar3.f22157b * height2), 6.0f, paint);
            }
            ArrayList arrayList = this.f23619g;
            ArrayList arrayList2 = this.f23620h;
            this.f23619g = arrayList2;
            this.f23620h = arrayList;
            arrayList2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(g gVar) {
        this.f23621i = gVar;
        gVar.j.add(new f(this, 2));
    }

    public void setLaserVisibility(boolean z10) {
        this.f23617e = z10;
    }

    public void setMaskColor(int i3) {
        this.f23615b = i3;
    }
}
