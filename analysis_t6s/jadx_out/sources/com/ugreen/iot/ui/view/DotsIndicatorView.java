package com.ugreen.iot.ui.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/ugreen/iot/ui/view/DotsIndicatorView;", "Landroid/widget/LinearLayout;", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DotsIndicatorView extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        Color.parseColor("#CCCCCC");
        Color.parseColor("#222222");
        float f10 = getResources().getDisplayMetrics().density;
        float f11 = getResources().getDisplayMetrics().density;
        setOrientation(0);
        setGravity(17);
    }
}
