package io.mimi.sdk.core.api.personalization.updownpreset;

import com.squareup.moshi.h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/api/personalization/updownpreset/UpDownPresetDto;", "", "metadata", "Lio/mimi/sdk/core/api/personalization/updownpreset/MetadataDto;", "presets", "Lio/mimi/sdk/core/api/personalization/updownpreset/PresetsDto;", "(Lio/mimi/sdk/core/api/personalization/updownpreset/MetadataDto;Lio/mimi/sdk/core/api/personalization/updownpreset/PresetsDto;)V", "getMetadata", "()Lio/mimi/sdk/core/api/personalization/updownpreset/MetadataDto;", "getPresets", "()Lio/mimi/sdk/core/api/personalization/updownpreset/PresetsDto;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UpDownPresetDto {
    private final MetadataDto metadata;
    private final PresetsDto presets;

    public UpDownPresetDto(@h(name = "metadata") MetadataDto metadata, @h(name = "presets") PresetsDto presets) {
        kotlin.jvm.internal.h.g(metadata, "metadata");
        kotlin.jvm.internal.h.g(presets, "presets");
        this.metadata = metadata;
        this.presets = presets;
    }

    public static /* synthetic */ UpDownPresetDto copy$default(UpDownPresetDto upDownPresetDto, MetadataDto metadataDto, PresetsDto presetsDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            metadataDto = upDownPresetDto.metadata;
        }
        if ((i3 & 2) != 0) {
            presetsDto = upDownPresetDto.presets;
        }
        return upDownPresetDto.copy(metadataDto, presetsDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MetadataDto getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PresetsDto getPresets() {
        return this.presets;
    }

    public final UpDownPresetDto copy(@h(name = "metadata") MetadataDto metadata, @h(name = "presets") PresetsDto presets) {
        kotlin.jvm.internal.h.g(metadata, "metadata");
        kotlin.jvm.internal.h.g(presets, "presets");
        return new UpDownPresetDto(metadata, presets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpDownPresetDto)) {
            return false;
        }
        UpDownPresetDto upDownPresetDto = (UpDownPresetDto) other;
        return kotlin.jvm.internal.h.b(this.metadata, upDownPresetDto.metadata) && kotlin.jvm.internal.h.b(this.presets, upDownPresetDto.presets);
    }

    public final MetadataDto getMetadata() {
        return this.metadata;
    }

    public final PresetsDto getPresets() {
        return this.presets;
    }

    public int hashCode() {
        return this.presets.hashCode() + (this.metadata.hashCode() * 31);
    }

    public String toString() {
        return "UpDownPresetDto(metadata=" + this.metadata + ", presets=" + this.presets + ')';
    }
}
