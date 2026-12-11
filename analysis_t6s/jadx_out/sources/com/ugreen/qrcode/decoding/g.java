package com.ugreen.qrcode.decoding;

import android.bluetooth.BluetoothSocket;
import android.os.Looper;
import android.preference.PreferenceManager;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.realsil.sdk.core.bluetooth.connection.BluetoothClient;
import com.ugreen.qrcode.CaptureActivity;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29414b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f29415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f29416e;

    public g(p262v6.a aVar, BluetoothSocket bluetoothSocket) {
        BufferedInputStream bufferedInputStream;
        this.f29413a = 1;
        this.f29416e = aVar;
        BufferedOutputStream bufferedOutputStream = null;
        this.c = null;
        this.f29415d = null;
        F6.b.d("create ConnectedThread");
        this.f29414b = bluetoothSocket;
        try {
            bufferedInputStream = new BufferedInputStream(bluetoothSocket.getInputStream());
            try {
                bufferedOutputStream = new BufferedOutputStream(bluetoothSocket.getOutputStream());
            } catch (IOException e10) {
                e = e10;
                F6.b.k("temp sockets not created: " + e);
            }
        } catch (IOException e11) {
            e = e11;
            bufferedInputStream = null;
        }
        this.c = bufferedInputStream;
        this.f29415d = bufferedOutputStream;
    }

    public void a() {
        BluetoothSocket bluetoothSocket = (BluetoothSocket) this.f29414b;
        if (bluetoothSocket == null) {
            return;
        }
        try {
            bluetoothSocket.close();
        } catch (IOException e10) {
            F6.b.k("close socket failed: " + e10);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f29413a) {
            case 0:
                Looper.prepare();
                this.f29415d = new e((CaptureActivity) this.f29414b, (EnumMap) this.c);
                ((CountDownLatch) this.f29416e).countDown();
                Looper.loop();
                return;
            default:
                byte[] bArr = new byte[1024];
                ((p262v6.a) this.f29416e).updateConnectionState(2);
                synchronized (((p262v6.a) this.f29416e).f37944E) {
                    ((p262v6.a) this.f29416e).f37945F = Boolean.FALSE;
                    break;
                }
                while (!Thread.currentThread().isInterrupted() && ((p262v6.a) this.f29416e).c == 2) {
                    try {
                        int i3 = ((BufferedInputStream) this.c).read(bArr);
                        if (i3 > 0) {
                            byte[] bArr2 = new byte[i3];
                            System.arraycopy(bArr, 0, bArr2, 0, i3);
                            if (((BluetoothClient) ((p262v6.a) this.f29416e)).DUMP_RX_DATA_ENABLED) {
                                Locale locale = Locale.US;
                                F6.b.i(">> (" + i3 + ") " + com.th3rdwave.safeareacontext.g.d(bArr2));
                            }
                            ((p262v6.a) this.f29416e).dispatchDataReceived(bArr2);
                        }
                    } catch (IOException e10) {
                        F6.b.k("connectionLost: " + e10.toString());
                        if (((BluetoothSocket) this.f29414b) != null) {
                            F6.b.i("isConnected:" + ((BluetoothSocket) this.f29414b).isConnected());
                        }
                        p262v6.a.p((p262v6.a) this.f29416e);
                    }
                }
                if (((p262v6.a) this.f29416e).c == 3) {
                    a();
                    p262v6.a.p((p262v6.a) this.f29416e);
                    return;
                }
                return;
        }
    }

    public g(CaptureActivity captureActivity, Collection collection, Map map, String str, Q9.a aVar) {
        this.f29413a = 0;
        this.f29414b = captureActivity;
        this.f29416e = new CountDownLatch(1);
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        this.c = enumMap;
        if (map != null) {
            enumMap.putAll(map);
        }
        if (collection == null || collection.isEmpty()) {
            PreferenceManager.getDefaultSharedPreferences(captureActivity);
            collection = EnumSet.noneOf(BarcodeFormat.class);
            collection.addAll(d.c);
        }
        enumMap.put(DecodeHintType.POSSIBLE_FORMATS, collection);
        if (str != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, str);
        }
        enumMap.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, aVar);
    }
}
