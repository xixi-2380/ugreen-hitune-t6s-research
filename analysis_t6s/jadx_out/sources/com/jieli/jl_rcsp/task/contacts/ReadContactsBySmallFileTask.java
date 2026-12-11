package com.jieli.jl_rcsp.task.contacts;

import android.bluetooth.BluetoothDevice;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;
import com.jieli.jl_rcsp.task.SimpleTaskListener;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.smallfile.ReadFileTask;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
class ReadContactsBySmallFileTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ReadFileTask f23202b;
    public List<DeviceContacts> c;

    public ReadContactsBySmallFileTask(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.c = new ArrayList();
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            ReadFileTask readFileTask = this.f23202b;
            if (readFileTask != null) {
                readFileTask.cancel(b10);
            } else {
                callbackCancel(b10);
            }
        }
    }

    public List<DeviceContacts> getContacts() {
        return this.c;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
            return;
        }
        callbackBegin();
        SmallFileTransferCmd smallFileTransferCmd = new SmallFileTransferCmd(new SmallFileTransferCmd.QueryParam((byte) 1));
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), smallFileTransferCmd, new CustomRcspActionCallback(d1.p(this.tag, "#SmallFileTransfer", new StringBuilder()), new OnOperationCallback<SmallFileTransferCmd.QueryResponse>() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsBySmallFileTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                ReadContactsBySmallFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(SmallFileTransferCmd.QueryResponse queryResponse) {
                List<SmallFileTransferCmd.QueryResponse.File> files = queryResponse.getFiles();
                if (files.isEmpty()) {
                    ReadContactsBySmallFileTask.this.a((short) 0, new byte[0]);
                    ReadContactsBySmallFileTask.this.callbackFinish();
                } else {
                    final SmallFileTransferCmd.QueryResponse.File file = files.get(0);
                    ReadFileTask.Param param = new ReadFileTask.Param((byte) 1, file.f23139id, file.size, 0);
                    ReadContactsBySmallFileTask.this.f23202b = new ReadFileTask(((TaskBase) ReadContactsBySmallFileTask.this).mRcspOp, param);
                    ReadContactsBySmallFileTask.this.f23202b.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsBySmallFileTask.1.1
                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onCancel(int i3) {
                            ReadContactsBySmallFileTask.this.callbackCancel(i3);
                        }

                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onError(int i3, String str) {
                            ReadContactsBySmallFileTask.this.callbackError(i3, str);
                        }

                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onFinish() {
                            ReadContactsBySmallFileTask.this.a(file.f23139id, ReadContactsBySmallFileTask.this.f23202b.getReadData());
                            ReadContactsBySmallFileTask.this.callbackFinish();
                        }

                        @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                        public void onProgress(int i3) {
                            ReadContactsBySmallFileTask.this.callbackProgress(i3);
                        }
                    });
                    ReadContactsBySmallFileTask.this.f23202b.start();
                }
            }
        }, new IHandleResult<SmallFileTransferCmd.QueryResponse, SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsBySmallFileTask.2
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd2) {
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public SmallFileTransferCmd.QueryResponse handleResult(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd2) {
                if (smallFileTransferCmd2 != null && smallFileTransferCmd2.getStatus() == 0 && (smallFileTransferCmd2.getResponse() instanceof SmallFileTransferCmd.QueryResponse)) {
                    return (SmallFileTransferCmd.QueryResponse) smallFileTransferCmd2.getResponse();
                }
                return null;
            }
        }));
    }

    public final void a(short s10, byte[] bArr) {
        this.c = DeviceContacts.fromData(s10, bArr);
    }
}
