package com.ugreen.uikit.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.yalantis.ucrop.view.CropImageView;
import ga.m;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p023ba.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/ugreen/uikit/widget/UButton;", "Landroidx/appcompat/widget/AppCompatButton;", "ga/m", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UButton extends AppCompatButton {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f29812d = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        h.g(context, "context");
    }

    public static int c(Context context, int i3, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, new int[]{i10});
        h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int d(Context context, int i3, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, new int[]{i10});
        h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return typedArrayObtainStyledAttributes.getInt(0, -1);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void a(int i3, int i10, int i11) {
        Context context = getContext();
        h.f(context, "getContext(...)");
        b(m.a(i3, i10, i11), context);
    }

    public final void b(int i3, Context context) {
        TextUtils.TruncateAt truncateAt;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, new int[]{R.attr.background});
        h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            if (drawable != null) {
                setBackground(drawable);
            }
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i3, new int[]{R.attr.textColor});
            h.f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
            try {
                ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(0);
                typedArrayObtainStyledAttributes2.recycle();
                if (colorStateList != null) {
                    setTextColor(colorStateList);
                }
                TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(i3, new int[]{R.attr.drawableTint});
                h.f(typedArrayObtainStyledAttributes3, "obtainStyledAttributes(...)");
                try {
                    ColorStateList colorStateList2 = typedArrayObtainStyledAttributes3.getColorStateList(0);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (colorStateList2 != null) {
                        setCompoundDrawableTintList(colorStateList2);
                    }
                    TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(i3, new int[]{R.attr.textSize});
                    h.f(typedArrayObtainStyledAttributes4, "obtainStyledAttributes(...)");
                    try {
                        float dimension = typedArrayObtainStyledAttributes4.getDimension(0, CropImageView.DEFAULT_ASPECT_RATIO);
                        typedArrayObtainStyledAttributes4.recycle();
                        if (dimension > CropImageView.DEFAULT_ASPECT_RATIO) {
                            setTextSize(0, dimension);
                        }
                        setPaddingRelative(c(context, i3, R.attr.paddingStart), c(context, i3, R.attr.paddingTop), c(context, i3, R.attr.paddingEnd), c(context, i3, R.attr.paddingBottom));
                        setMinHeight(c(context, i3, R.attr.minHeight));
                        setMinWidth(c(context, i3, R.attr.minWidth));
                        int iD = d(context, i3, R.attr.gravity);
                        if (iD != -1) {
                            setGravity(iD);
                        }
                        int iD2 = d(context, i3, R.attr.maxLines);
                        if (iD2 != -1) {
                            setMaxLines(iD2);
                        }
                        int iD3 = d(context, i3, R.attr.ellipsize);
                        if (iD3 == 1) {
                            truncateAt = TextUtils.TruncateAt.START;
                        } else if (iD3 == 2) {
                            truncateAt = TextUtils.TruncateAt.MIDDLE;
                        } else if (iD3 != 3) {
                            truncateAt = iD3 != 4 ? null : TextUtils.TruncateAt.MARQUEE;
                        } else {
                            truncateAt = TextUtils.TruncateAt.END;
                        }
                        setEllipsize(truncateAt);
                        TypedArray typedArrayObtainStyledAttributes5 = context.obtainStyledAttributes(i3, new int[]{R.attr.textAllCaps});
                        h.f(typedArrayObtainStyledAttributes5, "obtainStyledAttributes(...)");
                        try {
                            boolean z10 = typedArrayObtainStyledAttributes5.getBoolean(0, false);
                            typedArrayObtainStyledAttributes5.recycle();
                            setAllCaps(z10);
                            setCompoundDrawablePadding(c(context, i3, R.attr.drawablePadding));
                            setStateListAnimator(null);
                        } catch (Throwable th) {
                            typedArrayObtainStyledAttributes5.recycle();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        typedArrayObtainStyledAttributes4.recycle();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    typedArrayObtainStyledAttributes3.recycle();
                    throw th3;
                }
            } catch (Throwable th4) {
                typedArrayObtainStyledAttributes2.recycle();
                throw th4;
            }
        } catch (Throwable th5) {
            typedArrayObtainStyledAttributes.recycle();
            throw th5;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UButton(Context context, AttributeSet attributeSet, int i3) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f13920b, 0, 0);
        h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            b(m.a(typedArrayObtainStyledAttributes.getInt(0, 0), typedArrayObtainStyledAttributes.getInt(2, 0), typedArrayObtainStyledAttributes.getInt(1, 0)), context);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
