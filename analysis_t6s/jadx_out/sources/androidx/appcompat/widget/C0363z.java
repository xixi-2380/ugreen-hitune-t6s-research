package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.AbstractC0872f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0363z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f8013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k1 f8014b;
    public int c = 0;

    public C0363z(ImageView imageView) {
        this.f8013a = imageView;
    }

    public final void a() {
        k1 k1Var;
        ImageView imageView = this.f8013a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC0343o0.a(drawable);
        }
        if (drawable == null || (k1Var = this.f8014b) == null) {
            return;
        }
        C0353u.e(drawable, k1Var, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i3) {
        int resourceId;
        ImageView imageView = this.f8013a;
        Context context = imageView.getContext();
        int[] iArr = p092h.a.f30695f;
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) cVarT.c;
        AbstractC0872f0.n(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) cVarT.c, i3, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = kotlin.reflect.full.a.v(resourceId, imageView.getContext())) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC0343o0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(cVarT.o(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AbstractC0343o0.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            cVarT.v();
        }
    }
}
