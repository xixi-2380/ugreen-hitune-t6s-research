package com.jieli.jl_rcsp.task.smallfile;

import D0.c;
import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class QueryFileTask extends TaskBase {
    public static final byte TYPE_BLOOD_OXYGEN = 4;
    public static final byte TYPE_CALL_LOG = 8;
    public static final byte TYPE_CONTACTS = 1;
    public static final byte TYPE_HEART_RATE = 3;
    public static final byte TYPE_MESSAGE_SYNC = 6;
    public static final byte TYPE_SLEEP = 5;
    public static final byte TYPE_SPORTS_RECORD = 2;
    public static final byte TYPE_STEP = 9;
    public static final byte TYPE_WEATHER = 7;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Param f23256b;
    public List<File> c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class File {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public short f23258id;
        public int size;
        public byte type;

        public File(byte b10, short s10, int i3) {
            this.f23258id = s10;
            this.size = i3;
            this.type = b10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("File{id=");
            sb2.append((int) this.f23258id);
            sb2.append(", size=");
            sb2.append(this.size);
            sb2.append(", type=");
            return c.m(sb2, this.type, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {
        public byte type;

        public Param(byte b10) {
            this.type = b10;
        }
    }

    public QueryFileTask(RcspOpImpl rcspOpImpl, Param param) {
        super(rcspOpImpl);
        if (param == null) {
            throw new RuntimeException("QueryFileTask.Param can not be null.");
        }
        this.f23256b = param;
    }

    public List<File> getFiles() {
        return this.c;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
        } else {
            callbackBegin();
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new SmallFileTransferCmd(new SmallFileTransferCmd.QueryParam(this.f23256b.type)), new RcspCommandCallback<SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.smallfile.QueryFileTask.1
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    QueryFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
                public void onCommandResponse(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                    if (smallFileTransferCmd.getStatus() != 0) {
                        onErrCode(bluetoothDevice, QueryFileTask.this.buildResponseBadState(smallFileTransferCmd.getId(), smallFileTransferCmd.getStatus()));
                        return;
                    }
                    List<SmallFileTransferCmd.QueryResponse.File> files = ((SmallFileTransferCmd.QueryResponse) smallFileTransferCmd.getResponse()).getFiles();
                    QueryFileTask.this.c = new ArrayList();
                    if (files != null) {
                        for (SmallFileTransferCmd.QueryResponse.File file : files) {
                            QueryFileTask.this.c.add(new File(file.type, file.f23139id, file.size));
                        }
                    }
                    QueryFileTask.this.callbackFinish();
                }
            });
        }
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
    }
}
