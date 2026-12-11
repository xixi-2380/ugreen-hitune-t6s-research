package com.ugreen.care.repo.download;

import androidx.media3.common.d;
import com.tencent.mars.xlog.Log;
import com.ugreen.care.domain.repo.i;
import com.ugreen.common.l;
import com.ugreen.download.f;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.e;
import kotlinx.coroutines.internal.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f27515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f27516b;
    public final /* synthetic */ String c;

    public a(b bVar, i iVar, String str) {
        this.f27515a = bVar;
        this.f27516b = iVar;
        this.c = str;
    }

    @Override // com.ugreen.download.f
    public final void a(String str) {
        boolean z10 = l.f27667a;
        Log.i("CommonDownloadManager", "Download paused: ".concat(str));
    }

    @Override // com.ugreen.download.f
    public final void b(String key, Throwable throwable) {
        h.g(key, "key");
        h.g(throwable, "throwable");
        boolean z10 = l.f27667a;
        Log.e("CommonDownloadManager", "onDownLoadError " + key + " " + throwable.getMessage());
        e eVar = this.f27515a.f27517a;
        if (eVar != null) {
            Zc.e eVar2 = L.f35054a;
            D.A(eVar, m.f35302a, null, new CommonDownloadManager$startDownload$1$downloadListener$1$onDownLoadError$1(this.f27516b, key, throwable, null), 2);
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
        Log.i("CommonDownloadManager", "Prepare download: ".concat(key));
        e eVar = this.f27515a.f27517a;
        if (eVar != null) {
            Zc.e eVar2 = L.f35054a;
            D.A(eVar, m.f35302a, null, new CommonDownloadManager$startDownload$1$downloadListener$1$onDownLoadPrepare$1(this.f27516b, key, null), 2);
        }
    }

    @Override // com.ugreen.download.f
    public final void f(long j, String key, String path) {
        h.g(key, "key");
        h.g(path, "path");
        boolean z10 = l.f27667a;
        StringBuilder sbO = d.o("onDownLoadSuccess ", key, " ", path, " ");
        sbO.append(j);
        Log.i("CommonDownloadManager", sbO.toString());
        e eVar = this.f27515a.f27517a;
        if (eVar != null) {
            Zc.e eVar2 = L.f35054a;
            D.A(eVar, m.f35302a, null, new CommonDownloadManager$startDownload$1$downloadListener$1$onDownLoadSuccess$1(this.f27516b, key, path, j, null), 2);
        }
    }

    @Override // com.ugreen.download.f
    public final void g(long j, long j2, int i3, String key) {
        h.g(key, "key");
        boolean z10 = l.f27667a;
        Log.i("CommonDownloadManager", "onUpdate ".concat(key));
        e eVar = this.f27515a.f27517a;
        if (eVar != null) {
            Zc.e eVar2 = L.f35054a;
            D.A(eVar, m.f35302a, null, new CommonDownloadManager$startDownload$1$downloadListener$1$onUpdate$1(this.f27516b, this.c, i3, j, j2, null), 2);
        }
    }
}
