package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.auth.AuthApiClient;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1842d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AuthApiClient f31584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.user.b f31585b;

    public C1842d(AuthApiClient apiClient, io.mimi.sdk.core.internal.user.b repository) {
        kotlin.jvm.internal.h.g(apiClient, "apiClient");
        kotlin.jvm.internal.h.g(repository, "repository");
        this.f31584a = apiClient;
        this.f31585b = repository;
    }
}
