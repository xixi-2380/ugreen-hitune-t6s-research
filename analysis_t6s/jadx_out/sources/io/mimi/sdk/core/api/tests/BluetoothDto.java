package io.mimi.sdk.core.api.tests;

import kotlin.Metadata;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lio/mimi/sdk/core/api/tests/BluetoothDto;", "", "absoluteVolumeSupportStatus", "Lio/mimi/sdk/core/api/tests/AbsoluteVolumeSupportStatusDto;", "(Lio/mimi/sdk/core/api/tests/AbsoluteVolumeSupportStatusDto;)V", "getAbsoluteVolumeSupportStatus", "()Lio/mimi/sdk/core/api/tests/AbsoluteVolumeSupportStatusDto;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class BluetoothDto {
    private final AbsoluteVolumeSupportStatusDto absoluteVolumeSupportStatus;

    public BluetoothDto(AbsoluteVolumeSupportStatusDto absoluteVolumeSupportStatusDto) {
        this.absoluteVolumeSupportStatus = absoluteVolumeSupportStatusDto;
    }

    public static /* synthetic */ BluetoothDto copy$default(BluetoothDto bluetoothDto, AbsoluteVolumeSupportStatusDto absoluteVolumeSupportStatusDto, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            absoluteVolumeSupportStatusDto = bluetoothDto.absoluteVolumeSupportStatus;
        }
        return bluetoothDto.copy(absoluteVolumeSupportStatusDto);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AbsoluteVolumeSupportStatusDto getAbsoluteVolumeSupportStatus() {
        return this.absoluteVolumeSupportStatus;
    }

    public final BluetoothDto copy(AbsoluteVolumeSupportStatusDto absoluteVolumeSupportStatus) {
        return new BluetoothDto(absoluteVolumeSupportStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BluetoothDto) && this.absoluteVolumeSupportStatus == ((BluetoothDto) other).absoluteVolumeSupportStatus;
    }

    public final AbsoluteVolumeSupportStatusDto getAbsoluteVolumeSupportStatus() {
        return this.absoluteVolumeSupportStatus;
    }

    public int hashCode() {
        AbsoluteVolumeSupportStatusDto absoluteVolumeSupportStatusDto = this.absoluteVolumeSupportStatus;
        if (absoluteVolumeSupportStatusDto == null) {
            return 0;
        }
        return absoluteVolumeSupportStatusDto.hashCode();
    }

    public String toString() {
        return "BluetoothDto(absoluteVolumeSupportStatus=" + this.absoluteVolumeSupportStatus + ')';
    }
}
