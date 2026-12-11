package io.mimi.sdk.core.api.resolution;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/core/api/resolution/ResolutionApi;", "", "resolve", "Lretrofit2/Call;", "Lio/mimi/sdk/core/api/resolution/ResolutionDto;", TmpConstant.KEY_CLIENT_ID, "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ResolutionApi {
    @GET(az.f24072z)
    Call<ResolutionDto> resolve(@Query(TmpConstant.KEY_CLIENT_ID) String clientId);
}
