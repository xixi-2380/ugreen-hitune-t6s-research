package io.mimi.sdk.core.api.personalization.updownpreset;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.squareup.moshi.h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lio/mimi/sdk/core/api/personalization/updownpreset/PresetsDto;", "", "default", "Lio/mimi/sdk/core/api/personalization/updownpreset/DefaultDto;", "down", "Lio/mimi/sdk/core/api/personalization/updownpreset/DownDto;", MapBundleKey.OfflineMapKey.OFFLINE_UPDATE, "Lio/mimi/sdk/core/api/personalization/updownpreset/UpDto;", "(Lio/mimi/sdk/core/api/personalization/updownpreset/DefaultDto;Lio/mimi/sdk/core/api/personalization/updownpreset/DownDto;Lio/mimi/sdk/core/api/personalization/updownpreset/UpDto;)V", "getDefault", "()Lio/mimi/sdk/core/api/personalization/updownpreset/DefaultDto;", "getDown", "()Lio/mimi/sdk/core/api/personalization/updownpreset/DownDto;", "getUp", "()Lio/mimi/sdk/core/api/personalization/updownpreset/UpDto;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PresetsDto {
    private final DefaultDto default;
    private final DownDto down;
    private final UpDto up;

    public PresetsDto() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PresetsDto copy$default(PresetsDto presetsDto, DefaultDto defaultDto, DownDto downDto, UpDto upDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            defaultDto = presetsDto.default;
        }
        if ((i3 & 2) != 0) {
            downDto = presetsDto.down;
        }
        if ((i3 & 4) != 0) {
            upDto = presetsDto.up;
        }
        return presetsDto.copy(defaultDto, downDto, upDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DefaultDto getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DownDto getDown() {
        return this.down;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UpDto getUp() {
        return this.up;
    }

    public final PresetsDto copy(@h(name = "default") DefaultDto defaultDto, @h(name = "down") DownDto down, @h(name = MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) UpDto up) {
        return new PresetsDto(defaultDto, down, up);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresetsDto)) {
            return false;
        }
        PresetsDto presetsDto = (PresetsDto) other;
        return kotlin.jvm.internal.h.b(this.default, presetsDto.default) && kotlin.jvm.internal.h.b(this.down, presetsDto.down) && kotlin.jvm.internal.h.b(this.up, presetsDto.up);
    }

    public final DefaultDto getDefault() {
        return this.default;
    }

    public final DownDto getDown() {
        return this.down;
    }

    public final UpDto getUp() {
        return this.up;
    }

    public int hashCode() {
        DefaultDto defaultDto = this.default;
        int iHashCode = (defaultDto == null ? 0 : defaultDto.hashCode()) * 31;
        DownDto downDto = this.down;
        int iHashCode2 = (iHashCode + (downDto == null ? 0 : downDto.hashCode())) * 31;
        UpDto upDto = this.up;
        return iHashCode2 + (upDto != null ? upDto.hashCode() : 0);
    }

    public String toString() {
        return "PresetsDto(default=" + this.default + ", down=" + this.down + ", up=" + this.up + ')';
    }

    public PresetsDto(@h(name = "default") DefaultDto defaultDto, @h(name = "down") DownDto downDto, @h(name = MapBundleKey.OfflineMapKey.OFFLINE_UPDATE) UpDto upDto) {
        this.default = defaultDto;
        this.down = downDto;
        this.up = upDto;
    }

    public /* synthetic */ PresetsDto(DefaultDto defaultDto, DownDto downDto, UpDto upDto, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : defaultDto, (i3 & 2) != 0 ? null : downDto, (i3 & 4) != 0 ? null : upDto);
    }
}
