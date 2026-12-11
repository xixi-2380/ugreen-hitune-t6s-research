package com.ugreen.iot.utils;

import com.ugreen.iot.base.MyApplication;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29089a;

    public /* synthetic */ n(int i3) {
        this.f29089a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.ugreen.rnmodule.ear.controller.c cVar;
        switch (this.f29089a) {
            case 0:
                return CommonAiCode$setAiController$1$onsummaryMakeRequest$job$1.invokeSuspend$lambda$0((kotlin.text.m) obj);
            case 1:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                if (aVar != null && (cVar = aVar.f4698h) != null) {
                    cVar.invoke(bool);
                }
                if (!zBooleanValue) {
                    MyApplication myApplication = F0.a.f1568a;
                    if (myApplication == null) {
                        kotlin.jvm.internal.h.n("app");
                        throw null;
                    }
                    com.ugreen.track.d.m(myApplication);
                }
                return kotlin.m.f33901a;
            default:
                kotlin.text.m it = (kotlin.text.m) obj;
                kotlin.jvm.internal.h.g(it, "it");
                return ((kotlin.text.n) it).c();
        }
    }
}
