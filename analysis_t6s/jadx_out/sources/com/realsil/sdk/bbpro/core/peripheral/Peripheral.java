package com.realsil.sdk.bbpro.core.peripheral;

import F6.b;
import android.content.Context;
import com.realsil.sdk.bbpro.core.BeeError;
import com.realsil.sdk.bbpro.core.transportlayer.AckPacket;
import com.realsil.sdk.bbpro.core.transportlayer.Command;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayer;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback;
import com.realsil.sdk.bbpro.core.transportlayer.TransportLayerPacket;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Peripheral {
    public static boolean DBG = true;
    public static boolean VDBG = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PeripheralParameters f25326f;
    public Context mContext;
    public String mDeviceAddress;
    public TransportLayer mTransportLayer;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25323b;
    public int c = this.f25323b;
    public boolean connectProcedureRunning = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f25324d = new Object();
    public final TransportLayerCallback mTransportCallback = new TransportLayerCallback() { // from class: com.realsil.sdk.bbpro.core.peripheral.Peripheral.1
        @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback
        public void onAckReceive(AckPacket ackPacket) {
            super.onAckReceive(ackPacket);
            Peripheral.this.processAckPacket(ackPacket);
        }

        @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback
        public void onConnectionStateChanged(String str, int i3) {
            super.onConnectionStateChanged(str, i3);
            if (Peripheral.this.isDeviceChanged(str)) {
                b.d("device changed, just ignore here");
            } else {
                Peripheral.this.updateConnectionState(i3);
            }
        }

        @Override // com.realsil.sdk.bbpro.core.transportlayer.TransportLayerCallback
        public void onDataReceive(TransportLayerPacket transportLayerPacket) {
            super.onDataReceive(transportLayerPacket);
            Peripheral.this.processEventPacket(transportLayerPacket);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f25325e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f25322a = new ThreadPoolExecutor(10, 10, 1000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.AbortPolicy());

    public Peripheral(Context context, String str, PeripheralParameters peripheralParameters) {
        this.mDeviceAddress = "";
        this.mContext = context;
        this.mDeviceAddress = str;
        this.f25326f = peripheralParameters;
    }

    public boolean a(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = this.f25322a;
        if (threadPoolExecutor == null) {
            b.d("syncExecutor == null");
            return false;
        }
        threadPoolExecutor.execute(runnable);
        return true;
    }

    public boolean addIgnoreAckEvent(int i3) {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return false;
        }
        transportLayer.addIgnoreAckEvent(i3);
        return true;
    }

    public int connect() {
        return 17;
    }

    public void destroy() {
        b.j("destroy peripheral...", VDBG);
        disconnect();
        ThreadPoolExecutor threadPoolExecutor = this.f25322a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdown();
        }
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer != null) {
            transportLayer.destroy();
            this.mTransportLayer = null;
        }
    }

    public abstract BeeError disconnect();

    public abstract int getChannelType();

    public int getConnState() {
        return this.f25323b;
    }

    public abstract int getConnectState();

    public String getDeviceAddress() {
        return this.mDeviceAddress;
    }

    public PeripheralParameters getPeripheralParameters() {
        if (this.f25326f == null) {
            this.f25326f = new PeripheralParameters.Builder().build();
        }
        return this.f25326f;
    }

    public abstract boolean isConnected();

    public boolean isConnectionStateChanged() {
        return this.f25323b != this.c;
    }

    public boolean isDeviceChanged(String str) {
        if (str == null) {
            return false;
        }
        String str2 = this.mDeviceAddress;
        if (str2 != null) {
            return !str2.equals(str);
        }
        return true;
    }

    public abstract boolean isDisConnected();

    public void processAckPacket(AckPacket ackPacket) {
        synchronized (this.f25324d) {
            try {
                List list = this.f25325e;
                if (list == null || list.isEmpty()) {
                    b.j("no callback registered", VDBG);
                } else {
                    Iterator it = this.f25325e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onAckReceive(this, ackPacket);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void processEventPacket(TransportLayerPacket transportLayerPacket) {
        synchronized (this.f25324d) {
            try {
                List list = this.f25325e;
                if (list == null || list.isEmpty()) {
                    b.j("no callback registered", VDBG);
                } else {
                    Iterator it = this.f25325e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onDataReceive(this, transportLayerPacket);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void registerPeripheralCallback(PeripheralCallback peripheralCallback) {
        synchronized (this.f25324d) {
            try {
                if (this.f25325e == null) {
                    this.f25325e = new CopyOnWriteArrayList();
                }
                if (!this.f25325e.contains(peripheralCallback)) {
                    this.f25325e.add(peripheralCallback);
                }
                if (VDBG) {
                    b.i("callback's size=" + this.f25325e.size());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean removeIgnoreAckEvent(int i3) {
        TransportLayer transportLayer = this.mTransportLayer;
        if (transportLayer == null) {
            return false;
        }
        transportLayer.removeIgnoreAckEvent(i3);
        return true;
    }

    public abstract BeeError sendVendorCommand(Command command);

    public BeeError sendVendorPayload(byte[] bArr) {
        return sendVendorCommand(new Command.Builder().writeType(2).payload(bArr).build());
    }

    public void unregisterPeripheralCallback(PeripheralCallback peripheralCallback) {
        synchronized (this.f25324d) {
            try {
                List list = this.f25325e;
                if (list != null) {
                    list.remove(peripheralCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void updateConnectionState(int i3) {
        int i10 = this.f25323b;
        if (i3 != i10) {
            b.j(String.format(Locale.US, "connect state 0x%04X -> 0x%04X", Integer.valueOf(i10), Integer.valueOf(i3)), DBG);
        }
        this.c = this.f25323b;
        this.f25323b = i3;
        a(i3);
    }

    public void a(int i3) {
        synchronized (this.f25324d) {
            try {
                List list = this.f25325e;
                if (list != null && !list.isEmpty()) {
                    Iterator it = this.f25325e.iterator();
                    while (it.hasNext()) {
                        ((PeripheralCallback) it.next()).onConnectionStateChanged(this, i3);
                    }
                } else {
                    b.j("no callback registered", VDBG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
