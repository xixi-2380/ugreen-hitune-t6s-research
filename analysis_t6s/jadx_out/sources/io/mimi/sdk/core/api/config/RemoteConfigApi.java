package io.mimi.sdk.core.api.config;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/core/api/config/RemoteConfigApi;", "", "fetchRemoteConfig", "Lretrofit2/Response;", "Lio/mimi/sdk/core/api/config/RemoteConfigurationDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface RemoteConfigApi {
    @GET("remote-config")
    Object fetchRemoteConfig(Continuation<? super Response<RemoteConfigurationDto>> continuation);
}
