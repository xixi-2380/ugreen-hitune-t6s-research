package io.mimi.sdk.core.internal.usecase;

import io.mimi.sdk.core.api.personalization.PersonalizationApiClient;
import io.mimi.sdk.core.model.personalization.updown.UpDownPreset;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PersonalizationApiClient f31582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.core.internal.personalization.updownpreset.a f31583b;
    public final String c;

    public K(PersonalizationApiClient personalizationApiClient, io.mimi.sdk.core.internal.personalization.updownpreset.a upDownPresetRepository) {
        kotlin.jvm.internal.h.g(personalizationApiClient, "personalizationApiClient");
        kotlin.jvm.internal.h.g(upDownPresetRepository, "upDownPresetRepository");
        this.f31582a = personalizationApiClient;
        this.f31583b = upDownPresetRepository;
        this.c = p095h3.d.B(this);
    }

    public final Object a(final p151lb.a aVar, Continuation continuation) {
        return ((io.mimi.sdk.core.internal.update.a) new p051dc.a() { // from class: io.mimi.sdk.core.internal.usecase.UpdateUpDownPresetsUseCaseImpl$invoke$2

            /* JADX INFO: renamed from: io.mimi.sdk.core.internal.usecase.UpdateUpDownPresetsUseCaseImpl$invoke$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
            @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lio/mimi/sdk/core/model/personalization/updown/UpDownPreset;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @Wb.c(c = "io.mimi.sdk.core.internal.usecase.UpdateUpDownPresetsUseCaseImpl$invoke$2$1", f = "UpdateUpDownPresetsUseCase.kt", l = {25}, m = "invokeSuspend")
            public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
                final /* synthetic */ p151lb.a $fitting;
                int label;
                final /* synthetic */ K this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(K k, p151lb.a aVar, Continuation<? super AnonymousClass1> continuation) {
                    super(1, continuation);
                    this.this$0 = k;
                    this.$fitting = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<kotlin.m> create(Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$fitting, continuation);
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
                    PersonalizationApiClient personalizationApiClient = this.this$0.f31582a;
                    p151lb.a aVar = this.$fitting;
                    this.label = 1;
                    Object objLoadUpDownPreset = personalizationApiClient.loadUpDownPreset(aVar, this);
                    return objLoadUpDownPreset == coroutineSingletons ? coroutineSingletons : objLoadUpDownPreset;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super UpDownPreset> continuation) {
                    return ((AnonymousClass1) create(continuation)).invokeSuspend(kotlin.m.f33901a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.core.internal.update.a invoke() {
                return new io.mimi.sdk.core.internal.update.a(this.this$0.c, new AnonymousClass1(this.this$0, aVar, null), io.mimi.sdk.core.internal.update.b.c());
            }
        }.invoke()).a((io.mimi.sdk.common.observable.c) this.f31583b.f31438b.getValue(), (ContinuationImpl) continuation);
    }
}
