package com.ugreen.uikit.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p195p6.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/ugreen/uikit/widget/UCheckBox;", "Landroidx/appcompat/widget/AppCompatCheckBox;", "", TmpConstant.PROPERTY_VALUE, "e", "I", "getCheckType", "()I", "setCheckType", "(I)V", "checkType", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UCheckBox extends AppCompatCheckBox {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int checkType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        int iN = a.n(R.dimen.dp_16, this);
        setMinWidth(iN);
        setMinHeight(iN);
        setMinimumWidth(iN);
        setMinimumHeight(iN);
        setPadding(0, 0, 0, 0);
        setBackgroundColor(0);
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p023ba.a.f13921d, 0, 0);
        h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            setCheckType(typedArrayObtainStyledAttributes.getInt(0, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final int getCheckType() {
        return this.checkType;
    }

    public final void setCheckType(int i3) {
        int i10 = i3 == 1 ? 1 : 0;
        this.checkType = i10;
        setButtonDrawable(kotlin.reflect.full.a.v(i10 == 1 ? R.drawable.uikit_radio_button : R.drawable.uikit_checkbox_button, getContext()));
    }
}
