package com.ugreen.fitcloudsdk;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f28217b;

    public /* synthetic */ i(Function1 function1, int i3) {
        this.f28216a = i3;
        this.f28217b = function1;
    }

    @Override // Ob.a
    public final void run() {
        switch (this.f28216a) {
            case 0:
                FitCloudModule$setLyricColor$1.invokeSuspend$lambda$1(this.f28217b);
                break;
            default:
                FitCloudModule$setPageTurningPresetIndex$1.invokeSuspend$lambda$1(this.f28217b);
                break;
        }
    }
}
