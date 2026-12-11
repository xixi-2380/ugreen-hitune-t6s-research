package io.mimi.sdk.core.internal.processing.automatic.features;

import b3.s;
import com.ugreen.unisdk.h6magic.utlis.g;
import io.mimi.proto.v1.MimiProto;
import io.mimi.sdk.core.internal.processing.automatic.e;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;
import p050db.d;
import p118ib.c;
import p140kb.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f31444a;

    public b(g gVar) {
        this.f31444a = gVar;
    }

    public final s a(d dVar, e eVar, p140kb.a aVar, p140kb.b applicators, f applicators2, p140kb.d applicators3) {
        p035cb.b bVar;
        c cVar;
        p050db.a aVar2;
        p140kb.c cVar2;
        p050db.c cVar3;
        p140kb.g gVar;
        p050db.b bVar2;
        String definedPreset;
        if (dVar == null || eVar == null) {
            return null;
        }
        MimiProto.VoiceClarityFeature voiceClarityFeature = dVar.f30139a;
        MimiProto.VoiceClarityFeature voiceClarityFeature2 = voiceClarityFeature.hasAmbient() ? voiceClarityFeature : null;
        if (voiceClarityFeature2 != null) {
            MimiProto.Personalization ambient = voiceClarityFeature2.getAmbient();
            h.f(ambient, "it.ambient");
            bVar = new p035cb.b(ambient);
        } else {
            bVar = null;
        }
        if (bVar != null) {
            MimiProto.Personalization personalization = bVar.f14192a;
            boolean isEnabled = personalization.getIsEnabled();
            double intensity = personalization.getIntensity();
            MimiProto.Preset preset = personalization.getPreset();
            h.f(preset, "personalizationState.preset");
            MimiProto.Preset.PayloadCase payloadCase = preset.getPayloadCase();
            int i3 = payloadCase == null ? -1 : io.mimi.sdk.core.internal.processing.automatic.bindings.a.f31443a[payloadCase.ordinal()];
            if (i3 == 1) {
                definedPreset = preset.getDefinedPreset();
            } else {
                if (i3 != 2 && i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                definedPreset = null;
            }
            cVar = new c(isEnabled, intensity, definedPreset != null ? new Personalization.PersonalizationPreset(definedPreset) : null);
        } else {
            cVar = null;
        }
        MimiProto.VoiceClarityFeature voiceClarityFeature3 = voiceClarityFeature.hasDenoiser() ? voiceClarityFeature : null;
        if (voiceClarityFeature3 != null) {
            MimiProto.Denoiser denoiser = voiceClarityFeature3.getDenoiser();
            h.f(denoiser, "it.denoiser");
            aVar2 = new p050db.a(denoiser);
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            MimiProto.Denoiser denoiser2 = aVar2.f30136a;
            cVar2 = new p140kb.c(denoiser2.getIsEnabled(), denoiser2.getIntensity());
        } else {
            cVar2 = null;
        }
        MimiProto.VoiceClarityFeature voiceClarityFeature4 = voiceClarityFeature.hasOvad() ? voiceClarityFeature : null;
        if (voiceClarityFeature4 != null) {
            MimiProto.OwnVoiceActivityDetector ovad = voiceClarityFeature4.getOvad();
            h.f(ovad, "it.ovad");
            cVar3 = new p050db.c(ovad);
        } else {
            cVar3 = null;
        }
        if (cVar3 != null) {
            MimiProto.OwnVoiceActivityDetector ownVoiceActivityDetector = cVar3.f30138a;
            gVar = new p140kb.g(ownVoiceActivityDetector.getIsEnabled(), ownVoiceActivityDetector.getAttenuation());
        } else {
            gVar = null;
        }
        if (!voiceClarityFeature.hasOutputGain()) {
            voiceClarityFeature = null;
        }
        if (voiceClarityFeature != null) {
            MimiProto.OutputGain outputGain = voiceClarityFeature.getOutputGain();
            h.f(outputGain, "it.outputGain");
            bVar2 = new p050db.b(outputGain);
        } else {
            bVar2 = null;
        }
        p140kb.e eVar2 = bVar2 != null ? new p140kb.e(bVar2.f30137a.getGain()) : null;
        p095h3.c cVar4 = cVar != null ? new p095h3.c(cVar, (io.mimi.sdk.core.internal.processing.datasource.a) null, aVar) : null;
        if (cVar2 != null) {
            h.g(applicators, "applicators");
            throw null;
        }
        if (gVar != null) {
            h.g(applicators2, "applicators");
            throw null;
        }
        if (eVar2 == null) {
            return new s(cVar4);
        }
        h.g(applicators3, "applicators");
        throw null;
    }
}
