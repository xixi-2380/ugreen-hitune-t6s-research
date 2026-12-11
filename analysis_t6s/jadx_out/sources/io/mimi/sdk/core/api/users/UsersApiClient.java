package io.mimi.sdk.core.api.users;

import Wb.c;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.HelperKt;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.m;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lio/mimi/sdk/core/api/users/UsersApiClient;", "", "Lio/mimi/sdk/core/api/users/UsersApi;", "usersApi", "<init>", "(Lio/mimi/sdk/core/api/users/UsersApi;)V", "Lio/mimi/sdk/core/model/MimiUser;", "createAnonymousUser", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserProfile", "", "year", "submitYearOfBirth", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "nickname", "submitNickname", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "email", "password", "mergeAnonymousUser", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "name", "registerAnonymousUser", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", "revokeHearingAssessmentConsent", "Lio/mimi/sdk/core/api/users/UsersApi;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UsersApiClient {
    private final UsersApi usersApi;

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.users.UsersApiClient$createAnonymousUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.users.UsersApiClient", f = "UsersApiClient.kt", l = {19}, m = "createAnonymousUser")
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
            return UsersApiClient.this.createAnonymousUser(this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.users.UsersApiClient$getUserProfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.users.UsersApiClient", f = "UsersApiClient.kt", l = {25}, m = "getUserProfile")
    public static final class C18271 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18271(Continuation<? super C18271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsersApiClient.this.getUserProfile(this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.users.UsersApiClient$mergeAnonymousUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.users.UsersApiClient", f = "UsersApiClient.kt", l = {45}, m = "mergeAnonymousUser")
    public static final class C18281 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18281(Continuation<? super C18281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsersApiClient.this.mergeAnonymousUser(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.users.UsersApiClient$registerAnonymousUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.users.UsersApiClient", f = "UsersApiClient.kt", l = {53}, m = "registerAnonymousUser")
    public static final class C18291 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18291(Continuation<? super C18291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsersApiClient.this.registerAnonymousUser(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.users.UsersApiClient$revokeHearingAssessmentConsent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.users.UsersApiClient", f = "UsersApiClient.kt", l = {60}, m = "revokeHearingAssessmentConsent")
    public static final class C18301 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18301(Continuation<? super C18301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsersApiClient.this.revokeHearingAssessmentConsent(this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.users.UsersApiClient$submitNickname$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.users.UsersApiClient", f = "UsersApiClient.kt", l = {37}, m = "submitNickname")
    public static final class C18311 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18311(Continuation<? super C18311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsersApiClient.this.submitNickname(null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.users.UsersApiClient$submitYearOfBirth$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.users.UsersApiClient", f = "UsersApiClient.kt", l = {31}, m = "submitYearOfBirth")
    public static final class C18321 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18321(Continuation<? super C18321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsersApiClient.this.submitYearOfBirth(0, this);
        }
    }

    public UsersApiClient(UsersApi usersApi) {
        h.g(usersApi, "usersApi");
        this.usersApi = usersApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object createAnonymousUser(Continuation<? super MimiUser> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objCreateUser = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                f.b(objCreateUser);
                UsersApi usersApi = this.usersApi;
                CreateUserRequestBody createUserRequestBody = new CreateUserRequestBody(null, null, true, 3, null);
                anonymousClass1.label = 1;
                objCreateUser = usersApi.createUser(createUserRequestBody, anonymousClass1);
                if (objCreateUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objCreateUser);
            }
            Response response = (Response) objCreateUser;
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
    public final Object getUserProfile(Continuation<? super MimiUser> continuation) throws Exception {
        C18271 c18271;
        if (continuation instanceof C18271) {
            c18271 = (C18271) continuation;
            int i3 = c18271.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18271.label = i3 - Integer.MIN_VALUE;
            } else {
                c18271 = new C18271(continuation);
            }
        } else {
            c18271 = new C18271(continuation);
        }
        Object userProfile = c18271.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18271.label;
        try {
            if (i10 == 0) {
                f.b(userProfile);
                UsersApi usersApi = this.usersApi;
                c18271.label = 1;
                userProfile = usersApi.getUserProfile(c18271);
                if (userProfile == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(userProfile);
            }
            Response response = (Response) userProfile;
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
    public final Object mergeAnonymousUser(String str, String str2, Continuation<? super MimiUser> continuation) throws Exception {
        C18281 c18281;
        if (continuation instanceof C18281) {
            c18281 = (C18281) continuation;
            int i3 = c18281.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18281.label = i3 - Integer.MIN_VALUE;
            } else {
                c18281 = new C18281(continuation);
            }
        } else {
            c18281 = new C18281(continuation);
        }
        Object objMergeUser = c18281.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18281.label;
        try {
            if (i10 == 0) {
                f.b(objMergeUser);
                UsersApi usersApi = this.usersApi;
                EmailPasswordRequestBody emailPasswordRequestBody = new EmailPasswordRequestBody(str, str2);
                c18281.label = 1;
                objMergeUser = usersApi.mergeUser(emailPasswordRequestBody, c18281);
                if (objMergeUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objMergeUser);
            }
            Response response = (Response) objMergeUser;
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

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object registerAnonymousUser(String str, String str2, String str3, Continuation<? super MimiUser> continuation) throws Exception {
        C18291 c18291;
        if (continuation instanceof C18291) {
            c18291 = (C18291) continuation;
            int i3 = c18291.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18291.label = i3 - Integer.MIN_VALUE;
            } else {
                c18291 = new C18291(continuation);
            }
        } else {
            c18291 = new C18291(continuation);
        }
        Object objElevateUser = c18291.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18291.label;
        try {
            if (i10 == 0) {
                f.b(objElevateUser);
                UsersApi usersApi = this.usersApi;
                Boolean bool = Boolean.TRUE;
                SignUpRequestBody signUpRequestBody = new SignUpRequestBody(str, str2, str3, bool, bool, null, 32, null);
                c18291.label = 1;
                objElevateUser = usersApi.elevateUser(signUpRequestBody, c18291);
                if (objElevateUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objElevateUser);
            }
            Response response = (Response) objElevateUser;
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
    public final Object revokeHearingAssessmentConsent(Continuation<? super m> continuation) throws Exception {
        C18301 c18301;
        if (continuation instanceof C18301) {
            c18301 = (C18301) continuation;
            int i3 = c18301.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18301.label = i3 - Integer.MIN_VALUE;
            } else {
                c18301 = new C18301(continuation);
            }
        } else {
            c18301 = new C18301(continuation);
        }
        Object objRevokeHearingAssessmentConsent = c18301.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18301.label;
        try {
            if (i10 == 0) {
                f.b(objRevokeHearingAssessmentConsent);
                UsersApi usersApi = this.usersApi;
                c18301.label = 1;
                objRevokeHearingAssessmentConsent = usersApi.revokeHearingAssessmentConsent(c18301);
                if (objRevokeHearingAssessmentConsent == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objRevokeHearingAssessmentConsent);
            }
            Response response = (Response) objRevokeHearingAssessmentConsent;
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
    /* JADX WARN: Multi-variable type inference failed */
    public final Object submitNickname(String str, Continuation<? super MimiUser> continuation) throws Exception {
        C18311 c18311;
        if (continuation instanceof C18311) {
            c18311 = (C18311) continuation;
            int i3 = c18311.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18311.label = i3 - Integer.MIN_VALUE;
            } else {
                c18311 = new C18311(continuation);
            }
        } else {
            c18311 = new C18311(continuation);
        }
        Object objUpdateUser = c18311.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18311.label;
        try {
            if (i10 == 0) {
                f.b(objUpdateUser);
                UsersApi usersApi = this.usersApi;
                UpdateUserRequestBody updateUserRequestBody = new UpdateUserRequestBody(null, null, str, 3, null);
                c18311.label = 1;
                objUpdateUser = usersApi.updateUser(updateUserRequestBody, c18311);
                if (objUpdateUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objUpdateUser);
            }
            Response response = (Response) objUpdateUser;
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
    public final Object submitYearOfBirth(int i3, Continuation<? super MimiUser> continuation) throws Exception {
        C18321 c18321;
        if (continuation instanceof C18321) {
            c18321 = (C18321) continuation;
            int i10 = c18321.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c18321.label = i10 - Integer.MIN_VALUE;
            } else {
                c18321 = new C18321(continuation);
            }
        } else {
            c18321 = new C18321(continuation);
        }
        Object objUpdateUser = c18321.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c18321.label;
        try {
            if (i11 == 0) {
                f.b(objUpdateUser);
                UsersApi usersApi = this.usersApi;
                UpdateUserRequestBody updateUserRequestBody = new UpdateUserRequestBody(null, new Integer(i3), null, 5, null);
                c18321.label = 1;
                objUpdateUser = usersApi.updateUser(updateUserRequestBody, c18321);
                if (objUpdateUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objUpdateUser);
            }
            Response response = (Response) objUpdateUser;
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
}
