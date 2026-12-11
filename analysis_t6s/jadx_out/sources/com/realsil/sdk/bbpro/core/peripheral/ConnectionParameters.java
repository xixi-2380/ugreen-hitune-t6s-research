package com.realsil.sdk.bbpro.core.peripheral;

import android.bluetooth.BluetoothSocket;
import androidx.media3.common.d;
import com.realsil.sdk.bbpro.core.gatt.GattTransportConnParams;
import com.realsil.sdk.bbpro.core.spp.SppTransportConnParams;
import java.util.UUID;
import p058e3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ConnectionParameters {
    public static final int CHANNEL_TYPE_GATT = 0;
    public static final int CHANNEL_TYPE_SPP = 1;
    public static final int CHANNEL_TYPE_TCP = 2;
    public static final int CHANNEL_TYPE_UDP = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f25310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25311b;
    public GattTransportConnParams c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SppTransportConnParams f25312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PeripheralParameters f25313e;
    public static final UUID WELL_KNOWN_SPP_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");
    public static final UUID VENDOR_SPP_UUID = UUID.fromString("6A24EEAB-4B65-4693-986B-3C26C352264F");

    public int getChannelType() {
        return this.f25311b;
    }

    public String getDeviceAddress() {
        return this.f25310a;
    }

    public GattTransportConnParams getGattTransportConnParams() {
        return this.c;
    }

    public PeripheralParameters getPeripheralParameters() {
        return this.f25313e;
    }

    public SppTransportConnParams getSppTransportConnParams() {
        return this.f25312d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ConnectionParameters{\n\n\tdevice:");
        sb2.append(a.j(this.f25310a));
        sb2.append("\n\tchannelType=");
        sb2.append(this.f25311b);
        if (this.f25311b == 0) {
            GattTransportConnParams gattTransportConnParams = this.c;
            if (gattTransportConnParams != null) {
                d.A("\n\t", gattTransportConnParams.toString(), sb2);
            }
        } else {
            SppTransportConnParams sppTransportConnParams = this.f25312d;
            if (sppTransportConnParams != null) {
                d.A("\n\t", sppTransportConnParams.toString(), sb2);
            }
        }
        PeripheralParameters peripheralParameters = this.f25313e;
        if (peripheralParameters != null) {
            d.A("\n\t", peripheralParameters.toString(), sb2);
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public ConnectionParameters(String str, int i3, GattTransportConnParams gattTransportConnParams, SppTransportConnParams sppTransportConnParams, PeripheralParameters peripheralParameters) {
        this.f25310a = str;
        this.f25311b = i3;
        this.c = gattTransportConnParams;
        this.f25312d = sppTransportConnParams;
        this.f25313e = peripheralParameters;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f25314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public BluetoothSocket f25315b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public GattTransportConnParams f25316d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public UUID f25317e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f25318f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f25319g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public SppTransportConnParams f25320h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public PeripheralParameters f25321i;

        public Builder(String str) {
            this.c = 1;
            this.f25317e = SppTransportConnParams.VENDOR_SPP_UUID;
            this.f25318f = false;
            this.f25319g = 0;
            this.f25314a = str;
        }

        public Builder bluetoothDevice(String str) {
            this.f25314a = str;
            return this;
        }

        @Deprecated
        public Builder bluetoothSocket(BluetoothSocket bluetoothSocket) {
            this.f25315b = bluetoothSocket;
            return this;
        }

        public ConnectionParameters build() {
            if (this.f25316d == null) {
                this.f25316d = new GattTransportConnParams.Builder(this.f25314a).build();
            }
            if (this.f25320h == null) {
                this.f25320h = new SppTransportConnParams.Builder(this.f25314a).bluetoothSocket(this.f25315b).uuid(this.f25317e).freshUuid(this.f25318f).transport(this.f25319g).build();
            }
            if (this.f25321i == null) {
                this.f25321i = new PeripheralParameters.Builder().build();
            }
            return new ConnectionParameters(this.f25314a, this.c, this.f25316d, this.f25320h, this.f25321i);
        }

        public Builder channelType(int i3) {
            this.c = i3;
            return this;
        }

        @Deprecated
        public Builder freshUuid(boolean z10) {
            this.f25318f = z10;
            return this;
        }

        public Builder gattTransportConnParams(GattTransportConnParams gattTransportConnParams) {
            this.f25316d = gattTransportConnParams;
            return this;
        }

        public Builder peripheralParameters(PeripheralParameters peripheralParameters) {
            this.f25321i = peripheralParameters;
            return this;
        }

        public Builder sppTransportConnParams(SppTransportConnParams sppTransportConnParams) {
            this.f25320h = sppTransportConnParams;
            return this;
        }

        @Deprecated
        public Builder transport(int i3) {
            this.f25319g = i3;
            return this;
        }

        @Deprecated
        public Builder uuid(UUID uuid) {
            if (uuid != null) {
                this.f25317e = uuid;
            }
            return this;
        }

        public Builder(int i3, String str) {
            this.c = 1;
            this.f25317e = SppTransportConnParams.VENDOR_SPP_UUID;
            this.f25318f = false;
            this.f25319g = 0;
            this.c = i3;
            this.f25314a = str;
        }

        public Builder(BluetoothSocket bluetoothSocket) {
            this.c = 1;
            this.f25317e = SppTransportConnParams.VENDOR_SPP_UUID;
            this.f25318f = false;
            this.f25319g = 0;
            this.c = 1;
            this.f25315b = bluetoothSocket;
        }
    }
}
