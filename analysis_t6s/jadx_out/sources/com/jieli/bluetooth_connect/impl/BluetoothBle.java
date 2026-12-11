package com.jieli.bluetooth_connect.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.facebook.react.devsupport.f;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ErrorInfo;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.bluetooth_connect.interfaces.IBluetoothBle;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtBleListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener;
import com.jieli.bluetooth_connect.interfaces.listener.OnWriteDataCallback;
import com.jieli.bluetooth_connect.tool.BleEventCbManager;
import com.jieli.bluetooth_connect.tool.SendBleDataThread;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import com.jieli.bluetooth_connect.util.CHexConverter;
import com.jieli.bluetooth_connect.util.ConnectUtil;
import com.jieli.bluetooth_connect.util.JL_Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BluetoothBle implements IBluetoothBle {
    private static final int CALLBACK_TIMEOUT = 3000;
    private static final int FAILURE_LIMIT = 2;
    private static final int MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT = 13641;
    private static final int MSG_CONNECT_BLE_TIMEOUT = 13639;
    private static final int MSG_DISCONNECT_BLE_CALLBACK_TIMEOUT = 13640;
    private static final int MSG_RECONNECT_BLE = 13642;
    private static final int RECONNECT_BLE_DELAY = 2000;
    private static final String TAG = "BluetoothBle";
    private long boundStartTime;
    private int failedCount;
    private final BleEventCbManager mBleEventCbManager;
    private int mBleNotificationCount;
    private BluetoothBleReceiver mBluetoothBleReceiver;
    private final BluetoothGattCallback mBluetoothGattCallback;
    private BluetoothOption mBluetoothOption;
    private final BluetoothPair mBluetoothPair;
    private volatile BluetoothDevice mBoundingBleDevice;
    private volatile BluetoothDevice mConnectedBleDevice;
    private volatile BluetoothDevice mConnectingBleDevice;
    private final Context mContext;
    private volatile BluetoothDevice mNeedReconnectBleDevice;
    private final OnBtDevicePairListener mOnBtDevicePairListener;
    private SendBleDataThread mSendBleDataThread;
    private int reconnectCount;
    private final List<BluetoothGatt> mBluetoothGatts = Collections.synchronizedList(new ArrayList());
    private final List<BluetoothDevice> mConnectedBleDevices = Collections.synchronizedList(new ArrayList());
    private final Map<String, Integer> mBleMtuMap = Collections.synchronizedMap(new HashMap());
    private final Map<String, Long> startTimeMap = new HashMap();
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBle.1
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        @SuppressLint({"MissingPermission"})
        public boolean handleMessage(Message message) {
            BluetoothDevice bluetoothDevice;
            BluetoothGatt deviceGatt;
            List<BluetoothGattService> services;
            switch (message.what) {
                case BluetoothBle.MSG_CONNECT_BLE_TIMEOUT /* 13639 */:
                    BluetoothDevice bluetoothDevice2 = BluetoothBle.this.mConnectingBleDevice;
                    if (bluetoothDevice2 == null) {
                        Object obj = message.obj;
                        if (obj instanceof BluetoothDevice) {
                            bluetoothDevice2 = (BluetoothDevice) obj;
                        }
                    }
                    if (bluetoothDevice2 != null) {
                        if (!BluetoothBle.this.isBleConnected(bluetoothDevice2)) {
                            BluetoothBle.this.notifyBleConnectStatus(bluetoothDevice2, 0);
                        }
                        BluetoothBle.this.setConnectingBleDevice(null);
                    }
                    return false;
                case BluetoothBle.MSG_DISCONNECT_BLE_CALLBACK_TIMEOUT /* 13640 */:
                    Object obj2 = message.obj;
                    if ((obj2 instanceof BluetoothDevice) && (deviceGatt = BluetoothBle.this.getDeviceGatt((bluetoothDevice = (BluetoothDevice) obj2))) != null && ConnectUtil.isHasConnectPermission(BluetoothBle.this.mContext)) {
                        BluetoothUtil.refreshBleDeviceCache(BluetoothBle.this.mContext, deviceGatt);
                        deviceGatt.close();
                        BluetoothBle.this.notifyBleConnectStatus(bluetoothDevice, 0);
                        BluetoothBle.this.removeDeviceFromRecord(bluetoothDevice, deviceGatt);
                    }
                    return false;
                case BluetoothBle.MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT /* 13641 */:
                    Object obj3 = message.obj;
                    if (obj3 instanceof BluetoothDevice) {
                        BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj3;
                        BluetoothGatt deviceGatt2 = BluetoothBle.this.getDeviceGatt(bluetoothDevice3);
                        if (deviceGatt2 == null || (services = deviceGatt2.getServices()) == null || services.isEmpty()) {
                            JL_Log.d(BluetoothBle.TAG, "MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT", "discover services timeout.");
                            BluetoothBle.this.setNeedReconnectBleDevice(bluetoothDevice3);
                            if (!BluetoothBle.this.disconnectBLEDevice(bluetoothDevice3)) {
                                BluetoothBle.this.notifyBleConnectStatus(bluetoothDevice3, 0);
                            }
                        } else {
                            BluetoothBle.this.onBleServiceDiscovery(deviceGatt2, 0);
                        }
                    }
                    return false;
                case BluetoothBle.MSG_RECONNECT_BLE /* 13642 */:
                    Object obj4 = message.obj;
                    if (obj4 instanceof BluetoothDevice) {
                        BluetoothDevice bluetoothDevice4 = (BluetoothDevice) obj4;
                        BluetoothBle.this.setConnectingBleDevice(null);
                        if (!BluetoothBle.this.connectBLEDevice(bluetoothDevice4)) {
                            BluetoothBle.this.notifyBleConnectStatus(bluetoothDevice4, 0);
                        }
                    }
                    return false;
                default:
                    return false;
            }
        }
    });

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class BluetoothBleReceiver extends BroadcastReceiver {
        private BluetoothBleReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            action.getClass();
            if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                JL_Log.i(BluetoothBle.TAG, "ACTION_ACL_CONNECTED", "device : " + BluetoothBle.this.printDeviceInfo(bluetoothDevice));
                return;
            }
            if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                JL_Log.i(BluetoothBle.TAG, "ACTION_ACL_DISCONNECTED", "device : " + BluetoothBle.this.printDeviceInfo(bluetoothDevice2));
            }
        }
    }

    public BluetoothBle(Context context, BluetoothPair bluetoothPair, BluetoothOption bluetoothOption, OnBtBleListener onBtBleListener) {
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBle.3
            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onAdapterStatus(boolean z10, boolean z11) {
                if (z10) {
                    return;
                }
                BluetoothBle.this.clearDevices();
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3) {
                if (BluetoothUtil.deviceEquals(BluetoothBle.this.mBoundingBleDevice, bluetoothDevice)) {
                    JL_Log.i(BluetoothBle.TAG, "onBondStatus", "device : " + bluetoothDevice + ", status : " + i3);
                    if (i3 == 12) {
                        BluetoothBle.this.onBleBond(bluetoothDevice, 12);
                        return;
                    }
                    if (i3 != 10) {
                        BluetoothBle.this.onBleBond(bluetoothDevice, i3);
                        return;
                    }
                    long jAbs = Math.abs(ConnectUtil.getCurrentTime() - BluetoothBle.this.boundStartTime);
                    BluetoothBle.access$1408(BluetoothBle.this);
                    if (jAbs < 5000 && BluetoothBle.this.failedCount <= 2) {
                        SystemClock.sleep(300L);
                        if (BluetoothBle.this.startBleBond(bluetoothDevice)) {
                            JL_Log.i(BluetoothBle.TAG, "onBondStatus", "restart bond ble device : " + bluetoothDevice + ", failedCount ： " + BluetoothBle.this.failedCount);
                            return;
                        }
                    }
                    BluetoothBle.this.onBleBond(bluetoothDevice, 10);
                }
            }

            @Override // com.jieli.bluetooth_connect.interfaces.listener.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, ErrorInfo errorInfo) {
                if (BluetoothUtil.deviceEquals(BluetoothBle.this.mBoundingBleDevice, bluetoothDevice)) {
                    BluetoothBle.this.onBleBond(bluetoothDevice, 10);
                }
            }
        };
        this.mOnBtDevicePairListener = onBtDevicePairListener;
        this.mBluetoothGattCallback = new BluetoothGattCallback() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBle.4
            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
                BluetoothBle.this.mBleEventCbManager.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
                if (bluetoothGatt == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                UUID uuid = bluetoothGattCharacteristic.getService().getUuid();
                UUID uuid2 = bluetoothGattCharacteristic.getUuid();
                byte[] value = bluetoothGattCharacteristic.getValue();
                JL_Log.d(BluetoothBle.TAG, ConnectUtil.formatString("[onCharacteristicChanged] <<< device : %s, characteristic = %s, data = %s ", BluetoothBle.this.printDeviceInfo(device, false), bluetoothGattCharacteristic, CHexConverter.byte2HexStr(value)));
                BluetoothBle.this.mBleEventCbManager.onBleDataNotify(device, uuid, uuid2, value);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
                super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i3);
                JL_Log.d(BluetoothBle.TAG, ConnectUtil.formatString("[onCharacteristicRead] <<< device : %s, characteristic = %s, data = %s ", BluetoothBle.this.printDeviceInfo(bluetoothGatt.getDevice(), false), bluetoothGattCharacteristic, CHexConverter.byte2HexStr(bluetoothGattCharacteristic.getValue())));
                BluetoothBle.this.mBleEventCbManager.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i3);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
                BluetoothDevice device;
                super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i3);
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                    return;
                }
                BluetoothBle.this.mBleEventCbManager.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i3);
                JL_Log.i(BluetoothBle.TAG, ConnectUtil.formatString("[onCharacteristicWrite] >>> device : %s, characteristic = %s, status = %d ", BluetoothBle.this.printDeviceInfo(bluetoothGatt.getDevice(), false), bluetoothGattCharacteristic.getUuid(), Integer.valueOf(i3)));
                UUID uuid = bluetoothGattCharacteristic.getService().getUuid();
                UUID uuid2 = bluetoothGattCharacteristic.getUuid();
                byte[] value = bluetoothGattCharacteristic.getValue();
                BluetoothBle.this.wakeUpSendDataThread(device, uuid, uuid2, i3, value);
                BluetoothBle.this.mBleEventCbManager.onBleWriteStatus(bluetoothGatt.getDevice(), uuid, uuid2, value, i3);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i3, int i10) {
                if (bluetoothGatt == null) {
                    JL_Log.w(BluetoothBle.TAG, "onConnectionStateChange", "No Gatt.");
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                if (device == null) {
                    JL_Log.w(BluetoothBle.TAG, "onConnectionStateChange", "No Device.");
                    return;
                }
                BluetoothBle.this.mBleEventCbManager.onConnectionStateChange(bluetoothGatt, i3, i10);
                JL_Log.e(BluetoothBle.TAG, "onConnectionStateChange", "ble ConnectionStateChange device : " + BluetoothBle.this.printDeviceInfo(device) + ", status : " + BluetoothConstant.printBtConnection(i3) + " newState : " + i10);
                BluetoothBle.this.handleBleConnection(bluetoothGatt, device, i3, i10);
            }

            public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i3, int i10, int i11, int i12) {
                if (bluetoothGatt == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                JL_Log.e(BluetoothBle.TAG, "onConnectionUpdated", "device :" + BluetoothBle.this.printDeviceInfo(device) + " , interval : " + i3 + ", latency : " + i10 + ", timeout : " + i11 + ", status : " + BluetoothConstant.printBtConnection(i12));
                BluetoothBle.this.mBleEventCbManager.onConnectionUpdatedCallback(bluetoothGatt, i3, i10, i11, i12);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
                BluetoothBle.this.mBleEventCbManager.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i3);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
                UUID uuid;
                UUID uuid2;
                super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i3);
                BluetoothBle.this.mBleEventCbManager.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i3);
                BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
                if (characteristic != null) {
                    uuid = characteristic.getUuid();
                    uuid2 = characteristic.getService().getUuid();
                } else {
                    uuid = null;
                    uuid2 = null;
                }
                String str = BluetoothBle.TAG;
                StringBuilder sb2 = new StringBuilder("UUID = ");
                sb2.append(uuid != null ? uuid.toString() : "");
                sb2.append(", status = ");
                sb2.append(i3);
                JL_Log.i(str, "onDescriptorWrite", sb2.toString());
                BluetoothBle.this.onBleNotificationStatus(bluetoothGatt.getDevice(), uuid2, uuid, i3 == 0);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i10) {
                BluetoothDevice device;
                super.onMtuChanged(bluetoothGatt, i3, i10);
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) {
                    return;
                }
                BluetoothBle.this.mBleEventCbManager.onMtuChanged(bluetoothGatt, i3, i10);
                if (i10 == 0) {
                    int i11 = i3 - 3;
                    BluetoothBle.this.addBleMtu(device, i11);
                    JL_Log.e(BluetoothBle.TAG, "onMtuChanged", "realMtu : " + i11);
                }
                BluetoothBle.this.mBleEventCbManager.onBleMtuChanged(device, BluetoothBle.this.getBleMtu(device), i10);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onPhyRead(BluetoothGatt bluetoothGatt, int i3, int i10, int i11) {
                JL_Log.d(BluetoothBle.TAG, "onPhyRead", ConnectUtil.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11)));
                BluetoothBle.this.mBleEventCbManager.onPhyRead(bluetoothGatt, i3, i10, i11);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i3, int i10, int i11) {
                JL_Log.d(BluetoothBle.TAG, "onPhyUpdate", ConnectUtil.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11)));
                BluetoothBle.this.mBleEventCbManager.onPhyUpdate(bluetoothGatt, i3, i10, i11);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i3, int i10) {
                BluetoothBle.this.mBleEventCbManager.onReadRemoteRssi(bluetoothGatt, i3, i10);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i3) {
                super.onReliableWriteCompleted(bluetoothGatt, i3);
                if (bluetoothGatt == null) {
                    return;
                }
                JL_Log.i(BluetoothBle.TAG, "onReliableWriteCompleted", "device : " + BluetoothBle.this.printDeviceInfo(bluetoothGatt.getDevice(), false));
                BluetoothBle.this.mBleEventCbManager.onReliableWriteCompleted(bluetoothGatt, i3);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onServiceChanged(BluetoothGatt bluetoothGatt) {
                BluetoothBle.this.mBleEventCbManager.onServiceChanged(bluetoothGatt);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i3) {
                super.onServicesDiscovered(bluetoothGatt, i3);
                BluetoothBle.this.mHandler.removeMessages(BluetoothBle.MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT);
                BluetoothUtil.printBleGattServices(BluetoothBle.this.mContext, bluetoothGatt.getDevice(), bluetoothGatt, i3);
                BluetoothBle.this.onBleServiceDiscovery(bluetoothGatt, i3);
            }
        };
        this.mContext = (Context) ConnectUtil.checkNotNull(context);
        BluetoothPair bluetoothPair2 = (BluetoothPair) ConnectUtil.checkNotNull(bluetoothPair);
        this.mBluetoothPair = bluetoothPair2;
        bluetoothPair2.addListener(onBtDevicePairListener);
        this.mBleEventCbManager = new BleEventCbManager();
        this.mBluetoothOption = bluetoothOption == null ? BluetoothOption.createDefaultOption() : bluetoothOption;
        addListener(onBtBleListener);
        registerReceiver();
    }

    public static /* synthetic */ int access$1408(BluetoothBle bluetoothBle) {
        int i3 = bluetoothBle.failedCount;
        bluetoothBle.failedCount = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBleMtu(BluetoothDevice bluetoothDevice, int i3) {
        int bleMtu = BluetoothUtil.formatBleMtu(i3);
        if (bluetoothDevice == null || !isConnectedBleDevice(bluetoothDevice)) {
            return;
        }
        this.mBleMtuMap.put(bluetoothDevice.getAddress(), Integer.valueOf(bleMtu));
    }

    private void addSendTask(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        OnWriteDataCallback onWriteDataCallback2;
        boolean zAddSendTask;
        SendBleDataThread sendBleDataThread = this.mSendBleDataThread;
        if (sendBleDataThread != null) {
            zAddSendTask = sendBleDataThread.addSendTask(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
            onWriteDataCallback2 = onWriteDataCallback;
        } else {
            onWriteDataCallback2 = onWriteDataCallback;
            zAddSendTask = false;
        }
        if (zAddSendTask || onWriteDataCallback2 == null) {
            return;
        }
        onWriteDataCallback2.onBleResult(bluetoothDevice, uuid, uuid2, false, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void clearDevices() {
        for (BluetoothDevice bluetoothDevice : new ArrayList(this.mConnectedBleDevices)) {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (deviceGatt != null) {
                if (ConnectUtil.isHasConnectPermission(this.mContext) && BluetoothUtil.isBluetoothEnable()) {
                    deviceGatt.disconnect();
                    deviceGatt.close();
                }
                this.mBleEventCbManager.onBleConnection(bluetoothDevice, 0);
            }
        }
        this.mConnectedBleDevices.clear();
        this.mBluetoothGatts.clear();
        this.mBleMtuMap.clear();
        setConnectedBleDevice(null);
        setConnectingBleDevice(null);
        stopSendDataThread();
    }

    @SuppressLint({"MissingPermission"})
    private boolean connectBluetoothGatt(BluetoothDevice bluetoothDevice) {
        long jLongValue;
        String str = TAG;
        JL_Log.i(str, "connectBluetoothGatt", "");
        if (bluetoothDevice == null || !ConnectUtil.isHasConnectPermission(this.mContext)) {
            JL_Log.w(str, "connectBluetoothGatt", "device is null");
            return false;
        }
        BluetoothGatt bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.mContext, this.mBluetoothOption.isAutoConnectBle(), this.mBluetoothGattCallback, 2);
        if (bluetoothGattConnectGatt == null) {
            JL_Log.i(str, "connectBluetoothGatt", "bluetoothGatt is null.");
            notifyBleConnectStatus(bluetoothDevice, 0);
            return false;
        }
        if (this.mBluetoothOption.isAutoConnectBle() && !bluetoothGattConnectGatt.connect()) {
            JL_Log.i(str, "connectBluetoothGatt", "Failed to auto connect.");
            return false;
        }
        Long l3 = this.startTimeMap.get(bluetoothDevice.getAddress());
        if (l3 == null) {
            jLongValue = ConnectUtil.getCurrentTime();
            this.startTimeMap.put(bluetoothDevice.getAddress(), Long.valueOf(jLongValue));
        } else {
            jLongValue = l3.longValue();
        }
        if (!this.mBluetoothGatts.contains(bluetoothGattConnectGatt)) {
            this.mBluetoothGatts.add(bluetoothGattConnectGatt);
        }
        JL_Log.i(str, "connectBluetoothGatt", "start ble connect. startTime : " + jLongValue);
        return true;
    }

    private void dealWithBleConnected(BluetoothDevice bluetoothDevice) {
        if (this.mBluetoothOption.isUseBleBondWay()) {
            startBleBond(bluetoothDevice);
        }
        notifyBleConnectStatus(bluetoothDevice, 2);
    }

    @SuppressLint({"MissingPermission"})
    private boolean discoverBLEDeviceServices(BluetoothDevice bluetoothDevice) {
        String str = TAG;
        JL_Log.i(str, "discoverBLEDeviceServices", "device : " + bluetoothDevice);
        if (!ConnectUtil.isHasConnectPermission(this.mContext)) {
            return false;
        }
        BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        if (deviceGatt == null) {
            JL_Log.i(str, "discoverBLEDeviceServices", "no bluetoothGatt");
            return false;
        }
        boolean zDiscoverServices = deviceGatt.discoverServices();
        JL_Log.i(str, "discoverBLEDeviceServices", "discoverServices ---> " + zDiscoverServices);
        return zDiscoverServices;
    }

    @SuppressLint({"MissingPermission"})
    private boolean enableBLEDeviceNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2) {
        boolean characteristicNotification;
        boolean z10 = false;
        if (!ConnectUtil.isHasConnectPermission(this.mContext)) {
            JL_Log.w(TAG, "enableBLEDeviceNotification", "no connect permission.");
            return false;
        }
        BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        if (deviceGatt == null) {
            JL_Log.w(TAG, "enableBLEDeviceNotification", "No Gatt.");
            return false;
        }
        BluetoothGattService service = deviceGatt.getService(uuid);
        if (service == null) {
            JL_Log.w(TAG, "enableBLEDeviceNotification", "No Gatt Service.");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
        if (characteristic == null) {
            JL_Log.w(TAG, "enableBLEDeviceNotification", "No Gatt Characteristic.");
            return false;
        }
        try {
            characteristicNotification = deviceGatt.setCharacteristicNotification(characteristic, true);
            try {
                if (characteristicNotification) {
                    BluetoothGattDescriptor descriptor = characteristic.getDescriptor(BluetoothConstant.UUID_CLIENT_CHARACTERISTIC_CONFIG);
                    if (descriptor != null) {
                        characteristicNotification = tryToWriteDescriptor(deviceGatt, descriptor, 0, false);
                    }
                } else {
                    JL_Log.w(TAG, "enableBLEDeviceNotification", "setCharacteristicNotification failed.");
                }
            } catch (Exception e10) {
                e = e10;
                z10 = characteristicNotification;
                JL_Log.e(TAG, "enableBLEDeviceNotification", "exception : " + e.getMessage());
                e.printStackTrace();
                characteristicNotification = z10;
            }
        } catch (Exception e11) {
            e = e11;
        }
        JL_Log.w(TAG, "enableBLEDeviceNotification", "" + characteristicNotification);
        return characteristicNotification;
    }

    private void handleACLConnection(BluetoothDevice bluetoothDevice, int i3) {
        if (BluetoothUtil.deviceEquals(this.mConnectingBleDevice, bluetoothDevice) && i3 == 2 && !isConnectedBleDevice(bluetoothDevice)) {
            connectBluetoothGatt(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void handleBleConnection(BluetoothGatt bluetoothGatt, BluetoothDevice bluetoothDevice, int i3, int i10) {
        if (i3 == 0 && i10 != 0) {
            if (i10 != 2) {
                if (i10 == 1) {
                    notifyBleConnectStatus(bluetoothDevice, 1);
                    return;
                }
                return;
            }
            if (!this.mBluetoothGatts.contains(bluetoothGatt)) {
                this.mBluetoothGatts.add(bluetoothGatt);
            }
            if (!this.mConnectedBleDevices.contains(bluetoothDevice)) {
                this.mConnectedBleDevices.add(bluetoothDevice);
                addBleMtu(bluetoothDevice, 20);
            }
            if (!discoverBLEDeviceServices(bluetoothDevice)) {
                disconnectBLEDevice(bluetoothDevice);
                return;
            }
            this.mHandler.removeMessages(MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT);
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT, bluetoothDevice), 3000L);
            return;
        }
        this.mHandler.removeMessages(MSG_DISCONNECT_BLE_CALLBACK_TIMEOUT);
        this.mHandler.removeMessages(MSG_BLE_DISCOVER_SERVICES_CALLBACK_TIMEOUT);
        removeDeviceFromRecord(bluetoothDevice, bluetoothGatt);
        BluetoothUtil.refreshBleDeviceCache(this.mContext, bluetoothGatt);
        if (ConnectUtil.isHasConnectPermission(this.mContext)) {
            bluetoothGatt.close();
        }
        long currentTime = ConnectUtil.getCurrentTime();
        Long l3 = this.startTimeMap.get(bluetoothDevice.getAddress());
        long jLongValue = currentTime - (l3 == null ? 0L : l3.longValue());
        long j = 30000 - jLongValue;
        this.reconnectCount++;
        boolean z10 = this.mBluetoothOption.isReconnect() && jLongValue < 30000 && jLongValue <= j && this.reconnectCount < 2;
        String str = TAG;
        StringBuilder sbV = o.v(jLongValue, "usedTime : ", ", leftConnectTime : ");
        sbV.append(j);
        sbV.append(", isAllowReconnect : ");
        sbV.append(z10);
        sbV.append(", reconnectCount = ");
        sbV.append(this.reconnectCount);
        JL_Log.i(str, "handleBleConnection", sbV.toString());
        if (z10 && (i3 == 133 || BluetoothUtil.deviceEquals(bluetoothDevice, this.mNeedReconnectBleDevice))) {
            JL_Log.i(str, "handleBleConnection", "found connect device. retry...");
            reconnectBleDevice(bluetoothDevice);
        } else {
            JL_Log.w(str, "handleBleConnection", "callback device is disconnected.");
            notifyBleConnectStatus(bluetoothDevice, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBleNotificationStatus$1(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2) {
        int i3 = this.mBleNotificationCount + 1;
        this.mBleNotificationCount = i3;
        if (i3 >= 5) {
            this.mBleNotificationCount = 0;
            disconnectBLEDevice(bluetoothDevice);
        } else {
            if (enableBLEDeviceNotification(bluetoothDevice, uuid, uuid2)) {
                return;
            }
            disconnectBLEDevice(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBleServiceDiscovery$0(BluetoothDevice bluetoothDevice) {
        this.mBleNotificationCount = 0;
        if (enableBLEDeviceNotification(bluetoothDevice, this.mBluetoothOption.getBleServiceUUID(), this.mBluetoothOption.getBleNotificationUUID())) {
            return;
        }
        disconnectBLEDevice(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBleConnectStatus(BluetoothDevice bluetoothDevice, int i3) {
        BluetoothGatt deviceGatt;
        if (i3 != 1) {
            if (BluetoothUtil.deviceEquals(bluetoothDevice, this.mConnectingBleDevice)) {
                setConnectingBleDevice(null);
                this.mHandler.removeMessages(MSG_CONNECT_BLE_TIMEOUT);
            }
            if (bluetoothDevice != null) {
                this.startTimeMap.remove(bluetoothDevice.getAddress());
            }
            if (BluetoothUtil.deviceEquals(bluetoothDevice, this.mNeedReconnectBleDevice)) {
                setNeedReconnectBleDevice(null);
                this.mHandler.removeMessages(MSG_RECONNECT_BLE);
            }
            this.mBleNotificationCount = 0;
            this.reconnectCount = 0;
            if (i3 == 2) {
                if (this.mConnectedBleDevice == null) {
                    setConnectedBleDevice(bluetoothDevice);
                }
                startSendDataThread();
            } else if (i3 == 0) {
                if (this.mConnectedBleDevices.remove(bluetoothDevice) && (deviceGatt = getDeviceGatt(bluetoothDevice)) != null) {
                    this.mBluetoothGatts.remove(deviceGatt);
                }
                if (this.mConnectedBleDevices.isEmpty()) {
                    setConnectedBleDevice(null);
                    stopSendDataThread();
                } else if (BluetoothUtil.deviceEquals(this.mConnectedBleDevice, bluetoothDevice)) {
                    setConnectedBleDevice((BluetoothDevice) B.a(1, this.mConnectedBleDevices));
                }
            }
        }
        JL_Log.i(TAG, "notifyBleConnectStatus", "status : " + i3);
        this.mBleEventCbManager.onBleConnection(bluetoothDevice, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBleBond(BluetoothDevice bluetoothDevice, int i3) {
        if (i3 != 11 && BluetoothUtil.deviceEquals(bluetoothDevice, this.mBoundingBleDevice)) {
            this.failedCount = 0;
            this.boundStartTime = 0L;
            this.mBoundingBleDevice = null;
        }
        this.mBleEventCbManager.onBleBond(bluetoothDevice, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z10) {
        this.mBleEventCbManager.onBleNotificationStatus(bluetoothDevice, uuid, uuid2, z10);
        if (uuid == null || !uuid.equals(this.mBluetoothOption.getBleServiceUUID()) || uuid2 == null || !uuid2.equals(this.mBluetoothOption.getBleNotificationUUID())) {
            return;
        }
        if (z10) {
            dealWithBleConnected(bluetoothDevice);
        } else {
            JL_Log.w(TAG, "onBleNotificationStatus", ConnectUtil.formatString("device : %s, serviceUuid : %s, characteristicUuid : %s, mBleNotificationCount : %d", bluetoothDevice, uuid, uuid2, Integer.valueOf(this.mBleNotificationCount)));
            this.mHandler.post(new f(this, bluetoothDevice, uuid, uuid2, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBleServiceDiscovery(BluetoothGatt bluetoothGatt, int i3) {
        boolean z10;
        this.mBleEventCbManager.onServicesDiscovered(bluetoothGatt, i3);
        if (bluetoothGatt == null || bluetoothGatt.getServices() == null || bluetoothGatt.getDevice() == null) {
            return;
        }
        BluetoothDevice device = bluetoothGatt.getDevice();
        if (this.mBluetoothOption.isOnlyConnect()) {
            JL_Log.w(TAG, "onBleServiceDiscovery", "isOnlyConnect : true, notify ble connected ok.");
            dealWithBleConnected(device);
            return;
        }
        List<BluetoothGattService> services = bluetoothGatt.getServices();
        Iterator<BluetoothGattService> it = services.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            BluetoothGattService next = it.next();
            if (next.getUuid().equals(this.mBluetoothOption.getBleServiceUUID()) && next.getCharacteristic(this.mBluetoothOption.getBleWriteUUID()) != null && next.getCharacteristic(this.mBluetoothOption.getBleNotificationUUID()) != null) {
                z10 = true;
                break;
            }
        }
        JL_Log.w(TAG, "onBleServiceDiscovery", "bServiceFound : " + z10);
        if (z10) {
            this.mHandler.post(new A0.a(27, this, device));
            return;
        }
        if (services.isEmpty()) {
            setNeedReconnectBleDevice(device);
        }
        disconnectBLEDevice(device);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String printDeviceInfo(BluetoothDevice bluetoothDevice, boolean z10) {
        return BluetoothUtil.printBtDeviceInfo(this.mContext, bluetoothDevice, z10);
    }

    private void reconnectBleDevice(BluetoothDevice bluetoothDevice) {
        this.mHandler.removeMessages(MSG_RECONNECT_BLE);
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(MSG_RECONNECT_BLE, bluetoothDevice), 2000L);
        if (BluetoothUtil.deviceEquals(bluetoothDevice, this.mNeedReconnectBleDevice)) {
            setNeedReconnectBleDevice(null);
        }
    }

    private void registerReceiver() {
        if (this.mBluetoothBleReceiver == null) {
            this.mBluetoothBleReceiver = new BluetoothBleReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            this.mContext.registerReceiver(this.mBluetoothBleReceiver, intentFilter);
        }
    }

    private void removeBleMtu(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            this.mBleMtuMap.remove(bluetoothDevice.getAddress());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeDeviceFromRecord(BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt) {
        BluetoothDevice bluetoothDevice2;
        boolean z10 = false;
        if (bluetoothDevice == null) {
            return false;
        }
        Iterator it = new ArrayList(this.mConnectedBleDevices).iterator();
        while (true) {
            if (!it.hasNext()) {
                bluetoothDevice2 = null;
                break;
            }
            bluetoothDevice2 = (BluetoothDevice) it.next();
            if (bluetoothDevice2 != null && bluetoothDevice2.getAddress().equals(bluetoothDevice.getAddress())) {
                z10 = true;
                break;
            }
        }
        if (bluetoothDevice2 != null) {
            removeBleMtu(bluetoothDevice2);
            this.mConnectedBleDevices.remove(bluetoothDevice2);
        }
        if (bluetoothGatt != null && this.mBluetoothGatts.contains(bluetoothGatt)) {
            JL_Log.e(TAG, "removeDeviceFromRecord", "remove gatt : " + bluetoothGatt.getDevice());
            this.mBluetoothGatts.remove(bluetoothGatt);
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConnectingBleDevice(BluetoothDevice bluetoothDevice) {
        this.mConnectingBleDevice = bluetoothDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNeedReconnectBleDevice(BluetoothDevice bluetoothDevice) {
        this.mNeedReconnectBleDevice = bluetoothDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean startBleBond(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        boolean zIsPaired = this.mBluetoothPair.isPaired(bluetoothDevice);
        String str = TAG;
        JL_Log.i(str, "startBleBond", "isPaired : " + zIsPaired);
        if (zIsPaired) {
            onBleBond(bluetoothDevice, 12);
            return true;
        }
        boolean zTryToPair = this.mBluetoothPair.tryToPair(bluetoothDevice);
        JL_Log.i(str, "startBleBond", "isStartBond : " + zTryToPair);
        if (!zTryToPair) {
            onBleBond(bluetoothDevice, 10);
            return false;
        }
        this.failedCount = 0;
        this.boundStartTime = ConnectUtil.getCurrentTime();
        this.mBoundingBleDevice = bluetoothDevice;
        return true;
    }

    private void startSendDataThread() {
        if (this.mSendBleDataThread == null) {
            SendBleDataThread sendBleDataThread = new SendBleDataThread(this, new OnThreadStateListener() { // from class: com.jieli.bluetooth_connect.impl.BluetoothBle.2
                @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
                public void onEnd(long j, String str) {
                    BluetoothBle.this.mSendBleDataThread = null;
                }

                @Override // com.jieli.bluetooth_connect.interfaces.listener.OnThreadStateListener
                public void onStart(long j, String str) {
                }
            });
            this.mSendBleDataThread = sendBleDataThread;
            sendBleDataThread.start();
        }
    }

    private void stopSendDataThread() {
        SendBleDataThread sendBleDataThread = this.mSendBleDataThread;
        if (sendBleDataThread != null) {
            sendBleDataThread.stopThread();
        }
    }

    @SuppressLint({"MissingPermission"})
    private boolean tryToWriteDescriptor(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3, boolean z10) {
        if (!ConnectUtil.isHasConnectPermission(this.mContext)) {
            return false;
        }
        if (!z10) {
            z10 = bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            String str = TAG;
            JL_Log.i(str, "tryToWriteDescriptor", "setValue ---> " + z10);
            if (z10) {
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 3) {
                    return false;
                }
                JL_Log.i(str, "tryToWriteDescriptor", "setValue failed. retryCount : " + i3 + ", isSkipSetValue :  false");
                SystemClock.sleep(50L);
                tryToWriteDescriptor(bluetoothGatt, bluetoothGattDescriptor, i3, false);
            }
        }
        if (z10) {
            z10 = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
            String str2 = TAG;
            JL_Log.i(str2, "tryToWriteDescriptor", "writeDescriptor ---> " + z10);
            if (!z10) {
                int i10 = i3 + 1;
                if (i10 >= 3) {
                    return false;
                }
                JL_Log.i(str2, "tryToWriteDescriptor", "writeDescriptor failed. retryCount : " + i10 + ", isSkipSetValue :  true");
                SystemClock.sleep(50L);
                tryToWriteDescriptor(bluetoothGatt, bluetoothGattDescriptor, i10, true);
            }
        }
        return z10;
    }

    private void unregisterReceiver() {
        BluetoothBleReceiver bluetoothBleReceiver = this.mBluetoothBleReceiver;
        if (bluetoothBleReceiver != null) {
            this.mContext.unregisterReceiver(bluetoothBleReceiver);
            this.mBluetoothBleReceiver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wakeUpSendDataThread(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i3, byte[] bArr) {
        if (this.mSendBleDataThread != null) {
            SendBleDataThread.BleSendTask bleSendTask = new SendBleDataThread.BleSendTask(bluetoothDevice, uuid, uuid2, bArr, null);
            bleSendTask.setStatus(i3);
            this.mSendBleDataThread.wakeupSendThread(bleSendTask);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean connectBLEDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !ConnectUtil.isHasConnectPermission(this.mContext)) {
            JL_Log.w(TAG, "connectBLEDevice", "connect to ble device is null");
            return false;
        }
        String str = TAG;
        JL_Log.d(str, "connectBLEDevice", "device : " + printDeviceInfo(bluetoothDevice));
        BluetoothDevice connectingBleDevice = getConnectingBleDevice();
        if (connectingBleDevice != null) {
            JL_Log.w(str, "connectBLEDevice", "Device is connecting. connectingDev : " + printDeviceInfo(connectingBleDevice));
            return false;
        }
        if (isConnectedBleDevice(bluetoothDevice)) {
            JL_Log.w(str, "connectBLEDevice", "BLE is connected.");
            notifyBleConnectStatus(bluetoothDevice, 2);
            return true;
        }
        JL_Log.d(str, "connectBLEDevice", "isUseMultiDevice : " + this.mBluetoothOption.isUseMultiDevice());
        if (!this.mBluetoothOption.isUseMultiDevice()) {
            BluetoothDevice connectedBleDevice = getConnectedBleDevice();
            JL_Log.d(str, "connectBLEDevice", "connectedDevice : " + printDeviceInfo(connectedBleDevice));
            if (connectedBleDevice != null && !BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice)) {
                disconnectBLEDevice(connectedBleDevice);
                SystemClock.sleep(300L);
            }
        }
        setConnectingBleDevice(bluetoothDevice);
        this.mHandler.removeMessages(MSG_CONNECT_BLE_TIMEOUT);
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(MSG_CONNECT_BLE_TIMEOUT, bluetoothDevice), 30000L);
        boolean zConnectBluetoothGatt = connectBluetoothGatt(bluetoothDevice);
        if (!zConnectBluetoothGatt) {
            notifyBleConnectStatus(bluetoothDevice, 0);
        }
        return zConnectBluetoothGatt;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void destroy() {
        JL_Log.d(TAG, "destroy", "");
        clearDevices();
        this.mBleEventCbManager.destroy();
        this.startTimeMap.clear();
        unregisterReceiver();
        this.mBluetoothPair.removeListener(this.mOnBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        if (!ConnectUtil.isHasConnectPermission(this.mContext)) {
            return false;
        }
        String str = TAG;
        JL_Log.d(str, "disconnectBLEDevice", "device : " + printDeviceInfo(bluetoothDevice));
        try {
            if (!BluetoothUtil.isBluetoothEnable()) {
                JL_Log.w(str, "disconnectBLEDevice", "bluetooth is close.");
                return false;
            }
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (deviceGatt == null) {
                JL_Log.w(str, "disconnectBLEDevice", "no bluetoothGatt");
                return false;
            }
            JL_Log.e(str, "disconnectBLEDevice", "disconnect");
            deviceGatt.disconnect();
            this.mHandler.removeMessages(MSG_DISCONNECT_BLE_CALLBACK_TIMEOUT);
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(MSG_DISCONNECT_BLE_CALLBACK_TIMEOUT, bluetoothDevice), 3000L);
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return true;
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        Integer numValueOf;
        if (bluetoothDevice == null || (numValueOf = this.mBleMtuMap.get(bluetoothDevice.getAddress())) == null) {
            return 0;
        }
        if (numValueOf.intValue() >= 128) {
            numValueOf = Integer.valueOf(numValueOf.intValue() - 6);
        }
        return numValueOf.intValue();
    }

    public BluetoothPair getBluetoothPair() {
        return this.mBluetoothPair;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothDevice getConnectedBleDevice() {
        return this.mConnectedBleDevice;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public List<BluetoothDevice> getConnectedBleDevices() {
        return new ArrayList(this.mConnectedBleDevices);
    }

    public BluetoothGatt getConnectedBluetoothGatt() {
        return getDeviceGatt(getConnectedBleDevice());
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothDevice getConnectingBleDevice() {
        return this.mConnectingBleDevice;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        for (BluetoothGatt bluetoothGatt : new ArrayList(this.mBluetoothGatts)) {
            if (bluetoothDevice.getAddress().equals(bluetoothGatt.getDevice().getAddress())) {
                return bluetoothGatt;
            }
        }
        return null;
    }

    public boolean isBleConnected(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null && ConnectUtil.isHasConnectPermission(this.mContext)) {
            Iterator<BluetoothDevice> it = this.mConnectedBleDevices.iterator();
            while (it.hasNext()) {
                if (BluetoothUtil.deviceEquals(it.next(), bluetoothDevice)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isBleConnecting() {
        return this.mConnectingBleDevice != null;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public boolean isConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        return (bluetoothDevice == null || getDeviceGatt(bluetoothDevice) == null || !isBleConnected(bluetoothDevice)) ? false : true;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean requestBleMtu(BluetoothDevice bluetoothDevice, int i3) {
        if (!ConnectUtil.isHasConnectPermission(this.mContext)) {
            return false;
        }
        BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        if (deviceGatt == null) {
            JL_Log.e(TAG, "requestBleMtu", "Failed to get gatt.");
            return false;
        }
        String str = TAG;
        JL_Log.i(str, "requestBleMtu", "requestMtu is started.");
        if (deviceGatt.requestMtu(i3 + 3)) {
            return true;
        }
        JL_Log.e(str, "requestBleMtu", "requestMtu failed. callback old mtu.");
        addBleMtu(bluetoothDevice, 20);
        this.mBleEventCbManager.onBleMtuChanged(bluetoothDevice, 20, 257);
        return false;
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void setBluetoothOption(BluetoothOption bluetoothOption) {
        if (bluetoothOption != null) {
            this.mBluetoothOption = bluetoothOption;
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void setConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        if (BluetoothUtil.deviceEquals(this.mConnectedBleDevice, bluetoothDevice)) {
            return;
        }
        this.mConnectedBleDevice = bluetoothDevice;
        if (bluetoothDevice != null) {
            this.mBleEventCbManager.onSwitchBleDevice(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    public void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        addSendTask(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public synchronized boolean writeDataByBleSync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        boolean zWriteCharacteristic = false;
        if (bluetoothDevice != null) {
            if (ConnectUtil.isHasConnectPermission(this.mContext) && uuid != null && uuid2 != null) {
                if (bArr != null && bArr.length != 0) {
                    BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
                    if (deviceGatt == null) {
                        JL_Log.i(TAG, "writeDataByBleSync", "No Gatt.");
                        return false;
                    }
                    BluetoothGattService service = deviceGatt.getService(uuid);
                    if (service == null) {
                        JL_Log.i(TAG, "writeDataByBleSync", "No Gatt Service.");
                        return false;
                    }
                    BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
                    if (characteristic == null) {
                        JL_Log.i(TAG, "writeDataByBleSync", "No Gatt Characteristic.");
                        return false;
                    }
                    try {
                        characteristic.setValue(bArr);
                        zWriteCharacteristic = deviceGatt.writeCharacteristic(characteristic);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        JL_Log.e(TAG, "writeDataByBleSync", "exception : " + e10);
                    }
                    JL_Log.d(TAG, "writeDataByBleSync", "send data : " + zWriteCharacteristic);
                    return zWriteCharacteristic;
                }
                JL_Log.i(TAG, "writeDataByBleSync", "data is empty.");
                return false;
            }
        }
        JL_Log.i(TAG, "writeDataByBleSync", "param is error.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String printDeviceInfo(BluetoothDevice bluetoothDevice) {
        return printDeviceInfo(bluetoothDevice, true);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void addListener(OnBtBleListener onBtBleListener) {
        this.mBleEventCbManager.addListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth_connect.interfaces.IBluetoothBase
    public void removeListener(OnBtBleListener onBtBleListener) {
        this.mBleEventCbManager.removeListener(onBtBleListener);
    }
}
