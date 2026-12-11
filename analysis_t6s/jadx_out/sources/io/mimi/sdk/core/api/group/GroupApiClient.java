package io.mimi.sdk.core.api.group;

import Wb.c;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.HelperKt;
import io.mimi.sdk.core.model.group.MimiGroup;
import io.mimi.sdk.core.model.group.MimiGroupMember;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.m;
import p151lb.a;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ\u001b\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0086@ø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lio/mimi/sdk/core/api/group/GroupApiClient;", "", "Lio/mimi/sdk/core/api/group/GroupsApi;", "groupsApi", "<init>", "(Lio/mimi/sdk/core/api/group/GroupsApi;)V", "Lio/mimi/sdk/core/api/group/MimiGroupDto;", "createGroup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getGroups", "", "groupId", "getGroup", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", "deleteGroup", "name", "", "yearOfBirth", "Lio/mimi/sdk/core/api/group/MimiGroupMemberDto;", "addAliasUserGroupMember", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "addMimiUserGroupMember", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/model/group/MimiGroupMember;", "member", "deleteMemberFromGroup", "(Ljava/lang/String;Lio/mimi/sdk/core/model/group/MimiGroupMember;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/model/group/MimiGroup;", "group", "Llb/a;", "fitting", "Lio/mimi/sdk/core/api/group/GroupPersonalizationResponseDto;", "fetchGroupPreset", "(Lio/mimi/sdk/core/model/group/MimiGroup;Llb/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/group/GroupsApi;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GroupApiClient {
    private final GroupsApi groupsApi;

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$addAliasUserGroupMember$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {50}, m = "addAliasUserGroupMember")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.addAliasUserGroupMember(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$addMimiUserGroupMember$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {65}, m = "addMimiUserGroupMember")
    public static final class C18111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18111(Continuation<? super C18111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.addMimiUserGroupMember(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$createGroup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {22}, m = "createGroup")
    public static final class C18121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18121(Continuation<? super C18121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.createGroup(this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$deleteGroup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {40}, m = "deleteGroup")
    public static final class C18131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18131(Continuation<? super C18131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.deleteGroup(null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$deleteMemberFromGroup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {77}, m = "deleteMemberFromGroup")
    public static final class C18141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18141(Continuation<? super C18141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.deleteMemberFromGroup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$fetchGroupPreset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {86}, m = "fetchGroupPreset")
    public static final class C18151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18151(Continuation<? super C18151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.fetchGroupPreset(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$getGroup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {34}, m = "getGroup")
    public static final class C18161 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18161(Continuation<? super C18161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.getGroup(null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.group.GroupApiClient$getGroups$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.group.GroupApiClient", f = "GroupApiClient.kt", l = {28}, m = "getGroups")
    public static final class C18171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18171(Continuation<? super C18171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GroupApiClient.this.getGroups(this);
        }
    }

    public GroupApiClient(GroupsApi groupsApi) {
        h.g(groupsApi, "groupsApi");
        this.groupsApi = groupsApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object addAliasUserGroupMember(String str, String str2, int i3, Continuation<? super MimiGroupMemberDto> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAddGroupMember = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                f.b(objAddGroupMember);
                GroupsApi groupsApi = this.groupsApi;
                AddAliasUserGroupMemberRequestDto addAliasUserGroupMemberRequestDto = new AddAliasUserGroupMemberRequestDto(str2, i3, null, 4, null);
                anonymousClass1.label = 1;
                objAddGroupMember = groupsApi.addGroupMember(str, addAliasUserGroupMemberRequestDto, anonymousClass1);
                if (objAddGroupMember == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objAddGroupMember);
            }
            Response response = (Response) objAddGroupMember;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object addMimiUserGroupMember(String str, String str2, Continuation<? super MimiGroupMemberDto> continuation) throws Exception {
        C18111 c18111;
        if (continuation instanceof C18111) {
            c18111 = (C18111) continuation;
            int i3 = c18111.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18111.label = i3 - Integer.MIN_VALUE;
            } else {
                c18111 = new C18111(continuation);
            }
        } else {
            c18111 = new C18111(continuation);
        }
        Object objAddGroupMember = c18111.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18111.label;
        int i11 = 2;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            if (i10 == 0) {
                f.b(objAddGroupMember);
                GroupsApi groupsApi = this.groupsApi;
                AddMimiUserGroupMemberRequestDto addMimiUserGroupMemberRequestDto = new AddMimiUserGroupMemberRequestDto(str2, null, 2, null);
                c18111.label = 1;
                objAddGroupMember = groupsApi.addGroupMember(str, addMimiUserGroupMemberRequestDto, c18111);
                if (objAddGroupMember == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objAddGroupMember);
            }
            Response response = (Response) objAddGroupMember;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", th, i11, objArr == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object createGroup(Continuation<? super MimiGroupDto> continuation) throws Exception {
        C18121 c18121;
        if (continuation instanceof C18121) {
            c18121 = (C18121) continuation;
            int i3 = c18121.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18121.label = i3 - Integer.MIN_VALUE;
            } else {
                c18121 = new C18121(continuation);
            }
        } else {
            c18121 = new C18121(continuation);
        }
        Object objCreateGroup = c18121.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18121.label;
        try {
            if (i10 == 0) {
                f.b(objCreateGroup);
                GroupsApi groupsApi = this.groupsApi;
                c18121.label = 1;
                objCreateGroup = groupsApi.createGroup(c18121);
                if (objCreateGroup == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objCreateGroup);
            }
            Response response = (Response) objCreateGroup;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object deleteGroup(String str, Continuation<? super m> continuation) throws Exception {
        C18131 c18131;
        if (continuation instanceof C18131) {
            c18131 = (C18131) continuation;
            int i3 = c18131.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18131.label = i3 - Integer.MIN_VALUE;
            } else {
                c18131 = new C18131(continuation);
            }
        } else {
            c18131 = new C18131(continuation);
        }
        Object objDeleteGroup = c18131.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18131.label;
        try {
            if (i10 == 0) {
                f.b(objDeleteGroup);
                GroupsApi groupsApi = this.groupsApi;
                c18131.label = 1;
                objDeleteGroup = groupsApi.deleteGroup(str, c18131);
                if (objDeleteGroup == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objDeleteGroup);
            }
            Response response = (Response) objDeleteGroup;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            response.body();
            return m.f33901a;
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object deleteMemberFromGroup(String str, MimiGroupMember mimiGroupMember, Continuation<? super m> continuation) throws Exception {
        C18141 c18141;
        if (continuation instanceof C18141) {
            c18141 = (C18141) continuation;
            int i3 = c18141.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18141.label = i3 - Integer.MIN_VALUE;
            } else {
                c18141 = new C18141(continuation);
            }
        } else {
            c18141 = new C18141(continuation);
        }
        Object objDeleteGroupMember = c18141.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18141.label;
        try {
            if (i10 == 0) {
                f.b(objDeleteGroupMember);
                GroupsApi groupsApi = this.groupsApi;
                String anonymousId$libcore_release = mimiGroupMember.getAnonymousId$libcore_release();
                c18141.label = 1;
                objDeleteGroupMember = groupsApi.deleteGroupMember(str, anonymousId$libcore_release, c18141);
                if (objDeleteGroupMember == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objDeleteGroupMember);
            }
            Response response = (Response) objDeleteGroupMember;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            response.body();
            return m.f33901a;
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object fetchGroupPreset(MimiGroup mimiGroup, a aVar, Continuation<? super GroupPersonalizationResponseDto> continuation) throws Exception {
        C18151 c18151;
        if (continuation instanceof C18151) {
            c18151 = (C18151) continuation;
            int i3 = c18151.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18151.label = i3 - Integer.MIN_VALUE;
            } else {
                c18151 = new C18151(continuation);
            }
        } else {
            c18151 = new C18151(continuation);
        }
        C18151 c18152 = c18151;
        Object objFetchGroupPreset = c18152.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18152.label;
        try {
            if (i10 == 0) {
                f.b(objFetchGroupPreset);
                GroupsApi groupsApi = this.groupsApi;
                String id2 = mimiGroup.getId();
                List<MimiGroupMember> activeMembers = mimiGroup.getActiveMembers();
                ArrayList arrayList = new ArrayList(u.h0(activeMembers));
                Iterator<T> it = activeMembers.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MimiGroupMember) it.next()).getAnonymousId$libcore_release());
                }
                int i11 = aVar.f35674a;
                String str = aVar.f35675b;
                c18152.label = 1;
                objFetchGroupPreset = groupsApi.fetchGroupPreset(id2, arrayList, i11, str, c18152);
                if (objFetchGroupPreset == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objFetchGroupPreset);
            }
            Response response = (Response) objFetchGroupPreset;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object getGroup(String str, Continuation<? super MimiGroupDto> continuation) throws Exception {
        C18161 c18161;
        if (continuation instanceof C18161) {
            c18161 = (C18161) continuation;
            int i3 = c18161.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18161.label = i3 - Integer.MIN_VALUE;
            } else {
                c18161 = new C18161(continuation);
            }
        } else {
            c18161 = new C18161(continuation);
        }
        Object group = c18161.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18161.label;
        try {
            if (i10 == 0) {
                f.b(group);
                GroupsApi groupsApi = this.groupsApi;
                c18161.label = 1;
                group = groupsApi.getGroup(str, c18161);
                if (group == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(group);
            }
            Response response = (Response) group;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object getGroups(Continuation<? super List<MimiGroupDto>> continuation) throws Exception {
        C18171 c18171;
        if (continuation instanceof C18171) {
            c18171 = (C18171) continuation;
            int i3 = c18171.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18171.label = i3 - Integer.MIN_VALUE;
            } else {
                c18171 = new C18171(continuation);
            }
        } else {
            c18171 = new C18171(continuation);
        }
        Object groups = c18171.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18171.label;
        try {
            if (i10 == 0) {
                f.b(groups);
                GroupsApi groupsApi = this.groupsApi;
                c18171.label = 1;
                groups = groupsApi.getGroups(c18171);
                if (groups == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(groups);
            }
            Response response = (Response) groups;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return ((MimiGroupsResponseDto) objBody).getGroups();
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, 0 == true ? 1 : 0);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }
}
