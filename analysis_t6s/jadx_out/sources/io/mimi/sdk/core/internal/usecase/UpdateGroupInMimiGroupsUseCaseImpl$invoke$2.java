package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.controller.group.GroupDoesNotExistException;
import io.mimi.sdk.core.model.group.MimiGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u000426\u0010\u0005\u001a2\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u00040\u0000H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Function1;", "LOa/a;", "", "Lio/mimi/sdk/core/model/group/MimiGroup;", "Lkotlin/m;", "doUpdate", "<anonymous>", "(Lkotlin/jvm/functions/Function1;)V"}, k = 3, mv = {1, 8, 0})
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.UpdateGroupInMimiGroupsUseCaseImpl$invoke$2", f = "UpdateGroupInMimiGroupsUseCase.kt", l = {}, m = "invokeSuspend")
final class UpdateGroupInMimiGroupsUseCaseImpl$invoke$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MimiGroup $group;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateGroupInMimiGroupsUseCaseImpl$invoke$2(MimiGroup mimiGroup, Continuation<? super UpdateGroupInMimiGroupsUseCaseImpl$invoke$2> continuation) {
        super(2, continuation);
        this.$group = mimiGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        UpdateGroupInMimiGroupsUseCaseImpl$invoke$2 updateGroupInMimiGroupsUseCaseImpl$invoke$2 = new UpdateGroupInMimiGroupsUseCaseImpl$invoke$2(this.$group, continuation);
        updateGroupInMimiGroupsUseCaseImpl$invoke$2.L$0 = obj;
        return updateGroupInMimiGroupsUseCaseImpl$invoke$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        Function1 function1 = (Function1) this.L$0;
        final MimiGroup mimiGroup = this.$group;
        function1.invoke(new Function1() { // from class: io.mimi.sdk.core.internal.usecase.UpdateGroupInMimiGroupsUseCaseImpl$invoke$2.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Oa.a invoke(Oa.a it) throws GroupDoesNotExistException {
                kotlin.jvm.internal.h.g(it, "it");
                Object obj2 = it.f3916a;
                Iterator it2 = ((List) obj2).iterator();
                int i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    MimiGroup mimiGroup2 = (MimiGroup) it2.next();
                    if (kotlin.jvm.internal.h.b(mimiGroup2.getId(), mimiGroup2.getId())) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    throw new GroupDoesNotExistException(mimiGroup.getId());
                }
                ArrayList arrayListG1 = kotlin.collections.s.g1((Collection) obj2);
                arrayListG1.set(i3, mimiGroup);
                return new Oa.a(kotlin.collections.s.e1(arrayListG1));
            }
        });
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Function1 function1, Continuation<? super kotlin.m> continuation) {
        return ((UpdateGroupInMimiGroupsUseCaseImpl$invoke$2) create(function1, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
