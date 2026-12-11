package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.api.personalization.PersonalizationVisualizationDto;
import io.mimi.sdk.core.model.personalization.PersonalizationVisualization;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f31619e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(y.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PersonalizationApiClient f31620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ab.b f31621b;
    public final p103hb.h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31622d;

    public y(PersonalizationApiClient personalizationApiClient, ab.b personalizationRepository, p103hb.h hVar) {
        kotlin.jvm.internal.h.g(personalizationApiClient, "personalizationApiClient");
        kotlin.jvm.internal.h.g(personalizationRepository, "personalizationRepository");
        this.f31620a = personalizationApiClient;
        this.f31621b = personalizationRepository;
        this.c = hVar;
        this.f31622d = p095h3.d.B(this);
        p031c5.e eVar = Qa.b.f4319b;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(y yVar, ContinuationImpl continuationImpl) throws MimiCoreException.MimiErrorResponse {
        LoadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1 loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1;
        y yVar2;
        MimiCoreException.MimiErrorResponse e10;
        p103hb.h hVar;
        yVar.getClass();
        if (continuationImpl instanceof LoadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1) {
            loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1 = (LoadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1) continuationImpl;
            int i3 = loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.label = i3 - Integer.MIN_VALUE;
            } else {
                loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1 = new LoadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1(yVar, continuationImpl);
            }
        } else {
            loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1 = new LoadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1(yVar, continuationImpl);
        }
        Object obj = loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            try {
                p103hb.h hVar2 = yVar.c;
                PersonalizationApiClient personalizationApiClient = yVar.f31620a;
                loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.L$0 = yVar;
                loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.L$1 = hVar2;
                loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.label = 1;
                Object objVisualization = personalizationApiClient.visualization(loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1);
                if (objVisualization == coroutineSingletons) {
                    return coroutineSingletons;
                }
                yVar2 = yVar;
                hVar = hVar2;
                obj = objVisualization;
            } catch (MimiCoreException.MimiErrorResponse e11) {
                yVar2 = yVar;
                e10 = e11;
                yVar2.getClass();
                if (e10.getStatus() == 422) {
                    throw e10;
                }
                p031c5.e eVar = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(yVar2, f31619e[0]).f4320a, 4, "Visualization is not available for the current user", e10);
                return new PersonalizationVisualization(EmptyList.INSTANCE);
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (p103hb.h) loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.L$1;
            yVar2 = (y) loadPersonalizationVisualizationUseCaseImpl$loadVisualizationLevels$1.L$0;
            try {
                kotlin.f.b(obj);
            } catch (MimiCoreException.MimiErrorResponse e12) {
                e10 = e12;
                yVar2.getClass();
                if (e10.getStatus() == 422) {
                    throw e10;
                }
                p031c5.e eVar2 = Qa.b.f4319b;
                p031c5.e.t(p031c5.e.y(yVar2, f31619e[0]).f4320a, 4, "Visualization is not available for the current user", e10);
                return new PersonalizationVisualization(EmptyList.INSTANCE);
            }
        }
        hVar.getClass();
        return p103hb.h.a((PersonalizationVisualizationDto) obj);
    }

    public final Object b(final String str, ContinuationImpl continuationImpl) {
        Object objA = io.mimi.sdk.core.internal.update.b.a(this.f31621b.f7377a, new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.LoadPersonalizationVisualizationUseCaseImpl$invoke$2

            /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.LoadPersonalizationVisualizationUseCaseImpl$invoke$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/personalization/PersonalizationVisualization;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @Wb.c(c = "io.mimi.sdk.core.internal.usecase.LoadPersonalizationVisualizationUseCaseImpl$invoke$2$1", f = "LoadPersonalizationVisualizationUseCase.kt", l = {32}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                int label;
                final /* synthetic */ y this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(y yVar, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = yVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws MimiCoreException.MimiErrorResponse {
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
                    y yVar = this.this$0;
                    this.label = 1;
                    Object objA = y.a(yVar, this);
                    return objA == coroutineSingletons ? coroutineSingletons : objA;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super PersonalizationVisualization> continuation) {
                    return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.update.a invoke() {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, null);
                Function2 function2C = io.mimi.sdk.core.internal.update.b.c();
                String str2 = str;
                if (str2 == null) {
                    str2 = this.f31622d;
                }
                return new io.mimi.sdk.core.internal.update.a(str2, anonymousClass1, function2C);
            }
        }, continuationImpl);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : kotlin.m.f33901a;
    }
}
