package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.model.tests.MimiSubmitAudiogramResponse;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.core.model.tests.response.MimiLatestTestResultsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.usecase.SubmitTestAudiogramUseCaseImpl", f = "SubmitTestAudiogramUseCase.kt", l = {34, 40}, m = "invoke")
final class SubmitTestAudiogramUseCaseImpl$invoke$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ F this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitTestAudiogramUseCaseImpl$invoke$1(F f10, Continuation<? super SubmitTestAudiogramUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = f10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        SubmitTestAudiogramUseCaseImpl$invoke$1 submitTestAudiogramUseCaseImpl$invoke$1;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        final F f10 = this.this$0;
        f10.getClass();
        int i3 = this.label;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            this.label = i3 - Integer.MIN_VALUE;
            submitTestAudiogramUseCaseImpl$invoke$1 = this;
        } else {
            submitTestAudiogramUseCaseImpl$invoke$1 = new SubmitTestAudiogramUseCaseImpl$invoke$1(f10, this);
        }
        Object objSubmitAudiogram = submitTestAudiogramUseCaseImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = submitTestAudiogramUseCaseImpl$invoke$1.label;
        if (i10 == 0) {
            kotlin.f.b(objSubmitAudiogram);
            TestsApiClient testsApiClient = f10.f31570a;
            submitTestAudiogramUseCaseImpl$invoke$1.L$0 = f10;
            submitTestAudiogramUseCaseImpl$invoke$1.label = 1;
            objSubmitAudiogram = testsApiClient.submitAudiogram(null, null, null, submitTestAudiogramUseCaseImpl$invoke$1);
            if (objSubmitAudiogram != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MimiSubmitAudiogramResponse mimiSubmitAudiogramResponse = (MimiSubmitAudiogramResponse) submitTestAudiogramUseCaseImpl$invoke$1.L$0;
            kotlin.f.b(objSubmitAudiogram);
            return mimiSubmitAudiogramResponse;
        }
        f10 = (F) submitTestAudiogramUseCaseImpl$invoke$1.L$0;
        kotlin.f.b(objSubmitAudiogram);
        MimiSubmitAudiogramResponse mimiSubmitAudiogramResponse2 = (MimiSubmitAudiogramResponse) objSubmitAudiogram;
        io.mimi.sdk.common.observable.c cVar = f10.f31571b.f30398b;
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.SubmitTestAudiogramUseCaseImpl$invoke$2

            /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.SubmitTestAudiogramUseCaseImpl$invoke$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/tests/MimiTestResults;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @Wb.c(c = "io.mimi.sdk.core.internal.usecase.SubmitTestAudiogramUseCaseImpl$invoke$2$1", f = "SubmitTestAudiogramUseCase.kt", l = {43}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ F this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(F f10, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = f10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Exception {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 == 0) {
                        kotlin.f.b(obj);
                        TestsApiClient testsApiClient = this.this$0.f31570a;
                        this.label = 1;
                        obj = testsApiClient.latestTestResults(this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.f.b(obj);
                    }
                    return this.this$0.c.a((MimiLatestTestResultsResponse) obj);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super MimiTestResults> continuation) {
                    return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
                }
            }

            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.update.a invoke() {
                return new io.mimi.sdk.core.internal.update.a(f10.f31572d, new AnonymousClass1(f10, null), io.mimi.sdk.core.internal.update.b.c());
            }
        };
        submitTestAudiogramUseCaseImpl$invoke$1.L$0 = mimiSubmitAudiogramResponse2;
        submitTestAudiogramUseCaseImpl$invoke$1.label = 2;
        return io.mimi.sdk.core.internal.update.b.a(cVar, aVar, submitTestAudiogramUseCaseImpl$invoke$1) == coroutineSingletons ? coroutineSingletons : mimiSubmitAudiogramResponse2;
    }
}
