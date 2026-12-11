package p265va;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.util.Log;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.impl.WatchOpImpl;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import p185oa.a;
import p199pa.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends WatchOpImpl {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile c f37965l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f37966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BluetoothDevice f37967i;
    public final a j;
    public final com.ugreen.unisdk.h6magic.customdial.d k;

    public c(int i3) {
        super(i3);
        d dVarE = d.e();
        this.f37966h = dVarE;
        new ArrayList();
        a aVar = new a(this, 1);
        this.j = aVar;
        com.ugreen.unisdk.h6magic.customdial.d dVar = new com.ugreen.unisdk.h6magic.customdial.d(this, 1);
        this.k = dVar;
        RcspOpImpl.sUseNewDataHandler = true;
        D0.d dVar2 = dVarE.f37157d;
        BluetoothManager bluetoothManager = dVarE.f37156b;
        ArrayList arrayList = (ArrayList) dVar2.f793b;
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
        }
        if (bluetoothManager.getConnectedDevice() != null) {
            Boolean bool = (Boolean) dVarE.f37158e.get(bluetoothManager.getConnectedDevice().getAddress());
            if (bool != null && bool.booleanValue()) {
                setTargetDevice(bluetoothManager.getConnectedDevice());
            }
        }
        registerOnRcspEventListener(new a(1));
        registerOnWatchCallback(new b(this));
        registerOnWatchCallback(dVar);
    }

    public static void d(c cVar, BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo;
        BluetoothManager bluetoothManager = cVar.f37966h.f37156b;
        if (bluetoothManager.isConnectedDevice(bluetoothDevice) && (deviceInfo = cVar.mStatusManager.getDeviceInfo(bluetoothDevice)) != null) {
            String bleAddr = bluetoothManager.isConnectedSppDevice(bluetoothDevice) ? deviceInfo.getBleAddr() : deviceInfo.getEdrAddr();
            if (BluetoothAdapter.checkBluetoothAddress(bleAddr)) {
                bluetoothManager.getHistoryRecordHelper().updateDeviceInfo(bluetoothDevice, deviceInfo.getSdkType(), bleAddr);
            }
            if (deviceInfo.getVid() == 0 && deviceInfo.getPid() == 0) {
                return;
            }
            bluetoothManager.getHistoryRecordHelper().updateDeviceIDs(bluetoothDevice, deviceInfo.getVid(), deviceInfo.getVid(), deviceInfo.getPid());
        }
    }

    public static c e() {
        if (f37965l == null) {
            synchronized (c.class) {
                try {
                    if (f37965l == null) {
                        Log.e("JingJia_log", "当前类型 FUNC_DEFAULT = 1");
                        f37965l = new c(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f37965l;
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public final BluetoothDevice getConnectedDevice() {
        return this.f37967i;
    }

    @Override // com.jieli.jl_rcsp.impl.RcspOpImpl
    public final DeviceInfo getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.mStatusManager.getDeviceInfo(bluetoothDevice);
    }

    @Override // com.jieli.jl_rcsp.impl.WatchOpImpl, com.jieli.jl_rcsp.impl.RcspOpImpl, com.jieli.jl_rcsp.interfaces.rcsp.IRcspOp
    public final void release() {
        super.release();
        unregisterOnWatchCallback(this.k);
        d dVar = this.f37966h;
        dVar.f37157d.c(this.j);
        f37965l = null;
    }

    @Override // com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy
    public final boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.d("write data to device", CHexConver.byte2HexStr(bArr));
        return this.f37966h.f37156b.sendDataToDevice(bluetoothDevice, bArr);
    }

    public final void setTargetDevice(BluetoothDevice bluetoothDevice) {
        if (BluetoothUtil.deviceEquals(bluetoothDevice, this.f37967i)) {
            return;
        }
        this.f37967i = bluetoothDevice;
        getTargetDevice();
        if (bluetoothDevice != null) {
            notifyBtDeviceConnection(bluetoothDevice, 1);
        }
    }
}
