package com.jieli.jl_bt_ota.impl;

import C4.h;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.constant.JL_Constant;
import com.jieli.jl_bt_ota.constant.StateCode;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.interfaces.IUpgradeCallback;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.FileOffset;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.ReConnectDevMsg;
import com.jieli.jl_bt_ota.model.ReconnectParam;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.command.EnterUpdateModeCmd;
import com.jieli.jl_bt_ota.model.command.ExitUpdateModeCmd;
import com.jieli.jl_bt_ota.model.command.FirmwareUpdateBlockCmd;
import com.jieli.jl_bt_ota.model.command.NotifyUpdateContentSizeCmd;
import com.jieli.jl_bt_ota.model.command.SettingsMtuCmd;
import com.jieli.jl_bt_ota.model.parameter.FirmwareUpdateBlockParam;
import com.jieli.jl_bt_ota.model.parameter.FirmwareUpdateBlockResponseParam;
import com.jieli.jl_bt_ota.model.parameter.NotifyUpdateContentSizeParam;
import com.jieli.jl_bt_ota.model.parameter.SettingsMtuParam;
import com.jieli.jl_bt_ota.model.response.EnterUpdateModeResponse;
import com.jieli.jl_bt_ota.model.response.ExitUpdateModeResponse;
import com.jieli.jl_bt_ota.model.response.SettingsMtuResponse;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;
import com.jieli.jl_bt_ota.thread.ReadFileThread;
import com.jieli.jl_bt_ota.tool.DataHandler;
import com.jieli.jl_bt_ota.tool.DataHandlerModify;
import com.jieli.jl_bt_ota.tool.DeviceReConnectManager;
import com.jieli.jl_bt_ota.tool.ParseHelper;
import com.jieli.jl_bt_ota.tool.RcspOTA;
import com.jieli.jl_bt_ota.tool.UpgradeCbHelper;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.FileUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BluetoothOTAManager extends BluetoothBreProfiles implements RcspAuth.IRcspAuthOp {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final int f22734A = 4663;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f22735B = 4664;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private static final int f22736C = 4665;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final int f22737D = 4672;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final int f22738E = 4673;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private static final int f22739F = 4674;
    public static long FILE_CACHE_DATA_LIMIT = 2097152;
    public static boolean IS_SUPPORT_NEW_RECONNECT_WAY = true;
    public static boolean IS_USE_MODIFY_DATA_HANDLER = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f22740u = 6000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f22741v = 1000;
    private static final long w = 5000;
    private static final int x = 4660;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f22742y = 4661;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f22743z = 4662;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final RcspOTA f22744G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final DeviceReConnectManager f22745H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final RcspAuth f22746I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final UpgradeCbHelper f22747J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private ExecutorService f22748K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private volatile boolean f22749L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private volatile byte[] f22750M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private volatile RandomAccessFile f22751N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f22752O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f22753P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private long f22754Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f22755R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private int f22756S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private ReconnectParam f22757T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Handler f22758U;
    private final RcspAuth.OnRcspAuthListener V;

    public BluetoothOTAManager(Context context) {
        super(context);
        this.f22749L = false;
        this.f22752O = 20000L;
        this.f22753P = 0L;
        this.f22754Q = 0L;
        this.f22755R = 0;
        this.f22756S = 0;
        this.f22758U = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i3 = message.what;
                if (i3 == BluetoothOTAManager.f22735B) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) message.obj;
                    JL_Log.w(BluetoothOTAManager.this.TAG, "MSG_WAIT_EDR_DISCONNECT", "sppDevice :" + BluetoothOTAManager.this.printBtDeviceInfo(bluetoothDevice));
                    BluetoothOTAManager.this.h(bluetoothDevice);
                } else if (i3 != BluetoothOTAManager.f22736C) {
                    switch (i3) {
                        case BluetoothOTAManager.x /* 4660 */:
                            BluetoothOTAManager.this.a("RECEIVE_CMD_TIMEOUT", OTAError.buildError(ErrorCode.SUB_ERR_WAITING_COMMAND_TIMEOUT));
                            break;
                        case BluetoothOTAManager.f22742y /* 4661 */:
                            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) message.obj;
                            JL_Log.i(BluetoothOTAManager.this.TAG, "MSG_CHANGE_BLE_MTU_TIMEOUT", "device : " + BluetoothOTAManager.this.printBtDeviceInfo(bluetoothDevice2));
                            if (!BluetoothOTAManager.this.i(bluetoothDevice2)) {
                                BluetoothOTAManager.this.c(bluetoothDevice2, 2);
                            } else {
                                BluetoothOTAManager.this.b(bluetoothDevice2, 0);
                            }
                            break;
                        case BluetoothOTAManager.f22743z /* 4662 */:
                            boolean zIsOTA = BluetoothOTAManager.this.isOTA();
                            BluetoothDevice connectedBtDevice = BluetoothOTAManager.this.getConnectedBtDevice();
                            boolean zIsConnectedDevice = BluetoothOTAManager.this.isConnectedDevice(connectedBtDevice);
                            boolean zIsWaitingForUpdate = BluetoothOTAManager.this.f22745H.isWaitingForUpdate();
                            ReconnectParam reconnectParam = BluetoothOTAManager.this.f22757T;
                            BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                            JL_Log.i(bluetoothOTAManager.TAG, "MSG_OTA_RECONNECT_DEVICE", CommonUtil.formatString("device : %s, isOTA = %s, isWaitingForUpdate = %s, isConnectedDevice = %s\n %s", bluetoothOTAManager.printBtDeviceInfo(connectedBtDevice), Boolean.valueOf(zIsOTA), Boolean.valueOf(zIsWaitingForUpdate), Boolean.valueOf(zIsConnectedDevice), reconnectParam));
                            if (zIsOTA && zIsWaitingForUpdate) {
                                if (zIsConnectedDevice || reconnectParam == null) {
                                    JL_Log.w(BluetoothOTAManager.this.TAG, "MSG_OTA_RECONNECT_DEVICE", "Is the implementation of getConnectedBtDevice() incorrect?");
                                    BluetoothOTAManager.this.onBtDeviceConnection(connectedBtDevice, 1);
                                } else {
                                    BluetoothOTAManager bluetoothOTAManager2 = BluetoothOTAManager.this;
                                    bluetoothOTAManager2.b(bluetoothOTAManager2.f22745H.getReconnectAddress(), reconnectParam.getFlag() == 1);
                                    if (BluetoothOTAManager.this.getBluetoothOption().isUseReconnect()) {
                                        BluetoothOTAManager.this.f22758U.sendEmptyMessageDelayed(BluetoothOTAManager.f22738E, DeviceReConnectManager.RECONNECT_TIMEOUT);
                                    } else {
                                        BluetoothOTAManager.this.f22745H.startReconnectTask();
                                    }
                                    BluetoothOTAManager.this.a((ReconnectParam) null);
                                }
                            }
                            break;
                        default:
                            switch (i3) {
                                case BluetoothOTAManager.f22737D /* 4672 */:
                                    JL_Log.d(BluetoothOTAManager.this.TAG, "MSG_CALLBACK_OTA_FINISH", "---->");
                                    BluetoothOTAManager.this.g();
                                    break;
                                case BluetoothOTAManager.f22738E /* 4673 */:
                                    BluetoothOTAManager.this.a("OTA_RECONNECT_DEVICE_TIMEOUT", OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_TIMEOUT));
                                    break;
                                case BluetoothOTAManager.f22739F /* 4674 */:
                                    Object obj = message.obj;
                                    if (!(obj instanceof BluetoothDevice)) {
                                        return false;
                                    }
                                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj;
                                    JL_Log.d(BluetoothOTAManager.this.TAG, "MSG_DISCONNECT_DEVICE_TIMEOUT", "device : " + bluetoothDevice3);
                                    BluetoothOTAManager.this.onBtDeviceConnection(bluetoothDevice3, 0);
                                    break;
                                    break;
                            }
                            break;
                    }
                } else {
                    JL_Log.w(BluetoothOTAManager.this.TAG, "MSG_WAIT_DEVICE_DISCONNECT", "---->");
                    BluetoothOTAManager bluetoothOTAManager3 = BluetoothOTAManager.this;
                    bluetoothOTAManager3.a(bluetoothOTAManager3.getConnectedBtDevice(), BluetoothOTAManager.this.f22757T);
                }
                return true;
            }
        });
        RcspAuth.OnRcspAuthListener onRcspAuthListener = new RcspAuth.OnRcspAuthListener() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.14
            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.OnRcspAuthListener
            public void onAuthFailed(BluetoothDevice bluetoothDevice, int i3, String str) {
                BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                JL_Log.w(bluetoothOTAManager.TAG, "onAuthFailed", CommonUtil.formatString("device : %s, code : %d, message : %s", bluetoothOTAManager.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i3), str));
                BluetoothOTAManager.this.mDeviceStatusCache.updateDeviceIsAuth(bluetoothDevice, false);
                if (BluetoothOTAManager.this.f22745H.isDeviceReconnecting()) {
                    BluetoothOTAManager.this.c(bluetoothDevice, 2);
                } else {
                    BluetoothOTAManager.this.a(bluetoothDevice, OTAError.buildError(20481, i3, str));
                }
            }

            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.OnRcspAuthListener
            public void onAuthSuccess(BluetoothDevice bluetoothDevice) {
                BluetoothOTAManager.this.mDeviceStatusCache.updateDeviceIsAuth(bluetoothDevice, true);
                boolean zI = BluetoothOTAManager.this.i(bluetoothDevice);
                BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                JL_Log.w(bluetoothOTAManager.TAG, "onAuthSuccess", CommonUtil.formatString("device[%s] auth ok, isBleConnected = %s", bluetoothOTAManager.printBtDeviceInfo(bluetoothDevice), Boolean.valueOf(zI)));
                if (zI) {
                    BluetoothOTAManager.this.l(bluetoothDevice);
                } else {
                    BluetoothOTAManager.this.b(bluetoothDevice, 1);
                }
            }

            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.OnRcspAuthListener
            public void onInitResult(boolean z10) {
                JL_Log.d(BluetoothOTAManager.this.TAG, "onInitResult", "result : " + z10);
            }
        };
        this.V = onRcspAuthListener;
        String str = this.TAG;
        Locale locale = Locale.ENGLISH;
        JL_Log.i(str, "init", "Lib version name = " + JL_Constant.getLibVersionName() + "(" + JL_Constant.getLibVersionCode() + ")");
        this.f22744G = new RcspOTA(this);
        this.f22745H = new DeviceReConnectManager(context, this);
        this.f22746I = new RcspAuth(context, this, onRcspAuthListener);
        this.f22747J = new UpgradeCbHelper();
    }

    private void r() {
        c(false);
        u();
        s();
        d(true);
        a((ReconnectParam) null);
        if (this.f22750M != null) {
            this.f22750M = null;
            System.gc();
        }
        if (this.f22751N != null) {
            try {
                this.f22751N.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            } finally {
                this.f22751N = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        this.f22756S = 0;
        this.f22755R = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (!b("startReceiveCmdTimeout") && this.f22752O > 0) {
            this.f22758U.removeMessages(x);
            this.f22758U.sendEmptyMessageDelayed(x, this.f22752O);
        }
    }

    private void u() {
        this.f22758U.removeMessages(x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (b("upgradeStep03")) {
            return;
        }
        this.f22744G.enterUpdateMode(new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.10
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.a("upgradeStep03", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Integer num) {
                JL_Log.i(BluetoothOTAManager.this.TAG, "Step3.请求进入升级模式, 结果码: " + num);
                if (num.intValue() == 0) {
                    BluetoothOTAManager.this.t();
                    return;
                }
                onError(OTAError.buildError(16385, "Device is not allowed to enter the upgrade mode : " + num));
            }
        });
    }

    private void w() {
        if (b("upgradeStep05")) {
            return;
        }
        this.f22744G.queryUpdateResult(new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.12
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.a("upgradeStep05", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Integer num) {
                BaseError baseErrorBuildError;
                JL_Log.i(BluetoothOTAManager.this.TAG, "upgradeStep05", "Step05.询问升级状态, 结果码: " + num);
                boolean z10 = false;
                if (num.intValue() == 0) {
                    BluetoothOTAManager.this.c(false);
                    if (BluetoothOTAManager.this.mBluetoothOption.isPriorityCallbackOtaFinish()) {
                        BluetoothOTAManager.this.g();
                    } else {
                        BluetoothOTAManager.this.f22758U.removeMessages(BluetoothOTAManager.f22737D);
                        BluetoothOTAManager.this.f22758U.sendEmptyMessageDelayed(BluetoothOTAManager.f22737D, 500L);
                    }
                    BluetoothOTAManager.this.f22744G.rebootDevice(new IActionCallback<Boolean>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.12.1
                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onSuccess(Boolean bool) {
                            BluetoothOTAManager.this.o();
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onError(BaseError baseError) {
                        }
                    });
                    return;
                }
                if (num.intValue() == 128) {
                    BluetoothOTAManager.this.resetTotalTime();
                    BluetoothOTAManager.this.s();
                    TargetInfoResponse deviceInfo = BluetoothOTAManager.this.getDeviceInfo();
                    if (deviceInfo != null && deviceInfo.isSupportDoubleBackup()) {
                        z10 = true;
                    }
                    JL_Log.i(BluetoothOTAManager.this.TAG, "upgradeStep05", "download resource finish. isSupportDoubleBackup : " + z10);
                    if (z10) {
                        BluetoothOTAManager.this.v();
                        return;
                    } else {
                        BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                        bluetoothOTAManager.k(bluetoothOTAManager.getConnectedBtDevice());
                        return;
                    }
                }
                switch (num.intValue()) {
                    case 1:
                        baseErrorBuildError = OTAError.buildError(16389);
                        break;
                    case 2:
                        baseErrorBuildError = OTAError.buildError(16385, "Device return update failed.");
                        break;
                    case 3:
                        baseErrorBuildError = OTAError.buildError(16390);
                        break;
                    case 4:
                        baseErrorBuildError = OTAError.buildError(16387);
                        break;
                    case 5:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_UPGRADE_TYPE_NOT_MATCH);
                        break;
                    case 6:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_UPGRADE_DATA_LEN);
                        break;
                    case 7:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_UPGRADE_FLASH_READ);
                        break;
                    case 8:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_UPGRADE_CMD_TIMEOUT);
                        break;
                    case 9:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_UPGRADE_SAME_FILE);
                        break;
                    default:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_UPGRADE_UNKNOWN, num.intValue(), "Device returned to an unknown code : " + num);
                        break;
                }
                onError(baseErrorBuildError);
            }
        });
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void cancelOTA() {
        i();
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void errorEventCallback(BaseError baseError) {
        this.mBtEventCbHelper.onError(baseError);
        a("errorEventCallback", baseError);
    }

    public int getCommunicationMtu(BluetoothDevice bluetoothDevice) {
        return this.mDeviceStatusCache.getMaxCommunicationMtu(bluetoothDevice);
    }

    public TargetInfoResponse getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.mDeviceStatusCache.getDeviceInfo(bluetoothDevice);
    }

    public int getReceiveMtu(BluetoothDevice bluetoothDevice) {
        return this.mDeviceStatusCache.getMaxReceiveMtu(bluetoothDevice);
    }

    public long getTimeout_ms() {
        return this.f22752O;
    }

    public long getTotalTime() {
        return this.f22754Q;
    }

    public int getUpdateContentSize() {
        return this.f22755R;
    }

    public boolean isOTA() {
        return this.f22749L;
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
        super.onA2dpStatus(bluetoothDevice, i3);
        a(bluetoothDevice, 2, i3);
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothDiscovery, com.jieli.jl_bt_ota.impl.BluetoothBase
    public void onAdapterStatus(boolean z10, boolean z11) {
        super.onAdapterStatus(z10, z11);
        if (z10) {
            return;
        }
        a("onAdapterStatus", OTAError.buildError(4099));
        BluetoothDevice connectedBtDevice = getConnectedBtDevice();
        if (connectedBtDevice != null) {
            c(connectedBtDevice, 0);
        }
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase
    public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i10) {
        super.onBleDataBlockChanged(bluetoothDevice, i3, i10);
        JL_Log.i(this.TAG, "onBleDataBlockChanged", CommonUtil.formatString("device : %s, block : %d, status : %d", printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i3), Integer.valueOf(i10)));
        if (this.f22758U.hasMessages(f22742y)) {
            this.f22758U.removeMessages(f22742y);
            JL_Log.i(this.TAG, "onBleDataBlockChanged", "handleConnectedEvent >>>");
            b(bluetoothDevice, 0);
        }
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase, com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i3) {
        super.onBtDeviceConnection(bluetoothDevice, i3);
        JL_Log.i(this.TAG, "onBtDeviceConnection", "device : " + printBtDeviceInfo(bluetoothDevice) + ", " + StateCode.printConnectionState(i3));
        if (i3 != 3) {
            this.f22758U.removeMessages(f22738E);
        }
        if (i3 != 1) {
            if (BluetoothUtil.deviceEquals(bluetoothDevice, getConnectedBtDevice())) {
                setConnectedBtDevice(null);
            }
            c(bluetoothDevice, i3);
            return;
        }
        if (this.dataHandler == null) {
            this.dataHandler = IS_USE_MODIFY_DATA_HANDLER ? new DataHandlerModify(this) : new DataHandler(this);
        }
        if (checkDeviceIsCertify(bluetoothDevice)) {
            if (i(bluetoothDevice)) {
                l(bluetoothDevice);
                return;
            } else {
                b(bluetoothDevice, 1);
                return;
            }
        }
        this.f22746I.stopAuth(bluetoothDevice, false);
        if (this.f22746I.startAuth(bluetoothDevice)) {
            return;
        }
        a(bluetoothDevice, OTAError.buildError(20481));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006d  */
    /* JADX WARN: Code duplicated, block: B:19:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x007f, please report this as an issue */
    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase
    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        if (i3 != 3) {
            boolean zIsOTA = isOTA();
            boolean zIsWaitingForUpdate = this.f22745H.isWaitingForUpdate();
            JL_Log.i(this.TAG, "onConnection", CommonUtil.formatString("device : %s, status : %s, isOTA = %s, isWaitingForUpdate = %s", printBtDeviceInfo(bluetoothDevice), StateCode.printConnectionState(i3), Boolean.valueOf(zIsOTA), Boolean.valueOf(zIsWaitingForUpdate)));
            if (i3 == 0) {
                this.f22758U.removeMessages(f22734A);
                this.f22758U.removeMessages(f22739F);
                if (zIsOTA) {
                    if (zIsWaitingForUpdate) {
                        JL_Log.i(this.TAG, "onConnection", "device state = " + StateCode.printConnectionState(i3) + ", " + this.f22757T);
                        this.f22758U.removeMessages(f22735B);
                        this.f22758U.removeMessages(f22736C);
                        if (this.f22757T != null) {
                            JL_Log.i(this.TAG, "onConnection", "device communication channel is disconnect. ready reconnect task. ");
                            h();
                            return;
                        }
                    } else {
                        JL_Log.i(this.TAG, "onConnection", "ota failed.");
                        a("onConnection", OTAError.buildError(4114));
                    }
                }
            } else if (i3 == 1) {
                boolean zIsMandatoryUpgrade = this.mDeviceStatusCache.isMandatoryUpgrade(bluetoothDevice);
                JL_Log.w(this.TAG, "onConnection", CommonUtil.formatString("connect success, isMandatoryUpgrade = %s, isWaitingForUpdate = %s", Boolean.valueOf(zIsMandatoryUpgrade), Boolean.valueOf(zIsWaitingForUpdate)));
                if (zIsOTA && zIsWaitingForUpdate) {
                    q();
                    if (zIsMandatoryUpgrade) {
                        JL_Log.e(this.TAG, "onConnection", "Reconnect device successfully, continue ...");
                        a(bluetoothDevice, CropImageView.DEFAULT_ASPECT_RATIO);
                        v();
                    }
                }
            } else if (i3 == 2) {
                this.f22758U.removeMessages(f22734A);
                this.f22758U.removeMessages(f22739F);
                if (zIsOTA) {
                    if (zIsWaitingForUpdate) {
                        JL_Log.i(this.TAG, "onConnection", "device state = " + StateCode.printConnectionState(i3) + ", " + this.f22757T);
                        this.f22758U.removeMessages(f22735B);
                        this.f22758U.removeMessages(f22736C);
                        if (this.f22757T != null) {
                            JL_Log.i(this.TAG, "onConnection", "device communication channel is disconnect. ready reconnect task. ");
                            h();
                            return;
                        }
                    } else {
                        JL_Log.i(this.TAG, "onConnection", "ota failed.");
                        a("onConnection", OTAError.buildError(4114));
                    }
                }
            }
        }
        super.onConnection(bluetoothDevice, i3);
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
        super.onHfpStatus(bluetoothDevice, i3);
        a(bluetoothDevice, 1, i3);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i10) {
        if (bluetoothGatt == null) {
            return;
        }
        int i11 = i10 == 0 ? i3 - 3 : 20;
        JL_Log.e(this.TAG, "onMtuChanged", "bleMtu : " + i11);
        onBleDataBlockChanged(bluetoothGatt.getDevice(), i11, i10);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void onReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bluetoothDevice == null || bArr == null) {
            return;
        }
        JL_Log.d(this.TAG, "onReceiveDeviceData", "device : " + printBtDeviceInfo(bluetoothDevice) + ", recv data : " + CHexConver.byte2HexStr(bArr));
        if (!checkDeviceIsCertify(bluetoothDevice)) {
            JL_Log.i(this.TAG, "onReceiveDeviceData", "handleAuthData ");
            this.f22746I.handleAuthData(bluetoothDevice, bArr);
        } else {
            if (this.dataHandler == null) {
                JL_Log.i(this.TAG, "onReceiveDeviceData", "No data processor.");
                return;
            }
            DataInfo recvData = new DataInfo().setType(1).setDevice(bluetoothDevice).setRecvData(bArr);
            this.dataHandler.addRecvData(recvData);
            JL_Log.d(this.TAG, "onReceiveDeviceData", "addRecvData : " + recvData);
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void queryMandatoryUpdate(final IActionCallback<TargetInfoResponse> iActionCallback) {
        final BluetoothDevice connectedBtDevice = getConnectedBtDevice();
        if (connectedBtDevice == null) {
            JL_Log.w(this.TAG, "queryMandatoryUpdate", "Bluetooth device is disconnected.");
            if (iActionCallback != null) {
                iActionCallback.onError(OTAError.buildError(4114));
                return;
            }
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(connectedBtDevice);
        JL_Log.i(this.TAG, "queryMandatoryUpdate", "cache deviceInfo : " + deviceInfo);
        if (deviceInfo == null) {
            this.f22744G.getDeviceInfo(new IActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.2
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    IActionCallback iActionCallback2 = iActionCallback;
                    if (iActionCallback2 != null) {
                        iActionCallback2.onError(baseError);
                    }
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(TargetInfoResponse targetInfoResponse) {
                    BluetoothOTAManager.this.mDeviceStatusCache.updateDeviceTargetInfo(connectedBtDevice, targetInfoResponse);
                    BluetoothOTAManager.this.queryMandatoryUpdate(iActionCallback);
                }
            });
            return;
        }
        if (deviceInfo.isMandatoryUpgrade() || deviceInfo.getRequestOtaFlag() == 1) {
            if (iActionCallback != null) {
                iActionCallback.onSuccess(deviceInfo);
            }
            this.mBtEventCbHelper.onMandatoryUpgrade(connectedBtDevice);
        } else if (iActionCallback != null) {
            iActionCallback.onError(OTAError.buildError(0, "Device is connected."));
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void receiveDataFromDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ArrayList<BasePacket> arrayListFindPacketData = ParseHelper.findPacketData(bluetoothDevice, getReceiveMtu(bluetoothDevice), bArr);
        if (arrayListFindPacketData == null || arrayListFindPacketData.isEmpty()) {
            JL_Log.w(this.TAG, "receiveDataFromDevice", "No ota command found.");
            return;
        }
        int size = arrayListFindPacketData.size();
        int i3 = 0;
        while (i3 < size) {
            BasePacket basePacket = arrayListFindPacketData.get(i3);
            i3++;
            BasePacket basePacket2 = basePacket;
            CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(basePacket2, getCacheCommand(bluetoothDevice, basePacket2));
            if (commandBaseConvert2Command == null) {
                JL_Log.w(this.TAG, "receiveDataFromDevice", "Failed to parse command");
            } else {
                JL_Log.d(this.TAG, "receiveDataFromDevice", "" + commandBaseConvert2Command);
                if (basePacket2.getType() == 1) {
                    onReceiveCommand(bluetoothDevice, commandBaseConvert2Command);
                    a(bluetoothDevice, commandBaseConvert2Command, basePacket2.getHasResponse() == 1);
                } else {
                    a(bluetoothDevice, commandBaseConvert2Command);
                }
            }
        }
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBreProfiles, com.jieli.jl_bt_ota.impl.BluetoothDiscovery, com.jieli.jl_bt_ota.impl.BluetoothBase, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        super.release();
        cancelOTA();
        r();
        this.f22745H.release();
        ExecutorService executorService = this.f22748K;
        if (executorService != null && !executorService.isShutdown()) {
            this.f22748K.shutdownNow();
            this.f22748K = null;
        }
        this.f22746I.removeListener(this.V);
        this.f22746I.destroy();
        this.f22747J.release();
        this.f22758U.removeCallbacksAndMessages(null);
        p();
    }

    public void resetTotalTime() {
        this.f22754Q = 0L;
    }

    @Override // com.jieli.jl_bt_ota.impl.RcspAuth.IRcspAuthOp
    public boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return sendDataToDevice(bluetoothDevice, bArr);
    }

    public void setReconnectAddress(String str) {
        if (this.f22745H.isWaitingForUpdate() && BluetoothAdapter.checkBluetoothAddress(str)) {
            this.f22745H.setReconnectAddress(str);
        }
    }

    public void setTimeout_ms(long j) {
        this.f22752O = j;
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void startOTA(IUpgradeCallback iUpgradeCallback) {
        BluetoothDevice connectedBtDevice = getConnectedBtDevice();
        if (connectedBtDevice == null) {
            JL_Log.w(this.TAG, "startOTA", "Bluetooth device is disconnected.");
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onError(OTAError.buildError(4114));
                return;
            }
            return;
        }
        if (isOTA()) {
            JL_Log.w(this.TAG, "startOTA", "OTA in progress.");
            if (iUpgradeCallback != null) {
                iUpgradeCallback.onError(OTAError.buildError(ErrorCode.SUB_ERR_OTA_IN_HANDLE));
                return;
            }
            return;
        }
        if (!getBluetoothOption().isUseAuthDevice()) {
            this.mDeviceStatusCache.updateDeviceIsAuth(connectedBtDevice, true);
        }
        c(true);
        this.f22747J.setUpgradeCallback(iUpgradeCallback);
        if (FileUtil.checkFileExist(getBluetoothOption().getFirmwareFilePath())) {
            a(connectedBtDevice, getBluetoothOption().getFirmwareFilePath());
            return;
        }
        if (getBluetoothOption().getFirmwareFileData() == null || getBluetoothOption().getFirmwareFileData().length <= 0) {
            a("startOTA", OTAError.buildError(ErrorCode.SUB_ERR_DATA_NOT_FOUND));
            return;
        }
        this.f22750M = getBluetoothOption().getFirmwareFileData();
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("data size = ");
        sb2.append(this.f22750M == null ? 0 : this.f22750M.length);
        JL_Log.d(str, "startOTA", sb2.toString());
        f();
        m(connectedBtDevice);
    }

    private boolean j() {
        return getConnectedBtDevice() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.f22747J.setUpgradeCallback(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        if (this.f22758U.hasMessages(f22742y)) {
            JL_Log.w(this.TAG, "startChangeMtu", "Adjusting the MTU for BLE");
            return;
        }
        boolean zD = (!this.mBluetoothOption.isNeedChangeMtu() || this.mBluetoothOption.getMtu() <= 20) ? false : d(bluetoothDevice, this.mBluetoothOption.getMtu());
        JL_Log.d(this.TAG, "startChangeMtu", "requestBleMtu : " + zD);
        if (!zD) {
            b(bluetoothDevice, 0);
        } else {
            Handler handler = this.f22758U;
            handler.sendMessageDelayed(handler.obtainMessage(f22742y, bluetoothDevice), w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.f22747J.setUpgradeCallback(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        a("startReadFileThread", OTAError.buildError(ErrorCode.SUB_ERR_FILE_NOT_FOUND));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.f22758U.hasMessages(f22737D)) {
            this.f22758U.removeMessages(f22737D);
            this.f22758U.sendEmptyMessage(f22737D);
        }
    }

    private void p() {
        JL_Log.w(this.TAG, "releaseDataHandler", "---->");
        if (this.dataHandler != null) {
            this.dataHandler.release();
            this.dataHandler = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.f22745H.isWaitingForUpdate()) {
            this.f22745H.setReConnectDevMsg(null);
            this.f22745H.stopReconnectTask();
        }
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public TargetInfoResponse getDeviceInfo() {
        return getDeviceInfo(getConnectedBtDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z10) {
        this.f22749L = z10;
    }

    @SuppressLint({"MissingPermission"})
    private boolean d(BluetoothDevice bluetoothDevice, int i3) {
        if (!CommonUtil.checkHasConnectPermission(this.context)) {
            JL_Log.e(this.TAG, "requestBleMtu", "Missing connect permission");
            return false;
        }
        BluetoothGatt connectedBluetoothGatt = getConnectedBluetoothGatt();
        if (connectedBluetoothGatt != null && BluetoothUtil.deviceEquals(connectedBluetoothGatt.getDevice(), bluetoothDevice)) {
            JL_Log.e(this.TAG, "requestBleMtu", "requestMtu is started.");
            if (connectedBluetoothGatt.requestMtu(i3 + 3)) {
                return true;
            }
            JL_Log.e(this.TAG, "requestBleMtu", "requestMtu failed. callback old mtu.");
            onBleDataBlockChanged(bluetoothDevice, 20, 4115);
            return false;
        }
        JL_Log.e(this.TAG, "requestBleMtu", "Device is disconnected.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i(BluetoothDevice bluetoothDevice) {
        return isConnectedDevice(bluetoothDevice) && this.mBluetoothOption.getPriority() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(BluetoothDevice bluetoothDevice) {
        boolean zRemoveBond = BluetoothUtil.removeBond(this.context, bluetoothDevice);
        JL_Log.i(this.TAG, "startUpgradeReConnect", "removeBond >>> " + zRemoveBond);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void k(final BluetoothDevice bluetoothDevice) {
        if (b("readyToReconnectDevice")) {
            return;
        }
        int iF = f(bluetoothDevice);
        String strA = a(bluetoothDevice, iF);
        boolean z10 = IS_SUPPORT_NEW_RECONNECT_WAY;
        ReConnectDevMsg reConnectDevMsg = new ReConnectDevMsg(iF, strA);
        this.f22745H.setReConnectDevMsg(reConnectDevMsg);
        JL_Log.d(this.TAG, "readyToReconnectDevice", "flag = " + (z10 ? 1 : 0) + ", " + reConnectDevMsg);
        a(new ReconnectParam(bluetoothDevice.getAddress(), iF, strA));
        this.f22758U.removeMessages(f22736C);
        this.f22758U.sendEmptyMessageDelayed(f22736C, f22740u);
        this.f22744G.changeCommunicationWay(iF, z10 ? 1 : 0, new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.9
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.a("readyToReconnectDevice", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Integer num) {
                BluetoothOTAManager.this.f22758U.removeMessages(BluetoothOTAManager.f22736C);
                if (BluetoothOTAManager.this.f22745H.isWaitingForUpdate()) {
                    BluetoothOTAManager.this.f22745H.setReconnectUseADV(num.intValue() == 1);
                }
                if (BluetoothOTAManager.this.f22757T != null) {
                    BluetoothOTAManager.this.f22757T.setFlag(num.intValue());
                    BluetoothOTAManager bluetoothOTAManager = BluetoothOTAManager.this;
                    bluetoothOTAManager.a(bluetoothDevice, bluetoothOTAManager.f22757T);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(final BluetoothDevice bluetoothDevice) {
        if (b("upgradePrepare")) {
            return;
        }
        if (getDeviceInfo(bluetoothDevice) == null) {
            this.f22744G.getDeviceInfo(new IActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.5
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.a("upgradePrepare", baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(TargetInfoResponse targetInfoResponse) {
                    BluetoothOTAManager.this.mDeviceStatusCache.updateDeviceTargetInfo(bluetoothDevice, targetInfoResponse);
                    BluetoothOTAManager.this.n(bluetoothDevice);
                }
            });
        } else {
            n(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(final BluetoothDevice bluetoothDevice) {
        if (b("upgradeStep01")) {
            return;
        }
        this.f22744G.readUpgradeFileFlag(new IActionCallback<FileOffset>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.6
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.a("upgradeStep01", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(FileOffset fileOffset) {
                JL_Log.i(BluetoothOTAManager.this.TAG, CommonUtil.formatString("Step01.获取升级文件信息的偏移地址, %s", fileOffset));
                BluetoothOTAManager.this.a(bluetoothDevice, CropImageView.DEFAULT_ASPECT_RATIO);
                BluetoothOTAManager.this.b(bluetoothDevice, fileOffset.getOffset(), fileOffset.getLen());
            }
        });
    }

    private void b(int i3, int i10, IActionCallback<byte[]> iActionCallback) {
        ExecutorService executorService;
        if (i3 >= 0 && i10 >= 0) {
            if (this.f22750M != null && this.f22750M.length > 0) {
                byte[] bArr = new byte[i10];
                if (i3 + i10 > this.f22750M.length) {
                    if (iActionCallback != null) {
                        iActionCallback.onError(OTAError.buildError(16388, CommonUtil.formatString("readBlockData :: Can not read file data by Buffer. offset = %d, len = %d, file data length = %d.", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(this.f22750M.length))));
                        return;
                    }
                    return;
                } else {
                    System.arraycopy(this.f22750M, i3, bArr, 0, i10);
                    if (iActionCallback != null) {
                        iActionCallback.onSuccess(bArr);
                        return;
                    }
                    return;
                }
            }
            if (this.f22751N != null && (executorService = this.f22748K) != null && !executorService.isShutdown()) {
                this.f22748K.execute(new c(this, i10, i3, iActionCallback));
                return;
            }
        }
        if (iActionCallback != null) {
            iActionCallback.onError(OTAError.buildError(4097, CommonUtil.formatString("readBlockData :: Can not read file data. offset = %d, len = %d.", Integer.valueOf(i3), Integer.valueOf(i10))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(BluetoothDevice bluetoothDevice, int i3) {
        JL_Log.i(this.TAG, "notifyConnectionStatus", "device : " + printBtDeviceInfo(bluetoothDevice) + ", status : " + StateCode.printConnectionState(i3));
        if (i3 != 3) {
            if (i3 == 1 || i3 == 4) {
                JL_Log.i(this.TAG, "notifyConnectionStatus", "handle connected event.");
            } else if (i3 == 2 || i3 == 0) {
                JL_Log.w(this.TAG, "notifyConnectionStatus", "handle disconnect event.");
                p();
                u();
                this.mDeviceStatusCache.removeDeviceStatus(bluetoothDevice);
                o();
            }
        }
        onConnection(bluetoothDevice, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        JL_Log.w(this.TAG, "callbackCancelOTA : ");
        r();
        this.f22747J.onCancelOTA();
        this.f22758U.postDelayed(new b(this, 0), 100L);
    }

    private int f(BluetoothDevice bluetoothDevice) {
        int priority = this.mBluetoothOption.getPriority();
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null && !deviceInfo.isSupportDoubleBackup()) {
            int singleBackupOtaWay = deviceInfo.getSingleBackupOtaWay();
            if (singleBackupOtaWay == 1) {
                return 0;
            }
            if (singleBackupOtaWay == 2) {
                return 1;
            }
            if (deviceInfo.getSdkType() >= 2) {
                return 0;
            }
        }
        return priority;
    }

    @SuppressLint({"MissingPermission"})
    private void g(final BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.TAG, "getDeviceInfoWithConnection", "---->");
        this.f22744G.getDeviceInfo(new IActionCallback<TargetInfoResponse>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.4
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.a(bluetoothDevice, baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(TargetInfoResponse targetInfoResponse) {
                BluetoothOTAManager.this.mDeviceStatusCache.updateDeviceTargetInfo(bluetoothDevice, targetInfoResponse);
                if (targetInfoResponse.isSupportMD5()) {
                    BluetoothOTAManager.this.f22744G.getMD5(new IActionCallback<String>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.4.1
                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onError(BaseError baseError) {
                            JL_Log.i(BluetoothOTAManager.this.TAG, "getDeviceInfoWithConnection#getDevMD5", "onError, " + baseError);
                        }

                        @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                        public void onSuccess(String str) {
                            JL_Log.i(BluetoothOTAManager.this.TAG, "getDeviceInfoWithConnection#getDevMD5", "onSuccess, MD5 : " + str);
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            BluetoothOTAManager.this.mDeviceStatusCache.updateDeviceMD5(bluetoothDevice, str);
                        }
                    });
                }
                if (targetInfoResponse.isMandatoryUpgrade()) {
                    JL_Log.w(BluetoothOTAManager.this.TAG, "getDeviceInfoWithConnection", "sdkType : " + targetInfoResponse.getSdkType());
                    BluetoothOTAManager.this.d(bluetoothDevice);
                    if (targetInfoResponse.getSdkType() >= 2) {
                        BluetoothGatt connectedBluetoothGatt = BluetoothOTAManager.this.getConnectedBluetoothGatt();
                        if (CommonUtil.checkHasConnectPermission(BluetoothOTAManager.this.context) && connectedBluetoothGatt != null) {
                            boolean zRequestConnectionPriority = connectedBluetoothGatt.requestConnectionPriority(1);
                            JL_Log.w(BluetoothOTAManager.this.TAG, "getDeviceInfoWithConnection", "requestConnectionPriority :: ret : " + zRequestConnectionPriority);
                        }
                    }
                } else {
                    BluetoothOTAManager.this.q();
                    if (BluetoothOTAManager.this.isOTA()) {
                        JL_Log.d(BluetoothOTAManager.this.TAG, "getDeviceInfoWithConnection", "The device is functioning properly. However, the cache status is currently being upgraded, so the upgrade call is complete.");
                        BluetoothOTAManager.this.g();
                    }
                }
                BluetoothOTAManager.this.c(bluetoothDevice);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(BluetoothDevice bluetoothDevice) {
        boolean zIsWaitingForUpdate = this.f22745H.isWaitingForUpdate();
        JL_Log.i(this.TAG, "handleBrEdrDisconnect", "isWaitingForUpdate : " + zIsWaitingForUpdate);
        if (zIsWaitingForUpdate) {
            this.f22758U.removeMessages(f22735B);
            if (isConnectedDevice(bluetoothDevice)) {
                this.f22758U.removeMessages(f22739F);
                Handler handler = this.f22758U;
                handler.sendMessageDelayed(handler.obtainMessage(f22739F, bluetoothDevice), f22740u);
                disconnectBluetoothDevice(bluetoothDevice);
                return;
            }
            h();
        }
    }

    private void i() {
        if (b("exitUpdateMode")) {
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo();
        if (deviceInfo == null || !deviceInfo.isSupportDoubleBackup()) {
            JL_Log.i(this.TAG, "exitUpdateMode", CommonUtil.formatString("device[%s] is single flash ota, so ota progress cannot be interrupted.", getConnectedBtDevice()));
        } else {
            c(false);
            this.f22744G.exitUpdateMode(new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.13
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.c(true);
                    BluetoothOTAManager.this.a("exitUpdateMode", baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(Integer num) {
                    JL_Log.d(BluetoothOTAManager.this.TAG, "exitUpdateMode", "onSuccess >>> " + num);
                    if (num.intValue() == 0) {
                        BluetoothOTAManager.this.e();
                        return;
                    }
                    onError(OTAError.buildError(16385, num.intValue(), "Device return a bad code : " + num));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        JL_Log.i(this.TAG, "callbackStopOTA : ");
        r();
        this.f22747J.onStopOTA();
        this.f22758U.postDelayed(new b(this, 1), 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(BluetoothDevice bluetoothDevice) {
        if (b("checkUpgradeEnvironment")) {
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        JL_Log.d(this.TAG, "checkUpgradeEnvironment", CommonUtil.formatString("device : %s, deviceInfo ：%s", printBtDeviceInfo(bluetoothDevice), deviceInfo));
        if (deviceInfo == null) {
            a("checkUpgradeEnvironment", OTAError.buildError(4114));
            return;
        }
        if (deviceInfo.isSupportDoubleBackup()) {
            q();
            v();
        } else if (deviceInfo.isNeedBootLoader()) {
            d(bluetoothDevice);
            t();
        } else if (deviceInfo.isMandatoryUpgrade()) {
            v();
        } else {
            k(bluetoothDevice);
        }
    }

    private void f() {
        JL_Log.i(this.TAG, "callbackStartOTA : ");
        resetTotalTime();
        this.f22747J.onStartOTA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.f22747J.setUpgradeCallback(null);
    }

    private void d(boolean z10) {
        if (this.f22753P > 0) {
            this.f22754Q = CommonUtil.getCurrentTime() - this.f22753P;
            if (z10) {
                this.f22753P = 0L;
            }
        }
    }

    private void h() {
        this.f22758U.removeMessages(f22743z);
        this.f22758U.sendEmptyMessageDelayed(f22743z, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ReconnectParam reconnectParam) {
        this.f22757T = reconnectParam;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(BluetoothDevice bluetoothDevice) {
        c(bluetoothDevice, 1);
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null || isOTA()) {
            return;
        }
        if (deviceInfo.isMandatoryUpgrade() || deviceInfo.getRequestOtaFlag() == 1) {
            this.mBtEventCbHelper.onMandatoryUpgrade(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final int i3, final int i10, final IActionCallback iActionCallback) {
        try {
            byte[] bArr = new byte[i3];
            this.f22751N.seek(i10);
            final int i11 = this.f22751N.read(bArr);
            try {
                if (i11 != i3) {
                    final long length = this.f22751N.length();
                    this.f22758U.post(new Runnable() { // from class: com.jieli.jl_bt_ota.impl.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            BluetoothOTAManager.a(iActionCallback, i10, i3, i11, length);
                        }
                    });
                    return;
                }
                this.f22758U.post(new h(iActionCallback, bArr, i11, 5));
                return;
            } catch (IOException e10) {
                e = e10;
            }
        } catch (IOException e11) {
            e = e11;
        }
        IOException iOException = e;
        iOException.printStackTrace();
        this.f22758U.post(new A0.a(28, iActionCallback, iOException));
    }

    private float b(int i3) {
        int i10 = this.f22755R;
        if (i10 <= 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f10 = (i3 * 100.0f) / i10;
        if (f10 >= 100.0f) {
            return 99.9f;
        }
        return f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(BluetoothDevice bluetoothDevice) {
        if (this.mDeviceStatusCache.getMaxCommunicationMtu(bluetoothDevice) < 530) {
            this.mDeviceStatusCache.updateDeviceMaxCommunicationMtu(bluetoothDevice, 530);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice == null) {
            JL_Log.e(this.TAG, "handleConnectedEvent", "device is null.");
            return;
        }
        JL_Log.d(this.TAG, "handleConnectedEvent", CommonUtil.formatString("device : %s, way = %d", printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i3)));
        if (i3 == 0) {
            this.f22758U.removeMessages(f22742y);
        }
        setConnectedBtDevice(bluetoothDevice);
        g(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, boolean z10) {
        if (b("callbackReconnectEvent")) {
            return;
        }
        JL_Log.i(this.TAG, "callbackReconnectEvent : " + str + ", " + z10);
        this.f22747J.onNeedReconnect(str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(IActionCallback iActionCallback, int i3, int i10, int i11, long j) {
        if (iActionCallback != null) {
            iActionCallback.onError(OTAError.buildError(16388, CommonUtil.formatString("readBlockData :: Can not read file data by RandomAccessFile. offset = %d, len = %d, read data size = %d, file data length = %d.", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11), Long.valueOf(j))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final BluetoothDevice bluetoothDevice, int i3, int i10) {
        if (b("upgradeStep02")) {
            return;
        }
        if (i10 < 0 || i3 < 0) {
            a("upgradeStep02", OTAError.buildError(4097, CommonUtil.formatString("upgradeStep02: offset = %d, len = %d", Integer.valueOf(i3), Integer.valueOf(i10))));
        } else if (i3 == 0 && i10 == 0) {
            a(bluetoothDevice, new byte[]{CHexConver.intToByte(this.mBluetoothOption.getPriority())});
        } else {
            b(i3, i10, new IActionCallback<byte[]>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.7
                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onError(BaseError baseError) {
                    BluetoothOTAManager.this.a("upgradeStep02", baseError);
                }

                @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                public void onSuccess(byte[] bArr) {
                    BluetoothOTAManager.this.a(bluetoothDevice, bArr);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(IActionCallback iActionCallback, byte[] bArr, int i3) {
        if (iActionCallback != null) {
            iActionCallback.onSuccess(Arrays.copyOfRange(bArr, 0, i3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(IActionCallback iActionCallback, IOException iOException) {
        if (iActionCallback != null) {
            iActionCallback.onError(OTAError.buildError(ErrorCode.SUB_ERR_IO_EXCEPTION, "readBlockData :: failed. " + iOException.getMessage()));
        }
    }

    private void a(final BluetoothDevice bluetoothDevice, String str) {
        if (!j()) {
            a("startReadFileThread", OTAError.buildError(4114));
            return;
        }
        f();
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            ExecutorService executorService = this.f22748K;
            if (executorService == null || executorService.isShutdown()) {
                this.f22748K = Executors.newSingleThreadExecutor();
            }
            if (file.length() <= FILE_CACHE_DATA_LIMIT) {
                this.f22748K.execute(new ReadFileThread(str, new IActionCallback<byte[]>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.3
                    @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                    public void onError(BaseError baseError) {
                        BluetoothOTAManager.this.a("ReadFileThread", baseError);
                    }

                    @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                    public void onSuccess(byte[] bArr) {
                        String str2 = BluetoothOTAManager.this.TAG;
                        StringBuilder sb2 = new StringBuilder("onSuccess, length = ");
                        sb2.append(bArr == null ? 0 : bArr.length);
                        JL_Log.i(str2, "ReadFileThread", sb2.toString());
                        BluetoothOTAManager.this.f22750M = bArr;
                        BluetoothOTAManager.this.m(bluetoothDevice);
                    }
                }));
                return;
            } else {
                this.f22748K.execute(new d(this, file, bluetoothDevice));
                return;
            }
        }
        a("startReadFileThread", OTAError.buildError(ErrorCode.SUB_ERR_FILE_NOT_FOUND));
    }

    private boolean b(String str) {
        if (isOTA()) {
            return false;
        }
        JL_Log.w(this.TAG, str, "OTA process has exited.");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(File file, BluetoothDevice bluetoothDevice) {
        try {
            this.f22751N = new RandomAccessFile(file, "r");
            m(bluetoothDevice);
        } catch (Exception e10) {
            e10.printStackTrace();
            this.f22758U.post(new b(this, 3));
        }
    }

    private String a(BluetoothDevice bluetoothDevice, int i3) {
        String address = bluetoothDevice.getAddress();
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null && !deviceInfo.isSupportDoubleBackup()) {
            String edrAddr = i3 == 1 ? deviceInfo.getEdrAddr() : deviceInfo.getBleAddr();
            if (BluetoothAdapter.checkBluetoothAddress(edrAddr) && !edrAddr.equals(address)) {
                return edrAddr;
            }
        }
        return address;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, ReconnectParam reconnectParam) {
        JL_Log.d(this.TAG, "startUpgradeReConnect", CommonUtil.formatString("device : %s, ReconnectParam = %s", printBtDeviceInfo(bluetoothDevice), reconnectParam));
        if (bluetoothDevice == null || reconnectParam == null) {
            return;
        }
        boolean zIsConnectedDevice = isConnectedDevice(bluetoothDevice);
        JL_Log.i(this.TAG, "startUpgradeReConnect", "isConnectedDevice = " + zIsConnectedDevice);
        if (!zIsConnectedDevice) {
            h();
            return;
        }
        boolean zI = i(bluetoothDevice);
        JL_Log.i(this.TAG, "startUpgradeReConnect", "isBLEConnected = " + zI);
        if (zI) {
            JL_Log.d(this.TAG, "startUpgradeReConnect", "Waiting for ble disconnect... ");
            h();
            return;
        }
        boolean z10 = isConnectedByProfile(bluetoothDevice) == 2;
        JL_Log.d(this.TAG, "startUpgradeReConnect", "isEDRConnected : " + z10);
        if (!z10) {
            JL_Log.d(this.TAG, "startUpgradeReConnect", "handleBrEdrDisconnect >>> ");
            h(bluetoothDevice);
            return;
        }
        this.f22758U.removeMessages(f22735B);
        Handler handler = this.f22758U;
        handler.sendMessageDelayed(handler.obtainMessage(f22735B, bluetoothDevice), w);
        boolean zDisconnectByProfiles = disconnectByProfiles(bluetoothDevice);
        JL_Log.i(this.TAG, "startUpgradeReConnect", "disconnectEdrRet : " + zDisconnectByProfiles);
        if (zDisconnectByProfiles) {
            return;
        }
        JL_Log.i(this.TAG, "startUpgradeReConnect", "disconnect edr failed.");
        this.f22758U.removeMessages(f22735B);
        this.f22758U.postDelayed(new A0.a(29, this, bluetoothDevice), 300L);
        h(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, float f10) {
        if (b("callbackProgress")) {
            return;
        }
        TargetInfoResponse deviceInfo = getDeviceInfo(bluetoothDevice);
        a((deviceInfo == null || deviceInfo.isNeedBootLoader()) ? 0 : 1, f10);
    }

    private void a(int i3, float f10) {
        if (b("callbackProgress")) {
            return;
        }
        JL_Log.d(this.TAG, "callbackProgress : type = " + i3 + ", progress = " + f10);
        d(false);
        this.f22747J.onProgress(i3, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, BaseError baseError) {
        if (b("callbackError") || baseError == null) {
            return;
        }
        JL_Log.e(this.TAG, "callbackError", CommonUtil.formatString("%s ----> %s", str, baseError));
        r();
        this.f22747J.onError(baseError);
        this.f22758U.postDelayed(new b(this, 2), 100L);
    }

    private void a(BluetoothDevice bluetoothDevice, int i3, int i10) {
        if (bluetoothDevice == null || i10 != 0) {
            return;
        }
        boolean z10 = true;
        if (i3 != 1 ? !(i3 != 2 || isConnectedByHfp(bluetoothDevice) == 0) : isConnectedByA2dp(bluetoothDevice) != 0) {
            z10 = false;
        }
        boolean zHasMessages = this.f22758U.hasMessages(f22735B);
        JL_Log.d(this.TAG, "handleBrEdrProfileStatus", "isBrEdrDisconnect : " + z10 + ", isWaitingEdrDisconnectTask : " + zHasMessages);
        if (z10 && zHasMessages) {
            h(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final BluetoothDevice bluetoothDevice, byte[] bArr) {
        this.f22744G.inquiryDeviceCanOTA(bArr, new IActionCallback<Integer>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.8
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.a("upgradeStep02", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(Integer num) {
                BaseError baseErrorBuildError;
                JL_Log.i(BluetoothOTAManager.this.TAG, CommonUtil.formatString("Step2.发送升级文件校验信息，确认是否可以升级, 结果: %d", num));
                if (num.intValue() == 0) {
                    BluetoothOTAManager.this.e(bluetoothDevice);
                    return;
                }
                switch (num.intValue()) {
                    case 1:
                        baseErrorBuildError = OTAError.buildError(16386);
                        break;
                    case 2:
                        baseErrorBuildError = OTAError.buildError(16387, "Command E2, result = " + num);
                        break;
                    case 3:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_UPGRADE_FILE_VERSION_SAME);
                        break;
                    case 4:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_TWS_NOT_CONNECT);
                        break;
                    case 5:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_HEADSET_NOT_IN_CHARGING_BIN);
                        break;
                    case 6:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_OTA_IN_PROGRESS);
                        break;
                    case 7:
                        baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_DEVICE_IN_DOUBLE_CONNECTION);
                        break;
                    default:
                        baseErrorBuildError = OTAError.buildError(16385, num.intValue(), "upgradeStep2 :: Unknown error : " + num);
                        break;
                }
                onError(baseErrorBuildError);
            }
        });
    }

    private void a(final FirmwareUpdateBlockCmd firmwareUpdateBlockCmd, final int i3, final int i10) {
        if (b("upgradeStep04")) {
            return;
        }
        u();
        if (i3 == 0 && i10 == 0) {
            JL_Log.i(this.TAG, "upgradeStep04", "read data over.");
            firmwareUpdateBlockCmd.setParam(null);
            firmwareUpdateBlockCmd.setStatus(0);
            sendCommandResponse(firmwareUpdateBlockCmd);
            w();
            return;
        }
        b(i3, i10, new IActionCallback<byte[]>() { // from class: com.jieli.jl_bt_ota.impl.BluetoothOTAManager.11
            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onError(BaseError baseError) {
                BluetoothOTAManager.this.a("upgradeStep04", baseError);
            }

            @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
            public void onSuccess(byte[] bArr) {
                JL_Log.i(BluetoothOTAManager.this.TAG, "upgradeStep04", "read data, offset = " + i3 + ", length = " + i10 + ", data len = " + bArr.length);
                if (bArr.length > 0) {
                    firmwareUpdateBlockCmd.setParam(new FirmwareUpdateBlockResponseParam(bArr));
                    firmwareUpdateBlockCmd.setStatus(0);
                    BluetoothOTAManager.this.sendCommandResponse(firmwareUpdateBlockCmd);
                    BluetoothOTAManager.this.t();
                    return;
                }
                BluetoothOTAManager.this.a("upgradeStep04", OTAError.buildError(16388, "offset = " + i3 + ", length = " + i10));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, BaseError baseError) {
        c(bluetoothDevice, 2);
        a("callbackConnectFailed", baseError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(BluetoothDevice bluetoothDevice, CommandBase commandBase, boolean z10) {
        int id2 = commandBase.getId();
        if (id2 == 194) {
            boolean zIsOTA = isOTA();
            boolean zHasMessages = this.f22758U.hasMessages(f22734A);
            JL_Log.d(this.TAG, "Receive Command", "0xC2 : isOTA = " + zIsOTA + ", hasStopAdvNotify = " + zHasMessages);
            if (!zIsOTA || zHasMessages) {
                return;
            }
            this.f22758U.sendEmptyMessageDelayed(f22734A, 3000L);
            this.f22744G.stopADVInfo(null);
            return;
        }
        if (id2 == 209) {
            SettingsMtuCmd settingsMtuCmd = (SettingsMtuCmd) commandBase;
            SettingsMtuParam settingsMtuParam = (SettingsMtuParam) settingsMtuCmd.getParam();
            if (settingsMtuParam == null) {
                JL_Log.d(this.TAG, "Receive Command", "0xD1 : command is error.");
                if (z10) {
                    settingsMtuCmd.setStatus(1);
                    sendCommandResponse(settingsMtuCmd);
                    return;
                }
                return;
            }
            int mtu = settingsMtuParam.getMtu();
            int maxCommunicationMtu = this.mDeviceStatusCache.getMaxCommunicationMtu(bluetoothDevice);
            if (mtu >= 530) {
                this.mDeviceStatusCache.updateDeviceMaxCommunicationMtu(bluetoothDevice, mtu);
            } else {
                mtu = maxCommunicationMtu;
            }
            if (z10) {
                settingsMtuParam.setMtu(mtu);
                settingsMtuCmd.setStatus(0);
                sendCommandResponse(settingsMtuCmd);
                return;
            }
            return;
        }
        if (id2 != 232) {
            if (id2 == 228) {
                ExitUpdateModeCmd exitUpdateModeCmd = (ExitUpdateModeCmd) commandBase;
                boolean zIsOTA2 = isOTA();
                if (zIsOTA2) {
                    e();
                }
                exitUpdateModeCmd.setResponse(new ExitUpdateModeResponse(!zIsOTA2 ? 1 : 0));
                exitUpdateModeCmd.setStatus(0);
                sendCommandResponse(exitUpdateModeCmd);
                return;
            }
            if (id2 != 229) {
                return;
            }
            u();
            FirmwareUpdateBlockCmd firmwareUpdateBlockCmd = (FirmwareUpdateBlockCmd) commandBase;
            if (b("Receive E5 command")) {
                firmwareUpdateBlockCmd.setParam(null);
                firmwareUpdateBlockCmd.setStatus(1);
                sendCommandResponse(firmwareUpdateBlockCmd);
                return;
            }
            FirmwareUpdateBlockParam firmwareUpdateBlockParam = (FirmwareUpdateBlockParam) firmwareUpdateBlockCmd.getParam();
            if (firmwareUpdateBlockParam == null) {
                JL_Log.d(this.TAG, "Receive Command", "0xE5 : command is error.");
                firmwareUpdateBlockCmd.setStatus(1);
                sendCommandResponse(firmwareUpdateBlockCmd);
                a("Receive E5 command", OTAError.buildError(12293, "E5 command"));
                return;
            }
            int nextUpdateBlockOffsetAddr = firmwareUpdateBlockParam.getNextUpdateBlockOffsetAddr();
            int nextUpdateBlockLen = firmwareUpdateBlockParam.getNextUpdateBlockLen();
            if (this.f22755R > 0) {
                int i3 = this.f22756S + nextUpdateBlockLen;
                this.f22756S = i3;
                a(bluetoothDevice, b(i3));
            }
            a(firmwareUpdateBlockCmd, nextUpdateBlockOffsetAddr, nextUpdateBlockLen);
            return;
        }
        NotifyUpdateContentSizeCmd notifyUpdateContentSizeCmd = (NotifyUpdateContentSizeCmd) commandBase;
        if (b("Receive E8 command ")) {
            notifyUpdateContentSizeCmd.setParam(null);
            notifyUpdateContentSizeCmd.setStatus(1);
            sendCommandResponse(notifyUpdateContentSizeCmd);
            return;
        }
        JL_Log.w(this.TAG, "Receive Command", "0xE8 : " + notifyUpdateContentSizeCmd);
        NotifyUpdateContentSizeParam notifyUpdateContentSizeParam = (NotifyUpdateContentSizeParam) notifyUpdateContentSizeCmd.getParam();
        if (notifyUpdateContentSizeParam == null) {
            JL_Log.d(this.TAG, "Receive Command", "0xE8 : command is error.");
            notifyUpdateContentSizeCmd.setStatus(1);
            sendCommandResponse(notifyUpdateContentSizeCmd);
            a("Receive E8 command", OTAError.buildError(12293, "E8 command"));
            return;
        }
        int contentSize = notifyUpdateContentSizeParam.getContentSize();
        if (contentSize >= 0) {
            this.f22753P = CommonUtil.getCurrentTime();
            int currentProgress = notifyUpdateContentSizeParam.getCurrentProgress();
            this.f22756S = currentProgress;
            this.f22755R = contentSize;
            a(bluetoothDevice, b(currentProgress));
            notifyUpdateContentSizeCmd.setStatus(0);
            notifyUpdateContentSizeCmd.setParam(null);
            sendCommandResponse(notifyUpdateContentSizeCmd);
            return;
        }
        JL_Log.w(this.TAG, "Receive Command", "0xE8 : length = " + contentSize);
        a("Receive E8 command", OTAError.buildError(4097, "Update content size is error. " + contentSize));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase.getStatus() != 0) {
            return;
        }
        int id2 = commandBase.getId();
        if (id2 == 209) {
            SettingsMtuResponse settingsMtuResponse = (SettingsMtuResponse) ((SettingsMtuCmd) commandBase).getResponse();
            if (settingsMtuResponse != null) {
                this.mDeviceStatusCache.updateDeviceMaxCommunicationMtu(bluetoothDevice, settingsMtuResponse.getRealMtu());
                return;
            }
            return;
        }
        if (id2 != 227) {
            if (id2 != 231) {
                return;
            }
            JL_Log.e(this.TAG, "handleResponseCommand", "reboot >>> ");
            disconnectBluetoothDevice(bluetoothDevice);
            return;
        }
        EnterUpdateModeResponse enterUpdateModeResponse = (EnterUpdateModeResponse) ((EnterUpdateModeCmd) commandBase).getResponse();
        if (enterUpdateModeResponse == null || enterUpdateModeResponse.getCanUpdateFlag() != 0) {
            return;
        }
        d(bluetoothDevice);
    }
}
