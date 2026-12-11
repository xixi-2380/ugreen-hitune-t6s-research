package io.mimi.sdk.core.internal.personalization.updownpreset.persistence;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetsPersistentDto;", "", "default", "Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetPersistentDto;", "down", MapBundleKey.OfflineMapKey.OFFLINE_UPDATE, "(Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetPersistentDto;Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetPersistentDto;Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetPersistentDto;)V", "getDefault", "()Lio/mimi/sdk/core/internal/personalization/updownpreset/persistence/PresetPersistentDto;", "getDown", "getUp", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PresetsPersistentDto {
    private final PresetPersistentDto default;
    private final PresetPersistentDto down;
    private final PresetPersistentDto up;

    public PresetsPersistentDto() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PresetsPersistentDto copy$default(PresetsPersistentDto presetsPersistentDto, PresetPersistentDto presetPersistentDto, PresetPersistentDto presetPersistentDto2, PresetPersistentDto presetPersistentDto3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            presetPersistentDto = presetsPersistentDto.default;
        }
        if ((i3 & 2) != 0) {
            presetPersistentDto2 = presetsPersistentDto.down;
        }
        if ((i3 & 4) != 0) {
            presetPersistentDto3 = presetsPersistentDto.up;
        }
        return presetsPersistentDto.copy(presetPersistentDto, presetPersistentDto2, presetPersistentDto3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PresetPersistentDto getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PresetPersistentDto getDown() {
        return this.down;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PresetPersistentDto getUp() {
        return this.up;
    }

    public final PresetsPersistentDto copy(PresetPersistentDto presetPersistentDto, PresetPersistentDto down, PresetPersistentDto up) {
        return new PresetsPersistentDto(presetPersistentDto, down, up);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresetsPersistentDto)) {
            return false;
        }
        PresetsPersistentDto presetsPersistentDto = (PresetsPersistentDto) other;
        return h.b(this.default, presetsPersistentDto.default) && h.b(this.down, presetsPersistentDto.down) && h.b(this.up, presetsPersistentDto.up);
    }

    public final PresetPersistentDto getDefault() {
        return this.default;
    }

    public final PresetPersistentDto getDown() {
        return this.down;
    }

    public final PresetPersistentDto getUp() {
        return this.up;
    }

    public int hashCode() {
        PresetPersistentDto presetPersistentDto = this.default;
        int iHashCode = (presetPersistentDto == null ? 0 : presetPersistentDto.hashCode()) * 31;
        PresetPersistentDto presetPersistentDto2 = this.down;
        int iHashCode2 = (iHashCode + (presetPersistentDto2 == null ? 0 : presetPersistentDto2.hashCode())) * 31;
        PresetPersistentDto presetPersistentDto3 = this.up;
        return iHashCode2 + (presetPersistentDto3 != null ? presetPersistentDto3.hashCode() : 0);
    }

    public String toString() {
        return "PresetsPersistentDto(default=" + this.default + ", down=" + this.down + ", up=" + this.up + ')';
    }

    public PresetsPersistentDto(PresetPersistentDto presetPersistentDto, PresetPersistentDto presetPersistentDto2, PresetPersistentDto presetPersistentDto3) {
        this.default = presetPersistentDto;
        this.down = presetPersistentDto2;
        this.up = presetPersistentDto3;
    }

    public /* synthetic */ PresetsPersistentDto(PresetPersistentDto presetPersistentDto, PresetPersistentDto presetPersistentDto2, PresetPersistentDto presetPersistentDto3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : presetPersistentDto, (i3 & 2) != 0 ? null : presetPersistentDto2, (i3 & 4) != 0 ? null : presetPersistentDto3);
    }
}
