package com.ugreen.iot.ui.dialog.demo;

import com.facebook.react.uimanager.ViewManagerRegistry;
import java.util.ArrayList;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28592b;
    public final /* synthetic */ int c;

    public /* synthetic */ b(Object obj, int i3, int i10) {
        this.f28591a = i10;
        this.f28592b = obj;
        this.c = i3;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28591a;
        m mVar = m.f33901a;
        int i10 = this.c;
        Object obj = this.f28592b;
        switch (i3) {
            case 0:
                int i11 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "协议更新", "Cancel");
                return mVar;
            case 1:
                int i12 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "协议更新", "Close");
                return mVar;
            case 2:
                int i13 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "协议更新", "Dismiss");
                return mVar;
            case 3:
                int i14 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "自动发现", "Close");
                return mVar;
            case 4:
                int i15 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "自动发现", "Dismiss");
                return mVar;
            case 5:
                int i16 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "权限引导", "Confirm");
                return mVar;
            case 6:
                int i17 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "权限引导", "Close");
                return mVar;
            case 7:
                int i18 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "权限引导", "Dismiss");
                return mVar;
            case 8:
                int i19 = DialogPriorityDemoActivity.f28585o;
                ((DialogPriorityDemoActivity) obj).K(i10, "协议更新", "Confirm");
                return mVar;
            default:
                return ViewManagerRegistry.onSurfaceStopped$lambda$6((ArrayList) obj, i10);
        }
    }
}
