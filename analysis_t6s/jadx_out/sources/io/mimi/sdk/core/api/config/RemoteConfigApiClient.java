package io.mimi.sdk.core.api.config;

import Wb.c;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.HelperKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lio/mimi/sdk/core/api/config/RemoteConfigApiClient;", "", "remoteConfigApi", "Lio/mimi/sdk/core/api/config/RemoteConfigApi;", "(Lio/mimi/sdk/core/api/config/RemoteConfigApi;)V", "fetchRemoteConfig", "Lio/mimi/sdk/core/api/config/RemoteConfigurationDto;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RemoteConfigApiClient {
    private final RemoteConfigApi remoteConfigApi;

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.config.RemoteConfigApiClient$fetchRemoteConfig$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.config.RemoteConfigApiClient", f = "RemoteConfigApiClient.kt", l = {10}, m = "fetchRemoteConfig")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemoteConfigApiClient.this.fetchRemoteConfig(this);
        }
    }

    public RemoteConfigApiClient(RemoteConfigApi remoteConfigApi) {
        h.g(remoteConfigApi, "remoteConfigApi");
        this.remoteConfigApi = remoteConfigApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object fetchRemoteConfig(Continuation<? super RemoteConfigurationDto> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFetchRemoteConfig = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                f.b(objFetchRemoteConfig);
                RemoteConfigApi remoteConfigApi = this.remoteConfigApi;
                anonymousClass1.label = 1;
                objFetchRemoteConfig = remoteConfigApi.fetchRemoteConfig(anonymousClass1);
                if (objFetchRemoteConfig == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objFetchRemoteConfig);
            }
            Response response = (Response) objFetchRemoteConfig;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }
}
