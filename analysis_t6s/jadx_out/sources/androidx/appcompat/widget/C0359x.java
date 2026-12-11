package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: renamed from: androidx.appcompat.widget.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0359x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f7986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p275x0.g f7987b;

    public C0359x(TextView textView) {
        this.f7986a = textView;
        this.f7987b = new p275x0.g(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((com.bumptech.glide.c) this.f7987b.f38356a).t(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes = this.f7986a.getContext().obtainStyledAttributes(attributeSet, p092h.a.f30698i, i3, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z10) {
        ((com.bumptech.glide.c) this.f7987b.f38356a).Q(z10);
    }

    public final void d(boolean z10) {
        ((com.bumptech.glide.c) this.f7987b.f38356a).R(z10);
    }
}
