package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1699n implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Promise f29606b;

    public /* synthetic */ C1699n(Promise promise, int i3) {
        this.f29605a = i3;
        this.f29606b = promise;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i3 = this.f29605a;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        switch (i3) {
            case 0:
                return UGRNAIShareModule.shareTextAsFile$lambda$11(this.f29606b, zBooleanValue, str);
            case 1:
                return UGRNAIShareModule.shareText$lambda$7(this.f29606b, zBooleanValue, str);
            case 2:
                return UGRNAIShareModule.shareFile$lambda$3(this.f29606b, zBooleanValue, str);
            default:
                return UGRNAIShareModule.shareAudioWithText$lambda$15(this.f29606b, zBooleanValue, str);
        }
    }
}
