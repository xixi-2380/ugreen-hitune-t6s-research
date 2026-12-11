package io.mimi.sdk.core.api.users;

import com.quick.qt.analytics.pro.ak;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.m;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\nH§@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\rH§@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0010H§@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/api/users/UsersApi;", "", "Lio/mimi/sdk/core/api/users/CreateUserRequestBody;", ak.f23986n, "Lretrofit2/Response;", "Lio/mimi/sdk/core/model/MimiUser;", "createUser", "(Lio/mimi/sdk/core/api/users/CreateUserRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/users/UpdateUserRequestBody;", "updateUser", "(Lio/mimi/sdk/core/api/users/UpdateUserRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/users/EmailPasswordRequestBody;", "mergeUser", "(Lio/mimi/sdk/core/api/users/EmailPasswordRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/users/SignUpRequestBody;", "elevateUser", "(Lio/mimi/sdk/core/api/users/SignUpRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", "revokeHearingAssessmentConsent", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface UsersApi {
    @POST(UsersApiClientKt.USERS_PATH)
    Object createUser(@Body CreateUserRequestBody createUserRequestBody, Continuation<? super Response<MimiUser>> continuation);

    @POST("users/me/elevate")
    Object elevateUser(@Body SignUpRequestBody signUpRequestBody, Continuation<? super Response<MimiUser>> continuation);

    @GET("users/me")
    Object getUserProfile(Continuation<? super Response<MimiUser>> continuation);

    @POST("users/me/merge")
    Object mergeUser(@Body EmailPasswordRequestBody emailPasswordRequestBody, Continuation<? super Response<MimiUser>> continuation);

    @DELETE("users/me/consents/hearing-assessment")
    Object revokeHearingAssessmentConsent(Continuation<? super Response<m>> continuation);

    @PATCH("users/me/update")
    Object updateUser(@Body UpdateUserRequestBody updateUserRequestBody, Continuation<? super Response<MimiUser>> continuation);
}
