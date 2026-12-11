package io.mimi.sdk.profile.usecase;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sa.f f32029a;

    public s(Sa.f userController) {
        kotlin.jvm.internal.h.g(userController, "userController");
        this.f32029a = userController;
    }

    public final Object a(int i3, Continuation continuation) {
        Object objF = io.mimi.sdk.profile.o.f(this.f32029a, new SubmitYearOfBirthUseCaseImpl$invoke$2(this, i3, null), (ContinuationImpl) continuation);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : kotlin.m.f33901a;
    }
}
