package io.mimi.sdk.core.api.tests;

import Wb.c;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.az;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.HelperKt;
import io.mimi.sdk.core.model.headphones.Headphone;
import io.mimi.sdk.core.model.tests.HearingTest;
import io.mimi.sdk.core.model.tests.MimiSubmitAudiogramResponse;
import io.mimi.sdk.core.model.tests.MimiSupportedTestConfigurations;
import io.mimi.sdk.core.model.tests.MimiTestAudiogram;
import io.mimi.sdk.core.model.tests.MimiTestConfiguration;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.core.model.tests.MimiTestType;
import io.mimi.sdk.core.model.tests.MimiTestTypeConfiguration;
import io.mimi.sdk.core.model.tests.TestAudiogramMetadata;
import io.mimi.sdk.core.model.tests.response.MimiLatestTestResultsResponse;
import io.mimi.sdk.core.model.tests.response.PagedMimiTestResultResponses;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;
import p088gb.a;
import p103hb.g;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0012J\u0013\u0010\u0016\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J9\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0086@ø\u0001\u0000¢\u0006\u0004\b%\u0010&JA\u0010.\u001a\u00020-2\b\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\t2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00060*H\u0086@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J+\u00106\u001a\u0002052\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00104\u001a\u000203H\u0086@ø\u0001\u0000¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00108\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, d2 = {"Lio/mimi/sdk/core/api/tests/TestsApiClient;", "", "Lio/mimi/sdk/core/api/tests/TestsApi;", "testsApi", "<init>", "(Lio/mimi/sdk/core/api/tests/TestsApi;)V", "", "provideResults", "provideVisualizationLevels", "", "embeddedSubmitQueriesOf", "(ZZ)Ljava/lang/String;", "Lio/mimi/sdk/core/model/tests/HearingTest;", "hearingTest", "submitTestData", "(Lio/mimi/sdk/core/model/tests/HearingTest;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "load", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", RequestParameters.SUBRESOURCE_DELETE, "Lio/mimi/sdk/core/model/tests/response/MimiLatestTestResultsResponse;", "latestTestResults", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectionType", "device", az.x, "version", "", "Lio/mimi/sdk/core/model/headphones/Headphone;", "loadHeadphones", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "testType", "", "page", "limit", "Lio/mimi/sdk/core/model/tests/response/PagedMimiTestResultResponses;", "loadTestResults", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "headphoneModel", "hostType", "hostModel", "Lkotlin/Function1;", "Lio/mimi/sdk/core/model/tests/MimiTestType;", "allowedTestTypesFilter", "Lio/mimi/sdk/core/model/tests/MimiTestTypeConfiguration;", "testTypeConfiguration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/model/tests/MimiTestAudiogram;", "leftEar", "rightEar", "Lio/mimi/sdk/core/model/tests/TestAudiogramMetadata;", "metadata", "Lio/mimi/sdk/core/model/tests/MimiSubmitAudiogramResponse;", "submitAudiogram", "(Lio/mimi/sdk/core/model/tests/MimiTestAudiogram;Lio/mimi/sdk/core/model/tests/MimiTestAudiogram;Lio/mimi/sdk/core/model/tests/TestAudiogramMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/tests/TestsApi;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TestsApiClient {
    private final TestsApi testsApi;

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$delete$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {43}, m = RequestParameters.SUBRESOURCE_DELETE)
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
            return TestsApiClient.this.delete(null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$latestTestResults$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {48}, m = "latestTestResults")
    public static final class C18201 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18201(Continuation<? super C18201> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestsApiClient.this.latestTestResults(this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {38}, m = "load")
    public static final class C18211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18211(Continuation<? super C18211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestsApiClient.this.load(null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$loadHeadphones$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {57}, m = "loadHeadphones")
    public static final class C18221 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18221(Continuation<? super C18221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestsApiClient.this.loadHeadphones(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$loadTestResults$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {65}, m = "loadTestResults")
    public static final class C18231 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18231(Continuation<? super C18231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestsApiClient.this.loadTestResults(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$submitAudiogram$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {94}, m = "submitAudiogram")
    public static final class C18241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18241(Continuation<? super C18241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestsApiClient.this.submitAudiogram(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$submitTestData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {30}, m = "submitTestData")
    public static final class C18251 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18251(Continuation<? super C18251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestsApiClient.this.submitTestData(null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.tests.TestsApiClient$testTypeConfiguration$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.tests.TestsApiClient", f = "TestsApiClient.kt", l = {74}, m = "testTypeConfiguration")
    public static final class C18261 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18261(Continuation<? super C18261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TestsApiClient.this.testTypeConfiguration(null, null, null, null, this);
        }
    }

    public TestsApiClient(TestsApi testsApi) {
        h.g(testsApi, "testsApi");
        this.testsApi = testsApi;
    }

    private final String embeddedSubmitQueriesOf(boolean provideResults, boolean provideVisualizationLevels) {
        ArrayList arrayListT0 = p.t0(new String[]{provideResults ? "resultsV2" : null, provideVisualizationLevels ? "visualizationLevels" : null});
        ArrayList arrayList = arrayListT0.isEmpty() ? null : arrayListT0;
        if (arrayList != null) {
            return s.I0(arrayList, ",", null, null, null, 62);
        }
        return null;
    }

    public static /* synthetic */ Object submitTestData$default(TestsApiClient testsApiClient, HearingTest hearingTest, boolean z10, boolean z11, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z10 = false;
        }
        if ((i3 & 4) != 0) {
            z11 = false;
        }
        return testsApiClient.submitTestData(hearingTest, z10, z11, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object delete(String str, Continuation<? super m> continuation) throws Exception {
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
        Object objDelete = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                f.b(objDelete);
                TestsApi testsApi = this.testsApi;
                anonymousClass1.label = 1;
                objDelete = testsApi.delete(str, anonymousClass1);
                if (objDelete == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objDelete);
            }
            Response response = (Response) objDelete;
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
    public final Object latestTestResults(Continuation<? super MimiLatestTestResultsResponse> continuation) throws Exception {
        C18201 c18201;
        if (continuation instanceof C18201) {
            c18201 = (C18201) continuation;
            int i3 = c18201.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18201.label = i3 - Integer.MIN_VALUE;
            } else {
                c18201 = new C18201(continuation);
            }
        } else {
            c18201 = new C18201(continuation);
        }
        Object objLatestTestResults = c18201.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18201.label;
        try {
            if (i10 == 0) {
                f.b(objLatestTestResults);
                TestsApi testsApi = this.testsApi;
                c18201.label = 1;
                objLatestTestResults = testsApi.latestTestResults(c18201);
                if (objLatestTestResults == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objLatestTestResults);
            }
            Response response = (Response) objLatestTestResults;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object load(String str, Continuation<? super HearingTest> continuation) throws Exception {
        C18211 c18211;
        if (continuation instanceof C18211) {
            c18211 = (C18211) continuation;
            int i3 = c18211.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18211.label = i3 - Integer.MIN_VALUE;
            } else {
                c18211 = new C18211(continuation);
            }
        } else {
            c18211 = new C18211(continuation);
        }
        Object objLoad = c18211.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18211.label;
        try {
            if (i10 == 0) {
                f.b(objLoad);
                TestsApi testsApi = this.testsApi;
                c18211.label = 1;
                objLoad = testsApi.load(str, c18211);
                if (objLoad == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objLoad);
            }
            Response response = (Response) objLoad;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object loadHeadphones(String str, String str2, String str3, String str4, Continuation<? super List<Headphone>> continuation) throws Exception {
        C18221 c18221;
        if (continuation instanceof C18221) {
            c18221 = (C18221) continuation;
            int i3 = c18221.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18221.label = i3 - Integer.MIN_VALUE;
            } else {
                c18221 = new C18221(continuation);
            }
        } else {
            c18221 = new C18221(continuation);
        }
        C18221 c18222 = c18221;
        Object objHeadphones = c18222.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18222.label;
        try {
            if (i10 == 0) {
                f.b(objHeadphones);
                TestsApi testsApi = this.testsApi;
                c18222.label = 1;
                objHeadphones = testsApi.headphones(str, str2, str3, str4, c18222);
                if (objHeadphones == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objHeadphones);
            }
            Response response = (Response) objHeadphones;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadTestResults(String str, int i3, int i10, Continuation<? super PagedMimiTestResultResponses> continuation) throws Exception {
        C18231 c18231;
        if (continuation instanceof C18231) {
            c18231 = (C18231) continuation;
            int i11 = c18231.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c18231.label = i11 - Integer.MIN_VALUE;
            } else {
                c18231 = new C18231(continuation);
            }
        } else {
            c18231 = new C18231(continuation);
        }
        Object objTestResults = c18231.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c18231.label;
        try {
            if (i12 == 0) {
                f.b(objTestResults);
                TestsApi testsApi = this.testsApi;
                c18231.label = 1;
                objTestResults = testsApi.testResults(str, i3, i10, c18231);
                if (objTestResults == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objTestResults);
            }
            Response response = (Response) objTestResults;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object submitAudiogram(MimiTestAudiogram mimiTestAudiogram, MimiTestAudiogram mimiTestAudiogram2, TestAudiogramMetadata testAudiogramMetadata, Continuation<? super MimiSubmitAudiogramResponse> continuation) throws Exception {
        C18241 c18241;
        if (continuation instanceof C18241) {
            c18241 = (C18241) continuation;
            int i3 = c18241.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18241.label = i3 - Integer.MIN_VALUE;
            } else {
                c18241 = new C18241(continuation);
            }
        } else {
            c18241 = new C18241(continuation);
        }
        Object objSubmitAudiogram = c18241.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18241.label;
        try {
            if (i10 == 0) {
                f.b(objSubmitAudiogram);
                TestsApi testsApi = this.testsApi;
                h.g(testAudiogramMetadata, "<this>");
                TestAudiogramRequestBody testAudiogramRequestBody = new TestAudiogramRequestBody(new TestAudiogramMetadataDto(testAudiogramMetadata.getTimestamp().getTime()), t.b0(a.a(mimiTestAudiogram, MimiTestResults.EarType.LEFT), a.a(mimiTestAudiogram2, MimiTestResults.EarType.RIGHT)));
                c18241.label = 1;
                objSubmitAudiogram = testsApi.submitAudiogram(testAudiogramRequestBody, c18241);
                if (objSubmitAudiogram == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objSubmitAudiogram);
            }
            Response response = (Response) objSubmitAudiogram;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return new MimiSubmitAudiogramResponse(((TestAudiogramResponseDto) objBody).getId());
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object submitTestData(HearingTest hearingTest, boolean z10, boolean z11, Continuation<? super HearingTest> continuation) throws Exception {
        C18251 c18251;
        if (continuation instanceof C18251) {
            c18251 = (C18251) continuation;
            int i3 = c18251.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18251.label = i3 - Integer.MIN_VALUE;
            } else {
                c18251 = new C18251(continuation);
            }
        } else {
            c18251 = new C18251(continuation);
        }
        Object objSubmit = c18251.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18251.label;
        try {
            if (i10 == 0) {
                f.b(objSubmit);
                TestsApi testsApi = this.testsApi;
                String strEmbeddedSubmitQueriesOf = embeddedSubmitQueriesOf(z10, z11);
                c18251.label = 1;
                objSubmit = testsApi.submit(strEmbeddedSubmitQueriesOf, hearingTest, c18251);
                if (objSubmit == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objSubmit);
            }
            Response response = (Response) objSubmit;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            if (objBody != null) {
                return objBody;
            }
            throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List] */
    public final Object testTypeConfiguration(String str, String str2, String str3, Function1 allowedTestTypeFilter, Continuation<? super MimiTestTypeConfiguration> continuation) throws Exception {
        C18261 c18261;
        ?? arrayList;
        if (continuation instanceof C18261) {
            c18261 = (C18261) continuation;
            int i3 = c18261.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18261.label = i3 - Integer.MIN_VALUE;
            } else {
                c18261 = new C18261(continuation);
            }
        } else {
            c18261 = new C18261(continuation);
        }
        Object objTestTypeConfiguration = c18261.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18261.label;
        try {
            if (i10 == 0) {
                f.b(objTestTypeConfiguration);
                TestsApi testsApi = this.testsApi;
                c18261.L$0 = allowedTestTypeFilter;
                c18261.label = 1;
                objTestTypeConfiguration = testsApi.testTypeConfiguration(str, str2, str3, c18261);
                if (objTestTypeConfiguration == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                allowedTestTypeFilter = (Function1) c18261.L$0;
                f.b(objTestTypeConfiguration);
            }
            Response response = (Response) objTestTypeConfiguration;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            Object obj = null;
            if (objBody == null) {
                throw new MimiCoreException.Generic("Empty response body.", null, 2, null);
            }
            TestTypeConfigurationDto testTypeConfigurationDto = (TestTypeConfigurationDto) objBody;
            h.g(allowedTestTypeFilter, "allowedTestTypeFilter");
            List<TestConfigurationDto> configurations = testTypeConfigurationDto.getConfigurations();
            MimiSupportedTestConfigurations mimiSupportedTestConfigurations = new MimiSupportedTestConfigurations((MimiTestConfiguration.Mt) g.a(configurations, MimiTestType.MT, allowedTestTypeFilter), (MimiTestConfiguration.Ptt) g.a(configurations, MimiTestType.PTT, allowedTestTypeFilter));
            List<String> selected = testTypeConfigurationDto.getSelected();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = selected.iterator();
            while (it.hasNext()) {
                MimiTestType mimiTestTypeB = g.b((String) it.next());
                if (mimiTestTypeB != null) {
                    arrayList2.add(mimiTestTypeB);
                }
            }
            for (Object obj2 : arrayList2) {
                if (((Boolean) allowedTestTypeFilter.invoke((MimiTestType) obj2)).booleanValue()) {
                    obj = obj2;
                    break;
                }
            }
            MimiTestType mimiTestType = (MimiTestType) obj;
            if (mimiTestType == null) {
                List<TestConfigurationDto> configurations2 = testTypeConfigurationDto.getConfigurations();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = configurations2.iterator();
                while (it2.hasNext()) {
                    MimiTestType mimiTestTypeB2 = g.b(((TestConfigurationDto) it2.next()).getTestType());
                    if (mimiTestTypeB2 != null) {
                        arrayList3.add(mimiTestTypeB2);
                    }
                }
                arrayList = new ArrayList();
                for (Object obj3 : arrayList3) {
                    if (((Boolean) allowedTestTypeFilter.invoke((MimiTestType) obj3)).booleanValue()) {
                        arrayList.add(obj3);
                    }
                }
            } else {
                arrayList = EmptyList.INSTANCE;
            }
            return new MimiTestTypeConfiguration(mimiSupportedTestConfigurations, mimiTestType, arrayList);
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }
}
