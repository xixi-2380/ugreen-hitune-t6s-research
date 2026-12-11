package com.ugreen.iot.ui.view;

import H9.g;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.quick.qt.analytics.pro.j;
import com.yalantis.ucrop.view.CropImageView;
import f5.f;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/ugreen/iot/ui/view/PTZSheetTabLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", j.al, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lkotlin/m;", "setupWithViewPager2", "(Landroidx/viewpager2/widget/ViewPager2;)V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PTZSheetTabLayout extends TabLayout {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final int f29067O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final int f29068P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f29069Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public float f29070R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final Paint f29071S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f29072T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PTZSheetTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h.g(context, "context");
        this.f29067O = k(4);
        int iK = k(50);
        this.f29068P = iK;
        float fK = k(2);
        float fK2 = k(10);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setShader(new LinearGradient(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, iK, CropImageView.DEFAULT_ASPECT_RATIO, new int[]{Color.parseColor("#4ECC35"), Color.parseColor("#0DD66B")}, (float[]) null, Shader.TileMode.CLAMP));
        paint.setShadowLayer(fK2, CropImageView.DEFAULT_ASPECT_RATIO, fK, Color.parseColor("#4ACD384D"));
        this.f29071S = paint;
        setSelectedTabIndicator((Drawable) null);
        setWillNotDraw(false);
    }

    public final int k(Integer num) {
        return (int) TypedValue.applyDimension(1, num.floatValue(), getResources().getDisplayMetrics());
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        h.g(canvas, "canvas");
        super.onDraw(canvas);
        float f10 = this.f29069Q;
        float height = getHeight() - k(13);
        int i3 = this.f29067O;
        float f11 = i3 / 2;
        canvas.drawRoundRect(f10, height - i3, this.f29070R, getHeight() - k(13), f11, f11, this.f29071S);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (this.f29072T || getTabCount() <= 0) {
            return;
        }
        f fVarE = e(getSelectedTabPosition());
        if (fVarE != null) {
            float width = (fVarE.f30326e.getWidth() / 2.0f) + fVarE.f30326e.getLeft();
            float f10 = this.f29068P / 2;
            this.f29069Q = width - f10;
            this.f29070R = width + f10;
        }
        this.f29072T = true;
    }

    public final void setupWithViewPager2(ViewPager2 viewPager) {
        h.g(viewPager, "viewPager");
        viewPager.registerOnPageChangeCallback(new g(this));
    }
}
