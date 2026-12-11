package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.api.users.UsersApiClient;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1848j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AuthApiClient f31600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UsersApiClient f31601b;
    public final io.mimi.sdk.core.internal.user.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31602d;

    public C1848j(AuthApiClient authApiClient, UsersApiClient usersApiClient, io.mimi.sdk.core.internal.user.b repository) {
        kotlin.jvm.internal.h.g(authApiClient, "authApiClient");
        kotlin.jvm.internal.h.g(usersApiClient, "usersApiClient");
        kotlin.jvm.internal.h.g(repository, "repository");
        this.f31600a = authApiClient;
        this.f31601b = usersApiClient;
        this.c = repository;
        this.f31602d = p095h3.d.B(this);
    }
}
