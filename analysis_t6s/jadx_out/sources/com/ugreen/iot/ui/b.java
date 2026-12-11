package com.ugreen.iot.ui;

import F9.C0210m;
import com.ugreen.iot.viewModel.MainTab;
import com.ugreen.uikit.dialog.C1713l;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f28462b;

    public /* synthetic */ b(MainActivity mainActivity, int i3) {
        this.f28461a = i3;
        this.f28462b = mainActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28461a;
        kotlin.m mVar = kotlin.m.f33901a;
        MainActivity mainActivity = this.f28462b;
        switch (i3) {
            case 0:
                int i10 = MainActivity.f28444t;
                if (((Boolean) obj).booleanValue()) {
                    mainActivity.F().s();
                }
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                int i11 = MainActivity.f28444t;
                ca.a currentTab = ((C0210m) mainActivity.x()).f1958b.getCurrentTab();
                MainTab mainTab = null;
                if (currentTab != null) {
                    for (MainTab mainTab2 : MainTab.values()) {
                        if (mainTab2.getTabId() == currentTab.f14188a) {
                            mainTab = mainTab2;
                        }
                    }
                }
                if (mainTab != MainTab.WhiteNoise) {
                    bool = Boolean.TRUE;
                }
                kotlin.jvm.internal.h.d(bool);
                ((C0210m) mainActivity.x()).f1958b.setVisibility(bool.booleanValue() ? 0 : 8);
                break;
            default:
                C1713l show = (C1713l) obj;
                int i12 = MainActivity.f28444t;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new a(mainActivity, 5);
                show.f29764b = new a(mainActivity, 6);
                show.c = new a(mainActivity, 7);
                break;
        }
        return mVar;
    }
}
