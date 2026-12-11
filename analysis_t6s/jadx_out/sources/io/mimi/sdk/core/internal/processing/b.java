package io.mimi.sdk.core.internal.processing;

import Q3.l;
import Va.d;
import Va.e;
import com.swmansion.rnscreens.Y;
import com.ugreen.unisdk.h6magic.utlis.g;
import io.mimi.sdk.common.observable.c;
import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.internal.processing.basic.persistence.ProcessingParameterPersistentDto;
import io.mimi.sdk.core.internal.processing.recommendation.j;
import io.mimi.sdk.core.internal.usecase.K;
import io.mimi.sdk.processing.model.Personalization;
import io.mimi.sdk.processing.o;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f31446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f31447b;
    public final c c = new c(new Oa.a(null, Oa.b.f3918a), "activeProcessingSession");

    public b(Y y6, io.mimi.sdk.core.internal.processing.automatic.a aVar, j jVar) {
        this.f31446a = y6;
        this.f31447b = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v6, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v15, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    public static final o a(b bVar, Ta.b bVar2, ContinuationImpl continuationImpl) {
        ProcessingRepositoryImpl$tryActivateSession$1 processingRepositoryImpl$tryActivateSession$1;
        io.mimi.sdk.core.internal.processing.datasource.a aVar;
        o oVar;
        b bVar3 = bVar;
        bVar3.getClass();
        if (continuationImpl instanceof ProcessingRepositoryImpl$tryActivateSession$1) {
            processingRepositoryImpl$tryActivateSession$1 = (ProcessingRepositoryImpl$tryActivateSession$1) continuationImpl;
            int i3 = processingRepositoryImpl$tryActivateSession$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingRepositoryImpl$tryActivateSession$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingRepositoryImpl$tryActivateSession$1 = new ProcessingRepositoryImpl$tryActivateSession$1(bVar3, continuationImpl);
            }
        } else {
            processingRepositoryImpl$tryActivateSession$1 = new ProcessingRepositoryImpl$tryActivateSession$1(bVar3, continuationImpl);
        }
        Object obj = processingRepositoryImpl$tryActivateSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingRepositoryImpl$tryActivateSession$1.label;
        if (i10 == 0) {
            f.b(obj);
            if (!(bVar2 instanceof Ta.a)) {
                throw new NoWhenBranchMatchedException();
            }
            io.mimi.sdk.core.internal.processing.basic.features.b bVar4 = (io.mimi.sdk.core.internal.processing.basic.features.b) bVar3.f31446a.f26121b;
            d dVar = ((Ta.a) bVar2).f4924a;
            l dataSourceType = dVar.f5377a;
            e parameterConfiguration = dVar.f5378b;
            h.g(dataSourceType, "mode");
            h.g(parameterConfiguration, "parameterConfiguration");
            io.mimi.sdk.core.internal.processing.basic.persistence.a aVar2 = bVar4.f31451b;
            h.g(aVar2, "<this>");
            kotlin.jvm.internal.l lVar = k.f33897a;
            io.mimi.sdk.core.internal.processing.basic.persistence.b bVar5 = (io.mimi.sdk.core.internal.processing.basic.persistence.b) aVar2;
            ProcessingParameterPersistentDto.Preset preset = (ProcessingParameterPersistentDto.Preset) bVar5.a(lVar.b(ProcessingParameterPersistentDto.Preset.class));
            Personalization.PersonalizationPreset value = preset != null ? preset.getValue() : null;
            if (value == null) {
                value = null;
            }
            ProcessingParameterPersistentDto.Intensity intensity = (ProcessingParameterPersistentDto.Intensity) bVar5.a(lVar.b(ProcessingParameterPersistentDto.Intensity.class));
            Double dValueOf = intensity != null ? Double.valueOf(intensity.getValue()) : null;
            double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 1.0d;
            ProcessingParameterPersistentDto.IsEnabled isEnabled = (ProcessingParameterPersistentDto.IsEnabled) bVar5.a(lVar.b(ProcessingParameterPersistentDto.IsEnabled.class));
            Boolean boolValueOf = isEnabled != null ? Boolean.valueOf(isEnabled.getValue()) : null;
            p118ib.c cVar = new p118ib.c(boolValueOf != null ? boolValueOf.booleanValue() : false, dDoubleValue, value);
            g gVar = bVar4.f31450a;
            gVar.getClass();
            h.g(dataSourceType, "dataSourceType");
            if (dataSourceType instanceof Va.a) {
                p095h3.c cVar2 = (p095h3.c) gVar.f29948b;
                p151lb.a aVar3 = ((Va.a) dataSourceType).f5373b;
                io.mimi.sdk.core.internal.personalization.updownpreset.a aVar4 = (io.mimi.sdk.core.internal.personalization.updownpreset.a) ((Function1) cVar2.c).invoke(aVar3);
                aVar = new io.mimi.sdk.core.internal.processing.datasource.a(aVar3, new K((PersonalizationApiClient) cVar2.f30783b, aVar4), new p082g1.a(aVar4, 6));
            } else {
                if (!dataSourceType.equals(Va.b.f5374b)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar = null;
            }
            Va.c cVar3 = parameterConfiguration.f5379a;
            oVar = new o(new p095h3.c(new D1.e(cVar, aVar, new jb.a(cVar3.f5375a, cVar3.f5376b, parameterConfiguration.f5380b.f5376b, parameterConfiguration.c.f5376b), new io.mimi.sdk.core.internal.processing.basic.features.a(bVar4), 22), (R5.a) null));
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar3 = (b) processingRepositoryImpl$tryActivateSession$1.L$0;
            f.b(obj);
            oVar = (o) obj;
        }
        bVar3.f31447b.a(oVar);
        return oVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Ta.b bVar, ContinuationImpl continuationImpl) {
        ProcessingRepositoryImpl$activateSession$1 processingRepositoryImpl$activateSession$1;
        b bVar2;
        if (continuationImpl instanceof ProcessingRepositoryImpl$activateSession$1) {
            processingRepositoryImpl$activateSession$1 = (ProcessingRepositoryImpl$activateSession$1) continuationImpl;
            int i3 = processingRepositoryImpl$activateSession$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingRepositoryImpl$activateSession$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingRepositoryImpl$activateSession$1 = new ProcessingRepositoryImpl$activateSession$1(this, continuationImpl);
            }
        } else {
            processingRepositoryImpl$activateSession$1 = new ProcessingRepositoryImpl$activateSession$1(this, continuationImpl);
        }
        Object obj = processingRepositoryImpl$activateSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingRepositoryImpl$activateSession$1.label;
        if (i10 == 0) {
            f.b(obj);
            processingRepositoryImpl$activateSession$1.L$0 = this;
            processingRepositoryImpl$activateSession$1.L$1 = bVar;
            processingRepositoryImpl$activateSession$1.label = 1;
            if (c(processingRepositoryImpl$activateSession$1) != coroutineSingletons) {
                bVar2 = this;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return ((Result) obj).getValue();
        }
        bVar = (Ta.b) processingRepositoryImpl$activateSession$1.L$1;
        bVar2 = (b) processingRepositoryImpl$activateSession$1.L$0;
        f.b(obj);
        processingRepositoryImpl$activateSession$1.L$0 = null;
        processingRepositoryImpl$activateSession$1.L$1 = null;
        processingRepositoryImpl$activateSession$1.label = 2;
        Object objD = bVar2.d(bVar, processingRepositoryImpl$activateSession$1);
        return objD == coroutineSingletons ? coroutineSingletons : objD;
    }

    public final Object c(ContinuationImpl continuationImpl) throws Throwable {
        Object objD = this.c.d("deactivateSession", new ProcessingRepositoryImpl$deactivateSession$2(this, null), continuationImpl);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(final Ta.b bVar, ContinuationImpl continuationImpl) {
        ProcessingRepositoryImpl$performActivateSession$1 processingRepositoryImpl$performActivateSession$1;
        if (continuationImpl instanceof ProcessingRepositoryImpl$performActivateSession$1) {
            processingRepositoryImpl$performActivateSession$1 = (ProcessingRepositoryImpl$performActivateSession$1) continuationImpl;
            int i3 = processingRepositoryImpl$performActivateSession$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                processingRepositoryImpl$performActivateSession$1.label = i3 - Integer.MIN_VALUE;
            } else {
                processingRepositoryImpl$performActivateSession$1 = new ProcessingRepositoryImpl$performActivateSession$1(this, continuationImpl);
            }
        } else {
            processingRepositoryImpl$performActivateSession$1 = new ProcessingRepositoryImpl$performActivateSession$1(this, continuationImpl);
        }
        Object obj = processingRepositoryImpl$performActivateSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = processingRepositoryImpl$performActivateSession$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return ((Result) obj).getValue();
        }
        f.b(obj);
        p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.core.internal.processing.ProcessingRepositoryImpl$performActivateSession$2

            /* JADX INFO: renamed from: io.mimi.sdk.core.internal.processing.ProcessingRepositoryImpl$performActivateSession$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lio/mimi/sdk/processing/o;", "<anonymous>", "()Lio/mimi/sdk/processing/o;"}, k = 3, mv = {1, 8, 0})
            @Wb.c(c = "io.mimi.sdk.core.internal.processing.ProcessingRepositoryImpl$performActivateSession$2$1", f = "ProcessingRepositoryImpl.kt", l = {50}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                final /* synthetic */ Ta.b $processingConfiguration;
                int label;
                final /* synthetic */ b this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(b bVar, Ta.b bVar2, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = bVar;
                    this.$processingConfiguration = bVar2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<m> create(Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$processingConfiguration, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i3 = this.label;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        f.b(obj);
                        return obj;
                    }
                    f.b(obj);
                    b bVar = this.this$0;
                    Ta.b bVar2 = this.$processingConfiguration;
                    this.label = 1;
                    o oVarA = b.a(bVar, bVar2, this);
                    return oVarA == coroutineSingletons ? coroutineSingletons : oVarA;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super o> continuation) {
                    return ((AnonymousClass1) create(continuation)).invokeSuspend(m.f33901a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.update.a invoke() {
                return new io.mimi.sdk.core.internal.update.a("activateSession", new AnonymousClass1(this.this$0, bVar, null), io.mimi.sdk.core.internal.update.b.c());
            }
        };
        processingRepositoryImpl$performActivateSession$1.label = 1;
        Object objB = io.mimi.sdk.core.internal.update.b.b(this.c, aVar, processingRepositoryImpl$performActivateSession$1);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }
}
