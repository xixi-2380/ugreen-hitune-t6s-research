package io.mimi.sdk.profile.repository;

import io.mimi.sdk.core.internal.processing.recommendation.detection.C1834b;
import io.mimi.sdk.profile.usecase.r;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProfilePreferencesStoreImpl f31934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f31935b;

    public b(ProfilePreferencesStoreImpl profilePreferencesStoreImpl) {
        r rVar = new r();
        this.f31934a = profilePreferencesStoreImpl;
        this.f31935b = new E(new ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$3(this, null), new C1834b(new C2114y0(rVar.a(), new ProfilePreferenceRepositoryImpl$isMimiUserOnboarded$1(this, null)), this, 12));
    }
}
