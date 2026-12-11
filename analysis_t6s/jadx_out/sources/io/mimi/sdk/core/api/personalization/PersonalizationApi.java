package io.mimi.sdk.core.api.personalization;

import io.mimi.sdk.core.api.personalization.updownpreset.UpDownPresetDto;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0016\b\u0001\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\bJ/\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0016\b\u0001\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lio/mimi/sdk/core/api/personalization/PersonalizationApi;", "", "load", "Lretrofit2/Response;", "Lio/mimi/sdk/core/api/personalization/PersonalizationDto;", "options", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUpDownPreset", "Lio/mimi/sdk/core/api/personalization/updownpreset/UpDownPresetDto;", "visualization", "Lio/mimi/sdk/core/api/personalization/PersonalizationVisualizationDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PersonalizationApi {
    @GET("personalization")
    Object load(@QueryMap Map<String, String> map, Continuation<? super Response<PersonalizationDto>> continuation);

    @GET("personalization/bundles/updown")
    Object loadUpDownPreset(@QueryMap Map<String, String> map, Continuation<? super Response<UpDownPresetDto>> continuation);

    @GET("personalization/visualization")
    Object visualization(Continuation<? super Response<PersonalizationVisualizationDto>> continuation);
}
