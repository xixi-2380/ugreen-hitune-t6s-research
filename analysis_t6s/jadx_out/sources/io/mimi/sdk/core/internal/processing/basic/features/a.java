package io.mimi.sdk.core.internal.processing.basic.features;

import io.mimi.sdk.core.internal.processing.basic.persistence.ProcessingParameterPersistentDto;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements jb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f31448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f31449b;
    public final Function1 c;

    public a(final b bVar) {
        this.f31448a = new Function1() { // from class: io.mimi.sdk.core.internal.processing.basic.features.BasicSoundPersonalizationFeatureFactoryImpl$create$soundPersonalizationFeature$2$onIsEnabledChanged$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return m.f33901a;
            }

            public final void invoke(boolean z10) {
                io.mimi.sdk.core.internal.processing.basic.persistence.a aVar = bVar.f31451b;
                h.g(aVar, "<this>");
                ((io.mimi.sdk.core.internal.processing.basic.persistence.b) aVar).c(new ProcessingParameterPersistentDto.IsEnabled(z10));
            }
        };
        this.f31449b = new Function1() { // from class: io.mimi.sdk.core.internal.processing.basic.features.BasicSoundPersonalizationFeatureFactoryImpl$create$soundPersonalizationFeature$2$onIntensityChanged$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).doubleValue());
                return m.f33901a;
            }

            public final void invoke(double d10) {
                io.mimi.sdk.core.internal.processing.basic.persistence.a aVar = bVar.f31451b;
                h.g(aVar, "<this>");
                ((io.mimi.sdk.core.internal.processing.basic.persistence.b) aVar).c(new ProcessingParameterPersistentDto.Intensity(d10));
            }
        };
        this.c = new Function1() { // from class: io.mimi.sdk.core.internal.processing.basic.features.BasicSoundPersonalizationFeatureFactoryImpl$create$soundPersonalizationFeature$2$onPresetChanged$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Personalization.PersonalizationPreset) obj);
                return m.f33901a;
            }

            public final void invoke(Personalization.PersonalizationPreset personalizationPreset) {
                io.mimi.sdk.core.internal.processing.basic.persistence.a aVar = bVar.f31451b;
                h.g(aVar, "<this>");
                if (personalizationPreset == null) {
                    ((io.mimi.sdk.core.internal.processing.basic.persistence.b) aVar).b(k.f33897a.b(ProcessingParameterPersistentDto.Preset.class));
                } else {
                    ((io.mimi.sdk.core.internal.processing.basic.persistence.b) aVar).c(new ProcessingParameterPersistentDto.Preset(personalizationPreset));
                }
            }
        };
    }
}
