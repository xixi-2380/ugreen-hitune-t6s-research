package com.jieli.jl_rcsp.task;

import C4.i;
import D0.c;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.jieli.jl_bt_ota.impl.e;
import com.jieli.jl_filebrowse.FileBrowseManager;
import com.jieli.jl_filebrowse.bean.Folder;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_rcsp.constant.WatchError;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.NotifyPrepareEnvCmd;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.file_op.CancelLargeFileTransferCmd;
import com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd;
import com.jieli.jl_rcsp.model.command.file_op.LargeFileTransferGetNameCmd;
import com.jieli.jl_rcsp.model.command.file_op.LargeFileTransferOpCmd;
import com.jieli.jl_rcsp.model.command.file_op.StartLargeFileTransferCmd;
import com.jieli.jl_rcsp.model.command.file_op.StopLargeFileTransferCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.model.parameter.LargeFileTransferOpParam;
import com.jieli.jl_rcsp.model.parameter.StartLargeFileTransferParam;
import com.jieli.jl_rcsp.model.response.StartLargeFileTransferResponse;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class TransferTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23168b;
    public final CacheVar c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Param f23169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f23170e;
    protected ExecutorService executor;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OnRcspCallback f23171f;
    public int maxRenameCount;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CacheVar {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f23180l = 50;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RandomAccessFile f23181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public short f23182b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f23183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f23184e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f23185f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final LinkedBlockingQueue<SendData> f23186g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f23187h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f23188i;
        public long j;
        public long k;

        public CacheVar() {
            this.f23185f = 0;
            this.f23186g = new LinkedBlockingQueue<>();
            this.j = -1L;
            this.k = 50L;
        }

        public void a() {
            RandomAccessFile randomAccessFile = this.f23181a;
            if (randomAccessFile != null) {
                try {
                    try {
                        randomAccessFile.close();
                        this.f23181a = null;
                    } catch (IOException e10) {
                        throw new RuntimeException(e10);
                    }
                } catch (Throwable th) {
                    this.f23181a = null;
                    throw th;
                }
            }
        }

        public void b() {
            this.c = 0;
            this.f23183d = 0L;
            this.f23184e = 0;
            this.f23185f = 0;
            this.f23187h = false;
            this.f23188i = 0L;
            this.j = -1L;
            this.k = 50L;
            this.f23186g.clear();
            a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param {
        public int devHandler;
        public String outputDirPath;
        public boolean appHasCrc16 = true;
        public boolean useFlash = false;
        public boolean isOtherEncode = false;
        public String encodeType = StandardCharsets.UTF_16LE.name();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f23189a = false;

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Param{devHandler=");
            sb2.append(this.devHandler);
            sb2.append(", appHasCrc16=");
            sb2.append(this.appHasCrc16);
            sb2.append(", useFlash=");
            sb2.append(this.useFlash);
            sb2.append(", firmwareHasCrc16=");
            sb2.append(this.f23189a);
            sb2.append(", isOtherEncode=");
            sb2.append(this.isOtherEncode);
            sb2.append(", encodeType=");
            sb2.append(this.encodeType);
            sb2.append(", outputDirPath=");
            return o.t(sb2, this.outputDirPath, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SendData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f23191b;

        public SendData(int i3, byte[] bArr) {
            this.f23190a = i3;
            this.f23191b = bArr;
        }
    }

    public TransferTask(RcspOpImpl rcspOpImpl, String str, Param param) throws RuntimeException {
        super(rcspOpImpl);
        this.maxRenameCount = 9;
        this.executor = Executors.newSingleThreadExecutor();
        this.f23170e = new Handler(Looper.getMainLooper(), new i(this, 7));
        this.f23171f = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.TransferTask.8
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (TransferTask.this.isRun() && i3 != 1) {
                    TransferTask.this.onError(8192, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (!TransferTask.this.isRun() || commandBase == null) {
                    return;
                }
                switch (commandBase.getId()) {
                    case 28:
                        StopLargeFileTransferCmd stopLargeFileTransferCmd = (StopLargeFileTransferCmd) commandBase;
                        StopLargeFileTransferCmd.Param param2 = (StopLargeFileTransferCmd.Param) stopLargeFileTransferCmd.getParam();
                        if (param2 != null) {
                            int reason = param2.getReason();
                            stopLargeFileTransferCmd.setParam(null);
                            stopLargeFileTransferCmd.setStatus(0);
                            TransferTask.this.mRcspOp.sendCommandResponse(bluetoothDevice, stopLargeFileTransferCmd, null);
                            TransferTask.this.a(reason);
                            break;
                        }
                        break;
                    case 29:
                        LargeFileTransferOpCmd largeFileTransferOpCmd = (LargeFileTransferOpCmd) commandBase;
                        if (TransferTask.this.c.c != 0) {
                            TransferTask.this.a(largeFileTransferOpCmd);
                        } else {
                            JL_Log.e(TransferTask.this.tag, "onRcspCommand", "mtu is 0");
                        }
                        break;
                    case 30:
                        CancelLargeFileTransferCmd cancelLargeFileTransferCmd = (CancelLargeFileTransferCmd) commandBase;
                        cancelLargeFileTransferCmd.setParam(null);
                        cancelLargeFileTransferCmd.setStatus(0);
                        TransferTask.this.mRcspOp.sendCommandResponse(bluetoothDevice, cancelLargeFileTransferCmd, null);
                        TransferTask.this.f();
                        break;
                    case 32:
                        TransferTask.this.a((LargeFileTransferGetNameCmd) commandBase);
                        break;
                }
            }
        };
        if (param == null) {
            throw new RuntimeException("TransferTask.Param can not be null.");
        }
        this.f23169d = param;
        JL_Log.d(this.tag, "init", param + ", class = " + this);
        this.c = new CacheVar();
        setPath(str);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new CancelLargeFileTransferCmd(), new BooleanRcspActionCallback("cancel", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.1
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.f();
                }
            }));
        }
    }

    public String getPath() {
        return this.f23168b;
    }

    public final void i() {
        if (isRun()) {
            Param param = this.f23169d;
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DeviceExtendParamCmd(new DeviceExtendParamCmd.FileTransferParam(param.devHandler, param.appHasCrc16)), new CustomRcspActionCallback("readExternParam", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.4
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.f23169d.f23189a = bool.booleanValue();
                    TransferTask.this.k();
                }
            }, new IHandleResult<Boolean, DeviceExtendParamCmd>() { // from class: com.jieli.jl_rcsp.task.TransferTask.5
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public int hasResult(BluetoothDevice bluetoothDevice, DeviceExtendParamCmd deviceExtendParamCmd) {
                    return 0;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
                public Boolean handleResult(BluetoothDevice bluetoothDevice, DeviceExtendParamCmd deviceExtendParamCmd) {
                    return (deviceExtendParamCmd == null || !(deviceExtendParamCmd.getResponse() instanceof DeviceExtendParamCmd.FileTransferResponse)) ? Boolean.FALSE : Boolean.valueOf(((DeviceExtendParamCmd.FileTransferResponse) deviceExtendParamCmd.getResponse()).hasCrc16);
                }
            }));
        }
    }

    public final void j() {
        if (isRun()) {
            JL_Log.d(this.tag, "startFileTransferFlow", "" + this.f23169d);
            if (!this.f23169d.useFlash) {
                h();
                return;
            }
            File file = new File(this.f23168b);
            a("/" + file.getName(), (int) file.length());
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0090  */
    public final void k() {
        int iIndexOf;
        if (isRun()) {
            JL_Log.d(this.tag, "startTransferActual", "path = " + this.f23168b);
            File file = new File(this.f23168b);
            if (!file.exists() || file.isDirectory() || file.length() == 0) {
                onError(4097, RcspUtil.formatString("Path is invalid. path = " + this.f23168b, new Object[0]));
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(RcspUtil.formatString("%08x", Integer.valueOf((file.getName() + file.lastModified()).hashCode())));
            sb2.append(".tmp\u0000");
            String string = sb2.toString();
            String str = this.f23169d.outputDirPath;
            if (str == null) {
                iIndexOf = -1;
            } else {
                String str2 = File.separator;
                if (str.startsWith(str2)) {
                    iIndexOf = this.f23169d.outputDirPath.indexOf(str2);
                } else {
                    iIndexOf = -1;
                }
            }
            String strSubstring = iIndexOf == -1 ? this.f23169d.outputDirPath : this.f23169d.outputDirPath.substring(iIndexOf);
            if (strSubstring != null && !strSubstring.isEmpty()) {
                String str3 = File.separator;
                string = strSubstring.endsWith(str3) ? o.m(strSubstring, string) : o.o(strSubstring, str3, string);
            }
            JL_Log.d(this.tag, "startTransferActual", "tempPath --->" + string);
            byte[] bytes = string.getBytes();
            CacheVar cacheVar = this.c;
            a(bytes, cacheVar.f23185f, cacheVar.f23182b);
        }
    }

    public void onError(int i3) {
        onError(i3, null);
    }

    public void release() {
        this.mDeviceStatusManager.updateFileTransfer(getConnectedDevice(), false);
        this.c.b();
        this.mRcspOp.unregisterOnRcspCallback(this.f23171f);
        this.f23170e.removeCallbacksAndMessages(null);
        if (this.executor.isShutdown()) {
            return;
        }
        this.executor.shutdownNow();
    }

    public void setPath(String str) {
        this.f23168b = str;
        int iLastIndexOf = str.lastIndexOf(File.separator);
        if (iLastIndexOf != -1) {
            if (str.length() - (iLastIndexOf + 1) > 9) {
                this.maxRenameCount = 32;
            } else {
                this.maxRenameCount = 9;
            }
        }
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
        } else if (isDeviceInCalling()) {
            JL_Log.w(this.tag, "start", "Device in calling.");
            onError(12545);
        } else {
            if (this.executor.isShutdown()) {
                this.executor = Executors.newSingleThreadExecutor();
            }
            g();
            a();
        }
    }

    private void g() {
        this.c.b();
        this.mRcspOp.registerOnRcspCallback(this.f23171f);
        this.mDeviceStatusManager.updateFileTransfer(getConnectedDevice(), true);
        callbackBegin();
    }

    public final long b() {
        return System.currentTimeMillis();
    }

    public final SDCardBean c() {
        List<SDCardBean> onlineDev = FileBrowseManager.getInstance().getOnlineDev();
        if (onlineDev != null && !onlineDev.isEmpty()) {
            for (SDCardBean sDCardBean : onlineDev) {
                if (sDCardBean.getDevHandler() == this.f23169d.devHandler) {
                    return sDCardBean;
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void d() {
        FileInputStream fileInputStream;
        File file = new File(this.f23168b);
        if (file.exists() && !file.isDirectory()) {
            long j = 0;
            if (file.length() != 0) {
                long jB = b();
                FileInputStream fileInputStream2 = null;
                try {
                    try {
                        try {
                            this.c.f23181a = new RandomAccessFile(file, "r");
                            this.c.f23185f = (int) file.length();
                            fileInputStream = new FileInputStream(file);
                            try {
                                long jAvailable = fileInputStream.available();
                                byte[] bArr = new byte[2048];
                                short sCRC16 = 0;
                                while (true) {
                                    int i3 = fileInputStream.read(bArr);
                                    if (i3 == -1) {
                                        break;
                                    }
                                    byte[] bArr2 = new byte[i3];
                                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                                    sCRC16 = CryptoUtil.CRC16(bArr2, sCRC16);
                                    j += (long) i3;
                                }
                                long jA = a(jB);
                                this.c.f23182b = sCRC16;
                                JL_Log.d(this.tag, "countFileCrc", RcspUtil.formatString("Take data time = %d, file len = %d, file size = %d, data size = %d, crc = %d(0x%X)", Long.valueOf(jA), Integer.valueOf(this.c.f23185f), Long.valueOf(jAvailable), Long.valueOf(j), Short.valueOf(sCRC16), Short.valueOf(sCRC16)));
                                CacheVar cacheVar = this.c;
                                if (cacheVar.f23185f != j) {
                                    cacheVar.f23185f = (int) j;
                                }
                                j();
                                fileInputStream.close();
                                return;
                            } catch (Exception e10) {
                                e = e10;
                                fileInputStream2 = fileInputStream;
                                e.printStackTrace();
                                this.f23170e.post(new e(1, this, e));
                                if (fileInputStream2 != null) {
                                    fileInputStream2.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                if (fileInputStream == null) {
                                    throw th2;
                                }
                                try {
                                    fileInputStream.close();
                                    throw th2;
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                    throw th2;
                                }
                            }
                        } catch (Exception e12) {
                            e = e12;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = fileInputStream2;
                    }
                } catch (IOException e13) {
                    e13.printStackTrace();
                    return;
                }
            }
        }
        onError(4097, RcspUtil.formatString("Path is invalid. path = " + this.f23168b, new Object[0]));
    }

    public final void e() {
        if (!this.c.f23186g.isEmpty()) {
            SendData sendDataPoll = this.c.f23186g.poll();
            if (sendDataPoll == null) {
                return;
            }
            a(sendDataPoll.f23190a, sendDataPoll.f23191b, new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.7
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.e();
                }
            });
            return;
        }
        this.c.f23187h = false;
        if (isRun()) {
            this.f23170e.removeMessages(4386);
            this.f23170e.sendEmptyMessageDelayed(4386, TaskBase.TIMEOUT);
        }
    }

    public final void f() {
        release();
        callbackCancel(0);
    }

    public final void h() {
        if (isRun()) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), new NotifyPrepareEnvCmd(new NotifyPrepareEnvCmd.NotifyPrepareTransferLargeFileParam()), new BooleanRcspActionCallback("prepareBigFileTransferEnv", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.3
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    DeviceInfo deviceInfo = TransferTask.this.mRcspOp.getDeviceInfo();
                    if (deviceInfo == null || deviceInfo.isSupportPackageCrc16()) {
                        TransferTask.this.i();
                    } else {
                        TransferTask.this.k();
                    }
                }
            }));
        }
    }

    public void onError(int i3, String str) {
        release();
        if (str == null) {
            callbackError(i3);
        } else {
            callbackError(i3, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(Message message) {
        if (message.what != 4386) {
            return true;
        }
        onError(12290);
        return true;
    }

    public final long a(long j) {
        return b() - j;
    }

    public final void a(LargeFileTransferGetNameCmd largeFileTransferGetNameCmd) {
        if (isRun()) {
            this.f23170e.removeMessages(4386);
            this.f23170e.sendEmptyMessageDelayed(4386, TaskBase.TIMEOUT);
            String name = new File(this.f23168b).getName();
            String str = this.tag;
            StringBuilder sbS = c.s("File name = ", name, ", retryName = ");
            sbS.append(this.c.f23184e);
            JL_Log.d(str, "onGetName", sbS.toString());
            largeFileTransferGetNameCmd.setParam(new LargeFileTransferGetNameCmd.Param(name, this.c.f23184e).setOtherEncode(this.f23169d.isOtherEncode).setEncodeType(this.f23169d.encodeType));
            largeFileTransferGetNameCmd.setStatus(this.c.f23184e >= this.maxRenameCount ? 1 : 0);
            largeFileTransferGetNameCmd.setOpCodeSn(largeFileTransferGetNameCmd.getOpCodeSn());
            this.mRcspOp.sendCommandResponse(getConnectedDevice(), largeFileTransferGetNameCmd, null);
            if (this.f23169d.useFlash) {
                return;
            }
            CacheVar cacheVar = this.c;
            int i3 = cacheVar.f23184e;
            if (i3 >= this.maxRenameCount) {
                onError(16898);
            } else {
                cacheVar.f23184e = i3 + 1;
            }
        }
    }

    public final void a(int i3) {
        Folder currentReadFile;
        int i10;
        long jA = a(this.c.f23183d);
        JL_Log.i(this.tag, "onStop", "Transfer file take time -->" + jA + ", reason = " + i3);
        if (i3 != 0) {
            if (i3 == 1) {
                i10 = WatchError.ERR_FAT_WRITE;
            } else if (i3 == 2) {
                i10 = WatchError.ERR_DATA_OVER_LIMIT;
            } else if (i3 != 3) {
                i10 = i3 != 4 ? 12293 : 16897;
            } else {
                i10 = 12544;
            }
            onError(i10, WatchError.getErrorDesc(i10));
            return;
        }
        JL_Log.i(this.tag, "onStop", "Transfer of large file is complete.");
        SDCardBean sDCardBeanC = c();
        if (sDCardBeanC != null && (currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(sDCardBeanC)) != null) {
            currentReadFile.setLoadFinished(false);
        }
        release();
        callbackProgress(100);
        callbackFinish();
    }

    public final void a() {
        try {
            this.executor.execute(new com.facebook.react.packagerconnection.a(this, 13));
        } catch (Exception e10) {
            e10.printStackTrace();
            onError(16389, "Exception : " + e10.getMessage());
        }
    }

    public final /* synthetic */ void a(Exception exc) {
        onError(16389, "IO Exception : " + exc.getMessage());
    }

    public final void a(String str, int i3) {
        if (isRun()) {
            this.mRcspOp.sendRcspCommand(getConnectedDevice(), CommandBuilder.buildExternalFlashInsertNewFileStartCmd(str, i3), new BooleanRcspActionCallback("startCreateFlashFile", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.TransferTask.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    TransferTask.this.h();
                }
            }));
        }
    }

    public final void a(byte[] bArr, int i3, short s10) {
        JL_Log.d(this.tag, "startBigFileTransfer", RcspUtil.formatString("size = %d, crc16 = %d(0x%X)", Integer.valueOf(i3), Short.valueOf(s10), Short.valueOf(s10)));
        long jB = b();
        CacheVar cacheVar = this.c;
        cacheVar.f23183d = jB;
        cacheVar.f23188i = jB;
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new StartLargeFileTransferCmd(new StartLargeFileTransferParam(bArr, i3, s10)), new RcspCommandCallback<StartLargeFileTransferCmd>() { // from class: com.jieli.jl_rcsp.task.TransferTask.6
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                JL_Log.e(TransferTask.this.tag, "startBigFileTransfer", "onErrCode ---> " + baseError);
                TransferTask.this.onError(baseError.getSubCode(), baseError.getMessage());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, StartLargeFileTransferCmd startLargeFileTransferCmd) {
                if (startLargeFileTransferCmd.getStatus() != 0) {
                    short transferMtu = ((StartLargeFileTransferResponse) startLargeFileTransferCmd.getResponse()).getTransferMtu();
                    onErrCode(bluetoothDevice, transferMtu != 0 ? TransferTask.this.buildResponseBadResult(startLargeFileTransferCmd.getId(), transferMtu) : TransferTask.this.buildResponseBadState(startLargeFileTransferCmd.getId(), startLargeFileTransferCmd.getStatus()));
                    return;
                }
                TransferTask.this.c.c = ((StartLargeFileTransferResponse) startLargeFileTransferCmd.getResponse()).getTransferMtu();
                JL_Log.d(TransferTask.this.tag, "startBigFileTransfer", "transferMtu = " + TransferTask.this.c.c);
                if (TransferTask.this.c.c <= 0) {
                    onErrCode(bluetoothDevice, new BaseError(4097, RcspUtil.formatString("Device[%s] return an invalid mtu : %d.", bluetoothDevice, Integer.valueOf(TransferTask.this.c.c))));
                } else {
                    TransferTask.this.f23170e.removeMessages(4386);
                    TransferTask.this.f23170e.sendEmptyMessageDelayed(4386, TaskBase.TIMEOUT);
                }
            }
        });
    }

    public final void a(int i3, byte[] bArr, OnOperationCallback<Boolean> onOperationCallback) {
        DataParam dataParam = new DataParam(bArr);
        dataParam.setXmOpCode(i3);
        this.mRcspOp.sendRcspCommand(getConnectedDevice(), new DataCmd(dataParam), new BooleanRcspActionCallback("sendData", onOperationCallback));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(LargeFileTransferOpCmd largeFileTransferOpCmd) {
        int i3 = this.c.c;
        if (!isRun() || i3 <= 0 || this.c.f23181a == null) {
            return;
        }
        LargeFileTransferOpParam largeFileTransferOpParam = (LargeFileTransferOpParam) largeFileTransferOpCmd.getParam();
        int offset = largeFileTransferOpParam.getOffset();
        short buffer = largeFileTransferOpParam.getBuffer();
        long jA = a(this.c.f23188i);
        CacheVar cacheVar = this.c;
        if (cacheVar.j == offset && jA < cacheVar.k) {
            JL_Log.w(this.tag, "pullData", RcspUtil.formatString("Received same packet.Skip! offset = %d, take time = %d, limit = %d", Integer.valueOf(offset), Long.valueOf(jA), Long.valueOf(this.c.k)));
            return;
        }
        this.f23170e.removeMessages(4386);
        if (offset > 512) {
            int i10 = this.c.f23185f;
            float f10 = i10 == 0 ? CropImageView.DEFAULT_ASPECT_RATIO : (offset * 100.0f) / i10;
            callbackProgress((int) (f10 <= 100.0f ? f10 : 100.0f));
        }
        try {
            try {
                this.executor.execute(new com.jieli.bluetooth_connect.data.a(this, offset, buffer, i3, largeFileTransferOpCmd));
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                exc.printStackTrace();
                onError(16389, "Exception = " + exc.getMessage());
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final /* synthetic */ void a(final int i3, final int i10, int i11, LargeFileTransferOpCmd largeFileTransferOpCmd) {
        int i12;
        byte[] bArr;
        try {
            CacheVar cacheVar = this.c;
            long j = i3;
            cacheVar.j = j;
            cacheVar.f23188i = b();
            this.c.f23181a.seek(j);
            byte[] bArr2 = new byte[0];
            final int iMin = Math.min(i10, this.c.f23185f - i3);
            if (iMin >= 0) {
                bArr2 = new byte[iMin];
                i12 = this.c.f23181a.read(bArr2);
            } else {
                i12 = -1;
            }
            if (i12 == -1) {
                this.f23170e.post(new Runnable() { // from class: com.jieli.jl_rcsp.task.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23197a.a(i3, iMin, i10);
                    }
                });
                return;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 0, i12);
            this.c.k = (long) Math.max((((double) i12) * 10.0d) / ((double) i11), 10.0d);
            int i13 = 0;
            int i14 = 0;
            while (i13 < i12) {
                int iMin2 = Math.min(i11, i12 - i13);
                int i15 = i13 + iMin2;
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrCopyOfRange, i13, i15);
                Param param = this.f23169d;
                if (param.appHasCrc16 && param.f23189a) {
                    bArr = new byte[iMin2 + 3];
                    short sCRC16 = CryptoUtil.CRC16(bArrCopyOfRange2, (short) 0);
                    bArr[1] = (byte) ((sCRC16 >> 8) & 255);
                    bArr[2] = (byte) (sCRC16 & Http2CodecUtil.MAX_UNSIGNED_BYTE);
                    System.arraycopy(bArrCopyOfRange2, 0, bArr, 3, iMin2);
                } else {
                    bArr = new byte[iMin2 + 1];
                    System.arraycopy(bArrCopyOfRange2, 0, bArr, 1, iMin2);
                }
                bArr[0] = CHexConver.intToByte(i14);
                this.c.f23186g.add(new SendData(largeFileTransferOpCmd.getId(), bArr));
                i14++;
                i13 = i15;
            }
            if (this.c.f23187h) {
                return;
            }
            e();
        } catch (IOException e10) {
            e10.printStackTrace();
            this.f23170e.post(new e(2, this, e10));
        }
    }

    public final /* synthetic */ void a(int i3, int i10, int i11) {
        StringBuilder sbL = d.l(i3, i10, "Failed to read data. offset = ", ", packetSize = ", ", buffer : ");
        sbL.append(i11);
        onError(16389, sbL.toString());
    }

    public final /* synthetic */ void a(IOException iOException) {
        onError(16389, "IO Exception = " + iOException.getMessage());
    }
}
