package com.realsil.sdk.bbpro.core.spp;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.os.ParcelUuid;
import androidx.media3.common.d;
import java.util.Locale;
import java.util.UUID;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SppTransportConnParams {
    public static final int TRANSPORT_AUTO = 0;
    public static final int TRANSPORT_VENDOR = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BluetoothSocket f25350b;
    public UUID c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25355h;
    public static final ParcelUuid WELL_KNOWN_SPP_UUID = ParcelUuid.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public static final UUID RTK_VENDOR_SPP_UUID = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");
    public static final UUID VENDOR_SPP_UUID = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f25356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public BluetoothSocket f25357b;
        public UUID c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f25358d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f25359e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f25360f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f25361g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f25362h;

        public Builder(String str) {
            this.f25356a = "";
            this.c = SppTransportConnParams.RTK_VENDOR_SPP_UUID;
            this.f25358d = false;
            this.f25359e = 0;
            this.f25360f = true;
            this.f25361g = 0;
            this.f25362h = true;
            this.f25356a = str;
        }

        public Builder bluetoothDevice(String str) {
            this.f25356a = str;
            return this;
        }

        public Builder bluetoothSocket(BluetoothSocket bluetoothSocket) {
            this.f25357b = bluetoothSocket;
            return this;
        }

        public SppTransportConnParams build() {
            return new SppTransportConnParams(this.f25356a, this.f25357b, this.c, this.f25358d, this.f25359e, this.f25360f, this.f25361g, this.f25362h);
        }

        public Builder createBond(boolean z10, int i3) {
            this.f25360f = z10;
            this.f25361g = i3;
            return this;
        }

        public Builder createConnectionIgnoreBondResult(boolean z10) {
            this.f25362h = z10;
            return this;
        }

        public Builder freshUuid(boolean z10) {
            this.f25358d = z10;
            return this;
        }

        public Builder transport(int i3) {
            this.f25359e = i3;
            return this;
        }

        public Builder uuid(UUID uuid) {
            if (uuid != null) {
                this.c = uuid;
            }
            return this;
        }

        @Deprecated
        public Builder bluetoothDevice(BluetoothDevice bluetoothDevice) {
            this.f25356a = bluetoothDevice.getAddress();
            return this;
        }

        public Builder(BluetoothSocket bluetoothSocket) {
            this.f25356a = "";
            this.c = SppTransportConnParams.RTK_VENDOR_SPP_UUID;
            this.f25358d = false;
            this.f25359e = 0;
            this.f25360f = true;
            this.f25361g = 0;
            this.f25362h = true;
            this.f25357b = bluetoothSocket;
        }
    }

    public BluetoothSocket getBluetoothSocket() {
        return this.f25350b;
    }

    public int getCreateBondTransport() {
        return this.f25354g;
    }

    public String getDeviceAddress() {
        return this.f25349a;
    }

    public int getTransport() {
        return this.f25352e;
    }

    public UUID getUuid() {
        return this.c;
    }

    public boolean isCreateBondBeforeConnection() {
        return this.f25353f;
    }

    public boolean isCreateConnectionIgnoreBondResult() {
        return this.f25355h;
    }

    public boolean isFreshUuid() {
        return this.f25351d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SppTransportConnParams {\n\n\tdevice:");
        sb2.append(a.j(this.f25349a));
        UUID uuid = this.c;
        if (uuid != null) {
            Locale locale = Locale.US;
            String string = uuid.toString();
            boolean z10 = this.f25351d;
            int i3 = this.f25352e;
            StringBuilder sbP = d.p("\n\tuuid:", string, ", fresh=", z10, ", transport=");
            sbP.append(i3);
            sb2.append(sbP.toString());
        }
        Locale locale2 = Locale.US;
        sb2.append("\n\tcreateBond,transport=" + this.f25354g + ", beforeConnection=" + this.f25353f);
        sb2.append("\n}");
        return sb2.toString();
    }

    public SppTransportConnParams(String str, BluetoothSocket bluetoothSocket, UUID uuid, boolean z10, int i3, boolean z11, int i10, boolean z12) {
        this.f25349a = str;
        this.f25350b = bluetoothSocket;
        this.c = uuid;
        this.f25351d = z10;
        this.f25352e = i3;
        this.f25353f = z11;
        this.f25354g = i10;
        this.f25355h = z12;
    }
}
