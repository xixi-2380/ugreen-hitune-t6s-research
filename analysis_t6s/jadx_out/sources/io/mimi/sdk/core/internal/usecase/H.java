package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.users.UsersApiClient;
import io.mimi.sdk.core.model.MimiUser;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UsersApiClient f31577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.user.b f31578b;
    public final String c;

    public H(UsersApiClient usersApiClient, io.mimi.sdk.core.internal.user.b userRepository) {
        kotlin.jvm.internal.h.g(usersApiClient, "usersApiClient");
        kotlin.jvm.internal.h.g(userRepository, "userRepository");
        this.f31577a = usersApiClient;
        this.f31578b = userRepository;
        this.c = p095h3.d.B(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(final int i3, ContinuationImpl continuationImpl) {
        SubmitYearOfBirthUseCaseImpl$invoke$1 submitYearOfBirthUseCaseImpl$invoke$1;
        if (continuationImpl instanceof SubmitYearOfBirthUseCaseImpl$invoke$1) {
            submitYearOfBirthUseCaseImpl$invoke$1 = (SubmitYearOfBirthUseCaseImpl$invoke$1) continuationImpl;
            int i10 = submitYearOfBirthUseCaseImpl$invoke$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                submitYearOfBirthUseCaseImpl$invoke$1.label = i10 - Integer.MIN_VALUE;
            } else {
                submitYearOfBirthUseCaseImpl$invoke$1 = new SubmitYearOfBirthUseCaseImpl$invoke$1(this, continuationImpl);
            }
        } else {
            submitYearOfBirthUseCaseImpl$invoke$1 = new SubmitYearOfBirthUseCaseImpl$invoke$1(this, continuationImpl);
        }
        Object objA = submitYearOfBirthUseCaseImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = submitYearOfBirthUseCaseImpl$invoke$1.label;
        if (i11 == 0) {
            kotlin.f.b(objA);
            io.mimi.sdk.common.observable.c cVarA = this.f31578b.a();
            p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.SubmitYearOfBirthUseCaseImpl$invoke$responseMimiUser$1

                /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.SubmitYearOfBirthUseCaseImpl$invoke$responseMimiUser$1$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/MimiUser;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                @Wb.c(c = "io.mimi.sdk.core.internal.usecase.SubmitYearOfBirthUseCaseImpl$invoke$responseMimiUser$1$1", f = "SubmitYearOfBirthUseCase.kt", l = {25}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                    final /* synthetic */ int $year;
                    int label;
                    final /* synthetic */ H this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(H h10, int i3, Continuation<? super AnonymousClass1> continuation) {
                        super(1, continuation);
                        this.this$0 = h10;
                        this.$year = i3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.$year, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Exception {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i3 = this.label;
                        if (i3 != 0) {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.f.b(obj);
                            return obj;
                        }
                        kotlin.f.b(obj);
                        UsersApiClient usersApiClient = this.this$0.f31577a;
                        int i10 = this.$year;
                        this.label = 1;
                        Object objSubmitYearOfBirth = usersApiClient.submitYearOfBirth(i10, this);
                        return objSubmitYearOfBirth == coroutineSingletons ? coroutineSingletons : objSubmitYearOfBirth;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Continuation<? super MimiUser> continuation) {
                        return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final io.mimi.sdk.core.internal.update.a invoke() {
                    return new io.mimi.sdk.core.internal.update.a(this.this$0.c, new AnonymousClass1(this.this$0, i3, null), io.mimi.sdk.core.internal.update.b.c());
                }
            };
            submitYearOfBirthUseCaseImpl$invoke$1.label = 1;
            objA = ((io.mimi.sdk.core.internal.update.a) aVar.invoke()).a(cVarA, submitYearOfBirthUseCaseImpl$invoke$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objA);
        }
        return (MimiUser) objA;
    }
}
