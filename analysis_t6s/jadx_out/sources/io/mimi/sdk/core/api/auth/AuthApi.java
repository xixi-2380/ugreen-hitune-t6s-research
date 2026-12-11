package io.mimi.sdk.core.api.auth;

import io.mimi.sdk.core.model.auth.AuthToken;
import io.mimi.sdk.core.model.auth.DeviceAuthorizationRequest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.m;
import retrofit2.Response;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0014\b\u0001\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\bJ/\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0014\b\u0001\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lio/mimi/sdk/core/api/auth/AuthApi;", "", "", "", "formFields", "Lretrofit2/Response;", "Lio/mimi/sdk/core/model/auth/AuthToken;", "token", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", "resetPassword", "queryFields", "Lio/mimi/sdk/core/model/auth/DeviceAuthorizationRequest;", "deviceAuthorization", "deviceApproval", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface AuthApi {
    @GET("oauth2/device_approval")
    Object deviceApproval(@QueryMap Map<String, String> map, Continuation<? super Response<m>> continuation);

    @GET("oauth2/device_authorization")
    Object deviceAuthorization(@QueryMap Map<String, String> map, Continuation<? super Response<DeviceAuthorizationRequest>> continuation);

    @FormUrlEncoded
    @POST("auth/reset-password")
    Object resetPassword(@FieldMap Map<String, String> map, Continuation<? super Response<m>> continuation);

    @FormUrlEncoded
    @POST(AuthApiClientKt.TOKEN_PATH)
    Object token(@FieldMap Map<String, String> map, Continuation<? super Response<AuthToken>> continuation);
}
