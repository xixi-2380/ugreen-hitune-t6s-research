package io.mimi.sdk.core.internal.usecase;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1847i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.user.b f31598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31599b;

    public C1847i(io.mimi.sdk.core.internal.user.b repository) {
        kotlin.jvm.internal.h.g(repository, "repository");
        this.f31598a = repository;
        this.f31599b = p095h3.d.B(this);
    }

    public final Object a(ContinuationImpl continuationImpl) {
        Object objD = this.f31598a.a().d(this.f31599b, new AuthenticationLogoutUseCaseImpl$invoke$2(this, null), continuationImpl);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.m.f33901a;
    }
}
