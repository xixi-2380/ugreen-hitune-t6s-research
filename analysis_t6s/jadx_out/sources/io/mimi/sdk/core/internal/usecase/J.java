package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.group.GroupApiClient;
import io.mimi.sdk.core.api.group.MimiGroupDto;
import io.mimi.sdk.core.api.group.MimiGroupMemberDto;
import io.mimi.sdk.core.api.group.MimiGroupMemberTypeDto;
import io.mimi.sdk.core.model.group.MimiGroup;
import io.mimi.sdk.core.model.group.MimiGroupMember;
import io.mimi.sdk.core.model.group.MimiGroupMemberType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GroupApiClient f31579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.group.b f31580b;
    public final com.ugreen.unisdk.h6magic.custom.ota.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31581d;

    public J(GroupApiClient apiClient, io.mimi.sdk.core.internal.group.b repository, com.ugreen.unisdk.h6magic.custom.ota.e eVar) {
        kotlin.jvm.internal.h.g(apiClient, "apiClient");
        kotlin.jvm.internal.h.g(repository, "repository");
        this.f31579a = apiClient;
        this.f31580b = repository;
        this.c = eVar;
        this.f31581d = p095h3.d.B(this);
    }

    public final Object a(ContinuationImpl continuationImpl) {
        Object objA = io.mimi.sdk.core.internal.update.b.a(this.f31580b.b(), new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.UpdateGroupsUseCaseImpl$invoke$2

            /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.UpdateGroupsUseCaseImpl$invoke$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "", "Lio/mimi/sdk/core/model/group/MimiGroup;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @Wb.c(c = "io.mimi.sdk.core.internal.usecase.UpdateGroupsUseCaseImpl$invoke$2$1", f = "UpdateGroupsUseCase.kt", l = {26}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ J this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(J j, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = j;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Exception {
                    MimiGroupMemberType mimiGroupMemberType;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 == 0) {
                        kotlin.f.b(obj);
                        GroupApiClient groupApiClient = this.this$0.f31579a;
                        this.label = 1;
                        obj = groupApiClient.getGroups(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.f.b(obj);
                    }
                    Iterable<MimiGroupDto> iterable = (Iterable) obj;
                    J j = this.this$0;
                    ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(iterable));
                    for (MimiGroupDto mimiGroupDto : iterable) {
                        com.ugreen.unisdk.h6magic.custom.ota.e eVar = j.c;
                        eVar.getClass();
                        kotlin.jvm.internal.h.g(mimiGroupDto, "mimiGroupDto");
                        String id2 = mimiGroupDto.getId();
                        List<MimiGroupMemberDto> members = mimiGroupDto.getMembers();
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(members));
                        for (MimiGroupMemberDto mimiGroupMemberDto : members) {
                            com.ugreen.unisdk.h6magic.utlis.f fVar = (com.ugreen.unisdk.h6magic.utlis.f) eVar.f29885b;
                            fVar.getClass();
                            kotlin.jvm.internal.h.g(mimiGroupMemberDto, "mimiGroupMemberDto");
                            String id3 = mimiGroupMemberDto.getId();
                            String name = mimiGroupMemberDto.getName();
                            Integer yearOfBirth = mimiGroupMemberDto.getYearOfBirth();
                            b3.s sVar = (b3.s) fVar.f29946b;
                            MimiGroupMemberTypeDto input = mimiGroupMemberDto.getType$libcore_release();
                            sVar.getClass();
                            kotlin.jvm.internal.h.g(input, "input");
                            int i10 = p103hb.e.f30831a[input.ordinal()];
                            if (i10 == 1) {
                                mimiGroupMemberType = MimiGroupMemberType.ALIAS_USER;
                            } else {
                                if (i10 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                mimiGroupMemberType = MimiGroupMemberType.MIMI_USER;
                            }
                            arrayList2.add(new MimiGroupMember(id3, mimiGroupMemberType, name, yearOfBirth));
                        }
                        arrayList.add(new MimiGroup(id2, arrayList2, null, 4, null));
                    }
                    return arrayList;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super List<MimiGroup>> continuation) {
                    return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
                }
            }

            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.update.a invoke() {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                final J j = this.this$0;
                return new io.mimi.sdk.core.internal.update.a(this.this$0.f31581d, anonymousClass1, new Function2() { // from class: io.mimi.sdk.core.internal.usecase.UpdateGroupsUseCaseImpl$invoke$2.2
                    {
                        super(2);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.collections.EmptyList] */
                    /* JADX WARN: Type inference failed for: r3v5 */
                    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
                    @Override // kotlin.jvm.functions.Function2
                    public final List<MimiGroup> invoke(List<MimiGroup> localGroups, List<MimiGroup> remoteGroups) {
                        Object next;
                        ?? arrayList;
                        List<MimiGroupMember> inactiveMembers;
                        kotlin.jvm.internal.h.g(localGroups, "localGroups");
                        kotlin.jvm.internal.h.g(remoteGroups, "remoteGroups");
                        j.getClass();
                        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(remoteGroups));
                        for (MimiGroup mimiGroup : remoteGroups) {
                            Iterator it = localGroups.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!kotlin.jvm.internal.h.b(((MimiGroup) next).getId(), mimiGroup.getId()));
                            MimiGroup mimiGroup2 = (MimiGroup) next;
                            List<MimiGroupMember> members = mimiGroup.getMembers();
                            ArrayList arrayList3 = new ArrayList(kotlin.collections.u.h0(members));
                            Iterator it2 = members.iterator();
                            while (it2.hasNext()) {
                                arrayList3.add(((MimiGroupMember) it2.next()).getId());
                            }
                            if (mimiGroup2 == null || (inactiveMembers = mimiGroup2.getInactiveMembers()) == null) {
                                arrayList = EmptyList.INSTANCE;
                            } else {
                                arrayList = new ArrayList();
                                for (Object obj : inactiveMembers) {
                                    if (arrayList3.contains(((MimiGroupMember) obj).getId())) {
                                        arrayList.add(obj);
                                    }
                                }
                            }
                            arrayList2.add(MimiGroup.copy$default(mimiGroup, null, null, arrayList, 3, null));
                        }
                        return arrayList2;
                    }
                });
            }
        }, continuationImpl);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.m.f33901a;
    }
}
