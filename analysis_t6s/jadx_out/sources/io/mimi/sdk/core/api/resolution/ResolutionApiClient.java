package io.mimi.sdk.core.api.resolution;

import Qa.b;
import Xa.c;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.HelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.y;
import p031c5.e;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f*\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lio/mimi/sdk/core/api/resolution/ResolutionApiClient;", "", "", TmpConstant.KEY_CLIENT_ID, "Lio/mimi/sdk/core/api/resolution/ResolutionApi;", "resolutionApi", "<init>", "(Ljava/lang/String;Lio/mimi/sdk/core/api/resolution/ResolutionApi;)V", "LXa/c;", "resolve", "()LXa/c;", "Ljava/lang/String;", "Lio/mimi/sdk/core/api/resolution/ResolutionApi;", "LQa/b;", "getLog", "()LQa/b;", "getLog$delegate", "(Lio/mimi/sdk/core/api/resolution/ResolutionApiClient;)Ljava/lang/Object;", "log", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResolutionApiClient {
    static final /* synthetic */ y[] $$delegatedProperties = {k.f33897a.h(new PropertyReference1Impl(ResolutionApiClient.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};
    private final String clientId;
    private final ResolutionApi resolutionApi;

    public ResolutionApiClient(String clientId, ResolutionApi resolutionApi) {
        h.g(clientId, "clientId");
        h.g(resolutionApi, "resolutionApi");
        this.clientId = clientId;
        this.resolutionApi = resolutionApi;
        e eVar = b.f4319b;
    }

    public final b getLog() {
        e eVar = b.f4319b;
        return e.y(this, $$delegatedProperties[0]);
    }

    public final c resolve() {
        try {
            Response<ResolutionDto> responseExecute = this.resolutionApi.resolve(this.clientId).execute();
            h.f(responseExecute, "resolutionApi.resolve(clientId).execute()");
            if (!responseExecute.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(responseExecute);
            }
            ResolutionDto resolutionDtoBody = responseExecute.body();
            if (resolutionDtoBody != null) {
                return ResolutionApiClientKt.toModel(resolutionDtoBody);
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }
}
