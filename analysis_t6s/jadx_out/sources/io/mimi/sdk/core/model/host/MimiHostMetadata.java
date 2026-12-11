package io.mimi.sdk.core.model.host;

import kotlin.Metadata;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/model/host/MimiHostMetadata;", "", "bluetooth", "Lio/mimi/sdk/core/model/host/MimiBluetoothMetadata;", "(Lio/mimi/sdk/core/model/host/MimiBluetoothMetadata;)V", "getBluetooth", "()Lio/mimi/sdk/core/model/host/MimiBluetoothMetadata;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiHostMetadata {
    private final MimiBluetoothMetadata bluetooth;

    public MimiHostMetadata(MimiBluetoothMetadata bluetooth) {
        h.g(bluetooth, "bluetooth");
        this.bluetooth = bluetooth;
    }

    public static /* synthetic */ MimiHostMetadata copy$default(MimiHostMetadata mimiHostMetadata, MimiBluetoothMetadata mimiBluetoothMetadata, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mimiBluetoothMetadata = mimiHostMetadata.bluetooth;
        }
        return mimiHostMetadata.copy(mimiBluetoothMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiBluetoothMetadata getBluetooth() {
        return this.bluetooth;
    }

    public final MimiHostMetadata copy(MimiBluetoothMetadata bluetooth) {
        h.g(bluetooth, "bluetooth");
        return new MimiHostMetadata(bluetooth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MimiHostMetadata) && h.b(this.bluetooth, ((MimiHostMetadata) other).bluetooth);
    }

    public final MimiBluetoothMetadata getBluetooth() {
        return this.bluetooth;
    }

    public int hashCode() {
        return this.bluetooth.hashCode();
    }

    public String toString() {
        return "MimiHostMetadata(bluetooth=" + this.bluetooth + ')';
    }
}
