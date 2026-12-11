package com.jieli.jl_rcsp.task.smallfile;

import android.bluetooth.BluetoothDevice;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeleteFileTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Param f23251b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte f23254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final short f23255b;

        public Param(byte b10, short s10) {
            this.f23255b = s10;
            this.f23254a = b10;
        }

        public short getId() {
            return this.f23255b;
        }

        public byte getType() {
            return this.f23254a;
        }
    }

    public DeleteFileTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl);
        if (param == null) {
            throw new RuntimeException("DeleteFileTask.Param can not be null.");
        }
        this.f23251b = param;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
            return;
        }
        callbackBegin();
        SmallFileTransferCmd.DeleteFileParam deleteFileParam = new SmallFileTransferCmd.DeleteFileParam(this.f23251b.f23254a, this.f23251b.f23255b);
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new SmallFileTransferCmd(deleteFileParam), 5000, new CustomRcspActionCallback(d1.p(this.tag, "#SmallFileTransfer", new StringBuilder()), new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.smallfile.DeleteFileTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                DeleteFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                DeleteFileTask.this.callbackFinish();
            }
        }, new IHandleResult<Boolean, SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.smallfile.DeleteFileTask.2
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Boolean handleResult(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                return Boolean.TRUE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                if (smallFileTransferCmd == null) {
                    return -1;
                }
                SmallFileTransferCmd.Response response = (SmallFileTransferCmd.Response) smallFileTransferCmd.getResponse();
                if (response instanceof SmallFileTransferCmd.ResultResponse) {
                    return ((SmallFileTransferCmd.ResultResponse) response).ret;
                }
                return -1;
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
    }
}
