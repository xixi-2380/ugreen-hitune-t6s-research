package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.group.GroupApiClient;
import io.mimi.sdk.core.api.group.GroupPersonalizationPresetResponseDto;
import io.mimi.sdk.core.api.group.GroupPersonalizationResponseDto;
import io.mimi.sdk.core.model.group.MimiGroup;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GroupApiClient f31612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p103hb.b f31613b;

    public u(GroupApiClient groupApiClient, p103hb.b bVar) {
        kotlin.jvm.internal.h.g(groupApiClient, "groupApiClient");
        this.f31612a = groupApiClient;
        this.f31613b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(MimiGroup mimiGroup, ContinuationImpl continuationImpl) throws Exception {
        LoadGroupPersonalizationUseCaseImpl$invoke$1 loadGroupPersonalizationUseCaseImpl$invoke$1;
        p103hb.b bVar;
        if (continuationImpl instanceof LoadGroupPersonalizationUseCaseImpl$invoke$1) {
            loadGroupPersonalizationUseCaseImpl$invoke$1 = (LoadGroupPersonalizationUseCaseImpl$invoke$1) continuationImpl;
            int i3 = loadGroupPersonalizationUseCaseImpl$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadGroupPersonalizationUseCaseImpl$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadGroupPersonalizationUseCaseImpl$invoke$1 = new LoadGroupPersonalizationUseCaseImpl$invoke$1(this, continuationImpl);
            }
        } else {
            loadGroupPersonalizationUseCaseImpl$invoke$1 = new LoadGroupPersonalizationUseCaseImpl$invoke$1(this, continuationImpl);
        }
        Object obj = loadGroupPersonalizationUseCaseImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadGroupPersonalizationUseCaseImpl$invoke$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            p103hb.b bVar2 = this.f31613b;
            loadGroupPersonalizationUseCaseImpl$invoke$1.L$0 = bVar2;
            loadGroupPersonalizationUseCaseImpl$invoke$1.label = 1;
            Object objFetchGroupPreset = this.f31612a.fetchGroupPreset(mimiGroup, null, loadGroupPersonalizationUseCaseImpl$invoke$1);
            if (objFetchGroupPreset == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objFetchGroupPreset;
            bVar = bVar2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (p103hb.b) loadGroupPersonalizationUseCaseImpl$invoke$1.L$0;
            kotlin.f.b(obj);
        }
        GroupPersonalizationResponseDto input = (GroupPersonalizationResponseDto) obj;
        bVar.getClass();
        kotlin.jvm.internal.h.g(input, "input");
        GroupPersonalizationPresetResponseDto input2 = input.getPreset();
        kotlin.jvm.internal.h.g(input2, "input");
        return new Personalization(new Personalization.PersonalizationPreset(input2.getPayload()));
    }
}
