package com.ugreen.rnmodule.ear;

import com.facebook.react.bridge.Promise;
import com.ugreen.rnmodule.ear.model.LanguagePackDetailParams;
import com.ugreen.rnmodule.ear.model.StartDownloadParams;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1701p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f29607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UGRNAiBridge f29608b;
    public final /* synthetic */ StartDownloadParams c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LanguagePackDetailParams f29609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Promise f29610e;

    public /* synthetic */ C1701p(String str, UGRNAiBridge uGRNAiBridge, StartDownloadParams startDownloadParams, LanguagePackDetailParams languagePackDetailParams, Promise promise) {
        this.f29607a = str;
        this.f29608b = uGRNAiBridge;
        this.c = startDownloadParams;
        this.f29609d = languagePackDetailParams;
        this.f29610e = promise;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return UGRNAiBridge.startDownload$lambda$7(this.f29607a, this.f29608b, this.c, this.f29609d, this.f29610e, (String) obj);
    }
}
