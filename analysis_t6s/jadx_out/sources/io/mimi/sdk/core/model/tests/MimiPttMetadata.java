package io.mimi.sdk.core.model.tests;

import io.mimi.sdk.core.model.headphones.MimiHeadphoneMetadata;
import io.mimi.sdk.core.model.host.MimiBluetoothMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lio/mimi/sdk/core/model/tests/MimiPttMetadata;", "", "headphone", "Lio/mimi/sdk/core/model/headphones/MimiHeadphoneMetadata;", "bluetooth", "Lio/mimi/sdk/core/model/host/MimiBluetoothMetadata;", "(Lio/mimi/sdk/core/model/headphones/MimiHeadphoneMetadata;Lio/mimi/sdk/core/model/host/MimiBluetoothMetadata;)V", "getBluetooth", "()Lio/mimi/sdk/core/model/host/MimiBluetoothMetadata;", "getHeadphone", "()Lio/mimi/sdk/core/model/headphones/MimiHeadphoneMetadata;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MimiPttMetadata {
    private final MimiBluetoothMetadata bluetooth;
    private final MimiHeadphoneMetadata headphone;

    public MimiPttMetadata(MimiHeadphoneMetadata headphone, MimiBluetoothMetadata bluetooth) {
        h.g(headphone, "headphone");
        h.g(bluetooth, "bluetooth");
        this.headphone = headphone;
        this.bluetooth = bluetooth;
    }

    public static /* synthetic */ MimiPttMetadata copy$default(MimiPttMetadata mimiPttMetadata, MimiHeadphoneMetadata mimiHeadphoneMetadata, MimiBluetoothMetadata mimiBluetoothMetadata, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mimiHeadphoneMetadata = mimiPttMetadata.headphone;
        }
        if ((i3 & 2) != 0) {
            mimiBluetoothMetadata = mimiPttMetadata.bluetooth;
        }
        return mimiPttMetadata.copy(mimiHeadphoneMetadata, mimiBluetoothMetadata);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MimiHeadphoneMetadata getHeadphone() {
        return this.headphone;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MimiBluetoothMetadata getBluetooth() {
        return this.bluetooth;
    }

    public final MimiPttMetadata copy(MimiHeadphoneMetadata headphone, MimiBluetoothMetadata bluetooth) {
        h.g(headphone, "headphone");
        h.g(bluetooth, "bluetooth");
        return new MimiPttMetadata(headphone, bluetooth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MimiPttMetadata)) {
            return false;
        }
        MimiPttMetadata mimiPttMetadata = (MimiPttMetadata) other;
        return h.b(this.headphone, mimiPttMetadata.headphone) && h.b(this.bluetooth, mimiPttMetadata.bluetooth);
    }

    public final MimiBluetoothMetadata getBluetooth() {
        return this.bluetooth;
    }

    public final MimiHeadphoneMetadata getHeadphone() {
        return this.headphone;
    }

    public int hashCode() {
        return this.bluetooth.hashCode() + (this.headphone.hashCode() * 31);
    }

    public String toString() {
        return "MimiPttMetadata(headphone=" + this.headphone + ", bluetooth=" + this.bluetooth + ')';
    }
}
