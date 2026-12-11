package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.internal.usecase.w;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements io.mimi.sdk.common.observable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f31540a;

    public d(J j) {
        this.f31540a = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.common.observable.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Oa.a aVar, Continuation continuation) {
        LoadLatestTestResultsOnUserLoginScenario$apply$2$emit$1 loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1;
        d dVar;
        if (continuation instanceof LoadLatestTestResultsOnUserLoginScenario$apply$2$emit$1) {
            loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1 = (LoadLatestTestResultsOnUserLoginScenario$apply$2$emit$1) continuation;
            int i3 = loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1 = new LoadLatestTestResultsOnUserLoginScenario$apply$2$emit$1(this, continuation);
            }
        } else {
            loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1 = new LoadLatestTestResultsOnUserLoginScenario$apply$2$emit$1(this, continuation);
        }
        Object obj = loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            J j = this.f31540a;
            if (p095h3.d.G(aVar, (MimiUser) j.f30881d) || p095h3.d.H(aVar, (MimiUser) j.f30881d)) {
                w wVar = (w) j.c;
                loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.L$0 = this;
                loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.L$1 = aVar;
                loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.label = 1;
                if (wVar.a(loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            dVar = this;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (Oa.a) loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.L$1;
            dVar = (d) loadLatestTestResultsOnUserLoginScenario$apply$2$emit$1.L$0;
            kotlin.f.b(obj);
        }
        dVar.f31540a.f30881d = (MimiUser) aVar.f3916a;
        return m.f33901a;
    }
}
