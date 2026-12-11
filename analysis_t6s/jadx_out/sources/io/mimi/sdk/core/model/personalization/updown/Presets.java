package io.mimi.sdk.core.model.personalization.updown;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lio/mimi/sdk/core/model/personalization/updown/Presets;", "", "default", "Lio/mimi/sdk/core/model/personalization/updown/Default;", "down", "Lio/mimi/sdk/core/model/personalization/updown/Down;", MapBundleKey.OfflineMapKey.OFFLINE_UPDATE, "Lio/mimi/sdk/core/model/personalization/updown/Up;", "(Lio/mimi/sdk/core/model/personalization/updown/Default;Lio/mimi/sdk/core/model/personalization/updown/Down;Lio/mimi/sdk/core/model/personalization/updown/Up;)V", "getDefault", "()Lio/mimi/sdk/core/model/personalization/updown/Default;", "getDown", "()Lio/mimi/sdk/core/model/personalization/updown/Down;", "getUp", "()Lio/mimi/sdk/core/model/personalization/updown/Up;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Presets {
    private final Default default;
    private final Down down;
    private final Up up;

    public Presets() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Presets copy$default(Presets presets, Default r3, Down down, Up up, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            r3 = presets.default;
        }
        if ((i3 & 2) != 0) {
            down = presets.down;
        }
        if ((i3 & 4) != 0) {
            up = presets.up;
        }
        return presets.copy(r3, down, up);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Default getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Down getDown() {
        return this.down;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Up getUp() {
        return this.up;
    }

    public final Presets copy(Default r3, Down down, Up up) {
        return new Presets(r3, down, up);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Presets)) {
            return false;
        }
        Presets presets = (Presets) other;
        return h.b(this.default, presets.default) && h.b(this.down, presets.down) && h.b(this.up, presets.up);
    }

    public final Default getDefault() {
        return this.default;
    }

    public final Down getDown() {
        return this.down;
    }

    public final Up getUp() {
        return this.up;
    }

    public int hashCode() {
        Default r3 = this.default;
        int iHashCode = (r3 == null ? 0 : r3.hashCode()) * 31;
        Down down = this.down;
        int iHashCode2 = (iHashCode + (down == null ? 0 : down.hashCode())) * 31;
        Up up = this.up;
        return iHashCode2 + (up != null ? up.hashCode() : 0);
    }

    public String toString() {
        return "Presets(default=" + this.default + ", down=" + this.down + ", up=" + this.up + ')';
    }

    public Presets(Default r3, Down down, Up up) {
        this.default = r3;
        this.down = down;
        this.up = up;
    }

    public /* synthetic */ Presets(Default r3, Down down, Up up, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : r3, (i3 & 2) != 0 ? null : down, (i3 & 4) != 0 ? null : up);
    }
}
