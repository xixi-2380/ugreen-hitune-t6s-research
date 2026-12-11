package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.users.UsersApiClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UsersApiClient f31568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31569b;

    public E(UsersApiClient apiClient, io.mimi.sdk.core.internal.user.b repository) {
        kotlin.jvm.internal.h.g(apiClient, "apiClient");
        kotlin.jvm.internal.h.g(repository, "repository");
        this.f31568a = apiClient;
        this.f31569b = p095h3.d.B(this);
    }
}
