package com.ugreen.care.repo.languagepack;

import com.ugreen.common.l;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.ugreen.download.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w9.b f27524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f27525b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2122k f27527e;

    public c(w9.b bVar, e eVar, String str, int i3, C2122k c2122k) {
        this.f27524a = bVar;
        this.f27525b = eVar;
        this.c = str;
        this.f27526d = i3;
        this.f27527e = c2122k;
    }

    @Override // com.ugreen.download.f
    public final void a(String str) {
        e eVar = this.f27525b;
        eVar.f27533f.set(true);
        boolean z10 = l.f27667a;
        w9.b bVar = this.f27524a;
        D0.c.B("Download paused: ", bVar.f38209b, "LanguagePackDownload");
        kotlinx.coroutines.internal.e eVar2 = eVar.f27531d;
        if (eVar2 != null) {
            D.A(eVar2, null, null, new LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadPause$1(eVar, bVar, null), 3);
        }
        C2122k c2122k = this.f27527e;
        if (c2122k.w()) {
            c2122k.p(b.c, Boolean.FALSE);
        }
    }

    @Override // com.ugreen.download.f
    public final void b(String key, Throwable throwable) {
        h.g(key, "key");
        h.g(throwable, "throwable");
        e eVar = this.f27525b;
        kotlinx.coroutines.internal.e eVar2 = eVar.f27531d;
        if (eVar2 != null) {
            Zc.e eVar3 = L.f35054a;
            D.A(eVar2, m.f35302a, null, new LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadError$1(eVar, this.c, this.f27524a, throwable, null), 2);
        }
        C2122k c2122k = this.f27527e;
        if (c2122k.w()) {
            c2122k.p(b.f27521b, Boolean.FALSE);
        }
    }

    @Override // com.ugreen.download.f
    public final void c(long j, String key, String path) {
        h.g(key, "key");
        h.g(path, "path");
    }

    @Override // com.ugreen.download.f
    public final void d(String key, String filePath, String expectedMd5, String actualMd5) {
        h.g(key, "key");
        h.g(filePath, "filePath");
        h.g(expectedMd5, "expectedMd5");
        h.g(actualMd5, "actualMd5");
    }

    @Override // com.ugreen.download.f
    public final void e(String key) {
        h.g(key, "key");
        boolean z10 = l.f27667a;
        D0.c.B("Prepare download: ", this.f27524a.f38209b, "LanguagePackDownload");
    }

    @Override // com.ugreen.download.f
    public final void f(long j, String key, String path) {
        h.g(key, "key");
        h.g(path, "path");
        e eVar = this.f27525b;
        kotlinx.coroutines.internal.e eVar2 = eVar.f27531d;
        if (eVar2 != null) {
            Zc.e eVar3 = L.f35054a;
            D.A(eVar2, m.f35302a, null, new LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onDownLoadSuccess$1(eVar, this.c, this.f27524a, path, null), 2);
        }
        C2122k c2122k = this.f27527e;
        if (c2122k.w()) {
            c2122k.p(b.f27522d, Boolean.TRUE);
        }
    }

    @Override // com.ugreen.download.f
    public final void g(long j, long j2, int i3, String key) {
        h.g(key, "key");
        e eVar = this.f27525b;
        kotlinx.coroutines.internal.e eVar2 = eVar.f27531d;
        if (eVar2 != null) {
            D.A(eVar2, null, null, new LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$1(eVar, this.f27524a, j, null), 3);
        }
        kotlinx.coroutines.internal.e eVar3 = eVar.f27531d;
        if (eVar3 != null) {
            Zc.e eVar4 = L.f35054a;
            D.A(eVar3, m.f35302a, null, new LanguagePackageDownloadManager$downloadFile$2$downloadListener$1$onUpdate$2(eVar, this.c, this.f27524a, i3, null), 2);
        }
        kotlinx.coroutines.internal.e eVar5 = eVar.f27531d;
        if (eVar5 != null) {
            D.A(eVar5, null, null, new LanguagePackageDownloadManager$updateOverallProgress$1(eVar, this.c, this.f27526d, null), 3);
        }
    }
}
