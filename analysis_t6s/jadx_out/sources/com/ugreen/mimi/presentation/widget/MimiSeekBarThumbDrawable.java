package com.ugreen.mimi.presentation.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.ugreen.iot.R;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p000a.a;
import p081g0.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/mimi/presentation/widget/MimiSeekBarThumbDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "mimi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MimiSeekBarThumbDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f29350a = new Paint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29351b = 16;
    public int c = -15132134;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29352d = -4868683;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29353e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29354f = true;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        h.g(canvas, "canvas");
        int i3 = this.f29354f ? this.c : this.f29352d;
        Paint paint = this.f29350a;
        paint.setColor(i3);
        paint.setAlpha(this.f29353e);
        canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f29351b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f29351b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser parser, AttributeSet attrs, Resources.Theme theme) throws XmlPullParserException, IOException {
        h.g(resources, "resources");
        h.g(parser, "parser");
        h.g(attrs, "attrs");
        super.inflate(resources, parser, attrs, theme);
        this.f29351b = resources.getDimensionPixelSize(R.dimen.mimi_seekbar_thumb_size);
        ThreadLocal threadLocal = k.f30444a;
        this.c = resources.getColor(R.color.ugreen_mimi_primary_action_background, theme);
        this.f29352d = resources.getColor(R.color.ugreen_mimi_tertiary_tint, theme);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] state) {
        boolean z10;
        h.g(state, "state");
        int length = state.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                z10 = false;
                break;
            }
            if (state[i3] == 16842910) {
                z10 = true;
                break;
            }
            i3++;
        }
        if (this.f29354f == z10) {
            return false;
        }
        this.f29354f = z10;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f29353e = a.p(i3, 0, 255);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i3) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
    }
}
