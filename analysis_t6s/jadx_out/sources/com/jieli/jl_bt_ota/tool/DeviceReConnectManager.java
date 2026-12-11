package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.compose.foundation.text.o;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.constant.JL_Constant;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.BtEventCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.ReConnectDevMsg;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_bt_ota.util.ParseDataUtil;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceReConnectManager {
    public static long RECONNECT_TIMEOUT = 65000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f22837h = "DeviceReConnectManager";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f22838i = 3000;
    private static final int j = 20000;
    private static final int k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f22839l = 30000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f22840m = 2000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f22841n = 37973;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f22842o = 37974;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f22843p = 37975;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BluetoothOTAManager f22845b;
    private volatile ReConnectDevMsg c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f22846d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, BleScanMessage> f22847e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f22848f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.tool.DeviceReConnectManager.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case DeviceReConnectManager.f22841n /* 37973 */:
                    DeviceReConnectManager.this.b();
                    break;
                case DeviceReConnectManager.f22842o /* 37974 */:
                    JL_Log.w(DeviceReConnectManager.f22837h, "MSG_RECONNECT_DEVICE_TIMEOUT", "" + DeviceReConnectManager.this.c);
                    if (DeviceReConnectManager.this.c != null) {
                        DeviceReConnectManager.this.c.setState(0);
                        DeviceReConnectManager deviceReConnectManager = DeviceReConnectManager.this;
                        deviceReConnectManager.a(OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_TIMEOUT, deviceReConnectManager.c.toString()));
                    }
                    break;
                case DeviceReConnectManager.f22843p /* 37975 */:
                    JL_Log.w(DeviceReConnectManager.f22837h, "MSG_CONNECT_DEVICE_TIMEOUT", "" + DeviceReConnectManager.this.c);
                    if (DeviceReConnectManager.this.c != null) {
                        DeviceReConnectManager.this.c.setState(0);
                        DeviceReConnectManager deviceReConnectManager2 = DeviceReConnectManager.this;
                        deviceReConnectManager2.a(deviceReConnectManager2.c.getAddress());
                    }
                    break;
            }
            return true;
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BtEventCallback f22849g;

    public DeviceReConnectManager(Context context, BluetoothOTAManager bluetoothOTAManager) {
        BtEventCallback btEventCallback = new BtEventCallback() { // from class: com.jieli.jl_bt_ota.tool.DeviceReConnectManager.2
            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (z10 || !DeviceReConnectManager.this.isDeviceReconnecting()) {
                    return;
                }
                JL_Log.d(DeviceReConnectManager.f22837h, "onAdapterStatus", "bluetooth is off.");
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                byte[] rawData;
                if (bluetoothDevice == null || !DeviceReConnectManager.this.isDeviceReconnecting() || i3 == 3) {
                    return;
                }
                boolean z10 = DeviceReConnectManager.this.f22848f.hasMessages(DeviceReConnectManager.f22843p) || DeviceReConnectManager.this.f();
                JL_Log.d(DeviceReConnectManager.f22837h, "onConnection", "isConnecting: " + z10 + ", status = " + i3);
                if (z10) {
                    BleScanMessage bleScanMessage = (BleScanMessage) DeviceReConnectManager.this.f22847e.get(bluetoothDevice.getAddress());
                    if (bleScanMessage != null) {
                        JL_Log.d(DeviceReConnectManager.f22837h, "onConnection", "bleScanMessage: " + bleScanMessage);
                        rawData = bleScanMessage.getRawData();
                    } else {
                        rawData = null;
                    }
                    boolean zA = DeviceReConnectManager.this.a(bluetoothDevice, rawData);
                    JL_Log.w(DeviceReConnectManager.f22837h, "onConnection", CommonUtil.formatString("device : %s, status : %d, isReConnectDevice : %s", DeviceReConnectManager.this.b(bluetoothDevice), Integer.valueOf(i3), Boolean.valueOf(zA)));
                    if (zA) {
                        if (DeviceReConnectManager.this.c != null) {
                            DeviceReConnectManager.this.c.setState(0);
                        }
                        DeviceReConnectManager.this.f22848f.removeMessages(DeviceReConnectManager.f22843p);
                        if (i3 == 1 || i3 == 4) {
                            JL_Log.d(DeviceReConnectManager.f22837h, "onConnection", "reconnect device success.");
                            DeviceReConnectManager.this.stopReconnectTask();
                        } else if (i3 == 2 || i3 == 0) {
                            JL_Log.i(DeviceReConnectManager.f22837h, "onConnection", "connect device failed.");
                            DeviceReConnectManager.this.a(bluetoothDevice.getAddress());
                        }
                    }
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                byte[] rawData;
                if (bluetoothDevice == null || !DeviceReConnectManager.this.isDeviceReconnecting()) {
                    return;
                }
                if (bleScanMessage != null) {
                    DeviceReConnectManager.this.f22847e.put(bluetoothDevice.getAddress(), bleScanMessage);
                    rawData = bleScanMessage.getRawData();
                } else {
                    rawData = null;
                }
                boolean zA = DeviceReConnectManager.this.a(bluetoothDevice, rawData);
                JL_Log.d(DeviceReConnectManager.f22837h, "onDiscovery", CommonUtil.formatString("isReConnectDevice : %s, device : %s", Boolean.valueOf(zA), DeviceReConnectManager.this.b(bluetoothDevice)));
                if (zA) {
                    DeviceReConnectManager.this.a(bluetoothDevice);
                    DeviceReConnectManager.this.g();
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onDiscoveryStatus(boolean z10, boolean z11) {
                JL_Log.d(DeviceReConnectManager.f22837h, "onDiscoveryStatus", "bStart : " + z11);
                if (!DeviceReConnectManager.this.isDeviceReconnecting() || DeviceReConnectManager.this.f()) {
                    return;
                }
                if (!z11) {
                    JL_Log.d(DeviceReConnectManager.f22837h, "onDiscoveryStatus", "ready start scan");
                    DeviceReConnectManager.this.f22848f.removeMessages(DeviceReConnectManager.f22841n);
                    DeviceReConnectManager.this.f22848f.sendEmptyMessageDelayed(DeviceReConnectManager.f22841n, 1000L);
                } else {
                    if (DeviceReConnectManager.this.c == null || DeviceReConnectManager.this.c.getState() != 0) {
                        return;
                    }
                    DeviceReConnectManager.this.c.setState(1);
                }
            }
        };
        this.f22849g = btEventCallback;
        this.f22844a = context;
        this.f22845b = bluetoothOTAManager;
        bluetoothOTAManager.registerBluetoothCallback(btEventCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        JL_Log.d(f22837h, "stopScan", "---->");
        this.f22845b.stopBLEScan();
        this.f22845b.stopDeviceScan();
    }

    public String getReconnectAddress() {
        ReConnectDevMsg reConnectDevMsgE = e();
        if (reConnectDevMsgE == null) {
            return null;
        }
        return reConnectDevMsgE.getAddress();
    }

    public boolean isDeviceReconnecting() {
        return this.f22848f.hasMessages(f22842o);
    }

    public boolean isWaitingForUpdate() {
        return e() != null;
    }

    public void release() {
        setReConnectDevMsg(null);
        stopReconnectTask();
        this.f22845b.unregisterBluetoothCallback(this.f22849g);
        this.f22848f.removeCallbacksAndMessages(null);
    }

    public void setReConnectDevMsg(ReConnectDevMsg reConnectDevMsg) {
        if (this.c != reConnectDevMsg) {
            this.c = reConnectDevMsg;
            this.f22847e.clear();
            JL_Log.d(f22837h, "setReConnectDevMsg", "" + reConnectDevMsg);
        }
    }

    public void setReconnectAddress(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            setReConnectDevMsg(null);
            return;
        }
        if (this.c == null) {
            setReConnectDevMsg(new ReConnectDevMsg(this.f22845b.getBluetoothOption().getPriority(), str));
            return;
        }
        this.c.setAddress(str);
        JL_Log.d(f22837h, "setReconnectAddress", "" + this.c);
    }

    public void setReconnectUseADV(boolean z10) {
        if (this.c != null) {
            this.c.setUseADV(z10);
        }
    }

    public void startReconnectTask() {
        if (isDeviceReconnecting()) {
            return;
        }
        String str = f22837h;
        JL_Log.i(str, "startReconnectTask", "start....");
        a(c());
        JL_Log.i(str, "startReconnectTask", "timeout = " + RECONNECT_TIMEOUT);
        this.f22848f.sendEmptyMessageDelayed(f22842o, RECONNECT_TIMEOUT);
        this.f22848f.sendEmptyMessage(f22841n);
    }

    public void stopReconnectTask() {
        boolean zIsDeviceReconnecting = isDeviceReconnecting();
        boolean zIsWaitingForUpdate = isWaitingForUpdate();
        JL_Log.i(f22837h, "stopReconnectTask", "isReconnecting : " + zIsDeviceReconnecting + ", isWaitingForUpdate : " + zIsWaitingForUpdate);
        a(0L);
        setReConnectDevMsg(null);
        g();
        this.f22848f.removeCallbacksAndMessages(null);
    }

    private long c() {
        return Calendar.getInstance().getTimeInMillis();
    }

    private long d() {
        long jC = RECONNECT_TIMEOUT - (c() - this.f22846d);
        if (jC < 0) {
            return 0L;
        }
        return jC;
    }

    private ReConnectDevMsg e() {
        if (this.c == null) {
            return null;
        }
        return this.c.cloneObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return e() != null && e().getState() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int iStartBLEScan;
        ReConnectDevMsg reConnectDevMsgE = e();
        if (reConnectDevMsgE == null) {
            JL_Log.w(f22837h, "doReconnectTask", "reConnectDevMsg is null.");
            stopReconnectTask();
            return;
        }
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.w(f22837h, "doReconnectTask", "Bluetooth is close.");
            this.f22848f.removeMessages(f22841n);
            this.f22848f.sendEmptyMessageDelayed(f22841n, 3000L);
            return;
        }
        if (reConnectDevMsgE.getState() == 2) {
            JL_Log.w(f22837h, "doReconnectTask", "Task is connecting. " + reConnectDevMsgE);
            if (this.f22848f.hasMessages(f22843p)) {
                return;
            }
            this.f22848f.sendEmptyMessageDelayed(f22843p, 30000L);
            return;
        }
        boolean zIsConnectedDevice = this.f22845b.isConnectedDevice();
        String str = f22837h;
        JL_Log.i(str, "doReconnectTask", reConnectDevMsgE + ", isDevConnected : " + zIsConnectedDevice);
        if (zIsConnectedDevice) {
            JL_Log.i(str, "doReconnectTask", "device is connected. " + reConnectDevMsgE + ", device = " + this.f22845b.getConnectedDevice());
            return;
        }
        BluetoothDevice bluetoothDeviceB = b(reConnectDevMsgE.getAddress());
        JL_Log.w(str, "doReconnectTask", "connectedDevice : " + b(bluetoothDeviceB));
        if (bluetoothDeviceB != null) {
            a(bluetoothDeviceB);
            return;
        }
        if (reConnectDevMsgE.isUseADV() && reConnectDevMsgE.getWay() != 0) {
            reConnectDevMsgE.setWay(0);
        }
        if (this.f22845b.isScanning()) {
            int scanType = this.f22845b.getScanType();
            boolean z10 = scanType == 2;
            if (!z10) {
                z10 = (reConnectDevMsgE.getWay() == 1 && scanType == 1) || (reConnectDevMsgE.getWay() == 0 && scanType == 0);
            }
            JL_Log.i(str, "doReconnectTask", "isScanOk : " + z10 + ", scanType = " + scanType);
            if (z10) {
                return;
            }
            g();
            SystemClock.sleep(100L);
        }
        long jD = d();
        StringBuilder sbV = o.v(jD, "leftTime ： ", ", beginTaskTime : ");
        sbV.append(this.f22846d);
        JL_Log.d(str, "doReconnectTask", sbV.toString());
        if (jD < RECONNECT_TIMEOUT - 40000 && !reConnectDevMsgE.isUseADV()) {
            int i3 = reConnectDevMsgE.getWay() == 1 ? 0 : 2;
            long j2 = jD - 3000;
            if (j2 > 0) {
                jD = j2;
            }
            iStartBLEScan = this.f22845b.startDeviceScan(jD, i3);
            StringBuilder sbL = androidx.media3.common.d.l(iStartBLEScan, i3, "startDeviceScan : ", ", way = ", ", timeout = ");
            sbL.append(jD);
            JL_Log.i(str, "doReconnectTask", sbL.toString());
        } else {
            long jMin = Math.min(jD, 20000L);
            if (reConnectDevMsgE.getWay() == 1) {
                iStartBLEScan = this.f22845b.startDeviceScan(jMin, 1);
                JL_Log.i(str, "doReconnectTask", "startDeviceScan : " + iStartBLEScan + ", scanTime = " + jMin);
            } else {
                iStartBLEScan = this.f22845b.startBLEScan(jMin);
                JL_Log.i(str, "doReconnectTask", "startBLEScan : " + iStartBLEScan + ", scanTime = " + jMin);
            }
        }
        if (iStartBLEScan != 0) {
            this.f22848f.removeMessages(f22841n);
            this.f22848f.sendEmptyMessageDelayed(f22841n, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ReConnectDevMsg reConnectDevMsgE;
        if (bluetoothDevice == null || (reConnectDevMsgE = e()) == null) {
            return false;
        }
        String address = reConnectDevMsgE.getAddress();
        if (!BluetoothAdapter.checkBluetoothAddress(address)) {
            return false;
        }
        String str = f22837h;
        JL_Log.d(str, "checkIsReconnectDevice", "device : " + b(bluetoothDevice));
        if (!reConnectDevMsgE.isUseADV()) {
            return address.equals(bluetoothDevice.getAddress());
        }
        JL_Log.d(str, "checkIsReconnectDevice", "advertiseRawData : " + CHexConver.byte2HexStr(bArr));
        BleScanMessage oTAFlagFilterWithBroad = ParseDataUtil.parseOTAFlagFilterWithBroad(bArr, JL_Constant.OTA_IDENTIFY);
        if (oTAFlagFilterWithBroad == null) {
            return false;
        }
        JL_Log.d(str, "checkIsReconnectDevice", "" + oTAFlagFilterWithBroad);
        return address.equalsIgnoreCase(oTAFlagFilterWithBroad.getOldBleAddress());
    }

    private void a(long j2) {
        this.f22846d = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice) {
        String str = f22837h;
        JL_Log.d(str, "connectBtDevice", this.c + ", device : " + bluetoothDevice);
        if (this.c == null || this.c.getState() == 2) {
            return;
        }
        this.c.setState(2);
        long jD = d();
        JL_Log.i(str, "connectBtDevice", "left time = " + jD);
        if (jD <= 2000) {
            this.f22848f.removeMessages(f22842o);
            this.f22848f.sendEmptyMessageDelayed(f22842o, 31000L);
            JL_Log.i(str, "connectBtDevice", "reset time >>> ");
        }
        this.f22848f.removeMessages(f22843p);
        this.f22848f.sendEmptyMessageDelayed(f22843p, 30000L);
        this.f22845b.connectBluetoothDevice(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BaseError baseError) {
        if (baseError == null) {
            return;
        }
        if (this.f22845b.isOTA()) {
            this.f22845b.errorEventCallback(baseError);
        }
        stopReconnectTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        long jD = d();
        String str2 = f22837h;
        JL_Log.d(str2, "dealWithConnectFailed", "address : " + str + ", Left Time = " + jD);
        if (jD <= 2000) {
            JL_Log.i(str2, "dealWithConnectFailed", "time not enough.");
            a(OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_FAILED, str));
        } else {
            JL_Log.i(str2, "dealWithConnectFailed", "resume reconnect task.");
            this.f22848f.removeMessages(f22841n);
            this.f22848f.sendEmptyMessage(f22841n);
        }
    }

    private BluetoothDevice b(String str) {
        List<BluetoothDevice> systemConnectedBtDeviceList;
        if (BluetoothAdapter.checkBluetoothAddress(str) && (systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.f22844a)) != null && !systemConnectedBtDeviceList.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                if (str.equals(bluetoothDevice.getAddress())) {
                    return bluetoothDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.f22844a, bluetoothDevice);
    }
}
