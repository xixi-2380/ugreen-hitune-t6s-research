package io.mimi.sdk.core.internal.personalization.updownpreset.persistence;

import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/UpDownPresetPersistentDto;", "", "metadata", "Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/MetadataPersistentDto;", "presets", "Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetsPersistentDto;", "(Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/MetadataPersistentDto;Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetsPersistentDto;)V", "getMetadata", "()Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/MetadataPersistentDto;", "getPresets", "()Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetsPersistentDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UpDownPresetPersistentDto {
    private final MetadataPersistentDto metadata;
    private final PresetsPersistentDto presets;

    public UpDownPresetPersistentDto(MetadataPersistentDto metadata, PresetsPersistentDto presets) {
        h.g(metadata, "metadata");
        h.g(presets, "presets");
        this.metadata = metadata;
        this.presets = presets;
    }

    public static /* synthetic */ UpDownPresetPersistentDto copy$default(UpDownPresetPersistentDto upDownPresetPersistentDto, MetadataPersistentDto metadataPersistentDto, PresetsPersistentDto presetsPersistentDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            metadataPersistentDto = upDownPresetPersistentDto.metadata;
        }
        if ((i3 & 2) != 0) {
            presetsPersistentDto = upDownPresetPersistentDto.presets;
        }
        return upDownPresetPersistentDto.copy(metadataPersistentDto, presetsPersistentDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MetadataPersistentDto getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PresetsPersistentDto getPresets() {
        return this.presets;
    }

    public final UpDownPresetPersistentDto copy(MetadataPersistentDto metadata, PresetsPersistentDto presets) {
        h.g(metadata, "metadata");
        h.g(presets, "presets");
        return new UpDownPresetPersistentDto(metadata, presets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpDownPresetPersistentDto)) {
            return false;
        }
        UpDownPresetPersistentDto upDownPresetPersistentDto = (UpDownPresetPersistentDto) other;
        return h.b(this.metadata, upDownPresetPersistentDto.metadata) && h.b(this.presets, upDownPresetPersistentDto.presets);
    }

    public final MetadataPersistentDto getMetadata() {
        return this.metadata;
    }

    public final PresetsPersistentDto getPresets() {
        return this.presets;
    }

    public int hashCode() {
        return this.presets.hashCode() + (this.metadata.hashCode() * 31);
    }

    public String toString() {
        return "UpDownPresetPersistentDto(metadata=" + this.metadata + ", presets=" + this.presets + ')';
    }
}
