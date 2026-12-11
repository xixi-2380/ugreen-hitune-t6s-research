package com.jieli.jl_rcsp.task.smallfile;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AddFileTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Param f23245b;
    public QueryFileTask.File c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23249a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23250b;
        public byte[] c;
        protected int size;
        protected byte type;

        public Param(byte b10, byte[] bArr) {
            this.type = b10;
            this.size = bArr.length;
            this.c = bArr;
        }

        public byte[] getData() {
            return this.c;
        }

        public int getOffset() {
            return this.f23249a;
        }

        public int getPacketSize() {
            return this.f23250b;
        }

        public int getSize() {
            return this.size;
        }

        public byte getType() {
            return this.type;
        }

        public void setData(byte[] bArr) {
            this.c = bArr;
        }

        public void setOffset(int i3) {
            this.f23249a = i3;
        }

        public void setPacketSize(int i3) {
            this.f23250b = i3;
        }

        public void setSize(int i3) {
            this.size = i3;
        }

        public void setType(byte b10) {
            this.type = b10;
        }
    }

    public AddFileTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl);
        if (param == null) {
            throw new RuntimeException("AddFileTask.Param can not be null.");
        }
        this.f23245b = param;
        if (param.f23250b == 0) {
            param.f23250b = DeviceStatusManager.getInstance().getMaxCommunicationMtu(getConnectedDevice()) - 20;
        }
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        throw new RuntimeException("can not invoke cancel method");
    }

    public QueryFileTask.File getFile() {
        return this.c;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
        } else {
            callbackBegin();
            a(this.f23245b.f23249a, Math.min(this.f23245b.f23250b, this.f23245b.size), (short) 0);
        }
    }

    public final void a(int i3, int i10, short s10) {
        int iMin = Math.min(this.f23245b.size - i3, i10);
        byte[] bArr = new byte[iMin];
        System.arraycopy(this.f23245b.c, i3, bArr, 0, iMin);
        final int i11 = iMin + i3;
        final short sCRC16 = CryptoUtil.CRC16(bArr, s10);
        final SmallFileTransferCmd.Param paramA = a((short) i3, (short) this.f23245b.size, bArr, sCRC16);
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new SmallFileTransferCmd(paramA), new RcspCommandCallback<SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.smallfile.AddFileTask.1
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                AddFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                if (smallFileTransferCmd.getStatus() != 0) {
                    onErrCode(bluetoothDevice, AddFileTask.this.buildResponseBadState(smallFileTransferCmd.getId(), smallFileTransferCmd.getStatus()));
                    return;
                }
                SmallFileTransferCmd.ResultResponse resultResponse = (SmallFileTransferCmd.ResultResponse) smallFileTransferCmd.getResponse();
                byte b10 = resultResponse.ret;
                if (b10 != 0) {
                    onErrCode(bluetoothDevice, AddFileTask.this.buildResponseBadResult(smallFileTransferCmd.getId(), b10));
                    return;
                }
                AddFileTask.this.callbackProgress((int) ((((double) i11) * 100.0d) / ((double) AddFileTask.this.f23245b.size)));
                if (i11 < AddFileTask.this.f23245b.size) {
                    AddFileTask addFileTask = AddFileTask.this;
                    addFileTask.a(i11, addFileTask.f23245b.f23250b, sCRC16);
                    return;
                }
                if (paramA instanceof SmallFileTransferCmd.AddFileParam) {
                    AddFileTask addFileTask2 = AddFileTask.this;
                    addFileTask2.c = new QueryFileTask.File(addFileTask2.f23245b.type, ((SmallFileTransferCmd.AddFileResponse) resultResponse).f23138id, AddFileTask.this.f23245b.size);
                    JL_Log.d(((TaskBase) AddFileTask.this).tag, "write", "add small file finished id = " + ((int) AddFileTask.this.c.f23258id));
                } else {
                    JL_Log.d(((TaskBase) AddFileTask.this).tag, "write", "update small file finished id = " + ((int) AddFileTask.this.c.f23258id));
                }
                AddFileTask.this.callbackFinish();
            }
        });
    }

    public SmallFileTransferCmd.Param a(short s10, short s11, byte[] bArr, short s12) {
        return new SmallFileTransferCmd.AddFileParam(this.f23245b.type, s10, s11, bArr, s12);
    }
}
