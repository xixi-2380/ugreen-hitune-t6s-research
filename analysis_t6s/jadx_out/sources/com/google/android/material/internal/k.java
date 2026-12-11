package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.U;
import androidx.core.view.W;
import com.google.android.material.appbar.MaterialToolbar;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f21324a = {R.attr.colorPrimary};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f21325b = {R.attr.colorPrimaryVariant};
    public static final P0.a c = new P0.a(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f21326d = 0;

    public static void a(Context context, AttributeSet attributeSet, int i3, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1694M, i3, i10);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                c(context, f21325b, "Theme.MaterialComponents");
            }
        }
        c(context, f21324a, "Theme.AppCompat");
    }

    public static void b(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i10, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F4.a.f1694M, i3, i10);
        boolean z10 = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i3, i10);
            int length = iArr2.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z10 = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i11], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i11++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z10 = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!z10) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    public static void c(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i3)) {
                typedArrayObtainStyledAttributes.recycle();
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.C("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void d(View view, n nVar) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        o oVar = new o();
        oVar.f21330a = paddingStart;
        oVar.f21331b = paddingTop;
        oVar.c = paddingEnd;
        oVar.f21332d = paddingBottom;
        W.m(view, new l(nVar, oVar));
        if (view.isAttachedToWindow()) {
            U.c(view);
        } else {
            view.addOnAttachStateChangeListener(new m(0));
        }
    }

    public static float e(int i3, Context context) {
        return TypedValue.applyDimension(1, i3, context.getResources().getDisplayMetrics());
    }

    public static ArrayList f(MaterialToolbar materialToolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < materialToolbar.getChildCount(); i3++) {
            View childAt = materialToolbar.getChildAt(i3);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }

    public static boolean g(View view) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return view.getLayoutDirection() == 1;
    }

    public static TypedArray h(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i10, int... iArr2) {
        a(context, attributeSet, i3, i10);
        b(context, attributeSet, iArr, i3, i10, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i3, i10);
    }

    public static com.ugreen.unisdk.h6magic.jl.operate.c i(Context context, AttributeSet attributeSet, int[] iArr, int i3, int i10, int... iArr2) {
        a(context, attributeSet, i3, i10);
        b(context, attributeSet, iArr, i3, i10, iArr2);
        return new com.ugreen.unisdk.h6magic.jl.operate.c(context, context.obtainStyledAttributes(attributeSet, iArr, i3, i10));
    }

    public static PorterDuff.Mode j(int i3, PorterDuff.Mode mode) {
        if (i3 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i3 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i3 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i3) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
