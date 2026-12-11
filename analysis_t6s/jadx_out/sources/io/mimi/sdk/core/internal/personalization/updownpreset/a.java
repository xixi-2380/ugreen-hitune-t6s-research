package io.mimi.sdk.core.internal.personalization.updownpreset;

import io.mimi.sdk.common.observable.c;
import io.mimi.sdk.core.internal.personalization.updownpreset.persistence.UpDownPresetPersistentDto;
import io.mimi.sdk.core.internal.personalization.updownpreset.persistence.UpDownPresetPersistentDtoMapperKt;
import io.mimi.sdk.core.model.personalization.updown.UpDownPreset;
import io.mimi.sdk.core.securestore.b;
import kotlin.Lazy;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f31437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f31438b;

    public a(b upDownPresetStore) {
        h.g(upDownPresetStore, "upDownPresetStore");
        this.f31437a = upDownPresetStore;
        this.f31438b = d.b(new p051dc.a() { // from class: io.mimi.sdk.core.internal.personalization.updownpreset.UpDownPresetRepositoryImpl$upDownPresets$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [io.mimi.sdk.core.internal.personalization.updownpreset.UpDownPresetRepositoryImpl$upDownPresets$2$1, kotlin.jvm.internal.Lambda] */
            @Override // p051dc.a
            public final c invoke() {
                UpDownPresetPersistentDto upDownPresets = this.this$0.f31437a.getUpDownPresets();
                c cVar = new c(new Oa.a(upDownPresets != null ? UpDownPresetPersistentDtoMapperKt.fromPersistentDto(upDownPresets) : null), "upDownPresets");
                final a aVar = this.this$0;
                cVar.f31324d = new Function1() { // from class: io.mimi.sdk.core.internal.personalization.updownpreset.UpDownPresetRepositoryImpl$upDownPresets$2.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Oa.a) obj);
                        return m.f33901a;
                    }

                    public final void invoke(Oa.a it) {
                        h.g(it, "it");
                        b bVar = aVar.f31437a;
                        UpDownPreset upDownPreset = (UpDownPreset) it.f3916a;
                        bVar.setUpDownPresets(upDownPreset != null ? UpDownPresetPersistentDtoMapperKt.toPersistentDto(upDownPreset) : null);
                    }
                };
                return cVar;
            }
        });
    }
}
