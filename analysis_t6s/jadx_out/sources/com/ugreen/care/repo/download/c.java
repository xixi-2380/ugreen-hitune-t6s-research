package com.ugreen.care.repo.download;

import com.google.android.exoplayer2.P;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27518a = d.b(new E9.a(12));

    public final void a(String requestId, String url, String fileDir, String fileName, P p3) {
        b bVar = (b) this.f27518a.getValue();
        bVar.getClass();
        h.g(requestId, "requestId");
        h.g(url, "url");
        h.g(fileDir, "fileDir");
        h.g(fileName, "fileName");
        e eVarC = D.c(G2.a.H(L.f35055b, D.e()));
        bVar.f27517a = eVarC;
        D.A(eVarC, null, null, new CommonDownloadManager$startDownload$1(bVar, p3, requestId, url, fileDir, fileName, true, null), 3);
    }
}
