package com.jieli.jl_rcsp.task;

import D0.c;
import E5.h;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.d;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GetFileTask extends TaskBase {
    public static final String BYTE_ARRAY_STREAM = "byte_array_stream";
    public static final int REASON_CANCEL_TASK = 0;
    public static final int REASON_CRC_ERROR = 2;
    public static final int REASON_LOST_DATA = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f23153l = 8705;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f23154m = 8706;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23155b;
    public OutputStream c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f23156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Param f23157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HandlerThread f23159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f23160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f23161i;
    public final Handler.Callback j;
    public final OnRcspCallback k;
    protected boolean useCrc;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {
        public short lastCrc;
        public int lastOffset;
        public int lastProgress;
        public int totalSize;

        public Param() {
            this.lastOffset = 0;
            this.lastCrc = (short) 0;
            this.lastProgress = -1;
        }

        public void reset() {
            this.totalSize = 0;
            this.lastOffset = 0;
            this.lastCrc = (short) 0;
            this.lastProgress = -1;
        }
    }

    public GetFileTask(RcspOpImpl rcspOpImpl, String str) {
        super(rcspOpImpl);
        this.c = null;
        this.f23156d = new byte[0];
        this.useCrc = true;
        this.f23158f = false;
        final int i3 = 0;
        this.f23161i = new Handler(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.jieli.jl_rcsp.task.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ GetFileTask f23196b;

            {
                this.f23196b = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                switch (i3) {
                    case 0:
                        return this.f23196b.a(message);
                    default:
                        return this.f23196b.b(message);
                }
            }
        });
        final int i10 = 1;
        this.j = new Handler.Callback(this) { // from class: com.jieli.jl_rcsp.task.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ GetFileTask f23196b;

            {
                this.f23196b = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                switch (i10) {
                    case 0:
                        return this.f23196b.a(message);
                    default:
                        return this.f23196b.b(message);
                }
            }
        };
        this.k = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.GetFileTask.4
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i11) {
                if (GetFileTask.this.isRun() && i11 != 1) {
                    GetFileTask.this.onError(8192);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (GetFileTask.this.isRun() && commandBase.getId() == 36) {
                    ReadFileFromDeviceCmd readFileFromDeviceCmd = (ReadFileFromDeviceCmd) commandBase;
                    ReadFileFromDeviceCmd.Param param = (ReadFileFromDeviceCmd.Param) readFileFromDeviceCmd.getParam();
                    if (param == null) {
                        return;
                    }
                    byte b10 = param.op;
                    if (b10 == -128) {
                        byte b11 = ((ReadFileFromDeviceCmd.StopParam) param).ret;
                        if (b11 != 0) {
                            BaseError baseErrorBuildResponseBadResult = GetFileTask.this.buildResponseBadResult(readFileFromDeviceCmd.getId(), b11);
                            GetFileTask.this.onError(baseErrorBuildResponseBadResult.getSubCode(), baseErrorBuildResponseBadResult.getMessage());
                        } else if (GetFileTask.this.f23160h != null && !GetFileTask.this.f23160h.sendEmptyMessage(GetFileTask.f23154m)) {
                            JL_Log.w(GetFileTask.this.tag, "MSG_READ_FINISH", "lost message.");
                        }
                    } else if (b10 == -127) {
                        GetFileTask.this.b(((ReadFileFromDeviceCmd.CancelParam) param).reason);
                    }
                    readFileFromDeviceCmd.setOpCodeSn(commandBase.getOpCodeSn());
                    readFileFromDeviceCmd.setStatus(0);
                    readFileFromDeviceCmd.setParam(new ReadFileFromDeviceCmd.Param(((ReadFileFromDeviceCmd.Param) readFileFromDeviceCmd.getParam()).op));
                    GetFileTask.this.mRcspOp.sendCommandResponse(bluetoothDevice, readFileFromDeviceCmd, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (GetFileTask.this.isRun() && commandBase.getId() == 1) {
                    DataCmd dataCmd = (DataCmd) commandBase;
                    if (((DataParam) dataCmd.getParam()).getXmOpCode() != 36) {
                        return;
                    }
                    byte[] data = ((DataParam) dataCmd.getParam()).getData();
                    if (GetFileTask.this.f23160h == null || GetFileTask.this.f23160h.sendMessage(GetFileTask.this.f23160h.obtainMessage(GetFileTask.f23153l, data))) {
                        return;
                    }
                    JL_Log.w(GetFileTask.this.tag, "MSG_RECEIVE_DATA", "lost message.");
                }
            }
        };
        this.f23155b = str;
        this.f23157e = new Param();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(int i3) {
        onError(i3, null);
    }

    private void release() {
        this.mDeviceStatusManager.updateFileTransfer(getConnectedDevice(), false);
        this.f23157e.reset();
        this.f23158f = false;
        this.mRcspOp.unregisterOnRcspCallback(this.k);
        this.f23161i.removeCallbacksAndMessages(null);
        Handler handler = this.f23160h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f23160h = null;
        }
        HandlerThread handlerThread = this.f23159g;
        if (handlerThread != null && !handlerThread.isInterrupted()) {
            this.f23159g.quit();
        }
        this.f23159g = null;
        OutputStream outputStream = this.c;
        if (outputStream != null) {
            try {
                outputStream.flush();
                this.c.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            } finally {
                this.c = null;
            }
        }
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        a(b10, (String) null);
    }

    public abstract ReadFileFromDeviceCmd.Param createParam(BluetoothDevice bluetoothDevice);

    public byte[] getCacheData() {
        return this.f23156d;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
            return;
        }
        if (isFileTransfer()) {
            JL_Log.w(this.tag, "start", "SDK in file transfer.");
            onError(4352);
            return;
        }
        if (isDeviceInCalling()) {
            onError(12545);
            return;
        }
        b();
        HandlerThread handlerThread = new HandlerThread("ReadFileThread");
        this.f23159g = handlerThread;
        handlerThread.start();
        this.f23160h = new Handler(this.f23159g.getLooper(), this.j);
        if (BYTE_ARRAY_STREAM.equals(this.f23155b)) {
            this.c = new ByteArrayOutputStream();
        } else {
            try {
                this.c = new FileOutputStream(this.f23155b);
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                onError(4097, RcspUtil.formatString("%s File not found.", WatchError.getErrorDesc(4097)));
                return;
            }
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(int i3, String str) {
        JL_Log.e(this.tag, "onError ", d.d(i3, "code = ", ", ", str));
        release();
        if (str == null) {
            callbackError(i3);
        } else {
            callbackError(i3, str);
        }
    }

    public final void c() {
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new ReadFileFromDeviceCmd(createParam(getConnectedDevice())), new CustomRcspActionCallback("ReadFileFromDevice", new OnOperationCallback<ReadFileFromDeviceCmd.StartResponse>() { // from class: com.jieli.jl_rcsp.task.GetFileTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                GetFileTask.this.onError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(ReadFileFromDeviceCmd.StartResponse startResponse) {
                GetFileTask.this.f23157e.totalSize = startResponse.size;
                GetFileTask.this.f23157e.lastCrc = (short) 0;
                GetFileTask.this.f23161i.removeMessages(4386);
                GetFileTask.this.f23161i.sendEmptyMessageDelayed(4386, TaskBase.TIMEOUT);
            }
        }, new IHandleResult<ReadFileFromDeviceCmd.StartResponse, ReadFileFromDeviceCmd>() { // from class: com.jieli.jl_rcsp.task.GetFileTask.2
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice, ReadFileFromDeviceCmd readFileFromDeviceCmd) {
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public ReadFileFromDeviceCmd.StartResponse handleResult(BluetoothDevice bluetoothDevice, ReadFileFromDeviceCmd readFileFromDeviceCmd) {
                if (readFileFromDeviceCmd != null && readFileFromDeviceCmd.getStatus() == 0 && (readFileFromDeviceCmd.getResponse() instanceof ReadFileFromDeviceCmd.StartResponse)) {
                    return (ReadFileFromDeviceCmd.StartResponse) readFileFromDeviceCmd.getResponse();
                }
                return null;
            }
        }));
    }

    public final /* synthetic */ boolean b(Message message) {
        if (message == null) {
            return false;
        }
        int i3 = message.what;
        if (i3 != 8705) {
            if (i3 != 8706) {
                return true;
            }
            a();
            return true;
        }
        Object obj = message.obj;
        if (!(obj instanceof byte[])) {
            return true;
        }
        a((byte[]) obj);
        return true;
    }

    public final /* synthetic */ boolean a(Message message) {
        if (message.what != 4386) {
            return true;
        }
        JL_Log.w(this.tag, "MSG_WAITING_FOR_DATA_TIMEOUT", "");
        onError(12290, "Waiting for data timeout.");
        return true;
    }

    public final void a(final int i3, final String str) {
        if (isRun() && this.f23158f) {
            JL_Log.w(this.tag, "cancelBigFileTransfer", d.d(i3, "reason : ", ", ", str));
            this.f23158f = true;
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new ReadFileFromDeviceCmd(new ReadFileFromDeviceCmd.CancelParam(CHexConver.intToByte(i3))), new BooleanRcspActionCallback("cancelBigFileTransfer", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.GetFileTask.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    GetFileTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    int i10 = i3;
                    if (i10 != 0) {
                        GetFileTask.this.onError(i10, str);
                    } else {
                        GetFileTask.this.b(0);
                    }
                }
            }));
        }
    }

    public final void b() {
        this.f23157e.reset();
        this.f23156d = new byte[0];
        this.f23158f = false;
        this.mRcspOp.registerOnRcspCallback(this.k);
        this.mDeviceStatusManager.updateFileTransfer(getConnectedDevice(), true);
        callbackBegin();
    }

    public final void b(int i3) {
        release();
        callbackCancel(i3);
    }

    public final void a(byte[] bArr) {
        byte[] bArr2;
        ByteBuffer byteBuffer;
        if (!isRun() || bArr == null || bArr.length < 4) {
            return;
        }
        this.f23161i.removeMessages(4386);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int i3 = byteBufferWrap.getInt();
        String str = this.tag;
        StringBuilder sbP = c.p(i3, "offset = ", ", lastOffset = ");
        sbP.append(this.f23157e.lastOffset);
        sbP.append(", data size = ");
        sbP.append(bArr.length);
        JL_Log.d(str, "onData", sbP.toString());
        Param param = this.f23157e;
        if (param.lastOffset == 0) {
            param.lastOffset = i3;
        }
        int i10 = param.lastOffset;
        if (i10 != i3) {
            a(1, RcspUtil.formatString("Offset does not match. sdk count offset = %d, firmware return offset = %d.", Integer.valueOf(i10), Integer.valueOf(i3)));
            return;
        }
        int i11 = (int) (((i10 * 1.0f) / param.totalSize) * 100.0f);
        if (param.lastProgress != i11) {
            param.lastProgress = i11;
            this.f23161i.post(new h(this, i11, 6));
        }
        if (this.useCrc) {
            short s10 = byteBufferWrap.getShort();
            bArr2 = new byte[byteBufferWrap.remaining()];
            byteBuffer = byteBufferWrap.get(bArr2);
            Param param2 = this.f23157e;
            param2.lastCrc = CryptoUtil.CRC16(bArr2, param2.lastCrc);
            JL_Log.d(this.tag, "onData", RcspUtil.formatString("crc = %d(0x%X), lastCrc = %d(0x%X)", Short.valueOf(s10), Short.valueOf(s10), Short.valueOf(this.f23157e.lastCrc), Short.valueOf(this.f23157e.lastCrc)));
            short s11 = this.f23157e.lastCrc;
            if (s10 != s11) {
                a(2, RcspUtil.formatString("CRC error. data crc = 0x%X, firmware return crc = 0x%X", Short.valueOf(s11), Short.valueOf(s10)));
                return;
            }
        } else {
            bArr2 = new byte[byteBufferWrap.remaining()];
            byteBuffer = byteBufferWrap.get(bArr2);
        }
        try {
            this.c.write(bArr2);
            this.f23157e.lastOffset = i3 + bArr2.length;
            JL_Log.d(this.tag, "onData", "buf size = " + bArr2.length + ", lastOffset = " + this.f23157e.lastOffset);
            this.f23161i.sendEmptyMessageDelayed(4386, (long) TaskBase.TIMEOUT);
            byteBuffer.rewind();
        } catch (IOException e10) {
            e10.printStackTrace();
            a(1, "IO exception : " + e10.getMessage());
        }
    }

    public final /* synthetic */ void a(int i3) {
        callbackProgress(i3);
    }

    public final void a() {
        long length;
        if (isRun()) {
            OutputStream outputStream = this.c;
            if (outputStream instanceof ByteArrayOutputStream) {
                byte[] byteArray = ((ByteArrayOutputStream) outputStream).toByteArray();
                this.f23156d = byteArray;
                length = byteArray.length;
            } else {
                length = outputStream instanceof FileOutputStream ? new File(this.f23155b).length() : 0L;
            }
            if (length != this.f23157e.totalSize) {
                onError(16387, "Data loss. Firmware return data size = " + this.f23157e.totalSize + ", Actual received data size = " + length);
                return;
            }
            JL_Log.i(this.tag, "onFinish", "Reading file completed. " + this.f23155b);
            release();
            callbackProgress(100);
            callbackFinish();
        }
    }
}
