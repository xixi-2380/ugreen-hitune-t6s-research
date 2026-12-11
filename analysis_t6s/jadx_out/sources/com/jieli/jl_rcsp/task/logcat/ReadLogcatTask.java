package com.jieli.jl_rcsp.task.logcat;

import C4.i;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.d;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.ReadErrorMsgCmd;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadLogcatTask extends TaskBase {
    public static int WAIT_CMD_TIMEOUT = 12000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23227g = 4118;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BluetoothDevice f23228b;
    public final ByteArrayOutputStream c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ReadErrorMsgCmd.ReadErrorMsgResponse f23229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f23230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OnRcspCallback f23231f;

    public ReadLogcatTask(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.c = new ByteArrayOutputStream();
        this.f23230e = new Handler(Looper.getMainLooper(), new i(this, 8));
        this.f23231f = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                super.onRcspCommand(bluetoothDevice, commandBase);
                if (commandBase != null && commandBase.getId() == 41 && ReadLogcatTask.this.a(bluetoothDevice)) {
                    ReadErrorMsgCmd readErrorMsgCmd = (ReadErrorMsgCmd) commandBase;
                    if (((ReadErrorMsgCmd.ReadErrorMsgParam) readErrorMsgCmd.getParam()).getOp() == 1) {
                        ReadLogcatTask.this.a(readErrorMsgCmd);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                DataParam dataParam;
                super.onRcspDataCmd(bluetoothDevice, commandBase);
                if (ReadLogcatTask.this.a(bluetoothDevice) && (dataParam = (DataParam) ((DataCmd) commandBase).getParam()) != null && dataParam.getXmOpCode() == 41) {
                    ReadLogcatTask.this.a(dataParam.getData());
                }
            }
        };
    }

    private void release() {
        this.f23228b = null;
        this.mRcspOp.unregisterOnRcspCallback(this.f23231f);
        this.f23230e.removeCallbacksAndMessages(null);
    }

    public byte[] getResult() {
        return this.c.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
            return;
        }
        if (!this.mRcspOp.isRcspInit()) {
            a(8192);
        } else if (!this.mRcspOp.getDeviceInfo().isSupportReadErrorMSg()) {
            a(4353);
        } else {
            JL_Log.d(this.tag, "start", "device support reading error message.");
            c();
        }
    }

    public final void b() {
        this.f23228b = getConnectedDevice();
        this.c.reset();
        this.mRcspOp.registerOnRcspCallback(this.f23231f);
        callbackBegin();
    }

    public final void c() {
        b();
        this.mRcspOp.sendRcspCommand(this.f23228b, CommandBuilder.buildStartReadErrorMsgCmd(), new CustomRcspActionCallback("startReadLogcat", new OnOperationCallback<ReadErrorMsgCmd.ReadErrorMsgResponse>() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                ReadLogcatTask.this.a(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(ReadErrorMsgCmd.ReadErrorMsgResponse readErrorMsgResponse) {
                if (readErrorMsgResponse == null) {
                    onFailed(new BaseError(12289, WatchError.getErrorDesc(12289)));
                    return;
                }
                ReadLogcatTask.this.a(readErrorMsgResponse);
                if (ReadLogcatTask.this.f23229d.getSize() > 0) {
                    ReadLogcatTask.this.f23230e.removeMessages(4118);
                    ReadLogcatTask.this.f23230e.sendEmptyMessageDelayed(4118, ReadLogcatTask.WAIT_CMD_TIMEOUT);
                    return;
                }
                JL_Log.w(((TaskBase) ReadLogcatTask.this).tag, "startReadLogcat", "Device has no abnormal information. file size = " + ReadLogcatTask.this.f23229d.getSize());
                ReadLogcatTask.this.a();
            }
        }, new IHandleResult<ReadErrorMsgCmd.ReadErrorMsgResponse, ReadErrorMsgCmd>() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.2
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, ReadErrorMsgCmd readErrorMsgCmd) {
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public ReadErrorMsgCmd.ReadErrorMsgResponse handleResult(BluetoothDevice bluetoothDevice, ReadErrorMsgCmd readErrorMsgCmd) {
                if (readErrorMsgCmd == null || readErrorMsgCmd.getStatus() != 0) {
                    return null;
                }
                return (ReadErrorMsgCmd.ReadErrorMsgResponse) readErrorMsgCmd.getResponse();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(Message message) {
        if (message.what != 4118) {
            return true;
        }
        JL_Log.w(this.tag, "MSG_WAIT_COMMAND_TIMEOUT", "");
        if (!isRun()) {
            return true;
        }
        a(12290, "Waiting for data timeout.");
        return true;
    }

    public final void a(ReadErrorMsgCmd.ReadErrorMsgResponse readErrorMsgResponse) {
        this.f23229d = readErrorMsgResponse;
    }

    public final void a(byte[] bArr) {
        if (bArr != null && bArr.length != 0 && isRun()) {
            try {
                if (this.f23230e.hasMessages(4118)) {
                    this.f23230e.removeMessages(4118);
                }
                this.c.write(bArr);
                int size = this.c.size();
                if (this.f23229d.getSize() > 0) {
                    int size2 = (size * 100) / this.f23229d.getSize();
                    if (size2 >= 100) {
                        size2 = 99;
                    }
                    callbackProgress(size2);
                }
                try {
                    return;
                } catch (IOException e10) {
                    return;
                }
            } catch (IOException e11) {
                e11.printStackTrace();
                callbackError(16389, "IO Exception = " + e11.getMessage());
                try {
                    return;
                } catch (IOException e12) {
                    return;
                }
            } finally {
                try {
                    this.c.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
        }
        JL_Log.w(this.tag, "handleLogcat", "invalid param.");
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
    }

    public final void a(ReadErrorMsgCmd readErrorMsgCmd) {
        if (readErrorMsgCmd != null && isRun()) {
            byte[] byteArray = this.c.toByteArray();
            final short sCRC16 = CryptoUtil.CRC16(byteArray, (short) 0);
            final short crc = this.f23229d.getCrc();
            final int i3 = crc != sCRC16 ? 6 : 0;
            JL_Log.d(this.tag, "handleStopRead", RcspUtil.formatString("sdk read logcat crc = %d(0x%X), firmware crc = %d(0x%X), status = %d", Short.valueOf(sCRC16), Short.valueOf(sCRC16), Short.valueOf(crc), Short.valueOf(crc), Integer.valueOf(i3)));
            readErrorMsgCmd.setStatus(i3);
            ReadErrorMsgCmd.ResponseReadResult responseReadResult = new ReadErrorMsgCmd.ResponseReadResult();
            responseReadResult.setSize(byteArray.length);
            responseReadResult.setCrc(sCRC16);
            readErrorMsgCmd.setParam(responseReadResult);
            this.mRcspOp.sendCommandResponse(this.f23228b, readErrorMsgCmd, new RcspCommandCallback<ReadErrorMsgCmd>() { // from class: com.jieli.jl_rcsp.task.logcat.ReadLogcatTask.3
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    ReadLogcatTask.this.a(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onCommandResponse(BluetoothDevice bluetoothDevice, ReadErrorMsgCmd readErrorMsgCmd2) {
                    if (i3 == 0) {
                        ReadLogcatTask.this.a();
                        return;
                    }
                    ReadLogcatTask.this.a(12544, "Check data crc error. firmware crc = " + ((int) crc) + ", data crc = " + ((int) sCRC16));
                }
            });
            return;
        }
        JL_Log.w(this.tag, "handleStopRead", "Reading logcat did not start.");
    }

    public final boolean a(BluetoothDevice bluetoothDevice) {
        return (bluetoothDevice == null || this.f23228b == null || !bluetoothDevice.getAddress().equals(this.f23228b.getAddress())) ? false : true;
    }

    public final void a(int i3) {
        a(i3, (String) null);
    }

    public final void a(int i3, String str) {
        JL_Log.w(this.tag, "postError", d.d(i3, "code : ", ", ", str));
        if (str == null) {
            callbackError(i3);
        } else {
            callbackError(i3, str);
        }
        release();
    }

    public final void a() {
        callbackProgress(100);
        callbackFinish();
        release();
    }
}
