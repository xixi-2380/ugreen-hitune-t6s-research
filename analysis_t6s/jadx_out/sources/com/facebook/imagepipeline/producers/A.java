package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A extends AbstractC1080d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f20076b;
    public final RealtimeSinceBootClock c;

    public A(int i3) {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
        this.f20076b = Executors.newFixedThreadPool(3);
        this.c = realtimeSinceBootClock;
        this.f20075a = i3;
    }

    public final HttpURLConnection a(Uri uri, int i3) throws IOException {
        URL url;
        String str;
        Uri uri2 = B2.b.f201a;
        if (uri == null) {
            url = null;
        } else {
            try {
                url = new URL(uri.toString());
            } catch (MalformedURLException e10) {
                throw new RuntimeException(e10);
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f20075a);
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode >= 200 && responseCode < 300) {
            return httpURLConnection;
        }
        if (responseCode != 307 && responseCode != 308) {
            switch (responseCode) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    httpURLConnection.disconnect();
                    throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
            }
        }
        String headerField = httpURLConnection.getHeaderField("Location");
        httpURLConnection.disconnect();
        Uri uri3 = headerField != null ? Uri.parse(headerField) : null;
        String scheme = uri.getScheme();
        if (i3 > 0 && uri3 != null && !p242t2.g.f(uri3.getScheme(), scheme)) {
            return a(uri3, i3 - 1);
        }
        if (i3 == 0) {
            String string = uri.toString();
            Locale.getDefault();
            str = "URL " + string + " follows too many redirects";
        } else {
            str = String.format(Locale.getDefault(), "URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode));
        }
        throw new IOException(str);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public final AbstractC1100y createFetchState(InterfaceC1088l interfaceC1088l, V v3) {
        return new C1101z(interfaceC1088l, v3);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public final void fetch(AbstractC1100y abstractC1100y, S s10) {
        C1101z c1101z = (C1101z) abstractC1100y;
        c1101z.f20214f = this.c.now();
        Q q3 = (Q) s10;
        Future<?> futureSubmit = this.f20076b.submit(new H4.j(5, this, c1101z, q3));
        ((C1081e) c1101z.f20211b).a(new R2.c(1, futureSubmit, q3));
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public final Map getExtraMap(AbstractC1100y abstractC1100y, int i3) {
        C1101z c1101z = (C1101z) abstractC1100y;
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(c1101z.f20215g - c1101z.f20214f));
        map.put("fetch_time", Long.toString(c1101z.f20216h - c1101z.f20215g));
        map.put("total_time", Long.toString(c1101z.f20216h - c1101z.f20214f));
        map.put("image_size", Integer.toString(i3));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1080d
    public final void onFetchCompletion(AbstractC1100y abstractC1100y, int i3) {
        ((C1101z) abstractC1100y).f20216h = this.c.now();
    }
}
