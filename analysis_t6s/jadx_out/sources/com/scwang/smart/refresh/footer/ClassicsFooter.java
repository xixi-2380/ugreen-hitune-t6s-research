package com.scwang.smart.refresh.footer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.ugreen.iot.R;
import com.ugreen.unisdk.h6magic.utlis.g;
import com.yalantis.ucrop.view.CropImageView;
import p196p7.b;
import p221r7.a;
import p245t7.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ClassicsFooter extends b implements p245t7.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f25876q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f25877r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f25878s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f25879t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f25880u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final String f25881v;
    public final String w;
    public boolean x;

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f37135m = 500;
        this.f37136n = 20;
        this.f37137o = 20;
        this.f37138p = 0;
        this.f38430b = p255u7.b.f37817d;
        this.x = false;
        View.inflate(context, R.layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(R.id.srl_classics_arrow);
        this.f37129e = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.srl_classics_progress);
        this.f37130f = imageView2;
        this.f37128d = (TextView) findViewById(R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f37520a);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, y7.a.c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(3, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(3, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(6, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(6, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(7, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(7, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(7, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(7, layoutParams2.height);
        this.f37135m = typedArrayObtainStyledAttributes.getInt(8, this.f37135m);
        this.f38430b = p255u7.b.f37821h[typedArrayObtainStyledAttributes.getInt(1, this.f38430b.f37822a)];
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            this.f37129e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(2));
        } else if (this.f37129e.getDrawable() == null) {
            p196p7.a aVar = new p196p7.a();
            this.f37132h = aVar;
            ((Paint) aVar.f6399b).setColor(-10066330);
            this.f37129e.setImageDrawable(this.f37132h);
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            this.f37130f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(5));
        } else if (this.f37130f.getDrawable() == null) {
            p184o7.a aVar2 = new p184o7.a(1);
            aVar2.c = 0;
            aVar2.f36293d = 0;
            aVar2.f36294e = 0;
            aVar2.f36296g = new Path();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, 3600);
            aVar2.f36295f = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(OkHttpUtils.DEFAULT_MILLISECONDS);
            valueAnimatorOfInt.setInterpolator(null);
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(1);
            this.f37133i = aVar2;
            ((Paint) aVar2.f6399b).setColor(-10066330);
            this.f37130f.setImageDrawable(this.f37133i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            this.f37128d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(17, y7.a.c(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            int color = typedArrayObtainStyledAttributes.getColor(9, 0);
            this.k = true;
            this.f37134l = color;
            g gVar = this.f37131g;
            if (gVar != null) {
                gVar.f(this, color);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            j(typedArrayObtainStyledAttributes.getColor(0, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            this.f25876q = typedArrayObtainStyledAttributes.getString(14);
        } else {
            this.f25876q = context.getString(R.string.srl_footer_pulling);
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            this.f25877r = typedArrayObtainStyledAttributes.getString(16);
        } else {
            this.f25877r = context.getString(R.string.srl_footer_release);
        }
        if (typedArrayObtainStyledAttributes.hasValue(12)) {
            this.f25878s = typedArrayObtainStyledAttributes.getString(12);
        } else {
            this.f25878s = context.getString(R.string.srl_footer_loading);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            this.f25879t = typedArrayObtainStyledAttributes.getString(15);
        } else {
            this.f25879t = context.getString(R.string.srl_footer_refreshing);
        }
        if (typedArrayObtainStyledAttributes.hasValue(11)) {
            this.f25880u = typedArrayObtainStyledAttributes.getString(11);
        } else {
            this.f25880u = context.getString(R.string.srl_footer_finish);
        }
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            this.f25881v = typedArrayObtainStyledAttributes.getString(10);
        } else {
            this.f25881v = context.getString(R.string.srl_footer_failed);
        }
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            this.w = typedArrayObtainStyledAttributes.getString(13);
        } else {
            this.w = context.getString(R.string.srl_footer_nothing);
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f37128d.setText(isInEditMode() ? this.f25878s : this.f25876q);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // x7.a, p245t7.b
    public final boolean c(boolean z10) {
        if (this.x == z10) {
            return true;
        }
        this.x = z10;
        ImageView imageView = this.f37129e;
        if (z10) {
            this.f37128d.setText(this.w);
            imageView.setVisibility(8);
            return true;
        }
        this.f37128d.setText(this.f25876q);
        imageView.setVisibility(0);
        return true;
    }

    @Override // x7.a, p245t7.a
    public final int d(d dVar, boolean z10) {
        ImageView imageView = this.f37130f;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(CropImageView.DEFAULT_ASPECT_RATIO).setDuration(0L);
        }
        imageView.setVisibility(8);
        if (this.x) {
            return 0;
        }
        this.f37128d.setText(z10 ? this.f25880u : this.f25881v);
        return this.f37135m;
    }

    @Override // x7.a, p245t7.a
    public final void f(SmartRefreshLayout smartRefreshLayout, RefreshState refreshState, RefreshState refreshState2) {
        ImageView imageView = this.f37129e;
        if (this.x) {
            return;
        }
        switch (p209q7.a.f37427a[refreshState2.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                this.f37128d.setText(this.f25878s);
                return;
            case 5:
                this.f37128d.setText(this.f25877r);
                imageView.animate().rotation(CropImageView.DEFAULT_ASPECT_RATIO);
                return;
            case 6:
                this.f37128d.setText(this.f25879t);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        this.f37128d.setText(this.f25876q);
        imageView.animate().rotation(180.0f);
    }

    @Override // p196p7.b, x7.a, p245t7.a
    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (this.f38430b == p255u7.b.f37818e) {
            super.setPrimaryColors(iArr);
        }
    }
}
