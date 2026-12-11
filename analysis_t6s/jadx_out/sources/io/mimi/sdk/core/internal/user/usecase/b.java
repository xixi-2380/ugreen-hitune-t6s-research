package io.mimi.sdk.core.internal.user.usecase;

import io.mimi.sdk.core.api.config.RemoteConfigApiClient;
import io.mimi.sdk.core.api.config.RemoteConfigurationDto;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteConfigApiClient f31634a;

    public b(RemoteConfigApiClient remoteConfigApiClient) {
        h.g(remoteConfigApiClient, "remoteConfigApiClient");
        this.f31634a = remoteConfigApiClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) throws Exception {
        LoadUserAccountPortalUrlUseCaseImpl$invoke$1 loadUserAccountPortalUrlUseCaseImpl$invoke$1;
        if (continuationImpl instanceof LoadUserAccountPortalUrlUseCaseImpl$invoke$1) {
            loadUserAccountPortalUrlUseCaseImpl$invoke$1 = (LoadUserAccountPortalUrlUseCaseImpl$invoke$1) continuationImpl;
            int i3 = loadUserAccountPortalUrlUseCaseImpl$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadUserAccountPortalUrlUseCaseImpl$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadUserAccountPortalUrlUseCaseImpl$invoke$1 = new LoadUserAccountPortalUrlUseCaseImpl$invoke$1(this, continuationImpl);
            }
        } else {
            loadUserAccountPortalUrlUseCaseImpl$invoke$1 = new LoadUserAccountPortalUrlUseCaseImpl$invoke$1(this, continuationImpl);
        }
        Object objFetchRemoteConfig = loadUserAccountPortalUrlUseCaseImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadUserAccountPortalUrlUseCaseImpl$invoke$1.label;
        if (i10 == 0) {
            f.b(objFetchRemoteConfig);
            loadUserAccountPortalUrlUseCaseImpl$invoke$1.label = 1;
            objFetchRemoteConfig = this.f31634a.fetchRemoteConfig(loadUserAccountPortalUrlUseCaseImpl$invoke$1);
            if (objFetchRemoteConfig == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objFetchRemoteConfig);
        }
        return ((RemoteConfigurationDto) objFetchRemoteConfig).getFeatures().getAccountPortal().getUrl();
    }
}
