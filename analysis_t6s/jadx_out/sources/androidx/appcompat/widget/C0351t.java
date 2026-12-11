package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;

/* JADX INFO: renamed from: androidx.appcompat.widget.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0351t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f7946a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f7947b = null;
    public boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7948d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f7950f;

    public /* synthetic */ C0351t(TextView textView) {
        this.f7950f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f7950f;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.c || this.f7948d) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.c) {
                    drawableMutate.setTintList(this.f7946a);
                }
                if (this.f7948d) {
                    drawableMutate.setTintMode(this.f7947b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        C0349s c0349s = (C0349s) this.f7950f;
        Drawable checkMarkDrawable = c0349s.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.f7948d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.c) {
                    drawableMutate.setTintList(this.f7946a);
                }
                if (this.f7948d) {
                    drawableMutate.setTintMode(this.f7947b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c0349s.getDrawableState());
                }
                c0349s.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c(AttributeSet attributeSet, int i3) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f7950f;
        Context context = compoundButton.getContext();
        int[] iArr = p092h.a.f30700m;
        com.ugreen.unisdk.h6magic.jl.operate.c cVarT = com.ugreen.unisdk.h6magic.jl.operate.c.t(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) cVarT.c;
        AbstractC0872f0.n(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) cVarT.c, i3, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(kotlin.reflect.full.a.v(resourceId2, compoundButton.getContext()));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(kotlin.reflect.full.a.v(resourceId, compoundButton.getContext()));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(kotlin.reflect.full.a.v(resourceId, compoundButton.getContext()));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(cVarT.o(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(AbstractC0343o0.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            cVarT.v();
        }
    }
}
