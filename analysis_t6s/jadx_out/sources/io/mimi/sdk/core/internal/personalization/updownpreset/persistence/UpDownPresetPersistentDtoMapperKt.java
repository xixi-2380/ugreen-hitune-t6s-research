package io.mimi.sdk.core.internal.personalization.updownpreset.persistence;

import io.mimi.sdk.core.model.personalization.updown.Default;
import io.mimi.sdk.core.model.personalization.updown.Down;
import io.mimi.sdk.core.model.personalization.updown.Presets;
import io.mimi.sdk.core.model.personalization.updown.Up;
import io.mimi.sdk.core.model.personalization.updown.UpDownPreset;
import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0000\u001a\f\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¨\u0006\u000f"}, d2 = {"toMetadata", "Lio/mimi/sdk/core/model/personalization/updown/Metadata;", "metadataPersistentDto", "Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/MetadataPersistentDto;", "toMetadataDto", "metadata", "toPresets", "Lio/mimi/sdk/core/model/personalization/updown/Presets;", "presets", "Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetsPersistentDto;", "toPresetsDto", "fromPersistentDto", "Lio/mimi/sdk/core/model/personalization/updown/UpDownPreset;", "Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/UpDownPresetPersistentDto;", "toPersistentDto", "libcore_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UpDownPresetPersistentDtoMapperKt {
    public static final UpDownPreset fromPersistentDto(UpDownPresetPersistentDto upDownPresetPersistentDto) {
        h.g(upDownPresetPersistentDto, "<this>");
        return new UpDownPreset(toMetadata(upDownPresetPersistentDto.getMetadata()), toPresets(upDownPresetPersistentDto.getPresets()));
    }

    private static final io.mimi.sdk.core.model.personalization.updown.Metadata toMetadata(MetadataPersistentDto metadataPersistentDto) {
        return new io.mimi.sdk.core.model.personalization.updown.Metadata(metadataPersistentDto.getName(), metadataPersistentDto.getTechLevel(), metadataPersistentDto.getVersion());
    }

    private static final MetadataPersistentDto toMetadataDto(io.mimi.sdk.core.model.personalization.updown.Metadata metadata) {
        return new MetadataPersistentDto(metadata.getName(), metadata.getTechLevel(), metadata.getVersion());
    }

    public static final UpDownPresetPersistentDto toPersistentDto(UpDownPreset upDownPreset) {
        h.g(upDownPreset, "<this>");
        return new UpDownPresetPersistentDto(toMetadataDto(upDownPreset.getMetadata()), toPresetsDto(upDownPreset.getPresets()));
    }

    private static final Presets toPresets(PresetsPersistentDto presetsPersistentDto) {
        PresetPersistentDto presetPersistentDto = presetsPersistentDto.getDefault();
        Default r3 = presetPersistentDto != null ? new Default(presetPersistentDto.getPayload()) : null;
        PresetPersistentDto down = presetsPersistentDto.getDown();
        Down down2 = down != null ? new Down(down.getPayload()) : null;
        PresetPersistentDto up = presetsPersistentDto.getUp();
        return new Presets(r3, down2, up != null ? new Up(up.getPayload()) : null);
    }

    private static final PresetsPersistentDto toPresetsDto(Presets presets) {
        Default r3 = presets.getDefault();
        PresetPersistentDto presetPersistentDto = r3 != null ? new PresetPersistentDto(r3.getPayload()) : null;
        Down down = presets.getDown();
        PresetPersistentDto presetPersistentDto2 = down != null ? new PresetPersistentDto(down.getPayload()) : null;
        Up up = presets.getUp();
        return new PresetsPersistentDto(presetPersistentDto, presetPersistentDto2, up != null ? new PresetPersistentDto(up.getPayload()) : null);
    }
}
