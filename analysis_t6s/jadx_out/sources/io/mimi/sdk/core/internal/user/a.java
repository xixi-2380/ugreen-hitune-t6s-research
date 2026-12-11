package io.mimi.sdk.core.internal.user;

import Sa.f;
import io.mimi.sdk.common.observable.c;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.auth.AuthApiClient;
import io.mimi.sdk.core.api.config.RemoteConfigApiClient;
import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.internal.usecase.A;
import io.mimi.sdk.core.internal.usecase.B;
import io.mimi.sdk.core.internal.usecase.C1842d;
import io.mimi.sdk.core.internal.usecase.C1847i;
import io.mimi.sdk.core.internal.usecase.C1849k;
import io.mimi.sdk.core.internal.usecase.E;
import io.mimi.sdk.core.internal.usecase.H;
import io.mimi.sdk.core.internal.usecase.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f31623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f31624b;
    public final io.mimi.sdk.core.internal.user.usecase.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.utlis.f f31625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1849k f31626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1842d f31627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1847i f31628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f31629h;

    public a(UsersApiClient usersApiClient, AuthApiClient authApiClient, RemoteConfigApiClient remoteConfigApiClient, b userRepository, w loadLatestTestResultsUseCase) {
        h.g(usersApiClient, "usersApiClient");
        h.g(authApiClient, "authApiClient");
        h.g(remoteConfigApiClient, "remoteConfigApiClient");
        h.g(userRepository, "userRepository");
        h.g(loadLatestTestResultsUseCase, "loadLatestTestResultsUseCase");
        new E(usersApiClient, userRepository);
        H h10 = new H(usersApiClient, userRepository);
        A a2 = new A(usersApiClient, userRepository);
        io.mimi.sdk.core.internal.user.usecase.a aVar = new io.mimi.sdk.core.internal.user.usecase.a(new io.mimi.sdk.core.internal.user.usecase.b(remoteConfigApiClient), userRepository);
        com.ugreen.unisdk.h6magic.utlis.f fVar = new com.ugreen.unisdk.h6magic.utlis.f(authApiClient);
        C1849k c1849k = new C1849k(authApiClient, usersApiClient, userRepository);
        C1842d c1842d = new C1842d(authApiClient, userRepository);
        C1847i c1847i = new C1847i(userRepository);
        new B(usersApiClient, loadLatestTestResultsUseCase);
        this.f31623a = h10;
        this.f31624b = a2;
        this.c = aVar;
        this.f31625d = fVar;
        this.f31626e = c1849k;
        this.f31627f = c1842d;
        this.f31628g = c1847i;
        this.f31629h = userRepository.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(String str, Continuation continuation) throws MimiCoreException.Generic {
        C1842d c1842d = this.f31627f;
        if (((Oa.a) c1842d.f31585b.a().f31322a.getValue()).f3916a == null) {
            throw new MimiCoreException.Generic("No active authentication session", null, 2, 0 == true ? 1 : 0);
        }
        Object objDeviceApproval = c1842d.f31584a.deviceApproval(str, continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        m mVar = m.f33901a;
        if (objDeviceApproval != coroutineSingletons) {
            objDeviceApproval = mVar;
        }
        return objDeviceApproval == coroutineSingletons ? objDeviceApproval : mVar;
    }

    public final Object b(ContinuationImpl continuationImpl) {
        Object objA = this.f31628g.a(continuationImpl);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : m.f33901a;
    }
}
