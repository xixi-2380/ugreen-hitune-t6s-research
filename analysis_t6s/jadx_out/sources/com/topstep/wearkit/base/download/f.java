package com.topstep.wearkit.base.download;

import F8.j;
import Nb.p;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.net.HttpURLConnection, java.net.URLConnection] */
    @Override // com.topstep.wearkit.base.download.c
    public final void a(p pVar, File file, String str) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            try {
                try {
                    URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                    h.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    ?? r11 = (HttpURLConnection) uRLConnectionOpenConnection;
                    ref$ObjectRef.element = r11;
                    r11.setConnectTimeout((int) 30000);
                    pVar.setCancellable(new j(1, ref$ObjectRef));
                    ((HttpURLConnection) ref$ObjectRef.element).setRequestProperty("Accept-Encoding", "identity");
                    InputStream input = ((HttpURLConnection) ref$ObjectRef.element).getInputStream();
                    try {
                        h.f(input, "input");
                        c.b(pVar, input, file, ((HttpURLConnection) ref$ObjectRef.element).getContentLengthLong());
                        input.close();
                        HttpURLConnection httpURLConnection = (HttpURLConnection) ref$ObjectRef.element;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            R5.a.k(input, th);
                            throw th2;
                        }
                    }
                } catch (Exception e10) {
                    pVar.tryOnError(new FileDownloadException(0, null, e10, 3, null));
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) ref$ObjectRef.element;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                }
            } catch (Exception e11) {
                Ne.d.f3853a.m(e11);
            }
        } catch (Throwable th3) {
            try {
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) ref$ObjectRef.element;
                if (httpURLConnection3 == null) {
                    throw th3;
                }
                httpURLConnection3.disconnect();
                throw th3;
            } catch (Exception e12) {
                Ne.d.f3853a.m(e12);
                throw th3;
            }
        }
    }
}
