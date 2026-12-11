package com.ugreen.commonui.view;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p236s9.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/ugreen/commonui/view/ScanLoadingView;", "Ls9/a;", "commonUi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScanLoadingView extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        setImageDrawable(new p211q9.a(context));
    }
}
