package com.ugreen.rnmodule.ear.controller;

import android.content.Context;
import com.ugreen.rnmodule.ear.model.LanguagePackDetailParams;
import com.ugreen.unisdk.ai.service.LanguagePackDownloadService;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements com.ugreen.care.domain.repo.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f29575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LanguagePackDetailParams f29576b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f29578e;

    public w(x xVar, LanguagePackDetailParams languagePackDetailParams, String str, String str2, Context context) {
        this.f29575a = xVar;
        this.f29576b = languagePackDetailParams;
        this.c = str;
        this.f29577d = str2;
        this.f29578e = context;
    }

    public final void a(String softwarePackageSerialNo) {
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        boolean z10 = LanguagePackDownloadService.f29875a;
        A6.a.n(this.f29578e);
        x xVar = this.f29575a;
        D1.e eVar = xVar.f29581d;
        eVar.getClass();
        ((ConcurrentHashMap) eVar.f801b).remove(softwarePackageSerialNo);
        ((ConcurrentHashMap) eVar.c).remove(softwarePackageSerialNo);
        ((ConcurrentHashMap) eVar.f802d).remove(softwarePackageSerialNo);
        xVar.f29582e.remove(softwarePackageSerialNo);
        xVar.f29583f.remove(softwarePackageSerialNo);
        x.d(this.f29575a, softwarePackageSerialNo, this.f29576b.getName(), 0, this.c, this.f29577d, p281x9.k.f38443e, "onDownloadCancelled");
    }

    public final void b(String softwarePackageSerialNo) {
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        boolean z10 = LanguagePackDownloadService.f29875a;
        A6.a.n(this.f29578e);
        x xVar = this.f29575a;
        D1.e eVar = xVar.f29581d;
        p281x9.k kVar = p281x9.k.f38441b;
        eVar.T(softwarePackageSerialNo, kVar);
        D1.e eVar2 = xVar.f29581d;
        eVar2.getClass();
        ((ConcurrentHashMap) eVar2.c).put(softwarePackageSerialNo, 100);
        xVar.f29582e.remove(softwarePackageSerialNo);
        xVar.f29583f.remove(softwarePackageSerialNo);
        x.d(this.f29575a, softwarePackageSerialNo, this.f29576b.getName(), 100, this.c, this.f29577d, kVar, "onDownloadCompleted");
    }

    public final void c(String softwarePackageSerialNo, Throwable error) {
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        kotlin.jvm.internal.h.g(error, "error");
        x xVar = this.f29575a;
        String str = "onDownloadFailed: " + softwarePackageSerialNo + ", error=" + error.getMessage();
        xVar.getClass();
        x.h(str);
        boolean z10 = LanguagePackDownloadService.f29875a;
        Context context = this.f29578e;
        A6.a.n(context);
        D1.e eVar = xVar.f29581d;
        p281x9.k kVar = p281x9.k.f38442d;
        eVar.T(softwarePackageSerialNo, kVar);
        xVar.f29582e.remove(softwarePackageSerialNo);
        xVar.f29583f.remove(softwarePackageSerialNo);
        x xVar2 = this.f29575a;
        String name = this.f29576b.getName();
        eVar.getClass();
        Integer num = (Integer) ((ConcurrentHashMap) eVar.c).get(softwarePackageSerialNo);
        x.d(xVar2, softwarePackageSerialNo, name, num != null ? num.intValue() : 0, this.c, this.f29577d, kVar, "onDownloadFailed");
        Zc.e eVar2 = L.f35054a;
        D.A(D.c(kotlinx.coroutines.internal.m.f35302a), null, null, new UGRNAiController$createDownloadListener$1$onDownloadFailed$1(xVar, context, softwarePackageSerialNo, null), 3);
    }

    public final void d(String softwarePackageSerialNo) {
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        boolean z10 = LanguagePackDownloadService.f29875a;
        A6.a.n(this.f29578e);
        x xVar = this.f29575a;
        D1.e eVar = xVar.f29581d;
        p281x9.k kVar = p281x9.k.f38444f;
        eVar.T(softwarePackageSerialNo, kVar);
        x xVar2 = this.f29575a;
        String name = this.f29576b.getName();
        D1.e eVar2 = xVar.f29581d;
        eVar2.getClass();
        Integer num = (Integer) ((ConcurrentHashMap) eVar2.c).get(softwarePackageSerialNo);
        x.d(xVar2, softwarePackageSerialNo, name, num != null ? num.intValue() : 0, this.c, this.f29577d, kVar, "onDownloadPaused");
    }

    public final void e(String softwarePackageSerialNo, String softwareSerialNo, Throwable error) {
        kotlin.jvm.internal.h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
        kotlin.jvm.internal.h.g(softwareSerialNo, "softwareSerialNo");
        kotlin.jvm.internal.h.g(error, "error");
        String str = "onSoftwareError: " + softwareSerialNo + ", error=" + error.getMessage();
        this.f29575a.getClass();
        x.h(str);
    }
}
