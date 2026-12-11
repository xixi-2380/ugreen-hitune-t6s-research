package io.mimi.sdk.core.api.tests;

import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/api/tests/HostDto;", "", "bluetooth", "Lio/mimi/sdk/core/api/tests/BluetoothDto;", "(Lio/mimi/sdk/core/api/tests/BluetoothDto;)V", "getBluetooth", "()Lio/mimi/sdk/core/api/tests/BluetoothDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HostDto {
    private final BluetoothDto bluetooth;

    public HostDto(BluetoothDto bluetoothDto) {
        this.bluetooth = bluetoothDto;
    }

    public static /* synthetic */ HostDto copy$default(HostDto hostDto, BluetoothDto bluetoothDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            bluetoothDto = hostDto.bluetooth;
        }
        return hostDto.copy(bluetoothDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BluetoothDto getBluetooth() {
        return this.bluetooth;
    }

    public final HostDto copy(BluetoothDto bluetooth) {
        return new HostDto(bluetooth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HostDto) && h.b(this.bluetooth, ((HostDto) other).bluetooth);
    }

    public final BluetoothDto getBluetooth() {
        return this.bluetooth;
    }

    public int hashCode() {
        BluetoothDto bluetoothDto = this.bluetooth;
        if (bluetoothDto == null) {
            return 0;
        }
        return bluetoothDto.hashCode();
    }

    public String toString() {
        return "HostDto(bluetooth=" + this.bluetooth + ')';
    }
}
