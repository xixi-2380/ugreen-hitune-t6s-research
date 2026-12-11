package io.mimi.sdk.core.internal.scenario;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements io.mimi.sdk.common.observable.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f31536a;

    public a(J j) {
        this.f31536a = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.mimi.sdk.common.observable.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Oa.a aVar, Continuation continuation) {
        ClearGroupsOnUserLogoutScenario$apply$2$emit$1 clearGroupsOnUserLogoutScenario$apply$2$emit$1;
        a aVar2;
        if (continuation instanceof ClearGroupsOnUserLogoutScenario$apply$2$emit$1) {
            clearGroupsOnUserLogoutScenario$apply$2$emit$1 = (ClearGroupsOnUserLogoutScenario$apply$2$emit$1) continuation;
            int i3 = clearGroupsOnUserLogoutScenario$apply$2$emit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                clearGroupsOnUserLogoutScenario$apply$2$emit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                clearGroupsOnUserLogoutScenario$apply$2$emit$1 = new ClearGroupsOnUserLogoutScenario$apply$2$emit$1(this, continuation);
            }
        } else {
            clearGroupsOnUserLogoutScenario$apply$2$emit$1 = new ClearGroupsOnUserLogoutScenario$apply$2$emit$1(this, continuation);
        }
        Object obj = clearGroupsOnUserLogoutScenario$apply$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = clearGroupsOnUserLogoutScenario$apply$2$emit$1.label;
        m mVar = m.f33901a;
        if (i10 == 0) {
            kotlin.f.b(obj);
            if (aVar.f3916a == null && kotlin.jvm.internal.h.b(aVar.f3917b, Oa.b.f3918a)) {
                J j = this.f31536a;
                io.mimi.sdk.common.observable.c cVarA = ((io.mimi.sdk.core.internal.group.b) j.c).a();
                String str = (String) j.f30881d;
                ClearGroupsOnUserLogoutScenario$apply$2$1 clearGroupsOnUserLogoutScenario$apply$2$1 = new ClearGroupsOnUserLogoutScenario$apply$2$1(null);
                clearGroupsOnUserLogoutScenario$apply$2$emit$1.L$0 = this;
                clearGroupsOnUserLogoutScenario$apply$2$emit$1.label = 1;
                if (cVarA.d(str, clearGroupsOnUserLogoutScenario$apply$2$1, clearGroupsOnUserLogoutScenario$apply$2$emit$1) != coroutineSingletons) {
                    aVar2 = this;
                }
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return mVar;
        }
        aVar2 = (a) clearGroupsOnUserLogoutScenario$apply$2$emit$1.L$0;
        kotlin.f.b(obj);
        io.mimi.sdk.common.observable.c cVarB = ((io.mimi.sdk.core.internal.group.b) aVar2.f31536a.c).b();
        String str2 = (String) aVar2.f31536a.f30881d;
        ClearGroupsOnUserLogoutScenario$apply$2$2 clearGroupsOnUserLogoutScenario$apply$2$2 = new ClearGroupsOnUserLogoutScenario$apply$2$2(null);
        clearGroupsOnUserLogoutScenario$apply$2$emit$1.L$0 = null;
        clearGroupsOnUserLogoutScenario$apply$2$emit$1.label = 2;
        return cVarB.d(str2, clearGroupsOnUserLogoutScenario$apply$2$2, clearGroupsOnUserLogoutScenario$apply$2$emit$1) == coroutineSingletons ? coroutineSingletons : mVar;
    }
}
