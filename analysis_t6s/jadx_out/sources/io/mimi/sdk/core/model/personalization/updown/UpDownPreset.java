package io.mimi.sdk.core.model.personalization.updown;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/model/personalization/updown/UpDownPreset;", "", "metadata", "Lio/mimi/sdk/core/model/personalization/updown/Metadata;", "presets", "Lio/mimi/sdk/core/model/personalization/updown/Presets;", "(Lio/mimi/sdk/core/model/personalization/updown/Metadata;Lio/mimi/sdk/core/model/personalization/updown/Presets;)V", "getMetadata", "()Lio/mimi/sdk/core/model/personalization/updown/Metadata;", "getPresets", "()Lio/mimi/sdk/core/model/personalization/updown/Presets;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class UpDownPreset {
    private final Metadata metadata;
    private final Presets presets;

    public UpDownPreset(Metadata metadata, Presets presets) {
        h.g(metadata, "metadata");
        h.g(presets, "presets");
        this.metadata = metadata;
        this.presets = presets;
    }

    public static /* synthetic */ UpDownPreset copy$default(UpDownPreset upDownPreset, Metadata metadata, Presets presets, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            metadata = upDownPreset.metadata;
        }
        if ((i3 & 2) != 0) {
            presets = upDownPreset.presets;
        }
        return upDownPreset.copy(metadata, presets);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Metadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Presets getPresets() {
        return this.presets;
    }

    public final UpDownPreset copy(Metadata metadata, Presets presets) {
        h.g(metadata, "metadata");
        h.g(presets, "presets");
        return new UpDownPreset(metadata, presets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpDownPreset)) {
            return false;
        }
        UpDownPreset upDownPreset = (UpDownPreset) other;
        return h.b(this.metadata, upDownPreset.metadata) && h.b(this.presets, upDownPreset.presets);
    }

    public final Metadata getMetadata() {
        return this.metadata;
    }

    public final Presets getPresets() {
        return this.presets;
    }

    public int hashCode() {
        return this.presets.hashCode() + (this.metadata.hashCode() * 31);
    }

    public String toString() {
        return "UpDownPreset(metadata=" + this.metadata + ", presets=" + this.presets + ')';
    }
}
