package io.mimi.sdk.core.api;

import Qa.b;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.ak;
import com.squareup.moshi.z;
import io.mimi.sdk.core.api.auth.AuthApiClientKt;
import io.mimi.sdk.core.api.users.UsersApiClientKt;
import io.mimi.sdk.core.j;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.auth.AuthGrantType;
import io.mimi.sdk.core.model.auth.AuthScope;
import io.mimi.sdk.core.model.auth.AuthToken;
import io.mimi.sdk.core.securestore.Tokens;
import io.mimi.sdk.core.securestore.g;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import kotlin.text.x;
import kotlinx.coroutines.D;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p031c5.e;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u00020\u0012*\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b*\u0010(J!\u00100\u001a\u0004\u0018\u00010-2\u0006\u0010,\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b.\u0010/J!\u00104\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b2\u00103R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00105R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00106R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00105R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00105R\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R?\u0010>\u001a&\u0012\f\u0012\n 9*\u0004\u0018\u00010-0- 9*\u0012\u0012\f\u0012\n 9*\u0004\u0018\u00010-0-\u0018\u000108088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b@\u0010A*\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lio/mimi/sdk/core/api/AuthInterceptor;", "Lokhttp3/Interceptor;", "Lkotlin/Function0;", "Lokhttp3/HttpUrl;", "tokenUrl", "Lio/mimi/sdk/core/api/ClientCredentials;", "clientCredentials", "Lio/mimi/sdk/core/model/MimiUser;", "userProfileSupplier", "Lio/mimi/sdk/core/securestore/Tokens;", "tokenSupplier", "Lkotlin/Function1;", "Lkotlin/m;", "tokenWriter", "Lcom/squareup/moshi/z;", "moshi", "<init>", "(Ldc/a;Lio/mimi/sdk/core/api/ClientCredentials;Ldc/a;Ldc/a;Lkotlin/jvm/functions/Function1;Lcom/squareup/moshi/z;)V", "Lokhttp3/Request;", "request", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "refreshAndProceed", "(Lokhttp3/Request;Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", "noAuthRequired", "(Lokhttp3/Request;)Z", TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ, "authenticateAndProceed", "refreshAndPersistToken", "(Lokhttp3/Interceptor$Chain;)V", "", "newHeader", "headerValue", "addNewHeader", "(Lokhttp3/Request;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "addVersionHeader$libcore_release", "(Lokhttp3/Request;)Lokhttp3/Request;", "addVersionHeader", "addAuthToken$libcore_release", "addAuthToken", "refreshToken", "Lio/mimi/sdk/core/model/auth/AuthToken;", "refreshAuthToken$libcore_release", "(Ljava/lang/String;Lokhttp3/Interceptor$Chain;)Lio/mimi/sdk/core/model/auth/AuthToken;", "refreshAuthToken", ak.f23986n, "reauthenticateAnonymousUser$libcore_release", "(Lio/mimi/sdk/core/model/MimiUser;Lokhttp3/Interceptor$Chain;)Lio/mimi/sdk/core/model/auth/AuthToken;", "reauthenticateAnonymousUser", "Ldc/a;", "Lio/mimi/sdk/core/api/ClientCredentials;", "Lkotlin/jvm/functions/Function1;", "Lcom/squareup/moshi/k;", "kotlin.jvm.PlatformType", "authTokenAdapter$delegate", "Lkotlin/Lazy;", "getAuthTokenAdapter", "()Lcom/squareup/moshi/k;", "authTokenAdapter", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/core/api/AuthInterceptor;)Ljava/lang/Object;", "log", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AuthInterceptor implements Interceptor {
    static final /* synthetic */ y[] $$delegatedProperties = {k.f33897a.h(new PropertyReference1Impl(AuthInterceptor.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: authTokenAdapter$delegate, reason: from kotlin metadata */
    private final Lazy authTokenAdapter;
    private final ClientCredentials clientCredentials;
    private final a tokenSupplier;
    private final a tokenUrl;
    private final Function1 tokenWriter;
    private final a userProfileSupplier;

    public AuthInterceptor(a tokenUrl, ClientCredentials clientCredentials, a userProfileSupplier, a tokenSupplier, Function1 tokenWriter, final z moshi) {
        h.g(tokenUrl, "tokenUrl");
        h.g(clientCredentials, "clientCredentials");
        h.g(userProfileSupplier, "userProfileSupplier");
        h.g(tokenSupplier, "tokenSupplier");
        h.g(tokenWriter, "tokenWriter");
        h.g(moshi, "moshi");
        this.tokenUrl = tokenUrl;
        this.clientCredentials = clientCredentials;
        this.userProfileSupplier = userProfileSupplier;
        this.tokenSupplier = tokenSupplier;
        this.tokenWriter = tokenWriter;
        e eVar = b.f4319b;
        this.authTokenAdapter = d.b(new a() { // from class: io.mimi.sdk.core.api.AuthInterceptor$authTokenAdapter$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final com.squareup.moshi.k invoke() {
                return moshi.a(AuthToken.class);
            }
        });
    }

    private final Request addNewHeader(Request request, String str, String str2) {
        return request.newBuilder().headers(request.headers()).addHeader(str, str2).build();
    }

    private final Response authenticateAndProceed(Request req, Interceptor.Chain chain) {
        return chain.proceed(addAuthToken$libcore_release(req));
    }

    private final com.squareup.moshi.k getAuthTokenAdapter() {
        return (com.squareup.moshi.k) this.authTokenAdapter.getValue();
    }

    private final b getLog() {
        e eVar = b.f4319b;
        return e.y(this, $$delegatedProperties[0]);
    }

    private final boolean noAuthRequired(Request request) {
        if (h.b(request.method(), "POST")) {
            String strEncodedPath = request.url().encodedPath();
            if (x.m0(strEncodedPath, AuthApiClientKt.TOKEN_PATH, false) || x.m0(strEncodedPath, UsersApiClientKt.USERS_PATH, false)) {
                return true;
            }
        }
        return false;
    }

    private final void refreshAndPersistToken(Interceptor.Chain chain) throws Throwable {
        Object objF;
        String refreshToken$libcore_release;
        Tokens tokens = (Tokens) this.tokenSupplier.invoke();
        Tokens tokensA = null;
        if (tokens == null || (refreshToken$libcore_release = tokens.getRefreshToken$libcore_release()) == null) {
            objF = null;
        } else {
            try {
                objF = refreshAuthToken$libcore_release(refreshToken$libcore_release, chain);
            } catch (Exception e10) {
                e.t(getLog().f4320a, 5, "Failed to get auth token.", e10);
                objF = null;
            }
        }
        MimiUser mimiUser = (MimiUser) this.userProfileSupplier.invoke();
        if (mimiUser != null && objF == null && mimiUser.getAnonymous()) {
            objF = D.F(EmptyCoroutineContext.INSTANCE, new AuthInterceptor$refreshAndPersistToken$1$1(this, mimiUser, chain, null));
        }
        Function1 function1 = this.tokenWriter;
        AuthToken authToken = (AuthToken) objF;
        if (authToken != null) {
            Tokens.Companion.getClass();
            tokensA = g.a(authToken);
        }
        function1.invoke(tokensA);
    }

    private final Response refreshAndProceed(Request request, Interceptor.Chain chain) {
        Response responseAuthenticateAndProceed;
        synchronized (k.f33897a.b(AuthInterceptor.class)) {
            responseAuthenticateAndProceed = authenticateAndProceed(request, chain);
            if (responseAuthenticateAndProceed.code() == 401) {
                responseAuthenticateAndProceed.close();
                refreshAndPersistToken(chain);
                responseAuthenticateAndProceed = authenticateAndProceed(request, chain);
            }
        }
        return responseAuthenticateAndProceed;
    }

    public final Request addAuthToken$libcore_release(Request request) {
        String accessToken$libcore_release;
        Request requestAddNewHeader;
        h.g(request, "request");
        Tokens tokens = (Tokens) this.tokenSupplier.invoke();
        return (tokens == null || (accessToken$libcore_release = tokens.getAccessToken$libcore_release()) == null || (requestAddNewHeader = addNewHeader(request, "Authorization", "Bearer ".concat(accessToken$libcore_release))) == null) ? request : requestAddNewHeader;
    }

    public final Request addVersionHeader$libcore_release(Request request) {
        h.g(request, "request");
        return addNewHeader(request, VersionInterceptorKt.SERVICEABILITY_VERSION_HEADER, j.f31636b);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        h.g(chain, "chain");
        Request request = chain.request();
        Request requestAddVersionHeader$libcore_release = addVersionHeader$libcore_release(request);
        if (noAuthRequired(requestAddVersionHeader$libcore_release)) {
            return chain.proceed(request);
        }
        Response responseAuthenticateAndProceed = authenticateAndProceed(requestAddVersionHeader$libcore_release, chain);
        if (responseAuthenticateAndProceed.code() != 401) {
            return responseAuthenticateAndProceed;
        }
        responseAuthenticateAndProceed.close();
        return refreshAndProceed(requestAddVersionHeader$libcore_release, chain);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AuthToken reauthenticateAnonymousUser$libcore_release(MimiUser user, Interceptor.Chain chain) throws IOException {
        h.g(user, "user");
        h.g(chain, "chain");
        Response responseProceed = chain.proceed(new Request.Builder().url((HttpUrl) this.tokenUrl.invoke()).addHeader(VersionInterceptorKt.SERVICEABILITY_VERSION_HEADER, j.f31636b).post(new FormBody.Builder(null, 1, 0 == true ? 1 : 0).add("client_id", this.clientCredentials.getId()).add("client_secret", this.clientCredentials.getSecret()).add("grant_type", AuthGrantType.PASSWORD.getType()).add("username", user.getAnonymousId()).add("scope", AuthScope.EMAIL.getScope()).add("password", "anonymous").build()).build());
        ResponseBody responseBodyBody = responseProceed.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (!responseProceed.getIsSuccessful() || strString == null) {
            return null;
        }
        com.squareup.moshi.k authTokenAdapter = getAuthTokenAdapter();
        h.f(authTokenAdapter, "authTokenAdapter");
        return (AuthToken) authTokenAdapter.b(strString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AuthToken refreshAuthToken$libcore_release(String refreshToken, Interceptor.Chain chain) throws IOException {
        h.g(refreshToken, "refreshToken");
        h.g(chain, "chain");
        Response responseProceed = chain.proceed(new Request.Builder().url((HttpUrl) this.tokenUrl.invoke()).addHeader(VersionInterceptorKt.SERVICEABILITY_VERSION_HEADER, j.f31636b).post(new FormBody.Builder(null, 1, 0 == true ? 1 : 0).add("client_id", this.clientCredentials.getId()).add("client_secret", this.clientCredentials.getSecret()).add("grant_type", AuthGrantType.REFRESH_TOKEN.getType()).add("refresh_token", refreshToken).build()).build());
        ResponseBody responseBodyBody = responseProceed.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (!responseProceed.getIsSuccessful() || strString == null) {
            return null;
        }
        com.squareup.moshi.k authTokenAdapter = getAuthTokenAdapter();
        h.f(authTokenAdapter, "authTokenAdapter");
        return (AuthToken) authTokenAdapter.b(strString);
    }
}
