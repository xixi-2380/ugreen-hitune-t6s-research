package com.ugreen.iot.ui.dialog.demo;

import com.ugreen.uikit.dialog.AbstractC1726z;
import com.ugreen.uikit.dialog.C1719s;
import com.ugreen.uikit.dialog.C1720t;
import com.ugreen.uikit.dialog.C1721u;
import com.ugreen.uikit.dialog.C1722v;
import com.ugreen.uikit.dialog.C1723w;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogPriorityDemoActivity f28599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28600b;

    public f(DialogPriorityDemoActivity dialogPriorityDemoActivity, int i3) {
        this.f28599a = dialogPriorityDemoActivity;
        this.f28600b = i3;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        String strW;
        AbstractC1726z abstractC1726z = (AbstractC1726z) obj;
        int i3 = DialogPriorityDemoActivity.f28585o;
        DialogPriorityDemoActivity dialogPriorityDemoActivity = this.f28599a;
        dialogPriorityDemoActivity.getClass();
        abstractC1726z.getClass();
        if ((abstractC1726z instanceof C1721u) || (abstractC1726z instanceof C1722v)) {
            strW = "Confirm";
        } else if (abstractC1726z instanceof C1719s) {
            strW = "Cancel";
        } else if (abstractC1726z instanceof C1720t) {
            strW = "Close";
        } else if (abstractC1726z instanceof C1723w) {
            strW = "Dismiss";
        } else {
            strW = k.f33897a.b(abstractC1726z.getClass()).w();
            if (strW == null) {
                strW = "Unknown";
            }
        }
        dialogPriorityDemoActivity.K(this.f28600b, "版本更新", strW);
        return m.f33901a;
    }
}
