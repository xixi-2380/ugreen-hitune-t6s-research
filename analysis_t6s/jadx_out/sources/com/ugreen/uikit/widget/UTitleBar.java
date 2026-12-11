package com.ugreen.uikit.widget;

import Eb.e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.react.uimanager.ViewProps;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p095h3.d;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\bJ\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001b\u0010\fJ\u0017\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\b\b\u0001\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u0006J\u0017\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b&\u0010\u001fJ\u0017\u0010'\u001a\u00020\u00042\b\b\u0001\u0010 \u001a\u00020\u0002¢\u0006\u0004\b'\u0010\u0006J\u0015\u0010(\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b(\u0010\u0015J\r\u0010)\u001a\u00020\u0012¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b+\u0010%J\u0017\u0010,\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b,\u0010\u001fJ\u0017\u0010-\u001a\u00020\u00042\b\b\u0001\u0010 \u001a\u00020\u0002¢\u0006\u0004\b-\u0010\u0006J\u0015\u0010.\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b.\u0010\u0015J\r\u0010/\u001a\u00020\u0012¢\u0006\u0004\b/\u0010*J\u0017\u00100\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b0\u0010%¨\u00061"}, d2 = {"Lcom/ugreen/uikit/widget/UTitleBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "gravity", "Lkotlin/m;", "setTitleGravity", "(I)V", "getTitleGravity", "()I", "", "text", "setTitle", "(Ljava/lang/CharSequence;)V", "getTitle", "()Ljava/lang/CharSequence;", ViewProps.COLOR, "setContentColorInt", "getContentColorInt", "", "show", "setTitleShow", "(Z)V", "", "alpha", "setTitleAlpha", "(F)V", "setLeftShow", "setLeftText", "Landroid/graphics/drawable/Drawable;", "drawable", "setLeftIcon", "(Landroid/graphics/drawable/Drawable;)V", "resId", "setLeftIconRes", "Landroid/view/View$OnClickListener;", "listener", "setOnBackClickListener", "(Landroid/view/View$OnClickListener;)V", "setRightFirstIcon", "setRightFirstIconRes", "setRightFirstShow", "getRightFirstShow", "()Z", "setOnRightFirstClickListener", "setRightSecondIcon", "setRightSecondIconRes", "setRightSecondShow", "getRightSecondShow", "setOnRightSecondClickListener", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UTitleBar extends ConstraintLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f29868q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f29869r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f29870s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f29871t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f29872u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f29873v;
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        LayoutInflater.from(context).inflate(R.layout.uikit_view_title_bar, this);
        int i3 = R.id.iv_back;
        ImageView imageView = (ImageView) d.t(R.id.iv_back, this);
        if (imageView != null) {
            i3 = R.id.iv_right_first;
            ImageView imageView2 = (ImageView) d.t(R.id.iv_right_first, this);
            if (imageView2 != null) {
                i3 = R.id.iv_right_second;
                ImageView imageView3 = (ImageView) d.t(R.id.iv_right_second, this);
                if (imageView3 != null) {
                    i3 = R.id.ll_left_slot;
                    LinearLayout linearLayout = (LinearLayout) d.t(R.id.ll_left_slot, this);
                    if (linearLayout != null) {
                        i3 = R.id.ll_right_slot;
                        if (((LinearLayout) d.t(R.id.ll_right_slot, this)) != null) {
                            i3 = R.id.tv_back;
                            TextView textView = (TextView) d.t(R.id.tv_back, this);
                            if (textView != null) {
                                i3 = R.id.tv_title;
                                TextView textView2 = (TextView) d.t(R.id.tv_title, this);
                                if (textView2 != null) {
                                    i3 = R.id.tv_title_start;
                                    TextView textView3 = (TextView) d.t(R.id.tv_title_start, this);
                                    if (textView3 != null) {
                                        this.f29868q = new e(this, imageView, imageView2, imageView3, linearLayout, textView, textView2, textView3);
                                        this.f29870s = a.h(R.color.color_font_primary, this);
                                        this.f29871t = true;
                                        this.f29872u = true;
                                        setPaddingRelative(a.n(R.dimen.dp_16, this), 0, a.n(R.dimen.dp_16, this), 0);
                                        if (attributeSet != null) {
                                            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p023ba.a.j);
                                            h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                                            try {
                                                this.f29869r = typedArrayObtainStyledAttributes.getInt(8, 0);
                                                this.f29871t = typedArrayObtainStyledAttributes.getBoolean(2, true);
                                                this.f29872u = typedArrayObtainStyledAttributes.getBoolean(9, true);
                                                this.f29870s = typedArrayObtainStyledAttributes.getColor(1, this.f29870s);
                                                CharSequence text = typedArrayObtainStyledAttributes.getText(0);
                                                if (text != null) {
                                                    setTitle(text);
                                                }
                                                CharSequence text2 = typedArrayObtainStyledAttributes.getText(3);
                                                if (text2 != null) {
                                                    setLeftText(text2);
                                                }
                                                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(4);
                                                if (drawable != null) {
                                                    setRightFirstIcon(drawable);
                                                }
                                                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(6);
                                                if (drawable2 != null) {
                                                    setRightSecondIcon(drawable2);
                                                }
                                                this.f29873v = this.f29873v || typedArrayObtainStyledAttributes.getBoolean(5, false);
                                                this.w = this.w || typedArrayObtainStyledAttributes.getBoolean(7, false);
                                                typedArrayObtainStyledAttributes.recycle();
                                            } catch (Throwable th) {
                                                typedArrayObtainStyledAttributes.recycle();
                                                throw th;
                                            }
                                        }
                                        g();
                                        setMinHeight(a.n(this.f29869r == 1 ? R.dimen.dp_64 : R.dimen.dp_56, this));
                                        h();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(getResources().getResourceName(i3)));
    }

    public final void g() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f29870s);
        h.f(colorStateListValueOf, "valueOf(...)");
        e eVar = this.f29868q;
        ((TextView) eVar.f1373e).setTextColor(this.f29870s);
        eVar.f1374f.setTextColor(this.f29870s);
        eVar.c.setTextColor(this.f29870s);
        ((ImageView) eVar.f1372d).setImageTintList(colorStateListValueOf);
        ((ImageView) eVar.f1375g).setImageTintList(colorStateListValueOf);
        ((ImageView) eVar.f1376h).setImageTintList(colorStateListValueOf);
    }

    /* JADX INFO: renamed from: getContentColorInt, reason: from getter */
    public final int getF29870s() {
        return this.f29870s;
    }

    /* JADX INFO: renamed from: getRightFirstShow, reason: from getter */
    public final boolean getF29873v() {
        return this.f29873v;
    }

    /* JADX INFO: renamed from: getRightSecondShow, reason: from getter */
    public final boolean getW() {
        return this.w;
    }

    public final CharSequence getTitle() {
        return ((TextView) this.f29868q.f1373e).getText();
    }

    /* JADX INFO: renamed from: getTitleGravity, reason: from getter */
    public final int getF29869r() {
        return this.f29869r;
    }

    public final void h() {
        boolean z10 = this.f29869r == 1;
        e eVar = this.f29868q;
        int i3 = 4;
        ((LinearLayout) eVar.f1377i).setVisibility(this.f29871t ? 0 : 4);
        ((TextView) eVar.f1373e).setVisibility((!this.f29872u || z10) ? 4 : 0);
        TextView textView = eVar.f1374f;
        if (this.f29872u && z10) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        ((ImageView) eVar.f1375g).setVisibility(this.f29873v ? 0 : 8);
        ((ImageView) eVar.f1376h).setVisibility(this.w ? 0 : 8);
    }

    public final void setContentColorInt(int color) {
        this.f29870s = color;
        g();
    }

    public final void setLeftIcon(Drawable drawable) {
        e eVar = this.f29868q;
        ((ImageView) eVar.f1372d).setImageDrawable(drawable);
        ((ImageView) eVar.f1372d).setVisibility(drawable == null ? 8 : 0);
    }

    public final void setLeftIconRes(int resId) {
        setLeftIcon(resId == 0 ? null : kotlin.reflect.full.a.v(resId, getContext()));
    }

    public final void setLeftShow(boolean show) {
        this.f29871t = show;
        h();
    }

    public final void setLeftText(CharSequence text) {
        e eVar = this.f29868q;
        eVar.c.setText(text);
        eVar.c.setVisibility((text == null || text.length() == 0) ? 8 : 0);
    }

    public final void setOnBackClickListener(View.OnClickListener listener) {
        ((LinearLayout) this.f29868q.f1377i).setOnClickListener(listener);
    }

    public final void setOnRightFirstClickListener(View.OnClickListener listener) {
        ((ImageView) this.f29868q.f1375g).setOnClickListener(listener);
    }

    public final void setOnRightSecondClickListener(View.OnClickListener listener) {
        ((ImageView) this.f29868q.f1376h).setOnClickListener(listener);
    }

    public final void setRightFirstIcon(Drawable drawable) {
        ((ImageView) this.f29868q.f1375g).setImageDrawable(drawable);
        this.f29873v = drawable != null;
        h();
    }

    public final void setRightFirstIconRes(int resId) {
        setRightFirstIcon(resId == 0 ? null : kotlin.reflect.full.a.v(resId, getContext()));
    }

    public final void setRightFirstShow(boolean show) {
        this.f29873v = show;
        h();
    }

    public final void setRightSecondIcon(Drawable drawable) {
        ((ImageView) this.f29868q.f1376h).setImageDrawable(drawable);
        this.w = drawable != null;
        h();
    }

    public final void setRightSecondIconRes(int resId) {
        setRightSecondIcon(resId == 0 ? null : kotlin.reflect.full.a.v(resId, getContext()));
    }

    public final void setRightSecondShow(boolean show) {
        this.w = show;
        h();
    }

    public final void setTitle(CharSequence text) {
        e eVar = this.f29868q;
        ((TextView) eVar.f1373e).setText(text);
        eVar.f1374f.setText(text);
    }

    public final void setTitleAlpha(float alpha) {
        float fO = p000a.a.o(alpha, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        e eVar = this.f29868q;
        ((TextView) eVar.f1373e).setAlpha(fO);
        eVar.f1374f.setAlpha(fO);
    }

    public final void setTitleGravity(int gravity) {
        this.f29869r = gravity;
        setMinHeight(a.n(gravity == 1 ? R.dimen.dp_64 : R.dimen.dp_56, this));
        h();
    }

    public final void setTitleShow(boolean show) {
        this.f29872u = show;
        h();
    }
}
