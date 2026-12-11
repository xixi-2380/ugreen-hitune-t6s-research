package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.users.UsersApiClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UsersApiClient f31558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f31559b;

    public B(UsersApiClient usersApiClient, w loadLatestTestResultsUseCase) {
        kotlin.jvm.internal.h.g(usersApiClient, "usersApiClient");
        kotlin.jvm.internal.h.g(loadLatestTestResultsUseCase, "loadLatestTestResultsUseCase");
        this.f31558a = usersApiClient;
        this.f31559b = loadLatestTestResultsUseCase;
        p095h3.d.B(this);
    }
}
