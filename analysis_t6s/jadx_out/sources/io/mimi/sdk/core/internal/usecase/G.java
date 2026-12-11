package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.tests.TestsApiClient;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import io.mimi.sdk.core.model.tests.HearingTest;
import io.mimi.sdk.core.model.tests.MimiTestResult;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.core.model.tests.response.MimiLatestTestResultsResponse;
import io.mimi.sdk.core.model.tests.response.MimiSubmitHearingTestResponse;
import io.mimi.sdk.core.model.tests.response.MimiTestResultResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TestsApiClient f31573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fb.b f31574b;
    public final p103hb.j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p103hb.d f31575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31576e;

    public G(TestsApiClient apiClient, fb.b testsRepository, p103hb.j jVar, p103hb.d dVar) {
        kotlin.jvm.internal.h.g(apiClient, "apiClient");
        kotlin.jvm.internal.h.g(testsRepository, "testsRepository");
        this.f31573a = apiClient;
        this.f31574b = testsRepository;
        this.c = jVar;
        this.f31575d = dVar;
        this.f31576e = p095h3.d.B(this);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(HearingTest hearingTest, ContinuationImpl continuationImpl) throws Exception {
        SubmitTestForResultUseCaseImpl$submitAndRefresh$1 submitTestForResultUseCaseImpl$submitAndRefresh$1;
        final G g3;
        G g10;
        HearingTest hearingTest2;
        HearingTest.Embedded embedded;
        MimiTestResultResponse resultsV2;
        MimiTestResult mimiTestResultA;
        PersonalizationVisualization visualizationLevels;
        if (continuationImpl instanceof SubmitTestForResultUseCaseImpl$submitAndRefresh$1) {
            submitTestForResultUseCaseImpl$submitAndRefresh$1 = (SubmitTestForResultUseCaseImpl$submitAndRefresh$1) continuationImpl;
            int i3 = submitTestForResultUseCaseImpl$submitAndRefresh$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                submitTestForResultUseCaseImpl$submitAndRefresh$1.label = i3 - Integer.MIN_VALUE;
            } else {
                submitTestForResultUseCaseImpl$submitAndRefresh$1 = new SubmitTestForResultUseCaseImpl$submitAndRefresh$1(this, continuationImpl);
            }
        } else {
            submitTestForResultUseCaseImpl$submitAndRefresh$1 = new SubmitTestForResultUseCaseImpl$submitAndRefresh$1(this, continuationImpl);
        }
        Object objSubmitTestData = submitTestForResultUseCaseImpl$submitAndRefresh$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = submitTestForResultUseCaseImpl$submitAndRefresh$1.label;
        if (i10 == 0) {
            kotlin.f.b(objSubmitTestData);
            submitTestForResultUseCaseImpl$submitAndRefresh$1.L$0 = this;
            submitTestForResultUseCaseImpl$submitAndRefresh$1.label = 1;
            objSubmitTestData = this.f31573a.submitTestData(hearingTest, true, true, submitTestForResultUseCaseImpl$submitAndRefresh$1);
            if (objSubmitTestData != coroutineSingletons) {
                g3 = this;
            }
            return coroutineSingletons;
        }
        if (i10 == 1) {
            g3 = (G) submitTestForResultUseCaseImpl$submitAndRefresh$1.L$0;
            kotlin.f.b(objSubmitTestData);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hearingTest2 = (HearingTest) submitTestForResultUseCaseImpl$submitAndRefresh$1.L$1;
            g10 = (G) submitTestForResultUseCaseImpl$submitAndRefresh$1.L$0;
            kotlin.f.b(objSubmitTestData);
        }
        p103hb.j jVar = g10.c;
        embedded = hearingTest2.getEmbedded();
        if (embedded != null) {
            resultsV2 = embedded.getResultsV2();
        } else {
            resultsV2 = null;
        }
        if (resultsV2 != null) {
            throw new IllegalArgumentException("No embedded test results were found in response when requested");
        }
        mimiTestResultA = p103hb.j.a(resultsV2);
        HearingTest.Embedded embedded2 = hearingTest2.getEmbedded();
        visualizationLevels = embedded2 != null ? embedded2.getVisualizationLevels() : null;
        if (visualizationLevels != null) {
            return new MimiSubmitHearingTestResponse(mimiTestResultA, visualizationLevels);
        }
        throw new IllegalArgumentException("No embedded personalization visualization levels were found in response when requested");
        HearingTest hearingTest3 = (HearingTest) objSubmitTestData;
        io.mimi.sdk.common.observable.c cVar = g3.f31574b.f30398b;
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.SubmitTestForResultUseCaseImpl$submitAndRefresh$2

            /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.SubmitTestForResultUseCaseImpl$submitAndRefresh$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/tests/MimiTestResults;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @Wb.c(c = "io.mimi.sdk.core.internal.usecase.SubmitTestForResultUseCaseImpl$submitAndRefresh$2$1", f = "SubmitTestForResultUseCase.kt", l = {39}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ G this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(G g3, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = g3;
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
                        TestsApiClient testsApiClient = this.this$0.f31573a;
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
                    return this.this$0.f31575d.a((MimiLatestTestResultsResponse) obj);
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
                return new io.mimi.sdk.core.internal.update.a(this.this$0.f31576e, new AnonymousClass1(this.this$0, null), io.mimi.sdk.core.internal.update.b.c());
            }
        };
        submitTestForResultUseCaseImpl$submitAndRefresh$1.L$0 = g3;
        submitTestForResultUseCaseImpl$submitAndRefresh$1.L$1 = hearingTest3;
        submitTestForResultUseCaseImpl$submitAndRefresh$1.label = 2;
        if (io.mimi.sdk.core.internal.update.b.a(cVar, aVar, submitTestForResultUseCaseImpl$submitAndRefresh$1) != coroutineSingletons) {
            g10 = g3;
            hearingTest2 = hearingTest3;
            p103hb.j jVar2 = g10.c;
            embedded = hearingTest2.getEmbedded();
            if (embedded != null) {
                resultsV2 = embedded.getResultsV2();
            } else {
                resultsV2 = null;
            }
            if (resultsV2 != null) {
                throw new IllegalArgumentException("No embedded test results were found in response when requested");
            }
            mimiTestResultA = p103hb.j.a(resultsV2);
            HearingTest.Embedded embedded3 = hearingTest2.getEmbedded();
            if (embedded3 != null) {
            }
            if (visualizationLevels != null) {
                return new MimiSubmitHearingTestResponse(mimiTestResultA, visualizationLevels);
            }
            throw new IllegalArgumentException("No embedded personalization visualization levels were found in response when requested");
        }
        return coroutineSingletons;
    }
}
