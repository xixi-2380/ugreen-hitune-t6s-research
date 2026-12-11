package com.ugreen.iot.ui.dialog.demo;

import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogPriorityDemoActivity f28590b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(DialogPriorityDemoActivity dialogPriorityDemoActivity, int i3, int i10) {
        this.f28589a = i10;
        this.f28590b = dialogPriorityDemoActivity;
        this.c = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28589a;
        m mVar = m.f33901a;
        int i10 = this.c;
        DialogPriorityDemoActivity dialogPriorityDemoActivity = this.f28590b;
        switch (i3) {
            case 0:
                C1713l show = (C1713l) obj;
                int i11 = DialogPriorityDemoActivity.f28585o;
                h.g(show, "$this$show");
                show.f29763a = new b(dialogPriorityDemoActivity, i10, 5);
                show.c = new b(dialogPriorityDemoActivity, i10, 6);
                show.f29765d = new b(dialogPriorityDemoActivity, i10, 7);
                break;
            case 1:
                a0 item = (a0) obj;
                int i12 = DialogPriorityDemoActivity.f28585o;
                h.g(item, "item");
                dialogPriorityDemoActivity.K(i10, "自动发现", "Confirm(" + ((Object) item.f29721b) + ")");
                break;
            default:
                C1713l show2 = (C1713l) obj;
                int i13 = DialogPriorityDemoActivity.f28585o;
                h.g(show2, "$this$show");
                show2.f29763a = new b(dialogPriorityDemoActivity, i10, 8);
                show2.f29764b = new b(dialogPriorityDemoActivity, i10, 0);
                show2.c = new b(dialogPriorityDemoActivity, i10, 1);
                show2.f29765d = new b(dialogPriorityDemoActivity, i10, 2);
                break;
        }
        return mVar;
    }
}
