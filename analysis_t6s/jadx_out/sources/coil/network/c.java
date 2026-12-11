package coil.network;

import android.graphics.Bitmap;
import coil.util.k;
import coil.util.q;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.h;
import kotlin.text.x;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Request f14337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f14338b;
    public final Date c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Date f14340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Date f14342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f14343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f14344i;
    public final String j;
    public final int k;

    public c(Request request, a aVar) {
        int i3;
        this.f14337a = request;
        this.f14338b = aVar;
        this.k = -1;
        if (aVar != null) {
            this.f14343h = aVar.c;
            this.f14344i = aVar.f14334d;
            Headers headers = aVar.f14336f;
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strName = headers.name(i10);
                if (x.n0(strName, "Date", true)) {
                    this.c = headers.getDate("Date");
                    this.f14339d = headers.value(i10);
                } else if (x.n0(strName, "Expires", true)) {
                    this.f14342g = headers.getDate("Expires");
                } else if (x.n0(strName, "Last-Modified", true)) {
                    this.f14340e = headers.getDate("Last-Modified");
                    this.f14341f = headers.value(i10);
                } else if (x.n0(strName, "ETag", true)) {
                    this.j = headers.value(i10);
                } else if (x.n0(strName, HttpHeaders.Names.AGE, true)) {
                    String strValue = headers.value(i10);
                    Bitmap.Config[] configArr = k.f14464a;
                    Long lX0 = x.x0(strValue);
                    if (lX0 != null) {
                        long jLongValue = lX0.longValue();
                        i3 = jLongValue > 2147483647L ? Integer.MAX_VALUE : jLongValue < 0 ? 0 : (int) jLongValue;
                    } else {
                        i3 = -1;
                    }
                    this.k = i3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, kotlin.Lazy] */
    public final d a() {
        long jMax;
        long millis;
        long time;
        Request request = this.f14337a;
        a aVar = this.f14338b;
        if (aVar == null) {
            return new d(request, null);
        }
        ?? r5 = aVar.f14332a;
        if (request.isHttps() && !aVar.f14335e) {
            return new d(request, null);
        }
        CacheControl cacheControl = (CacheControl) r5.getValue();
        if (request.cacheControl().noStore() || ((CacheControl) r5.getValue()).noStore() || h.b(aVar.f14336f.get("Vary"), WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD)) {
            return new d(request, null);
        }
        CacheControl cacheControl2 = request.cacheControl();
        if (!cacheControl2.noCache()) {
            String str = "If-Modified-Since";
            if (request.header("If-Modified-Since") == null && request.header("If-None-Match") == null) {
                long time2 = this.f14344i;
                Date date = this.c;
                if (date != null) {
                    jMax = Math.max(0L, time2 - date.getTime());
                    millis = 0;
                } else {
                    jMax = 0;
                    millis = 0;
                }
                int i3 = this.k;
                if (i3 != -1) {
                    jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i3));
                }
                long time3 = this.f14343h;
                long jLongValue = jMax + (time2 - time3) + (((Number) q.f14480a.invoke()).longValue() - time2);
                CacheControl cacheControl3 = (CacheControl) r5.getValue();
                int iMaxAgeSeconds = cacheControl3.maxAgeSeconds();
                Date date2 = this.f14340e;
                if (iMaxAgeSeconds != -1) {
                    time = TimeUnit.SECONDS.toMillis(cacheControl3.maxAgeSeconds());
                } else {
                    Date date3 = this.f14342g;
                    if (date3 != null) {
                        if (date != null) {
                            time2 = date.getTime();
                        }
                        time = date3.getTime() - time2;
                        if (time <= millis) {
                            time = millis;
                        }
                    } else if (date2 == null || request.url().query() != null) {
                        time = millis;
                    } else {
                        if (date != null) {
                            time3 = date.getTime();
                        }
                        long time4 = time3 - date2.getTime();
                        if (time4 > millis) {
                            time = time4 / ((long) 10);
                        } else {
                            time = millis;
                        }
                    }
                }
                if (cacheControl2.maxAgeSeconds() != -1) {
                    time = Math.min(time, TimeUnit.SECONDS.toMillis(cacheControl2.maxAgeSeconds()));
                }
                long millis2 = cacheControl2.minFreshSeconds() != -1 ? TimeUnit.SECONDS.toMillis(cacheControl2.minFreshSeconds()) : millis;
                if (!cacheControl.mustRevalidate() && cacheControl2.maxStaleSeconds() != -1) {
                    millis = TimeUnit.SECONDS.toMillis(cacheControl2.maxStaleSeconds());
                }
                if (!cacheControl.noCache() && jLongValue + millis2 < time + millis) {
                    return new d(null, aVar);
                }
                String str2 = this.j;
                if (str2 != null) {
                    str = "If-None-Match";
                } else if (date2 != null) {
                    str2 = this.f14341f;
                    h.d(str2);
                } else {
                    if (date == null) {
                        return new d(request, null);
                    }
                    str2 = this.f14339d;
                    h.d(str2);
                }
                return new d(request.newBuilder().addHeader(str, str2).build(), aVar);
            }
        }
        return new d(request, null);
    }
}
