package p199pa;

import Ba.m;
import D0.d;
import android.bluetooth.BluetoothDevice;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bluetooth_connect.bean.history.HistoryRecord;
import com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends BluetoothEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f37152a;

    public b(d dVar) {
        this.f37152a = dVar;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onAdapterStatus(boolean z10, boolean z11) {
        d dVar = this.f37152a.f37157d;
        dVar.getClass();
        dVar.a(new e(1));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i10) {
        m mVar;
        d dVar = this.f37152a;
        d dVar2 = dVar.f37157d;
        dVar.f37156b.getDeviceGatt(bluetoothDevice);
        dVar2.getClass();
        dVar2.a(new e(5));
        if (i10 == 0 && (mVar = dVar.f37159f) != null && BluetoothUtil.deviceEquals(bluetoothDevice, (BluetoothDevice) mVar.f404b)) {
            JL_Log.i(LinkFormat.DOMAIN, "-stopChangeBleMtu- >>>>");
            m mVar2 = dVar.f37159f;
            if (mVar2 != null) {
                dVar.f37161h.removeCallbacks(mVar2);
                dVar.f37159f = null;
            }
            dVar.c(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        d dVar = this.f37152a;
        if (uuid.equals(dVar.f37156b.getBluetoothOption().getBleServiceUUID()) && uuid2.equals(dVar.f37156b.getBluetoothOption().getBleNotificationUUID())) {
            d.b(dVar, bluetoothDevice, bArr);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
        super.onBondStatus(bluetoothDevice, i3);
        JL_Log.w(LinkFormat.DOMAIN, "onBondStatus >>> status = " + i3);
        this.f37152a.getClass();
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        d dVar = this.f37152a;
        JL_Log.w(LinkFormat.DOMAIN, "onConnection >>> status = " + i3);
        if (i3 == 2) {
            d.a(dVar, bluetoothDevice);
        } else {
            dVar.f(i3, bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        d dVar = this.f37152a.f37157d;
        dVar.getClass();
        dVar.a(new e(3));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onDiscoveryStatus(boolean z10, boolean z11) {
        d dVar = this.f37152a.f37157d;
        dVar.getClass();
        dVar.a(new e(2));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onError(ErrorInfo errorInfo) {
        d dVar = this.f37152a.f37157d;
        dVar.getClass();
        dVar.a(new e(0));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onHistoryRecordChange(int i3, HistoryRecord historyRecord) {
        d dVar = this.f37152a.f37157d;
        dVar.getClass();
        dVar.a(new e(7));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        d dVar = this.f37152a.f37157d;
        dVar.getClass();
        dVar.a(new e(4));
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onSppDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
        d dVar = this.f37152a;
        if (uuid.equals(dVar.f37156b.getBluetoothOption().getSppUUID())) {
            d.b(dVar, bluetoothDevice, bArr);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.callback.BluetoothEventCallback, com.jieli.bluetooth_connect.interfaces.callback.IBluetoothEventCallback
    public final void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        d dVar = this.f37152a.f37157d;
        dVar.getClass();
        dVar.a(new e(6));
    }
}
