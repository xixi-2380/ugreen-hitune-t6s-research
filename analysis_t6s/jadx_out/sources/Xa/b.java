package Xa;

import io.mimi.sdk.core.internal.api.resolution.fetch.NoApiBaseUrlException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import okhttp3.HttpUrl;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f5763d = {k.f33897a.h(new PropertyReference1Impl(b.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ya.a f5764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.api.resolution.cache.b f5765b;
    public final d c;

    public b(Ya.a aVar, io.mimi.sdk.core.internal.api.resolution.cache.b bVar, d timeProvider) {
        h.g(timeProvider, "timeProvider");
        this.f5764a = aVar;
        this.f5765b = bVar;
        this.c = timeProvider;
        e eVar = Qa.b.f4319b;
    }

    public final HttpUrl a() throws NoApiBaseUrlException {
        String strF;
        e eVar = Qa.b.f4319b;
        y[] yVarArr = f5763d;
        e.t(e.y(this, yVarArr[0]).f4320a, 2, "getApiBaseUrl() - start", null);
        io.mimi.sdk.core.internal.api.resolution.cache.b bVar = this.f5765b;
        io.mimi.sdk.core.internal.api.resolution.cache.d dVar = bVar.f31366a;
        io.mimi.sdk.core.internal.api.resolution.cache.a aVar = (io.mimi.sdk.core.internal.api.resolution.cache.a) dVar.getItem();
        if (aVar != null) {
            bVar.f31367b.getClass();
            if (System.currentTimeMillis() >= aVar.f31365b) {
                dVar.setItem(null);
            }
        }
        io.mimi.sdk.core.internal.api.resolution.cache.a aVar2 = (io.mimi.sdk.core.internal.api.resolution.cache.a) dVar.getItem();
        Object obj = aVar2 != null ? aVar2.f31364a : null;
        e eVar2 = Qa.b.f4319b;
        Qa.b bVarY = e.y(bVar, io.mimi.sdk.core.internal.api.resolution.cache.b.c[0]);
        StringBuilder sb2 = new StringBuilder("Cached item: ");
        if (obj == null || (strF = androidx.media3.common.d.f(obj, "Hit: ")) == null) {
            strF = "Miss";
        }
        sb2.append(strF);
        sb2.append(", on ");
        sb2.append(Thread.currentThread().getId());
        e.t(bVarY.f4320a, 2, sb2.toString(), null);
        HttpUrl httpUrl = (HttpUrl) obj;
        if (httpUrl != null) {
            return httpUrl;
        }
        Ya.a aVar3 = this.f5764a;
        try {
            c cVarResolve = aVar3.f6374a.resolve();
            e.t(e.y(aVar3, Ya.a.f6373b[0]).f4320a, 2, "Returning Base URL: " + cVarResolve, null);
            HttpUrl httpUrl2 = cVarResolve.f5766a;
            this.c.getClass();
            dVar.setItem(new io.mimi.sdk.core.internal.api.resolution.cache.a(httpUrl2, kotlin.time.a.c(cVarResolve.f5767b) + System.currentTimeMillis()));
            HttpUrl httpUrl3 = cVarResolve.f5766a;
            e.t(e.y(this, yVarArr[0]).f4320a, 2, "getBaseUrl() - returning: " + httpUrl3, null);
            return httpUrl3;
        } catch (Exception e10) {
            throw new NoApiBaseUrlException("Unable to fetch API Base URL: " + e10.getMessage(), e10);
        }
    }
}
