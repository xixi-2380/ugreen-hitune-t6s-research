package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.FileBrowseUtil;
import com.jieli.jl_filebrowse.bean.FileChangeInfo;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback;
import com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.file_op.NotifyFileStructureChangeCmd;
import com.jieli.jl_rcsp.model.command.file_op.StopFileBrowseCmd;
import com.jieli.jl_rcsp.model.command.file_op.StopLrcGetCmd;
import com.jieli.jl_rcsp.model.command.sys.GetSysInfoCmd;
import com.jieli.jl_rcsp.model.command.sys.UpdateSysInfoCmd;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.model.device.DevStorageInfo;
import com.jieli.jl_rcsp.model.device.DevStorageState;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.model.parameter.GetSysInfoParam;
import com.jieli.jl_rcsp.model.parameter.StopFileBrowseParam;
import com.jieli.jl_rcsp.model.parameter.UpdateSysInfoParam;
import com.jieli.jl_rcsp.model.response.SysInfoResponse;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class OnFileBrowseCallbackImpl extends OnRcspCallback implements OnFileBrowseCallback, OnLrcCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23063d = "OnFileBrowseCallbackImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f23064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnFileBrowseCallback f23065b;
    public final OnLrcCallback c;

    public OnFileBrowseCallbackImpl(RcspOpImpl rcspOpImpl, OnFileBrowseCallback onFileBrowseCallback, OnLrcCallback onLrcCallback) {
        this.f23064a = rcspOpImpl;
        this.f23065b = onFileBrowseCallback;
        this.c = onLrcCallback;
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void OnFlayCallback(boolean z10) {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.OnFlayCallback(z10);
        }
    }

    public final void b(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        this.f23064a.sendCommandResponse(bluetoothDevice, commandBase, null);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i3) {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onBluetoothConnectionChange(bluetoothDevice, i3);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
        super.onConnectStateChange(bluetoothDevice, i3);
        if (i3 == 0 && FileBrowseManager.getInstance().isInit()) {
            FileBrowseManager.getInstance().cleanCache(bluetoothDevice);
        }
        onBluetoothConnectionChange(bluetoothDevice, i3);
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileDataReceive(byte[] bArr) {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileDataReceive(bArr);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadFailed(int i3) {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileReadFailed(i3);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStart() {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileReadStart();
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileReadStop(boolean z10) {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileReadStop(z10);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onFileStructureChange(FileChangeInfo fileChangeInfo) {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileStructureChange(fileChangeInfo);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcDataReceive(byte[] bArr) {
        OnLrcCallback onLrcCallback = this.c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcDataReceive(bArr);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadFailed(int i3) {
        OnLrcCallback onLrcCallback = this.c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcReadFailed(i3);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStart() {
        OnLrcCallback onLrcCallback = this.c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcReadStart();
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.lrc.OnLrcCallback
    public void onLrcReadStop() {
        OnLrcCallback onLrcCallback = this.c;
        if (onLrcCallback != null) {
            onLrcCallback.onLrcReadStop();
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        super.onRcspCommand(bluetoothDevice, commandBase);
        int id2 = commandBase.getId();
        if (id2 == 9 || id2 == 13 || id2 == 16 || id2 == 242) {
            a(bluetoothDevice, commandBase);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        super.onRcspDataCmd(bluetoothDevice, commandBase);
        if (commandBase.getId() != 1) {
            return;
        }
        DataParam dataParam = (DataParam) ((DataCmd) commandBase).getParam();
        int xmOpCode = dataParam.getXmOpCode();
        if (xmOpCode == 12) {
            onFileDataReceive(dataParam.getData());
        } else {
            if (xmOpCode != 15) {
                return;
            }
            onLrcDataReceive(dataParam.getData());
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
    public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z10) {
        if (z10) {
            a(bluetoothDevice);
        }
    }

    @Override // com.jieli.jl_filebrowse.interfaces.OnFileBrowseCallback
    public void onSdCardChange(List<SDCardBean> list) {
        OnFileBrowseCallback onFileBrowseCallback = this.f23065b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onSdCardChange(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        NotifyFileStructureChangeCmd.Param param;
        if (commandBase == null) {
            return;
        }
        int id2 = commandBase.getId();
        if (id2 == 9) {
            UpdateSysInfoParam updateSysInfoParam = (UpdateSysInfoParam) ((UpdateSysInfoCmd) commandBase).getParam();
            if ((updateSysInfoParam.getFunction() & 255) == 255) {
                for (AttrBean attrBean : updateSysInfoParam.getAttrBeanList()) {
                    if ((attrBean.getType() & 255) == 2) {
                        onSdCardChange(a(attrBean.getAttrData(), bluetoothDevice));
                    }
                }
                return;
            }
            return;
        }
        if (id2 == 13) {
            StopFileBrowseCmd stopFileBrowseCmd = (StopFileBrowseCmd) commandBase;
            byte reason = ((StopFileBrowseParam) stopFileBrowseCmd.getParam()).getReason();
            if (reason == 0 || reason == 1) {
                onFileReadStop(reason == 1);
            } else if (reason != 2) {
                onFileReadFailed(reason);
            } else {
                OnFlayCallback(true);
            }
            stopFileBrowseCmd.setStatus(0);
            b(bluetoothDevice, stopFileBrowseCmd);
            return;
        }
        if (id2 != 16) {
            if (id2 == 242 && (param = (NotifyFileStructureChangeCmd.Param) ((NotifyFileStructureChangeCmd) commandBase).getParam()) != null) {
                onFileStructureChange(new FileChangeInfo(param.getDevHandle(), param.getOp(), param.getCluster(), param.getFilePath()));
                return;
            }
            return;
        }
        StopLrcGetCmd stopLrcGetCmd = (StopLrcGetCmd) commandBase;
        int status = stopLrcGetCmd.getStatus();
        if (status != 0) {
            onLrcReadFailed(status);
        }
        stopLrcGetCmd.setStatus(0);
        b(bluetoothDevice, stopLrcGetCmd);
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        this.f23064a.sendRcspCommand(bluetoothDevice, new GetSysInfoCmd(new GetSysInfoParam((byte) -1, 4)), new RcspCommandCallback<GetSysInfoCmd>() { // from class: com.jieli.jl_rcsp.impl.OnFileBrowseCallbackImpl.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, GetSysInfoCmd getSysInfoCmd) {
                SysInfoResponse sysInfoResponse;
                if (getSysInfoCmd.getStatus() != 0 || (sysInfoResponse = (SysInfoResponse) getSysInfoCmd.getResponse()) == null || sysInfoResponse.getAttrs() == null) {
                    return;
                }
                for (AttrBean attrBean : sysInfoResponse.getAttrs()) {
                    if ((attrBean.getType() & 255) == 2) {
                        OnFileBrowseCallbackImpl.this.onSdCardChange(OnFileBrowseCallbackImpl.this.a(attrBean.getAttrData(), bluetoothDevice2));
                    }
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
            }
        });
    }

    public final List<SDCardBean> a(byte[] bArr, BluetoothDevice bluetoothDevice) {
        DevStorageInfo devStorageInfo = new DevStorageInfo();
        devStorageInfo.parseData(bArr);
        List<DevStorageState> storageStates = devStorageInfo.getStorageStates();
        ArrayList<SDCardBean> arrayList = new ArrayList();
        for (DevStorageState devStorageState : storageStates) {
            int index = devStorageState.getIndex();
            arrayList.add(new SDCardBean().setDevice(bluetoothDevice).setIndex(devStorageState.getIndex()).setOnline(devStorageState.isOnline()).setDevHandler(devStorageState.getHandle()).setName(FileBrowseUtil.getDevName(index)).setType(SDCardBean.getStorageType(index)));
        }
        DeviceInfo deviceInfo = this.f23064a.getDeviceInfo(bluetoothDevice);
        ArrayList arrayList2 = new ArrayList();
        if (deviceInfo == null) {
            deviceInfo = new DeviceInfo();
        }
        for (SDCardBean sDCardBean : arrayList) {
            JL_Log.d(f23063d, "covert", "sd--->" + sDCardBean.toString());
            if (sDCardBean.getIndex() == 0 && deviceInfo.isSupportUsb()) {
                arrayList2.add(sDCardBean);
            } else if (sDCardBean.getIndex() == 1 && deviceInfo.isSupportSd0()) {
                arrayList2.add(sDCardBean);
            } else if (sDCardBean.getIndex() == 2 && deviceInfo.isSupportSd1()) {
                arrayList2.add(sDCardBean);
            } else {
                arrayList2.add(sDCardBean);
            }
        }
        return arrayList2;
    }
}
