package io.mimi.sdk.core.model.headphones;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lio/mimi/sdk/core/model/headphones/MimiHeadphoneMetadata;", "", "id", "", "connectionType", "Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;", "(Ljava/lang/String;Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;)V", "getConnectionType", "()Lio/mimi/sdk/core/model/headphones/Headphone$ConnectionType;", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiHeadphoneMetadata {
    private final Headphone.ConnectionType connectionType;
    private final String id;

    public MimiHeadphoneMetadata(String id2, Headphone.ConnectionType connectionType) {
        h.g(id2, "id");
        h.g(connectionType, "connectionType");
        this.id = id2;
        this.connectionType = connectionType;
    }

    public static /* synthetic */ MimiHeadphoneMetadata copy$default(MimiHeadphoneMetadata mimiHeadphoneMetadata, String str, Headphone.ConnectionType connectionType, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mimiHeadphoneMetadata.id;
        }
        if ((i3 & 2) != 0) {
            connectionType = mimiHeadphoneMetadata.connectionType;
        }
        return mimiHeadphoneMetadata.copy(str, connectionType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Headphone.ConnectionType getConnectionType() {
        return this.connectionType;
    }

    public final MimiHeadphoneMetadata copy(String id2, Headphone.ConnectionType connectionType) {
        h.g(id2, "id");
        h.g(connectionType, "connectionType");
        return new MimiHeadphoneMetadata(id2, connectionType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiHeadphoneMetadata)) {
            return false;
        }
        MimiHeadphoneMetadata mimiHeadphoneMetadata = (MimiHeadphoneMetadata) other;
        return h.b(this.id, mimiHeadphoneMetadata.id) && this.connectionType == mimiHeadphoneMetadata.connectionType;
    }

    public final Headphone.ConnectionType getConnectionType() {
        return this.connectionType;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.connectionType.hashCode() + (this.id.hashCode() * 31);
    }

    public String toString() {
        return "MimiHeadphoneMetadata(id=" + this.id + ", connectionType=" + this.connectionType + ')';
    }
}
