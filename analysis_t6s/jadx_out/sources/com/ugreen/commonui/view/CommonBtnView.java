package com.ugreen.commonui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import o9.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ugreen/commonui/view/CommonBtnView;", "Lcom/ugreen/commonui/view/ShapeTextView;", "", "type", "Lkotlin/m;", "setButtonType", "(I)V", "getButtonType", "()I", "commonUi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonBtnView extends ShapeTextView {
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f36297a, 0, 0);
        this.w = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        e();
    }

    public final void e() {
        setGravity(17);
        int iF = (int) f(44.0f);
        int iF2 = (int) f(47.0f);
        int iF3 = (int) f(16.0f);
        int iF4 = (int) f(12.0f);
        int iF5 = (int) f(1.0f);
        if (getLayoutParams() == null) {
            setMinimumHeight(iF);
        }
        setPadding(iF3, iF4, iF3, iF4);
        int i3 = this.w;
        if (i3 == 0) {
            setTextAppearance(R.style.tv_whiteff_size14_weight500);
            setCornerRadius(iF2);
            setFillColor(getContext().getColor(R.color.color_primary_0));
            setPressedFillColor(getContext().getColor(R.color.color_primary_0));
            return;
        }
        if (i3 != 1) {
            return;
        }
        setTextAppearance(R.style.tv_black33_size14_weight500);
        setCornerRadius(iF2);
        setStrokeWidth(iF5);
        setStrokeColor(getContext().getColor(R.color.color_text_4));
        setPressedStrokeWidth(iF5);
        setPressedStrokeColor(getContext().getColor(R.color.color_text_4));
    }

    public final float f(float f10) {
        return f10 * getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: getButtonType, reason: from getter */
    public final int getW() {
        return this.w;
    }

    public final void setButtonType(int type) {
        if (this.w != type) {
            this.w = type;
            e();
        }
    }
}
