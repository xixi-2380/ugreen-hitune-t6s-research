package com.jieli.jl_bt_ota.impl;

import C4.i;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BluetoothDiscovery extends BluetoothBase {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f22722o = 4660;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f22723p = 4661;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<BluetoothDevice> f22724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<BluetoothDevice> f22725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BluetoothDiscoveryReceiver f22726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BluetoothLeScanner f22727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f22728i;
    private volatile boolean j;
    private volatile boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f22729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final BluetoothAdapter.LeScanCallback f22730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ScanCallback f22731n;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class BluetoothDiscoveryReceiver extends BroadcastReceiver {
        private BluetoothDiscoveryReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            switch (action) {
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    JL_Log.d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_FINISHED", "---->");
                    BluetoothDiscovery.this.a(false);
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    JL_Log.d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_STARTED", "---->");
                    if (!BluetoothDiscovery.this.isDeviceScanning()) {
                        BluetoothDiscovery.this.a(true);
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.FOUND":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice != null && !BluetoothDiscovery.this.a("ACTION_FOUND", true)) {
                        boolean z10 = (BluetoothDiscovery.this.f22728i == 1 && bluetoothDevice.getType() != 2) || (BluetoothDiscovery.this.f22728i == 0 && bluetoothDevice.getType() != 1) || BluetoothDiscovery.this.f22728i == 2;
                        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
                        if (z10 && !BluetoothDiscovery.this.f22725f.contains(bluetoothDevice)) {
                            BluetoothDiscovery.this.f22725f.add(bluetoothDevice);
                            BluetoothDiscovery.this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage().setRssi(shortExtra).setEnableConnect(true));
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public BluetoothDiscovery(Context context) {
        super(context);
        this.f22724e = new ArrayList();
        this.f22725f = new ArrayList();
        this.j = false;
        this.k = false;
        this.f22729l = new Handler(Looper.getMainLooper(), new i(this, 6));
        this.f22730m = new com.jieli.bluetooth_connect.impl.a(this, 1);
        this.f22731n = new ScanCallback() { // from class: com.jieli.jl_bt_ota.impl.BluetoothDiscovery.1
            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(List<ScanResult> list) {
                super.onBatchScanResults(list);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i3) {
                super.onScanFailed(i3);
                BluetoothDiscovery.this.onError(OTAError.buildError(8194, i3, "Scan ble error."));
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i3, ScanResult scanResult) {
                super.onScanResult(i3, scanResult);
                if (scanResult == null || scanResult.getScanRecord() == null) {
                    return;
                }
                BluetoothDiscovery.this.a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), Build.VERSION.SDK_INT >= 26 ? scanResult.isConnectable() : true);
            }
        };
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null) {
            this.f22727h = bluetoothAdapter.getBluetoothLeScanner();
        }
    }

    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        return this.f22728i == 0 ? new ArrayList<>(this.f22724e) : new ArrayList<>(this.f22725f);
    }

    public int getScanType() {
        return this.f22728i;
    }

    public boolean isBleScanning() {
        return this.j;
    }

    public boolean isDeviceScanning() {
        return this.k;
    }

    public boolean isScanning() {
        return this.k || this.j;
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase
    public void onAdapterStatus(boolean z10, boolean z11) {
        super.onAdapterStatus(z10, z11);
        if (z10) {
            return;
        }
        if (isScanning()) {
            a(false);
        }
        d();
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        super.release();
        b();
        stopDeviceScan();
        stopBLEScan();
        d();
        this.f22729l.removeCallbacksAndMessages(null);
    }

    @SuppressLint({"MissingPermission"})
    public int startBLEScan(long j) {
        if (a("startBLEScan")) {
            return 4113;
        }
        if (isDeviceScanning()) {
            JL_Log.d(this.TAG, "startBLEScan", "stopDeviceScan");
            if (stopDeviceScan() == 0) {
                int i3 = 0;
                do {
                    SystemClock.sleep(30L);
                    i3 += 30;
                    if (i3 > 300) {
                        break;
                    }
                } while (this.mBluetoothAdapter.isDiscovering());
            }
        }
        a(0);
        if (j <= 0) {
            j = 8000;
        }
        if (isBleScanning()) {
            JL_Log.i(this.TAG, "startBLEScan", "scanning ble ..... timeout = " + j);
            BluetoothLeScanner bluetoothLeScanner = this.f22727h;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.flushPendingScanResults(this.f22731n);
            }
            this.f22729l.removeMessages(f22723p);
            this.f22729l.sendEmptyMessageDelayed(f22723p, j);
            a(true);
            return 0;
        }
        if (this.f22727h != null) {
            this.f22727h.startScan(new ArrayList(), new ScanSettings.Builder().setScanMode(this.mBluetoothOption.getBleScanMode()).setMatchMode(1).build(), this.f22731n);
            JL_Log.d(this.TAG, "startBLEScan", "startScan : true");
        } else {
            boolean zStartLeScan = this.mBluetoothAdapter.startLeScan(this.f22730m);
            JL_Log.d(this.TAG, "startBLEScan", "startLeScan : " + zStartLeScan);
            if (!zStartLeScan) {
                return 8194;
            }
        }
        JL_Log.i(this.TAG, "startBLEScan", "Ready to scan, timeout : " + j);
        this.f22729l.removeMessages(f22723p);
        this.f22729l.sendEmptyMessageDelayed(f22723p, j);
        a(true);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int startDeviceScan(long j, int i3) {
        if (i3 == 0) {
            return startBLEScan(j);
        }
        if (a("startDeviceScan")) {
            return 4113;
        }
        if (isBleScanning()) {
            stopBLEScan();
            JL_Log.i(this.TAG, "startDeviceScan", "stopBLEScan.");
            SystemClock.sleep(100L);
        }
        a(i3);
        long j2 = j <= 0 ? 8000L : j;
        if (isDeviceScanning()) {
            JL_Log.d(this.TAG, "startDeviceScan", "scanning br/edr ..... timeout = " + j);
            this.f22729l.removeMessages(f22722o);
            this.f22729l.sendEmptyMessageDelayed(f22722o, j2);
            a(true);
            return 0;
        }
        a();
        boolean zStartDiscovery = this.mBluetoothAdapter.startDiscovery();
        JL_Log.d(this.TAG, "startDeviceScan", "startDiscovery : " + zStartDiscovery);
        if (!zStartDiscovery) {
            b();
            return 8194;
        }
        this.f22729l.removeMessages(f22722o);
        this.f22729l.sendEmptyMessageDelayed(f22722o, j2);
        a(true);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int stopBLEScan() {
        if (a("stopBLEScan", true)) {
            return 4113;
        }
        if (!isBleScanning()) {
            this.mBtEventCbHelper.onDiscoveryStatus(true, false);
            return 0;
        }
        try {
            BluetoothLeScanner bluetoothLeScanner = this.f22727h;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.f22731n);
                JL_Log.d(this.TAG, "stopBLEScan", "stopScan");
            } else {
                this.mBluetoothAdapter.stopLeScan(this.f22730m);
                JL_Log.d(this.TAG, "stopBLEScan", "stopLeScan");
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f22729l.removeMessages(f22723p);
        a(false);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int stopDeviceScan() {
        if (a("stopDeviceScan", true)) {
            return 4113;
        }
        if (!isDeviceScanning()) {
            this.mBtEventCbHelper.onDiscoveryStatus(false, false);
            return 0;
        }
        boolean zCancelDiscovery = this.mBluetoothAdapter.cancelDiscovery();
        JL_Log.w(this.TAG, "stopDeviceScan", "cancelDiscovery = " + zCancelDiscovery);
        if (!zCancelDiscovery) {
            return 8194;
        }
        this.f22729l.removeMessages(f22722o);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    private boolean b(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(this.context)) {
            return false;
        }
        return bluetoothDevice.getType() == 2 || bluetoothDevice.getType() == 3;
    }

    private boolean c() {
        return BluetoothUtil.isBluetoothEnable();
    }

    private void d() {
        a(0);
        this.j = false;
        this.k = false;
        this.f22724e.clear();
        this.f22725f.clear();
    }

    private void b(boolean z10) {
        List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.context);
        if (systemConnectedBtDeviceList == null || systemConnectedBtDeviceList.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
            if (z10 && b(bluetoothDevice)) {
                if (!this.f22724e.contains(bluetoothDevice)) {
                    this.f22724e.add(bluetoothDevice);
                    this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage());
                }
            } else if (!z10 && !b(bluetoothDevice) && !this.f22725f.contains(bluetoothDevice)) {
                this.f22725f.add(bluetoothDevice);
                this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(Message message) {
        int i3 = message.what;
        if (i3 == f22722o) {
            JL_Log.i(this.TAG, "MSG_STOP_EDR", "stopDeviceScan");
            stopDeviceScan();
            return false;
        }
        if (i3 != f22723p) {
            return false;
        }
        JL_Log.i(this.TAG, "MSG_STOP_BLE", "stopBLEScan");
        stopBLEScan();
        return false;
    }

    private void a(int i3) {
        this.f22728i = i3;
    }

    private boolean a(String str) {
        return a(str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, boolean z10) {
        if (!CommonUtil.checkHasScanPermission(this.context)) {
            JL_Log.w(this.TAG, str, "Missing bluetooth scan permissions.");
            return true;
        }
        if (!z10 && !CommonUtil.checkHasLocationPermission(this.context)) {
            JL_Log.w(this.TAG, str, "Missing location permissions.");
            return true;
        }
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.w(this.TAG, str, "Bluetooth is off.");
            return true;
        }
        if (this.mBluetoothAdapter != null) {
            return false;
        }
        JL_Log.w(this.TAG, str, "The device is not supported bluetooth.");
        return true;
    }

    private void b() {
        Context context;
        BluetoothDiscoveryReceiver bluetoothDiscoveryReceiver = this.f22726g;
        if (bluetoothDiscoveryReceiver == null || (context = this.context) == null) {
            return;
        }
        context.unregisterReceiver(bluetoothDiscoveryReceiver);
        this.f22726g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        a(bluetoothDevice, i3, bArr, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, boolean z10) {
        if (bluetoothDevice == null || a("filterDevice", true) || this.f22724e.contains(bluetoothDevice)) {
            return;
        }
        this.f22724e.add(bluetoothDevice);
        this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage().setRawData(bArr).setRssi(i3).setEnableConnect(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z10) {
        boolean z11 = this.f22728i == 0;
        JL_Log.i(this.TAG, "notifyDiscoveryStatus", "scanType : " + this.f22728i + ", bStart : " + z10);
        if (z10) {
            if (z11) {
                this.j = true;
                this.f22724e.clear();
            } else {
                this.k = true;
                this.f22725f.clear();
            }
        } else if (z11) {
            this.j = false;
        } else {
            this.k = false;
            this.f22729l.removeMessages(f22722o);
            b();
        }
        this.mBtEventCbHelper.onDiscoveryStatus(z11, z10);
        if (!z10) {
            a(0);
        } else {
            b(z11);
        }
    }

    private void a() {
        if (this.f22726g != null || this.context == null) {
            return;
        }
        this.f22726g = new BluetoothDiscoveryReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        this.context.registerReceiver(this.f22726g, intentFilter);
    }
}
