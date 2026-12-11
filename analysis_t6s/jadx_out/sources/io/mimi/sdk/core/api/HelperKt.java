package io.mimi.sdk.core.api;

import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.internal.core.a;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a/\u0010\u0004\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0002¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"T", "Lkotlin/Function0;", "Lretrofit2/Response;", "requestBlock", "performApiRequest", "(Ldc/a;)Ljava/lang/Object;", "response", "Lio/mimi/sdk/core/MimiCoreException;", "createApiResponseErrorException", "(Lretrofit2/Response;)Lio/mimi/sdk/core/MimiCoreException;", "", "OAUTH2_API_PATH_SEGMENT", "Ljava/lang/String;", "libcore_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HelperKt {
    public static final String OAUTH2_API_PATH_SEGMENT = "oauth2";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> MimiCoreException createApiResponseErrorException(Response<T> response) {
        if (response.code() != 410) {
            return response.raw().request().url().pathSegments().contains(OAUTH2_API_PATH_SEGMENT) ? new MimiCoreException.OAuth2Response(response) : new MimiCoreException.MimiErrorResponse(response);
        }
        a.f31368b.f31369a.getClass();
        return new MimiCoreException.MimiSDKExpiredException("Current SDK version is outdated. Please consider updating to the latest one.", null, 2, 0 == true ? 1 : 0);
    }

    public static final <T> T performApiRequest(p051dc.a requestBlock) throws Exception {
        h.g(requestBlock, "requestBlock");
        try {
            Response response = (Response) requestBlock.invoke();
            if (!response.isSuccessful()) {
                throw createApiResponseErrorException(response);
            }
            T t3 = (T) response.body();
            if (t3 != null) {
                return t3;
            }
            h.m();
            throw null;
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }
}
