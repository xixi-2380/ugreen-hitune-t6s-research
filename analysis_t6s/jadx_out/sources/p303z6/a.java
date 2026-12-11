package p303z6;

import F6.b;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import java.io.IOException;
import java.util.UUID;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BluetoothSocket f39591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothDevice f39592b;
    public final /* synthetic */ p262v6.a c;

    public a(p262v6.a aVar, String str) {
        this.c = aVar;
        UUID uuid = p262v6.a.f37939G;
        BluetoothDevice bluetoothDeviceA = aVar.a(str);
        this.f39592b = bluetoothDeviceA;
        this.f39591a = a(bluetoothDeviceA, true);
    }

    public final BluetoothSocket a(BluetoothDevice bluetoothDevice, boolean z10) {
        BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord;
        p262v6.a aVar = this.c;
        b.j("createBluetoothSocket:" + aVar.f37940A, ((BluetoothClient) aVar).VDBG);
        try {
            bluetoothSocketCreateRfcommSocketToServiceRecord = z10 ? bluetoothDevice.createRfcommSocketToServiceRecord(aVar.f37940A) : bluetoothDevice.createInsecureRfcommSocketToServiceRecord(aVar.f37940A);
        } catch (IOException e10) {
            b.k("createBluetoothSocket failed: " + e10.toString());
            bluetoothSocketCreateRfcommSocketToServiceRecord = null;
        }
        if (bluetoothSocketCreateRfcommSocketToServiceRecord != null) {
            aVar.f37943D = bluetoothSocketCreateRfcommSocketToServiceRecord.getConnectionType();
        }
        return bluetoothSocketCreateRfcommSocketToServiceRecord;
    }

    public final void b() {
        try {
            BluetoothSocket bluetoothSocket = this.f39591a;
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
            }
        } catch (IOException e10) {
            b.k("close socket failed: " + e10);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        p262v6.a aVar;
        setName("ConnectThread:BluetoothSpp");
        if (((BluetoothClient) this.c).VDBG) {
            B.k(new StringBuilder("SocketConnectionType: "), this.c.f37943D);
        }
        if (((BluetoothClient) this.c).mBluetoothAdapter != null) {
            ((BluetoothClient) this.c).mBluetoothAdapter.cancelDiscovery();
        }
        BluetoothSocket bluetoothSocket = this.f39591a;
        if (bluetoothSocket == null) {
            b.k("create BluetoothSocket fail");
            this.c.updateConnectionState(0);
            synchronized (this.c.f37944E) {
                this.c.f37945F = Boolean.FALSE;
            }
            return;
        }
        if (bluetoothSocket.isConnected()) {
            b.e("socket already connected", ((BluetoothClient) this.c).DBG);
        } else {
            p262v6.a aVar2 = this.c;
            if (aVar2.c == 1) {
                b.a(3, b.f1716a, "is already in connecting, ignore connect req, and wait connect result", ((BluetoothClient) aVar2).DBG);
                return;
            }
            aVar2.updateConnectionState(1);
            b.j("connect socket ...", ((BluetoothClient) this.c).VDBG);
            try {
                this.f39591a.connect();
            } catch (Exception e10) {
                b.k("connect socket failed, " + e10.toString());
                try {
                    this.f39591a.close();
                } catch (IOException e11) {
                    b.k("unable to close socket during connection failure: " + e11);
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e12) {
                    b.j(e12.toString(), ((BluetoothClient) this.c).VDBG);
                }
                if (!"Connect refused".equals(e10.getMessage())) {
                    p262v6.a.s(this.c);
                    return;
                }
                if (this.f39592b.getBondState() == 12) {
                    this.f39591a = a(this.f39592b, false);
                }
                BluetoothSocket bluetoothSocket2 = this.f39591a;
                if (bluetoothSocket2 == null) {
                    b.d("create Insecure BluetoothSocket fail");
                    this.c.updateConnectionState(0);
                    synchronized (this.c.f37944E) {
                        this.c.f37945F = Boolean.FALSE;
                        return;
                    }
                }
                if (bluetoothSocket2.isConnected()) {
                    b.d("socket already connected");
                    return;
                }
                this.c.updateConnectionState(1);
                b.j("refused, connect socket ...", ((BluetoothClient) this.c).VDBG);
                try {
                    this.f39591a.connect();
                    return;
                } catch (Exception e13) {
                    b.d("connect socket failed, " + e13.toString());
                    try {
                        this.f39591a.close();
                    } catch (IOException e14) {
                        b.k("unable to close socket during connection failure: " + e14);
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e15) {
                        b.j(e15.toString(), ((BluetoothClient) this.c).VDBG);
                    }
                    p262v6.a.s(this.c);
                    return;
                }
            }
        }
        synchronized (this.c) {
            aVar = this.c;
            aVar.f37941B = null;
        }
        aVar.i(this.f39591a, this.f39592b.getAddress());
    }
}
