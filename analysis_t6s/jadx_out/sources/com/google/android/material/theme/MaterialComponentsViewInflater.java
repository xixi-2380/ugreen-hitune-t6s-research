package com.google.android.material.theme;

import P4.b;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0346q;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.th3rdwave.safeareacontext.g;
import p085g5.t;
import p097h5.a;
import p107i.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class MaterialComponentsViewInflater extends D {
    @Override // p107i.D
    public final C0346q a(Context context, AttributeSet attributeSet) {
        return new t(context, attributeSet);
    }

    @Override // p107i.D
    public final AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // p107i.D
    public final AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // p107i.D
    public final androidx.appcompat.widget.D d(Context context, AttributeSet attributeSet) {
        return new MaterialRadioButton(context, attributeSet);
    }

    @Override // p107i.D
    public final AppCompatTextView e(Context context, AttributeSet attributeSet) {
        a aVar = new a(p112i5.a.a(context, attributeSet, R.attr.textViewStyle, 0), attributeSet, R.attr.textViewStyle);
        Context context2 = aVar.getContext();
        if (g.R(context2, com.ugreen.iot.R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = F4.a.f1715z;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int[] iArr2 = {1, 2};
            int iX = -1;
            for (int i3 = 0; i3 < 2 && iX < 0; i3++) {
                iX = com.ugreen.unisdk.h6magic.custom.ota.a.x(context2, typedArrayObtainStyledAttributes, iArr2[i3], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iX == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, F4.a.f1714y);
                    Context context3 = aVar.getContext();
                    int[] iArr3 = {1, 2};
                    int iX2 = -1;
                    for (int i10 = 0; i10 < 2 && iX2 < 0; i10++) {
                        iX2 = com.ugreen.unisdk.h6magic.custom.ota.a.x(context3, typedArrayObtainStyledAttributes3, iArr3[i10], -1);
                    }
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iX2 >= 0) {
                        aVar.setLineHeight(iX2);
                    }
                }
            }
        }
        return aVar;
    }
}
