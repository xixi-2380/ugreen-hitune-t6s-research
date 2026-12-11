package com.jieli.jl_rcsp.task;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TaskBase implements ITask {
    public static final int ERR_BUSY = 4352;
    public static final int ERR_COMMAND_RESPONSE = 12292;
    public static final int ERR_CRC_CHECK = 12544;
    public static final int ERR_DEVICE_IN_CALL = 12545;
    public static final int ERR_DEVICE_NOT_CONNECT = 8192;
    public static final int ERR_FUNC_NOT_SUPPORT = 4353;
    public static final int ERR_IO_EXCEPTION = 16389;
    public static final int ERR_MISSING_DATA = 16387;
    public static final int ERR_NO_TARGET_STORAGE = 16384;
    public static final int ERR_PARAM = 4097;
    public static final int ERR_RENAME = 16898;
    public static final int ERR_WAIT_DATA_TIMEOUT = 12290;
    protected static final int MSG_WAITING_FOR_DATA_TIMEOUT = 4386;
    protected static int TIMEOUT = 20000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f23167a;
    protected TaskListener listener;
    protected final DeviceStatusManager mDeviceStatusManager;
    protected final RcspOpImpl mRcspOp;
    protected final String tag = getClass().getSimpleName();

    public TaskBase(RcspOpImpl rcspOpImpl) throws RuntimeException {
        if (rcspOpImpl == null) {
            throw new RuntimeException("RcspOpImpl can not be null.");
        }
        this.mRcspOp = rcspOpImpl;
        this.mDeviceStatusManager = DeviceStatusManager.getInstance();
    }

    public BaseError buildResponseBadResult(int i3, int i10) {
        return RcspErrorCode.buildJsonError(i3, 12293, i10, null);
    }

    public BaseError buildResponseBadState(int i3, int i10) {
        return RcspErrorCode.buildJsonError(i3, 12292, i10, null);
    }

    public void callbackBegin() {
        this.f23167a = true;
        TaskListener taskListener = this.listener;
        if (taskListener != null) {
            taskListener.onBegin();
        }
    }

    public void callbackCancel(int i3) {
        if (this.f23167a) {
            this.f23167a = false;
            JL_Log.w(this.tag, "callbackCancel", "reason : " + i3);
            TaskListener taskListener = this.listener;
            if (taskListener != null) {
                taskListener.onCancel(i3);
            }
        }
    }

    public void callbackError(int i3) {
        callbackError(i3, WatchError.getErrorDesc(i3));
    }

    public void callbackFinish() {
        if (this.f23167a) {
            this.f23167a = false;
            JL_Log.d(this.tag, "callbackFinish", "Success");
            TaskListener taskListener = this.listener;
            if (taskListener != null) {
                taskListener.onFinish();
            }
        }
    }

    public void callbackProgress(int i3) {
        TaskListener taskListener;
        if (this.f23167a && (taskListener = this.listener) != null) {
            taskListener.onProgress(i3);
        }
    }

    public BluetoothDevice getConnectedDevice() {
        return this.mRcspOp.getConnectedDevice();
    }

    public boolean isDeviceInCalling() {
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo();
        return deviceInfo != null && deviceInfo.getPhoneStatus() == 1;
    }

    public boolean isFileTransfer() {
        return this.mDeviceStatusManager.isFileTransfer(getConnectedDevice());
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public boolean isRun() {
        return this.f23167a;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void setListener(TaskListener taskListener) {
        this.listener = taskListener;
    }

    public void callbackError(int i3, String str) {
        this.f23167a = false;
        JL_Log.e(this.tag, "callbackError", RcspUtil.formatString("code : %d(0x%X), %s", Integer.valueOf(i3), Integer.valueOf(i3), str));
        TaskListener taskListener = this.listener;
        if (taskListener != null) {
            taskListener.onError(i3, str);
        }
    }
}
