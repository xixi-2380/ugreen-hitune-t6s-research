package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.setting.ISettingFunction;
import com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.setting.PublicSettingsCmd;
import com.jieli.jl_rcsp.model.device.settings.SettingData;
import com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.callback.BaseCallbackManager;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SettingFunctionImpl implements ISettingFunction {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile SettingFunctionImpl f23103e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RcspOpImpl f23105b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnRcspCallback f23106d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23104a = "SettingFunctionImpl";
    public final CallbackManager c = new CallbackManager();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CallbackManager extends BaseCallbackManager<OnSettingFunctionListener> implements OnSettingFunctionListener {
        public CallbackManager() {
        }

        @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
        public void onSettingData(BluetoothDevice bluetoothDevice, SettingData settingData) {
            callbackEvent(new b(bluetoothDevice, settingData, 4));
        }

        @Override // com.jieli.jl_rcsp.interfaces.setting.OnSettingFunctionListener
        public void onSettingFunction(BluetoothDevice bluetoothDevice, SettingFunction settingFunction) {
            callbackEvent(new b(bluetoothDevice, settingFunction, 3));
        }
    }

    public SettingFunctionImpl(RcspOpImpl rcspOpImpl) {
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.SettingFunctionImpl.2
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                PublicSettingsCmd publicSettingsCmd;
                PublicSettingsCmd.Param param;
                if (bluetoothDevice == null || commandBase == null || commandBase.getId() != 51 || (param = (publicSettingsCmd = (PublicSettingsCmd) commandBase).getParam()) == null) {
                    return;
                }
                SettingData settingData = param.getSettingData();
                SettingFunctionImpl.this.c.onSettingData(bluetoothDevice, settingData);
                if (settingData instanceof SettingFunction) {
                    SettingFunction settingFunction = (SettingFunction) settingData;
                    JL_Log.d(SettingFunctionImpl.this.f23104a, "onRcspCommand", "" + settingFunction);
                    SettingFunctionImpl.this.c.onSettingFunction(bluetoothDevice, settingFunction);
                }
                if (commandBase.getType() == 2) {
                    publicSettingsCmd.setParam(new PublicSettingsCmd.ResultParam(0));
                    publicSettingsCmd.setStatus(0);
                    SettingFunctionImpl.this.f23105b.sendCommandResponse(bluetoothDevice, publicSettingsCmd, null);
                }
            }
        };
        this.f23106d = onRcspCallback;
        if (rcspOpImpl == null) {
            throw new NullPointerException("RcspOpImpl can not be null.");
        }
        this.f23105b = rcspOpImpl;
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    public static SettingFunctionImpl instance(RcspOpImpl rcspOpImpl) {
        if (f23103e == null) {
            synchronized (SettingFunctionImpl.class) {
                try {
                    if (f23103e == null) {
                        f23103e = new SettingFunctionImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f23103e;
    }

    @Override // com.jieli.jl_rcsp.interfaces.setting.ISettingFunction
    public void addOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener) {
        this.c.registerCallback(onSettingFunctionListener);
    }

    public void destroy() {
        this.f23105b.unregisterOnRcspCallback(this.f23106d);
        this.c.release();
        f23103e = null;
    }

    public RcspOpImpl getRcspOp() {
        return this.f23105b;
    }

    @Override // com.jieli.jl_rcsp.interfaces.setting.ISettingFunction
    public void removeOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener) {
        this.c.unregisterCallback(onSettingFunctionListener);
    }

    @Override // com.jieli.jl_rcsp.interfaces.setting.ISettingFunction
    public void settingFunction(BluetoothDevice bluetoothDevice, PublicSettingsCmd.Param param, OnOperationCallback<PublicSettingsCmd.Response> onOperationCallback) {
        this.f23105b.sendRcspCommand(bluetoothDevice, new PublicSettingsCmd(param), new CustomRcspActionCallback("settingFunction", onOperationCallback, new IHandleResult<PublicSettingsCmd.Response, PublicSettingsCmd>() { // from class: com.jieli.jl_rcsp.impl.SettingFunctionImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice2, PublicSettingsCmd publicSettingsCmd) {
                return 0;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public PublicSettingsCmd.Response handleResult(BluetoothDevice bluetoothDevice2, PublicSettingsCmd publicSettingsCmd) {
                if (publicSettingsCmd == null || publicSettingsCmd.getStatus() != 0) {
                    return null;
                }
                return publicSettingsCmd.getResponse();
            }
        }));
    }
}
