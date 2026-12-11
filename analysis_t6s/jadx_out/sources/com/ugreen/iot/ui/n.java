package com.ugreen.iot.ui;

import com.ugreen.uikit.dialog.C1713l;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WelcomeActivity f28814b;

    public /* synthetic */ n(WelcomeActivity welcomeActivity, int i3) {
        this.f28813a = i3;
        this.f28814b = welcomeActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28813a;
        kotlin.m mVar = kotlin.m.f33901a;
        WelcomeActivity welcomeActivity = this.f28814b;
        C1713l show = (C1713l) obj;
        switch (i3) {
            case 0:
                int i10 = WelcomeActivity.f28454o;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new l(welcomeActivity, 6);
                show.f29764b = new l(welcomeActivity, 7);
                show.c = new l(welcomeActivity, 8);
                break;
            default:
                int i11 = WelcomeActivity.f28454o;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new l(welcomeActivity, 9);
                show.f29764b = new l(welcomeActivity, 10);
                show.c = new l(welcomeActivity, 12);
                break;
        }
        return mVar;
    }
}
