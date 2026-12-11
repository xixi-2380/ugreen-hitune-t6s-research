package io.mimi.sdk.core.internal.scenario;

import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.group.MimiGroup;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u000426\u0010\u0005\u001a2\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00040\u0000H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "", "Lio/mimi/sdk/core/model/group/MimiGroup;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.scenario.UpdateGroupsOnUserChangeScenario$apply$2$1", f = "UpdateGroupsOnUserChangeScenario.kt", l = {}, m = "invokeSuspend")
final class UpdateGroupsOnUserChangeScenario$apply$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiUser $userValue;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateGroupsOnUserChangeScenario$apply$2$1(k kVar, MimiUser mimiUser, Continuation<? super UpdateGroupsOnUserChangeScenario$apply$2$1> continuation) {
        super(2, continuation);
        this.this$0 = kVar;
        this.$userValue = mimiUser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        UpdateGroupsOnUserChangeScenario$apply$2$1 updateGroupsOnUserChangeScenario$apply$2$1 = new UpdateGroupsOnUserChangeScenario$apply$2$1(this.this$0, this.$userValue, continuation);
        updateGroupsOnUserChangeScenario$apply$2$1.L$0 = obj;
        return updateGroupsOnUserChangeScenario$apply$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Function1 function1 = (Function1) this.L$0;
        final k kVar = this.this$0;
        final MimiUser mimiUser = this.$userValue;
        function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.scenario.UpdateGroupsOnUserChangeScenario$apply$2$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a groupState) {
                kotlin.jvm.internal.h.g(groupState, "groupState");
                Iterable<MimiGroup> iterable = (Iterable) groupState.f3916a;
                k kVar2 = kVar;
                MimiUser mimiUser2 = mimiUser;
                ArrayList arrayList = new ArrayList(u.h0(iterable));
                for (MimiGroup mimiGroup : iterable) {
                    kVar2.getClass();
                    arrayList.add(MimiGroup.copy$default(mimiGroup, null, k.a(mimiGroup.getMembers(), mimiUser2), k.a(mimiGroup.getInactiveMembers(), mimiUser2), 1, null));
                }
                return Oa.a.a(groupState, arrayList, null, 2);
            }
        });
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super m> continuation) {
        return ((UpdateGroupsOnUserChangeScenario$apply$2$1) create(function1, continuation)).invokeSuspend(m.f33901a);
    }
}
