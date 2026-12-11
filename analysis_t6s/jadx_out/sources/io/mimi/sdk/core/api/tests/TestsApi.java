package io.mimi.sdk.core.api.tests;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.quick.qt.analytics.pro.az;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.tests.HearingTest;
import io.mimi.sdk.core.model.tests.response.MimiLatestTestResultsResponse;
import io.mimi.sdk.core.model.tests.response.PagedMimiTestResultResponses;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.m;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J/\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0001\u0010\t\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\b\b\u0001\u0010\t\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006H§@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0001\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0014\u001a\u00020\u0012H§@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u00062\b\b\u0001\u0010\u0018\u001a\u00020\u00022\b\b\u0001\u0010\u0019\u001a\u00020\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0001\u0010\u001b\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00062\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010!\u001a\u00020\u00022\b\b\u0001\u0010\"\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00062\b\b\u0001\u0010'\u001a\u00020&H§@ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestsApi;", "", "", "embed", "Lio/mimi/sdk/core/model/tests/HearingTest;", "hearingTest", "Lretrofit2/Response;", "submit", "(Ljava/lang/String;Lio/mimi/sdk/core/model/tests/HearingTest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "load", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", RequestParameters.SUBRESOURCE_DELETE, "Lio/mimi/sdk/core/model/tests/response/MimiLatestTestResultsResponse;", "latestTestResults", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testType", "", "page", "limit", "Lio/mimi/sdk/core/model/tests/response/PagedMimiTestResultResponses;", "testResults", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectionType", "device", az.x, "version", "", "Lio/mimi/sdk/core/model/headphones/Headphone;", "headphones", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "headphoneModel", "hostType", "hostModel", "Lio/mimi/sdk/core/api/tests/TestTypeConfigurationDto;", "testTypeConfiguration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/tests/TestAudiogramRequestBody;", "audiogram", "Lio/mimi/sdk/core/api/tests/TestAudiogramResponseDto;", "submitAudiogram", "(Lio/mimi/sdk/core/api/tests/TestAudiogramRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface TestsApi {
    @DELETE("tests/{id}")
    Object delete(@Path("id") String str, Continuation<? super Response<m>> continuation);

    @GET("headphones")
    Object headphones(@Query("connectionType") String str, @Query("device") String str2, @Query(az.x) String str3, @Query("version") String str4, Continuation<? super Response<List<Headphone>>> continuation);

    @GET("tests/results/latest/v2")
    Object latestTestResults(Continuation<? super Response<MimiLatestTestResultsResponse>> continuation);

    @GET("tests/{id}")
    Object load(@Path("id") String str, Continuation<? super Response<HearingTest>> continuation);

    @POST("tests")
    Object submit(@Query("embed") String str, @Body HearingTest hearingTest, Continuation<? super Response<HearingTest>> continuation);

    @POST("audiograms")
    Object submitAudiogram(@Body TestAudiogramRequestBody testAudiogramRequestBody, Continuation<? super Response<TestAudiogramResponseDto>> continuation);

    @GET("tests/results/v2")
    Object testResults(@Query("testType") String str, @Query("page") int i3, @Query("limit") int i10, Continuation<? super Response<PagedMimiTestResultResponses>> continuation);

    @GET("test-type-configuration")
    Object testTypeConfiguration(@Query("headphoneModel") String str, @Query("hostType") String str2, @Query("hostModel") String str3, Continuation<? super Response<TestTypeConfigurationDto>> continuation);
}
