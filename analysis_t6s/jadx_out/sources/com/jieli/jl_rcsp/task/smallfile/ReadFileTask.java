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
import com.jieli.jl_rcsp.util.RcspUtil;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadFileTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Param f23259b;
    public final ByteBuffer c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte f23263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final short f23264b;
        public final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f23266e;

        public Param(byte b10, short s10, int i3, int i10) {
            this.f23263a = b10;
            this.f23264b = s10;
            this.c = i3;
            this.f23265d = i10;
        }

        public short getId() {
            return this.f23264b;
        }

        public int getOffset() {
            return this.f23265d;
        }

        public int getPacketSize() {
            return this.f23266e;
        }

        public int getSize() {
            return this.c;
        }

        public byte getType() {
            return this.f23263a;
        }

        public void setPacketSize(int i3) {
            this.f23266e = i3;
        }
    }

    public ReadFileTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl);
        if (param == null) {
            throw new RuntimeException("ReadFileTask.Param can not be null.");
        }
        if (param.c <= 0) {
            throw new RuntimeException("The size must be greater than 0");
        }
        this.f23259b = param;
        if (param.f23266e == 0) {
            param.f23266e = DeviceStatusManager.getInstance().getMaxReceiveMtu(getConnectedDevice()) - 20;
        }
        this.c = ByteBuffer.allocate(param.c - param.f23265d);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        throw new RuntimeException("can not invoke cancel method");
    }

    public byte[] getReadData() {
        return this.c.array();
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
        } else {
            callbackBegin();
            a(this.f23259b.f23265d, Math.min(this.f23259b.c, this.f23259b.f23266e), (short) 0);
        }
    }

    public final void a(final int i3, final int i10, final short s10) {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new SmallFileTransferCmd(new SmallFileTransferCmd.ReadFileParam(this.f23259b.f23263a, this.f23259b.f23264b, (short) i3, (short) i10, i3 == this.f23259b.f23265d ? (byte) 1 : (byte) 0)), new RcspCommandCallback<SmallFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.smallfile.ReadFileTask.1
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                ReadFileTask.this.callbackError(baseError.getSubCode(), baseError.getMessage());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, SmallFileTransferCmd smallFileTransferCmd) {
                if (smallFileTransferCmd.getStatus() != 0) {
                    onErrCode(bluetoothDevice, ReadFileTask.this.buildResponseBadState(smallFileTransferCmd.getId(), smallFileTransferCmd.getStatus()));
                    return;
                }
                SmallFileTransferCmd.ReadFileResponse readFileResponse = (SmallFileTransferCmd.ReadFileResponse) smallFileTransferCmd.getResponse();
                byte b10 = readFileResponse.ret;
                if (b10 != 0) {
                    onErrCode(bluetoothDevice, ReadFileTask.this.buildResponseBadResult(smallFileTransferCmd.getId(), b10));
                    return;
                }
                short sCRC16 = CryptoUtil.CRC16(readFileResponse.fileData, s10);
                if (sCRC16 != readFileResponse.crc) {
                    onErrCode(bluetoothDevice, new BaseError(12544, RcspUtil.formatString("app last crc = %x, app crc = %x, device crc = %x.", Short.valueOf(s10), Short.valueOf(sCRC16), Short.valueOf(readFileResponse.crc))));
                    return;
                }
                ReadFileTask.this.c.put(readFileResponse.fileData);
                int i11 = i3 + i10;
                ReadFileTask.this.callbackProgress((int) ((((double) i11) * 100.0d) / ((double) ReadFileTask.this.f23259b.c)));
                if (i11 >= ReadFileTask.this.c.capacity()) {
                    ReadFileTask.this.callbackFinish();
                } else {
                    ReadFileTask readFileTask = ReadFileTask.this;
                    readFileTask.a(i11, Math.min(i10, readFileTask.f23259b.c - i11), sCRC16);
                }
            }
        });
    }
}
