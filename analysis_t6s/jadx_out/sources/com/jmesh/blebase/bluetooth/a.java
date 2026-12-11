package com.jmesh.blebase.bluetooth;

import I5.e;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.quick.qt.analytics.pro.az;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends BluetoothGattCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f23588a;

    public a(c cVar) {
        this.f23588a = cVar;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        Handler handler;
        super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
        Log.e(az.aF, "ble_notify " + p000a.b.D(bluetoothGattCharacteristic.getValue(), false));
        c cVar = this.f23588a;
        Iterator it = cVar.c.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof I5.c) {
                I5.c cVar2 = (I5.c) value;
                if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase((String) cVar2.f3200b) && (handler = (Handler) cVar2.f3201d) != null) {
                    Message messageObtainMessage = handler.obtainMessage();
                    if (bluetoothGattCharacteristic.getInstanceId() == 0) {
                        String string = bluetoothGattCharacteristic.getUuid().toString();
                        if (!string.equals("00002afe-0000-1000-8000-00805f9b34fb") && !string.equals("00002aff-0000-1000-8000-00805f9b34fb") && !string.equals("00002b00-0000-1000-8000-00805f9b34fb") && !string.equals("00002b01-0000-1000-8000-00805f9b34fb")) {
                            string.equals("00002b02-0000-1000-8000-00805f9b34fb");
                        }
                    } else {
                        bluetoothGattCharacteristic.getInstanceId();
                    }
                    cVar2.c = bluetoothGattCharacteristic.getUuid().toString();
                    messageObtainMessage.what = 19;
                    messageObtainMessage.obj = cVar2;
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("notify_value", bluetoothGattCharacteristic.getValue());
                    messageObtainMessage.setData(bundle);
                    handler.sendMessage(messageObtainMessage);
                }
            }
        }
        Iterator it2 = cVar.f23594d.entrySet().iterator();
        while (it2.hasNext()) {
            ((Map.Entry) it2.next()).getValue();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i3);
        Iterator it = this.f23588a.f23596f.entrySet().iterator();
        while (it.hasNext()) {
            ((Map.Entry) it.next()).getValue();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        Handler handler;
        super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i3);
        Iterator it = this.f23588a.f23595e.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof e) {
                e eVar = (e) value;
                if (bluetoothGattCharacteristic.getUuid().toString().equalsIgnoreCase((String) eVar.f3200b) && (handler = (Handler) eVar.f3201d) != null) {
                    Message messageObtainMessage = handler.obtainMessage();
                    messageObtainMessage.what = 50;
                    messageObtainMessage.obj = eVar;
                    Bundle bundle = new Bundle();
                    bundle.putInt("write_status", i3);
                    bundle.putByteArray("write_value", bluetoothGattCharacteristic.getValue());
                    messageObtainMessage.setData(bundle);
                    handler.sendMessage(messageObtainMessage);
                }
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i3, int i10) {
        super.onConnectionStateChange(bluetoothGatt, i3, i10);
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "BluetoothGattCallback：onConnectionStateChange \nstatus: ", "\nnewState: ", "\ncurrentThread: ");
        sbL.append(Thread.currentThread().getId());
        Log.i(az.aF, sbL.toString());
        c cVar = this.f23588a;
        cVar.j = bluetoothGatt;
        b bVar = cVar.k;
        bVar.removeMessages(7);
        if (i10 == 2) {
            Message messageObtainMessage = bVar.obtainMessage();
            messageObtainMessage.what = 4;
            bVar.sendMessageDelayed(messageObtainMessage, 500L);
            return;
        }
        if (i10 == 0) {
            BleBluetooth$LastState bleBluetooth$LastState = cVar.f23597g;
            if (bleBluetooth$LastState == BleBluetooth$LastState.CONNECT_CONNECTING) {
                Message messageObtainMessage2 = bVar.obtainMessage();
                messageObtainMessage2.what = 1;
                messageObtainMessage2.obj = new N5.a(i3);
                bVar.sendMessage(messageObtainMessage2);
                return;
            }
            if (bleBluetooth$LastState == BleBluetooth$LastState.CONNECT_CONNECTED) {
                Message messageObtainMessage3 = bVar.obtainMessage();
                messageObtainMessage3.what = 2;
                N5.a aVar = new N5.a(i3);
                aVar.f3746b = cVar.f23598h;
                messageObtainMessage3.obj = aVar;
                bVar.sendMessage(messageObtainMessage3);
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        Handler handler;
        super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i3);
        c cVar = this.f23588a;
        Iterator it = cVar.c.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof I5.c) {
                I5.c cVar2 = (I5.c) value;
                if (bluetoothGattDescriptor.getCharacteristic().getUuid().toString().equalsIgnoreCase((String) cVar2.f3200b) && (handler = (Handler) cVar2.f3201d) != null) {
                    Message messageObtainMessage = handler.obtainMessage();
                    messageObtainMessage.what = 18;
                    bluetoothGattDescriptor.getCharacteristic().getInstanceId();
                    cVar2.c = bluetoothGattDescriptor.getCharacteristic().getUuid().toString();
                    messageObtainMessage.obj = cVar2;
                    Bundle bundle = new Bundle();
                    bundle.putInt("notify_status", i3);
                    messageObtainMessage.setData(bundle);
                    handler.sendMessage(messageObtainMessage);
                }
            }
        }
        Iterator it2 = cVar.f23594d.entrySet().iterator();
        while (it2.hasNext()) {
            ((Map.Entry) it2.next()).getValue();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i10) {
        Handler handler;
        super.onMtuChanged(bluetoothGatt, i3, i10);
        c cVar = this.f23588a;
        I5.d dVar = cVar.f23593b;
        if (dVar == null || (handler = (Handler) dVar.f3201d) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.what = 98;
        messageObtainMessage.obj = cVar.f23593b;
        Bundle bundle = new Bundle();
        bundle.putInt("mtu_status", i10);
        bundle.putInt("mtu_value", i3);
        messageObtainMessage.setData(bundle);
        handler.sendMessage(messageObtainMessage);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i3, int i10) {
        super.onReadRemoteRssi(bluetoothGatt, i3, i10);
        this.f23588a.getClass();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i3) {
        super.onServicesDiscovered(bluetoothGatt, i3);
        StringBuilder sbP = D0.c.p(i3, "BluetoothGattCallback：onServicesDiscovered \nstatus: ", "\ncurrentThread: ");
        sbP.append(Thread.currentThread().getId());
        Log.i(az.aF, sbP.toString());
        c cVar = this.f23588a;
        cVar.j = bluetoothGatt;
        if (i3 != 0) {
            Message messageObtainMessage = cVar.k.obtainMessage();
            messageObtainMessage.what = 5;
            cVar.k.sendMessage(messageObtainMessage);
        } else {
            Message messageObtainMessage2 = cVar.k.obtainMessage();
            messageObtainMessage2.what = 6;
            messageObtainMessage2.obj = new N5.a(i3);
            cVar.k.sendMessage(messageObtainMessage2);
        }
    }
}
