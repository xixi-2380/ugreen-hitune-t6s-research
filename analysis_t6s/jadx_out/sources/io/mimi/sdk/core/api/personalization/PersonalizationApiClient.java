package io.mimi.sdk.core.api.personalization;

import Wb.c;
import com.google.android.exoplayer2.AbstractC1141j;
import io.mimi.sdk.core.MimiCoreException;
import io.mimi.sdk.core.api.HelperKt;
import io.mimi.sdk.core.api.personalization.updownpreset.DefaultDto;
import io.mimi.sdk.core.api.personalization.updownpreset.DownDto;
import io.mimi.sdk.core.api.personalization.updownpreset.MetadataDto;
import io.mimi.sdk.core.api.personalization.updownpreset.PresetsDto;
import io.mimi.sdk.core.api.personalization.updownpreset.UpDownPresetDto;
import io.mimi.sdk.core.api.personalization.updownpreset.UpDto;
import io.mimi.sdk.core.model.personalization.updown.Default;
import io.mimi.sdk.core.model.personalization.updown.Down;
import io.mimi.sdk.core.model.personalization.updown.Presets;
import io.mimi.sdk.core.model.personalization.updown.Up;
import io.mimi.sdk.core.model.personalization.updown.UpDownPreset;
import io.mimi.sdk.processing.model.Personalization;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import p103hb.a;
import p103hb.k;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lio/mimi/sdk/core/api/personalization/PersonalizationApiClient;", "", "Lio/mimi/sdk/core/api/personalization/PersonalizationApi;", "personalizationApi", "Lhb/a;", "dtoMappers", "<init>", "(Lio/mimi/sdk/core/api/personalization/PersonalizationApi;Lhb/a;)V", "Lio/mimi/sdk/core/api/personalization/PersonalizationMode;", RtspHeaders.Values.MODE, "Llb/a;", "fitting", "", "sex", "", "age", "Lio/mimi/sdk/processing/model/Personalization;", "load", "(Lio/mimi/sdk/core/api/personalization/PersonalizationMode;Llb/a;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/personalization/PersonalizationVisualizationDto;", "visualization", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/model/personalization/updown/UpDownPreset;", "loadUpDownPreset", "(Llb/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/mimi/sdk/core/api/personalization/PersonalizationApi;", "Lhb/a;", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersonalizationApiClient {
    private final a dtoMappers;
    private final PersonalizationApi personalizationApi;

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.personalization.PersonalizationApiClient$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.personalization.PersonalizationApiClient", f = "PersonalizationApiClient.kt", l = {33}, m = "load")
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
            return PersonalizationApiClient.this.load(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.personalization.PersonalizationApiClient$loadUpDownPreset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.personalization.PersonalizationApiClient", f = "PersonalizationApiClient.kt", l = {48}, m = "loadUpDownPreset")
    public static final class C18181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C18181(Continuation<? super C18181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PersonalizationApiClient.this.loadUpDownPreset(null, this);
        }
    }

    /* JADX INFO: renamed from: io.mimi.sdk.core.api.personalization.PersonalizationApiClient$visualization$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @c(c = "io.mimi.sdk.core.api.personalization.PersonalizationApiClient", f = "PersonalizationApiClient.kt", l = {36}, m = "visualization")
    public static final class C18191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C18191(Continuation<? super C18191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PersonalizationApiClient.this.visualization(this);
        }
    }

    public PersonalizationApiClient(PersonalizationApi personalizationApi, a dtoMappers) {
        h.g(personalizationApi, "personalizationApi");
        h.g(dtoMappers, "dtoMappers");
        this.personalizationApi = personalizationApi;
        this.dtoMappers = dtoMappers;
    }

    public static /* synthetic */ Object load$default(PersonalizationApiClient personalizationApiClient, PersonalizationMode personalizationMode, p151lb.a aVar, String str, Integer num, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            num = null;
        }
        return personalizationApiClient.load(personalizationMode, aVar, str, num, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object load(PersonalizationMode personalizationMode, p151lb.a aVar, String str, Integer num, Continuation<? super Personalization> continuation) throws Exception {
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
        Object objLoad = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            if (i10 == 0) {
                f.b(objLoad);
                String lowerCase = personalizationMode.name().toLowerCase(Locale.ROOT);
                h.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                Map mapO = E.O(new Pair("personalizationMode", lowerCase), new Pair("techLevel", String.valueOf(aVar.f35674a)), new Pair("info", aVar.f35675b), new Pair("sex", str), new Pair("age", num != null ? num.toString() : null));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapO.entrySet()) {
                    if (((String) entry.getValue()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                PersonalizationApi personalizationApi = this.personalizationApi;
                anonymousClass1.label = 1;
                objLoad = personalizationApi.load(linkedHashMap, anonymousClass1);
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
            if (objBody == null) {
                throw new MimiCoreException.Generic("Empty response body.", th, 2, objArr == true ? 1 : 0);
            }
            PersonalizationDto.PersonalizationPresetDto preset = ((PersonalizationDto) objBody).getPreset();
            h.g(preset, "<this>");
            return new Personalization(new Personalization.PersonalizationPreset(preset.getPayload()));
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object loadUpDownPreset(p151lb.a aVar, Continuation<? super UpDownPreset> continuation) throws Exception {
        C18181 c18181;
        k kVar;
        if (continuation instanceof C18181) {
            c18181 = (C18181) continuation;
            int i3 = c18181.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18181.label = i3 - Integer.MIN_VALUE;
            } else {
                c18181 = new C18181(continuation);
            }
        } else {
            c18181 = new C18181(continuation);
        }
        Object obj = c18181.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18181.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                k kVar2 = this.dtoMappers.f30830a;
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put("techLevel", String.valueOf(aVar.f35674a));
                String str = aVar.f35675b;
                if (str != null) {
                }
                String str2 = aVar.c;
                if (str2 != null) {
                    mapBuilder.put("purpose", str2);
                }
                Map<String, String> mapBuild = mapBuilder.build();
                PersonalizationApi personalizationApi = this.personalizationApi;
                c18181.L$0 = kVar2;
                c18181.label = 1;
                Object objLoadUpDownPreset = personalizationApi.loadUpDownPreset(mapBuild, c18181);
                if (objLoadUpDownPreset == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objLoadUpDownPreset;
                kVar = kVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) c18181.L$0;
                f.b(obj);
            }
            Response response = (Response) obj;
            if (!response.isSuccessful()) {
                throw HelperKt.createApiResponseErrorException(response);
            }
            Object objBody = response.body();
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (objBody == null) {
                throw new MimiCoreException.Generic("Empty response body.", objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
            }
            UpDownPresetDto upDownPresetDto = (UpDownPresetDto) objBody;
            kVar.getClass();
            MetadataDto metadata = upDownPresetDto.getMetadata();
            io.mimi.sdk.core.model.personalization.updown.Metadata metadata2 = new io.mimi.sdk.core.model.personalization.updown.Metadata(metadata.getName(), metadata.getTechLevel(), metadata.getVersion());
            PresetsDto presets = upDownPresetDto.getPresets();
            DefaultDto defaultDto = presets.getDefault();
            Default r3 = defaultDto != null ? new Default(defaultDto.getPayload()) : null;
            DownDto down = presets.getDown();
            Down down2 = down != null ? new Down(down.getPayload()) : null;
            UpDto up = presets.getUp();
            return new UpDownPreset(metadata2, new Presets(r3, down2, up != null ? new Up(up.getPayload()) : null));
        } catch (Exception e10) {
            if (e10 instanceof MimiCoreException) {
                throw e10;
            }
            throw new MimiCoreException.Generic(AbstractC1141j.n(e10, new StringBuilder("Error during network call: "), '.'), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object visualization(Continuation<? super PersonalizationVisualizationDto> continuation) {
        C18191 c18191;
        if (continuation instanceof C18191) {
            c18191 = (C18191) continuation;
            int i3 = c18191.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c18191.label = i3 - Integer.MIN_VALUE;
            } else {
                c18191 = new C18191(continuation);
            }
        } else {
            c18191 = new C18191(continuation);
        }
        Object objVisualization = c18191.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c18191.label;
        try {
            if (i10 == 0) {
                f.b(objVisualization);
                PersonalizationApi personalizationApi = this.personalizationApi;
                c18191.label = 1;
                objVisualization = personalizationApi.visualization(c18191);
                if (objVisualization == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objVisualization);
            }
            Response response = (Response) objVisualization;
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
