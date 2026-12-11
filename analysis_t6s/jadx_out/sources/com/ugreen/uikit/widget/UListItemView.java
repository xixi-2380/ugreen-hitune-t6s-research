package com.ugreen.uikit.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.facebook.react.uimanager.ViewProps;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p049da.d;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001c\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001c\u0010\nJ\u0017\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\"\u0010\u0019J\u0017\u0010#\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b#\u0010\u0017J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\u000eJ\u0017\u0010(\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b(\u0010\u000eJ\u0015\u0010)\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b)\u0010\u0006J\u0015\u0010*\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b*\u0010\u0006J\u0017\u0010+\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b+\u0010\nJ\u0017\u0010,\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\u000eJ\u0017\u0010-\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b-\u0010\u0012J\u0017\u0010.\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00042\b\b\u0001\u00100\u001a\u00020\u000b¢\u0006\u0004\b1\u0010\u000eJ\u0015\u00102\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b2\u0010\u0006¨\u00063"}, d2 = {"Lcom/ugreen/uikit/widget/UListItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", ViewProps.ENABLED, "Lkotlin/m;", "setEnabled", "(Z)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "", "resId", "setIconRes", "(I)V", "Landroid/content/res/ColorStateList;", "tint", "setIconTint", "(Landroid/content/res/ColorStateList;)V", ViewProps.COLOR, "", "text", "setTitle", "(Ljava/lang/CharSequence;)V", "getTitle", "()Ljava/lang/CharSequence;", "show", "setTitleInfoShow", "setTitleInfoIcon", "Landroid/view/View$OnClickListener;", "listener", "setOnTitleInfoClickListener", "(Landroid/view/View$OnClickListener;)V", "setDescription", "getDescription", "setRightText", "", "getRightText", "()Ljava/lang/String;", "setRightTextColor", "setRightTextColorRes", "setRightRedDotShow", "setArrowShow", "setRightIcon", "setRightIconRes", "setRightIconTint", "setRightIconColor", "(Ljava/lang/Integer;)V", "sizePx", "setRightIconSize", "setDividerShow", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UListItemView extends ConstraintLayout {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f29814q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f29815r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29816s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f29817t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f29818u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        h.g(context, "context");
    }

    public final void g() {
        d dVar = this.f29814q;
        ConstraintLayout constraintLayout = dVar.f30129b;
        TextView tvRightText = dVar.f30133g;
        h.f(tvRightText, "tvRightText");
        int i3 = 8;
        constraintLayout.setVisibility(tvRightText.getVisibility() == 0 ? 0 : 8);
        ImageFilterView imageFilterView = dVar.k;
        if (this.f29817t) {
            TextView tvRightText2 = dVar.f30133g;
            h.f(tvRightText2, "tvRightText");
            if (tvRightText2.getVisibility() == 0) {
                i3 = 0;
            }
        }
        imageFilterView.setVisibility(i3);
    }

    public final CharSequence getDescription() {
        return this.f29814q.f30132f.getText();
    }

    public final String getRightText() {
        return this.f29814q.f30133g.getText().toString();
    }

    public final CharSequence getTitle() {
        return this.f29814q.f30134h.getText();
    }

    public final void h() {
        d dVar = this.f29814q;
        dVar.c.setVisibility(this.f29815r ? 0 : 8);
        dVar.f30135i.setVisibility(this.f29816s ? 0 : 4);
        g();
    }

    public final void setArrowShow(boolean show) {
        this.f29815r = show;
        h();
    }

    public final void setDescription(CharSequence text) {
        d dVar = this.f29814q;
        dVar.f30132f.setText(text);
        dVar.f30132f.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    public final void setDividerShow(boolean show) {
        this.f29816s = show;
        h();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setClickable(enabled);
        setFocusable(enabled);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).setEnabled(enabled);
        }
        this.f29814q.f30130d.setImageTintList(isEnabled() ? this.f29818u : ColorStateList.valueOf(a.h(R.color.color_icon_disabled, this)));
    }

    public final void setIcon(Drawable drawable) {
        d dVar = this.f29814q;
        dVar.f30130d.setImageDrawable(drawable);
        dVar.f30130d.setVisibility(drawable != null ? 0 : 8);
    }

    public final void setIconRes(int resId) {
        if (resId == 0) {
            setIcon(null);
        } else {
            setIcon(kotlin.reflect.full.a.v(resId, getContext()));
        }
    }

    public final void setIconTint(ColorStateList tint) {
        this.f29818u = tint;
        this.f29814q.f30130d.setImageTintList(isEnabled() ? this.f29818u : ColorStateList.valueOf(a.h(R.color.color_icon_disabled, this)));
    }

    public final void setOnTitleInfoClickListener(View.OnClickListener listener) {
        this.f29814q.f30131e.setOnClickListener(listener);
    }

    public final void setRightIcon(Drawable drawable) {
        this.f29814q.c.setImageDrawable(drawable);
        setArrowShow(drawable != null);
    }

    public final void setRightIconColor(Integer color) {
        setRightIconTint(color != null ? ColorStateList.valueOf(color.intValue()) : null);
    }

    public final void setRightIconRes(int resId) {
        if (resId == 0) {
            setRightIcon(null);
        } else {
            setRightIcon(kotlin.reflect.full.a.v(resId, getContext()));
        }
    }

    public final void setRightIconSize(int sizePx) {
        if (sizePx < 0) {
            return;
        }
        ImageView ivArrow = this.f29814q.c;
        h.f(ivArrow, "ivArrow");
        ViewGroup.LayoutParams layoutParams = ivArrow.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = sizePx;
        layoutParams.height = sizePx;
        ivArrow.setLayoutParams(layoutParams);
    }

    public final void setRightIconTint(ColorStateList tint) {
        this.f29814q.c.setImageTintList(tint);
    }

    public final void setRightRedDotShow(boolean show) {
        this.f29817t = show;
        g();
    }

    public final void setRightText(CharSequence text) {
        d dVar = this.f29814q;
        dVar.f30133g.setText(text);
        dVar.f30133g.setVisibility((text == null || text.length() == 0) ? 8 : 0);
        g();
    }

    public final void setRightTextColor(int color) {
        this.f29814q.f30133g.setTextColor(color);
    }

    public final void setRightTextColorRes(int resId) {
        setRightTextColor(a.h(resId, this));
    }

    public final void setTitle(CharSequence text) {
        this.f29814q.f30134h.setText(text);
    }

    public final void setTitleInfoIcon(Drawable drawable) {
        this.f29814q.f30131e.setImageDrawable(drawable);
    }

    public final void setTitleInfoShow(boolean show) {
        this.f29814q.f30131e.setVisibility(show ? 0 : 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UListItemView(Context context, AttributeSet attributeSet, int i3) {
        AttributeSet attributeSet2 = (i3 & 2) != 0 ? null : attributeSet;
        super(context, attributeSet2, 0);
        LayoutInflater.from(context).inflate(R.layout.uikit_view_list_item, this);
        int i10 = R.id.cl_right_text_area;
        ConstraintLayout constraintLayout = (ConstraintLayout) p095h3.d.t(R.id.cl_right_text_area, this);
        if (constraintLayout != null) {
            i10 = R.id.guideline_right_text_start;
            if (((Guideline) p095h3.d.t(R.id.guideline_right_text_start, this)) != null) {
                i10 = R.id.iv_arrow;
                ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_arrow, this);
                if (imageView != null) {
                    i10 = R.id.iv_icon;
                    ImageView imageView2 = (ImageView) p095h3.d.t(R.id.iv_icon, this);
                    if (imageView2 != null) {
                        i10 = R.id.iv_title_info;
                        ImageView imageView3 = (ImageView) p095h3.d.t(R.id.iv_title_info, this);
                        if (imageView3 != null) {
                            i10 = R.id.tv_description;
                            TextView textView = (TextView) p095h3.d.t(R.id.tv_description, this);
                            if (textView != null) {
                                i10 = R.id.tv_right_text;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_right_text, this);
                                if (textView2 != null) {
                                    i10 = R.id.tv_title;
                                    TextView textView3 = (TextView) p095h3.d.t(R.id.tv_title, this);
                                    if (textView3 != null) {
                                        i10 = R.id.v_divider;
                                        View viewT = p095h3.d.t(R.id.v_divider, this);
                                        if (viewT != null) {
                                            i10 = R.id.v_pressed_overlay;
                                            View viewT2 = p095h3.d.t(R.id.v_pressed_overlay, this);
                                            if (viewT2 != null) {
                                                i10 = R.id.v_right_text_red_dot;
                                                ImageFilterView imageFilterView = (ImageFilterView) p095h3.d.t(R.id.v_right_text_red_dot, this);
                                                if (imageFilterView != null) {
                                                    this.f29814q = new d(this, constraintLayout, imageView, imageView2, imageView3, textView, textView2, textView3, viewT, viewT2, imageFilterView);
                                                    this.f29815r = true;
                                                    this.f29816s = true;
                                                    setMinHeight(a.n(R.dimen.dp_54, this));
                                                    setClipToOutline(true);
                                                    if (attributeSet2 != null) {
                                                        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet2, p023ba.a.f13922e);
                                                        h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                                                        try {
                                                            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                                                                setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
                                                            }
                                                            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(4);
                                                            if (drawable != null) {
                                                                setIcon(drawable);
                                                            }
                                                            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                                                                setIconTint(typedArrayObtainStyledAttributes.getColorStateList(5));
                                                            }
                                                            setTitle(typedArrayObtainStyledAttributes.getText(11));
                                                            setTitleInfoShow(typedArrayObtainStyledAttributes.getBoolean(13, false));
                                                            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(12);
                                                            if (drawable2 != null) {
                                                                setTitleInfoIcon(drawable2);
                                                            }
                                                            setDescription(typedArrayObtainStyledAttributes.getText(2));
                                                            setRightText(typedArrayObtainStyledAttributes.getText(9));
                                                            if (typedArrayObtainStyledAttributes.hasValue(10)) {
                                                                textView2.setTextColor(typedArrayObtainStyledAttributes.getColorStateList(10));
                                                            }
                                                            Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(6);
                                                            if (drawable3 != null) {
                                                                setRightIcon(drawable3);
                                                            }
                                                            if (typedArrayObtainStyledAttributes.hasValue(8)) {
                                                                setRightIconTint(typedArrayObtainStyledAttributes.getColorStateList(8));
                                                            }
                                                            if (typedArrayObtainStyledAttributes.hasValue(7)) {
                                                                setRightIconSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, a.n(R.dimen.dp_16, this)));
                                                            }
                                                            this.f29815r = typedArrayObtainStyledAttributes.getBoolean(1, true);
                                                            this.f29816s = typedArrayObtainStyledAttributes.getBoolean(3, true);
                                                            typedArrayObtainStyledAttributes.recycle();
                                                        } catch (Throwable th) {
                                                            typedArrayObtainStyledAttributes.recycle();
                                                            throw th;
                                                        }
                                                    }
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(getResources().getResourceName(i10)));
    }

    public final void setIconTint(int color) {
        setIconTint(ColorStateList.valueOf(color));
    }
}
