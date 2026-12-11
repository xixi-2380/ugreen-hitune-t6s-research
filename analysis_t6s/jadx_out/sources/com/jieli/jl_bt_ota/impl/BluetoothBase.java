package com.jieli.jl_bt_ota.impl;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.interfaces.IBluetoothCallback;
import com.jieli.jl_bt_ota.interfaces.IBluetoothManager;
import com.jieli.jl_bt_ota.interfaces.IUpgradeManager;
import com.jieli.jl_bt_ota.interfaces.rcsp.ICmdSnGenerator;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.tool.BtEventCallbackHelper;
import com.jieli.jl_bt_ota.tool.CommandCache;
import com.jieli.jl_bt_ota.tool.DeviceStatusCache;
import com.jieli.jl_bt_ota.tool.IDataHandler;
import com.jieli.jl_bt_ota.tool.ParseHelper;
import com.jieli.jl_bt_ota.tool.SnGenerator;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BluetoothBase implements IBluetoothManager, IUpgradeManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile BluetoothDevice f22712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ICmdSnGenerator f22713b;
    private BluetoothAdapterReceiver c;
    protected final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22714d;
    protected volatile IDataHandler dataHandler;
    protected final BluetoothAdapter mBluetoothAdapter;
    protected final BtEventCallbackHelper mBtEventCbHelper;
    protected final CommandCache mCommandCache;
    protected final DeviceStatusCache mDeviceStatusCache;
    protected String TAG = getClass().getSimpleName();
    protected BluetoothOTAConfigure mBluetoothOption = BluetoothOTAConfigure.createDefault();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class BluetoothAdapterReceiver extends BroadcastReceiver {
        private BluetoothAdapterReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothAdapter bluetoothAdapter;
            if (intent == null || !"android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction()) || (bluetoothAdapter = BluetoothBase.this.mBluetoothAdapter) == null) {
                return;
            }
            int state = bluetoothAdapter.getState();
            JL_Log.i(BluetoothBase.this.TAG, "ACTION_STATE_CHANGED", "state : " + state);
            if (10 == state) {
                BluetoothBase bluetoothBase = BluetoothBase.this;
                bluetoothBase.mBtEventCbHelper.onAdapterStatus(false, bluetoothBase.f22714d);
            } else if (12 == state) {
                BluetoothBase bluetoothBase2 = BluetoothBase.this;
                bluetoothBase2.mBtEventCbHelper.onAdapterStatus(true, bluetoothBase2.f22714d);
            }
        }
    }

    public BluetoothBase(Context context) {
        this.context = (Context) CommonUtil.checkNotNull(context, "Context can not be null.");
        CommonUtil.setMainContext(context);
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.mDeviceStatusCache = new DeviceStatusCache();
        this.mCommandCache = new CommandCache();
        this.f22714d = BluetoothUtil.hasBle(context);
        this.mBtEventCbHelper = new BtEventCallbackHelper();
        a();
    }

    private void b() {
        Context context;
        BluetoothAdapterReceiver bluetoothAdapterReceiver = this.c;
        if (bluetoothAdapterReceiver == null || (context = this.context) == null) {
            return;
        }
        context.unregisterReceiver(bluetoothAdapterReceiver);
        this.c = null;
    }

    public boolean checkDeviceIsCertify(BluetoothDevice bluetoothDevice) {
        return !this.mBluetoothOption.isUseAuthDevice() || this.mDeviceStatusCache.isAuthBtDevice(bluetoothDevice);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void configure(BluetoothOTAConfigure bluetoothOTAConfigure) {
        this.mBluetoothOption = (BluetoothOTAConfigure) CommonUtil.checkNotNull(bluetoothOTAConfigure, "configure must not null.");
        JL_Log.d(this.TAG, "configure", "" + bluetoothOTAConfigure);
        this.f22713b = bluetoothOTAConfigure.getSnGenerator();
    }

    public BluetoothOTAConfigure getBluetoothOption() {
        return this.mBluetoothOption;
    }

    public CommandBase getCacheCommand(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null) {
            return null;
        }
        return this.mCommandCache.getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
    }

    public BluetoothDevice getConnectedBtDevice() {
        BluetoothDevice connectedDevice = getConnectedDevice();
        if (this.f22712a == null) {
            this.f22712a = connectedDevice;
        } else if (connectedDevice != null && !BluetoothUtil.deviceEquals(connectedDevice, this.f22712a)) {
            this.f22712a = connectedDevice;
        }
        return this.f22712a;
    }

    public boolean isConnectedDevice() {
        return getConnectedBtDevice() != null;
    }

    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
        this.mBtEventCbHelper.onA2dpStatus(bluetoothDevice, i3);
    }

    public void onAdapterStatus(boolean z10, boolean z11) {
        this.mBtEventCbHelper.onAdapterStatus(z10, z11);
    }

    public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i10) {
        this.mBtEventCbHelper.onBleDataBlockChanged(bluetoothDevice, i3, i10);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i3) {
        this.mBtEventCbHelper.onBtDeviceConnection(bluetoothDevice, i3);
    }

    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        this.mBtEventCbHelper.onConnection(bluetoothDevice, i3);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IBluetoothManager
    public void onError(BaseError baseError) {
        this.mBtEventCbHelper.onError(baseError);
    }

    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
        this.mBtEventCbHelper.onHfpStatus(bluetoothDevice, i3);
    }

    public void onReceiveCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        this.mBtEventCbHelper.onReceiveCommand(bluetoothDevice, commandBase);
    }

    public String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.context, bluetoothDevice);
    }

    public boolean registerBluetoothCallback(IBluetoothCallback iBluetoothCallback) {
        return this.mBtEventCbHelper.addCallback(iBluetoothCallback);
    }

    @Override // com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        JL_Log.i(this.TAG, "release", ">>>>>>");
        b();
        this.mDeviceStatusCache.clear();
        this.mCommandCache.release();
        this.mBtEventCbHelper.release();
        ICmdSnGenerator iCmdSnGenerator = this.f22713b;
        if (iCmdSnGenerator != null) {
            if (iCmdSnGenerator instanceof SnGenerator) {
                ((SnGenerator) iCmdSnGenerator).destroy();
            }
            this.f22713b = null;
        }
    }

    public void removeCacheCommand(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        this.mCommandCache.removeCommandBase(bluetoothDevice, basePacket);
    }

    public void sendCommandAsync(CommandBase commandBase, CommandCallback commandCallback) {
        sendCommandAsync(getConnectedBtDevice(), commandBase, getBluetoothOption().getTimeoutMs(), commandCallback);
    }

    public void sendCommandResponse(CommandBase commandBase) {
        sendCommandResponse(getConnectedBtDevice(), commandBase);
    }

    public void setConnectedBtDevice(BluetoothDevice bluetoothDevice) {
        this.f22712a = bluetoothDevice;
    }

    public boolean unregisterBluetoothCallback(IBluetoothCallback iBluetoothCallback) {
        return this.mBtEventCbHelper.removeCallback(iBluetoothCallback);
    }

    private void a() {
        if (this.c != null || this.context == null) {
            return;
        }
        this.c = new BluetoothAdapterReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        this.context.registerReceiver(this.c, intentFilter);
    }

    public boolean isConnectedDevice(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceEquals(getConnectedBtDevice(), bluetoothDevice);
    }

    public void sendCommandAsync(CommandBase commandBase, int i3, CommandCallback commandCallback) {
        sendCommandAsync(getConnectedBtDevice(), commandBase, i3, commandCallback);
    }

    public void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        a(bluetoothDevice, commandBase, 0, getBluetoothOption().getTimeoutMs(), null);
    }

    public void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, CommandCallback commandCallback) {
        a(bluetoothDevice, commandBase, 1, i3, commandCallback);
    }

    private void a(BaseError baseError, CommandCallback commandCallback) {
        JL_Log.w(this.TAG, "cbCommandError", "callback : " + commandCallback + ", " + baseError);
        if (commandCallback != null) {
            commandCallback.onErrCode(baseError);
        } else {
            errorEventCallback(baseError);
        }
    }

    private void a(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, int i10, CommandCallback commandCallback) {
        if (bluetoothDevice == null) {
            bluetoothDevice = getConnectedBtDevice();
        }
        if (bluetoothDevice == null) {
            a(OTAError.buildError(4114), commandCallback);
            return;
        }
        if (commandBase == null) {
            a(OTAError.buildError(4097), commandCallback);
            return;
        }
        if (!checkDeviceIsCertify(bluetoothDevice)) {
            a(OTAError.buildError(20481), commandCallback);
            return;
        }
        if (this.dataHandler == null) {
            JL_Log.d(this.TAG, "sendCommandAsync", "No data processor.");
            a(OTAError.buildError(4114, "No data processor."), commandCallback);
            return;
        }
        if (i3 == 1) {
            commandBase.setOpCodeSn(a(bluetoothDevice));
            this.mCommandCache.putCommandBase(bluetoothDevice, commandBase);
        }
        BasePacket basePacketConvert2BasePacket = ParseHelper.convert2BasePacket(commandBase, i3);
        if (basePacketConvert2BasePacket == null) {
            a(OTAError.buildError(12293), commandCallback);
            return;
        }
        DataInfo callback = new DataInfo().setType(0).setDevice(bluetoothDevice).setBasePacket(basePacketConvert2BasePacket).setTimeoutMs(i10).setCallback(commandCallback);
        JL_Log.d(this.TAG, "sendRcspCommand", "addSendData :: cmdType : " + i3 + ", " + callback);
        this.dataHandler.addSendData(callback);
    }

    private int a(BluetoothDevice bluetoothDevice) {
        if (this.f22713b == null) {
            this.f22713b = new SnGenerator();
        }
        return this.f22713b.getRcspCmdSeq(bluetoothDevice);
    }
}
