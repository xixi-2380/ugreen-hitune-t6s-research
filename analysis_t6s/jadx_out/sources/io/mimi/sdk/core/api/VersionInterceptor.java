package io.mimi.sdk.core.api;

import Qa.b;
import io.mimi.sdk.core.api.auth.AuthApiClientKt;
import io.mimi.sdk.core.j;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlin.text.x;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011*\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/api/VersionInterceptor;", "Lokhttp3/Interceptor;", "", "version", "<init>", "(Ljava/lang/String;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Ljava/lang/String;", "Lokhttp3/Request;", "expiredRequest", "Lokhttp3/Request;", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/core/api/VersionInterceptor;)Ljava/lang/Object;", "log", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VersionInterceptor implements Interceptor {
    static final /* synthetic */ y[] $$delegatedProperties = {k.f33897a.h(new PropertyReference1Impl(VersionInterceptor.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};
    private Request expiredRequest;
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public VersionInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final b getLog() {
        e eVar = b.f4319b;
        return e.y(this, $$delegatedProperties[0]);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        h.g(chain, "chain");
        Request request = this.expiredRequest;
        if (request != null) {
            return chain.proceed(request);
        }
        if (!x.m0(chain.request().url().encodedPath(), AuthApiClientKt.TOKEN_PATH, false)) {
            return chain.proceed(chain.request());
        }
        Request requestBuild = chain.request().newBuilder().addHeader(VersionInterceptorKt.SERVICEABILITY_VERSION_HEADER, j.f31636b).build();
        Response responseProceed = chain.proceed(requestBuild);
        if (responseProceed.code() == 410) {
            this.expiredRequest = requestBuild;
            return responseProceed;
        }
        String strHeader$default = Response.header$default(responseProceed, "mimi-core-android-deprecated-until-version", null, 2, null);
        if (strHeader$default != null) {
            b.e("Will expire " + strHeader$default + '.', getLog());
        }
        return responseProceed;
    }

    public VersionInterceptor(String version) {
        h.g(version, "version");
        this.version = version;
        e eVar = b.f4319b;
    }

    public /* synthetic */ VersionInterceptor(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "13.0.0" : str);
    }
}
