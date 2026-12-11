package p220r6;

import D0.c;
import F6.b;
import Q3.l;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.th3rdwave.safeareacontext.g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends BluetoothGattCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f37506a;

    public a(b bVar) {
        this.f37506a = bVar;
    }

    public final void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        String address = bluetoothGatt.getDevice().getAddress();
        b bVar = this.f37506a;
        if (bVar.f37509b) {
            b.d(String.format(Locale.US, ">> onCharacteristicChanged(%s):0x%02X-%s\n\t(%d)%s", p058e3.a.j(address), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bArr.length), g.d(bArr)));
        }
        List list = (List) bVar.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).a(bluetoothGatt, bluetoothGattCharacteristic, bArr);
        }
    }

    public final void b(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) {
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.f37506a.f37508a) {
            b.d(String.format(Locale.US, "<< onCharacteristicRead(%s): 0x%02X-%s, %s \n\t(%d)%s", p058e3.a.j(address), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid(), l.O(i3), Integer.valueOf(bArr.length), g.d(bArr)));
        }
        synchronized (this.f37506a.j) {
            this.f37506a.f37515i = true;
            this.f37506a.j.notifyAll();
        }
        List list = (List) this.f37506a.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).b(bluetoothGatt, bluetoothGattCharacteristic, bArr, i3);
        }
    }

    public final void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3, byte[] bArr) {
        String address = bluetoothGatt.getDevice().getAddress();
        b bVar = this.f37506a;
        if (bVar.f37509b) {
            Locale locale = Locale.US;
            String strJ = p058e3.a.j(address);
            String strO = l.O(i3);
            UUID uuid = bluetoothGattDescriptor.getUuid();
            int length = bArr.length;
            String strD = g.d(bArr);
            StringBuilder sbO = d.o("<< onDescriptorRead(", strJ, "):", strO, ", ");
            sbO.append(uuid);
            sbO.append("\n\t(");
            sbO.append(length);
            sbO.append(")");
            sbO.append(strD);
            b.d(sbO.toString());
        }
        List list = (List) bVar.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).getClass();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        a(bluetoothGatt, bluetoothGattCharacteristic, value);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i3) {
        b(bluetoothGatt, bluetoothGattCharacteristic, bArr, i3);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        String address = bluetoothGatt.getDevice().getAddress();
        if (this.f37506a.f37509b) {
            b.d(String.format(Locale.US, "<< onCharacteristicWrite(%s):%s 0x%02X-%s", p058e3.a.j(address), l.O(i3), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getUuid()));
            byte[] value = bluetoothGattCharacteristic.getValue();
            if (value != null) {
                b.d("<<(" + value.length + ")" + g.d(value));
            }
        }
        synchronized (this.f37506a.f37516l) {
            this.f37506a.k = true;
            this.f37506a.f37516l.notifyAll();
        }
        List list = (List) this.f37506a.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).c(bluetoothGatt, bluetoothGattCharacteristic, i3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i3, int i10) {
        String str;
        String strM;
        b bVar = this.f37506a;
        HashMap map = bVar.f37514h;
        BluetoothDevice device = bluetoothGatt.getDevice();
        if (device == null) {
            return;
        }
        String address = device.getAddress();
        boolean z10 = bVar.f37508a;
        Locale locale = Locale.US;
        String strJ = p058e3.a.j(address);
        switch (i3) {
            case 0:
                str = "0x00-SUCCESS";
                break;
            case 1:
                str = "0x01-GATT_INVALID_HANDLE";
                break;
            case 2:
                str = "0x02-GATT_READ_NOT_PERMIT";
                break;
            case 3:
                str = "0x03-GATT_WRITE_NOT_PERMIT";
                break;
            case 4:
                str = "0x04-HCI_ERR_PAGE_TIMEOUT";
                break;
            case 5:
                str = "0x05-GATT_INSUF_AUTHENTICATION";
                break;
            case 6:
                str = "0x06-GATT_REQ_NOT_SUPPORTED";
                break;
            case 7:
                str = "0x07-GATT_INVALID_OFFSET";
                break;
            case 8:
                str = "0x08-HCI_ERR_CONNECTION_TOUT";
                break;
            case 9:
                str = "0x09-GATT_PREPARE_Q_FULL";
                break;
            case 10:
                str = "0x0a-GATT_NOT_FOUND";
                break;
            case 11:
                str = "0x0b-GATT_NOT_LONG";
                break;
            case 12:
                str = "0x0c-GATT_INSUF_KEY_SIZE";
                break;
            case 13:
                str = "0x0d-GATT_INVALID_ATTR_LEN";
                break;
            case 14:
                str = "0x0E-GATT_ERR_UNLIKELY";
                break;
            default:
                if (i3 == 19) {
                    str = "0x13-GATT_CONN_TERMINATE_PEER_USER";
                    break;
                } else if (i3 == 22) {
                    str = "0x16-GATT_CONN_TERMINATE_LOCAL_HOST";
                    break;
                } else if (i3 == 34) {
                    str = "0x22-GATT_CONN_LMP_TIMEOUT";
                    break;
                } else if (i3 == 40) {
                    str = "0x28-BLE_HCI_INSTANT_PASSED";
                    break;
                } else if (i3 == 62) {
                    str = "0x3E-GATT_CONN_FAIL_ESTABLISH";
                    break;
                } else if (i3 == 133) {
                    str = "0x85-GATT_ERROR";
                    break;
                } else if (i3 == 143) {
                    str = "0x008F-GATT_CONNECTION_CONGESTED";
                    break;
                } else if (i3 == 147) {
                    str = "0x93-GATT_CONNECTION_TIMEOUT";
                    break;
                } else {
                    switch (i3) {
                        case 255:
                            str = "0xFF-GATT_OUT_OF_RANGE";
                            break;
                        case 256:
                            str = "0x0100-GATT_CONN_CANCEL";
                            break;
                        case 257:
                            str = "0x0101-GATT_FAILURE";
                            break;
                        default:
                            str = String.format("UNKNOWN (0x%04X)", Integer.valueOf(i3));
                            break;
                    }
                }
                break;
        }
        if (i10 == 0) {
            strM = "0-BluetoothProfile.STATE_DISCONNECTED";
        } else if (i10 == 1) {
            strM = "1-BluetoothProfile.STATE_CONNECTING";
        } else if (i10 != 2) {
            strM = i10 != 3 ? d1.m(i10, "UNKNOWN (", ")") : "3-BluetoothProfile.STATE_DISCONNECTING";
        } else {
            strM = "2-BluetoothProfile.STATE_CONNECTED";
        }
        StringBuilder sbO = d.o(">> onConnectionStateChange(", strJ, "), status: ", str, " , newState: ");
        sbO.append(strM);
        b.j(sbO.toString(), z10);
        if (i3 == 0 && i10 == 2) {
            map.put(address, 2);
            bVar.f37512f.put(address, bluetoothGatt);
        } else {
            map.put(address, 0);
        }
        bVar.a(address, bluetoothGatt, i3, i10);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        byte[] value = bluetoothGattDescriptor.getValue();
        if (value == null) {
            value = new byte[0];
        }
        c(bluetoothGatt, bluetoothGattDescriptor, i3, value);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        String address = bluetoothGatt.getDevice().getAddress();
        UUID uuid = bluetoothGattDescriptor.getCharacteristic().getUuid();
        if (this.f37506a.f37509b) {
            byte[] value = bluetoothGattDescriptor.getValue();
            if (value != null) {
                Locale locale = Locale.US;
                String strJ = p058e3.a.j(address);
                String strO = l.O(i3);
                UUID uuid2 = bluetoothGattDescriptor.getUuid();
                int length = value.length;
                String strD = g.d(value);
                StringBuilder sbO = d.o("<< onDescriptorWrite(", strJ, "):", strO, " {\n\tCharacteristic:");
                sbO.append(uuid);
                sbO.append("\n\tDescriptor:");
                sbO.append(uuid2);
                sbO.append("\n\tvalue:(");
                sbO.append(length);
                sbO.append(")");
                sbO.append(strD);
                sbO.append("\n}");
                b.d(sbO.toString());
            } else {
                Locale locale2 = Locale.US;
                String strJ2 = p058e3.a.j(address);
                String strO2 = l.O(i3);
                UUID uuid3 = bluetoothGattDescriptor.getUuid();
                StringBuilder sbO2 = d.o("<< onDescriptorWrite(", strJ2, "):", strO2, " {\n\tCharacteristic:");
                sbO2.append(uuid);
                sbO2.append("\n\tDescriptor:");
                sbO2.append(uuid3);
                sbO2.append("}");
                b.d(sbO2.toString());
            }
        }
        synchronized (this.f37506a.f37517m) {
            this.f37506a.f37517m.notifyAll();
        }
        List list = (List) this.f37506a.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).e(bluetoothGatt, bluetoothGattDescriptor, i3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i10) {
        String address = bluetoothGatt.getDevice().getAddress();
        Locale locale = Locale.US;
        String strO = l.O(i10);
        String strJ = p058e3.a.j(address);
        StringBuilder sbQ = c.q(">> onMtuChanged(", i3, strO, ") mtu=", ", addr=");
        sbQ.append(strJ);
        b.d(sbQ.toString());
        List list = (List) this.f37506a.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).f(i3, i10);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onPhyRead(BluetoothGatt bluetoothGatt, int i3, int i10, int i11) {
        super.onPhyRead(bluetoothGatt, i3, i10, i11);
        String address = bluetoothGatt.getDevice().getAddress();
        b bVar = this.f37506a;
        if (bVar.f37508a) {
            Locale locale = Locale.US;
            StringBuilder sbO = d.o("<< onPhyRead(", p058e3.a.j(address), ") ", l.O(i11), ": txPhy=");
            sbO.append(i3);
            sbO.append(", rxPhy=");
            sbO.append(i10);
            b.d(sbO.toString());
        }
        List list = (List) bVar.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).g(i3, i10, i11);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onPhyUpdate(BluetoothGatt bluetoothGatt, int i3, int i10, int i11) {
        super.onPhyUpdate(bluetoothGatt, i3, i10, i11);
        String address = bluetoothGatt.getDevice().getAddress();
        b bVar = this.f37506a;
        boolean z10 = bVar.f37508a;
        Locale locale = Locale.US;
        StringBuilder sbO = d.o(">> onPhyUpdate(", p058e3.a.j(address), ") ", l.O(i11), ": txPhy=");
        sbO.append(i3);
        sbO.append(", rxPhy=");
        sbO.append(i10);
        b.e(sbO.toString(), z10);
        List list = (List) bVar.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).h(i3, i10, i11);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i3, int i10) {
        super.onReadRemoteRssi(bluetoothGatt, i3, i10);
        if (this.f37506a.f37508a) {
            String address = bluetoothGatt.getDevice().getAddress();
            Locale locale = Locale.US;
            B.k(c.q("onReadRemoteRssi(", i3, p058e3.a.j(address), "):rssi=", ", status="), i10);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i3) {
        super.onReliableWriteCompleted(bluetoothGatt, i3);
        if (this.f37506a.f37508a) {
            String address = bluetoothGatt.getDevice().getAddress();
            Locale locale = Locale.US;
            b.i("onReliableWriteCompleted(" + p058e3.a.j(address) + "):status=" + i3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServiceChanged(BluetoothGatt bluetoothGatt) {
        super.onServiceChanged(bluetoothGatt);
        String address = bluetoothGatt.getDevice().getAddress();
        b bVar = this.f37506a;
        if (bVar.f37508a) {
            b.i("onServiceChanged(" + p058e3.a.j(address) + ")");
        }
        List list = (List) bVar.f37513g.get(address);
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).getClass();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i3) {
        String address = bluetoothGatt.getDevice().getAddress();
        b bVar = this.f37506a;
        boolean z10 = bVar.f37508a;
        Locale locale = Locale.US;
        b.e(">> onServicesDiscovered(" + p058e3.a.j(address) + "), status=" + l.O(i3), z10);
        int i10 = b.f37507p;
        List list = (List) bVar.f37513g.get(address);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.realsil.sdk.core.bluetooth.connection.le.a) it.next()).i(bluetoothGatt, i3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        b(bluetoothGatt, bluetoothGattCharacteristic, value, i3);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        a(bluetoothGatt, bluetoothGattCharacteristic, bArr);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3, byte[] bArr) {
        c(bluetoothGatt, bluetoothGattDescriptor, i3, bArr);
    }
}
