package com.jieli.jl_rcsp.task.nfc;

import C4.i;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.data.DataCmd;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationNoResponseCmd;
import com.jieli.jl_rcsp.model.device.NfcMsg;
import com.jieli.jl_rcsp.model.parameter.DataParam;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.tool.BooleanNfcActionCallback;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NfcSyncTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothDevice f23238b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ByteArrayOutputStream f23239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<NfcMsg> f23240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f23241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OnRcspCallback f23242g;

    public NfcSyncTask(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice, int i3) throws RuntimeException {
        super(rcspOpImpl);
        this.f23239d = new ByteArrayOutputStream();
        this.f23240e = new ArrayList();
        this.f23241f = new Handler(Looper.getMainLooper(), new i(this, 9));
        this.f23242g = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.task.nfc.NfcSyncTask.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (NfcSyncTask.this.isRun() && commandBase.getId() == 164 && (commandBase instanceof NFCOperationNoResponseCmd) && ((NFCOperationNoResponseCmd.Param) ((NFCOperationNoResponseCmd) commandBase).getParam()).getOp() == 1) {
                    NfcSyncTask.this.b();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (NfcSyncTask.this.isRun() && commandBase.getId() == 1) {
                    DataCmd dataCmd = (DataCmd) commandBase;
                    if (((DataParam) dataCmd.getParam()).getXmOpCode() != 164) {
                        return;
                    }
                    NfcSyncTask.this.a(((DataParam) dataCmd.getParam()).getData());
                }
            }
        };
        this.f23238b = bluetoothDevice;
        this.c = i3;
    }

    private void c() {
        this.mRcspOp.registerOnRcspCallback(this.f23242g);
        this.f23239d.reset();
        callbackBegin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(int i3, String str) {
        JL_Log.e(this.tag, "onError", d.d(i3, "code : ", ", ", str));
        release();
        if (str == null) {
            callbackError(i3);
        } else {
            callbackError(i3, str);
        }
    }

    private void release() {
        this.f23239d.reset();
        this.mRcspOp.unregisterOnRcspCallback(this.f23242g);
        this.f23241f.removeCallbacksAndMessages(null);
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        isRun();
    }

    public List<NfcMsg> getNfcMsgs() {
        return this.f23240e;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (!isRun()) {
            JL_Log.e(this.tag, "start", "Task is in progress.");
            return;
        }
        JL_Log.d(this.tag, "start", "");
        c();
        this.mRcspOp.sendRcspCommand(this.f23238b, CommandBuilder.buildStartNFCInfoSyncCmd(this.c), new BooleanNfcActionCallback("StartNFCInfoSync", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.task.nfc.NfcSyncTask.1
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                NfcSyncTask.this.onError(baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcSyncTask.this.f23241f.removeMessages(4386);
                NfcSyncTask.this.f23241f.sendEmptyMessageDelayed(4386, TaskBase.TIMEOUT);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        byte[] byteArray = this.f23239d.toByteArray();
        this.f23240e = b(byteArray);
        JL_Log.e(this.tag, "onFinish", "data len : " + byteArray.length);
        release();
        callbackFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(Message message) {
        if (message.what != 4386) {
            return true;
        }
        JL_Log.e(this.tag, "MSG_WAITING_FOR_DATA_TIMEOUT", "");
        callbackError(12290);
        return true;
    }

    public final List<NfcMsg> b(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        JL_Log.d(this.tag, "parseNfcMsgList", "data = " + CHexConver.byte2HexStr(bArr));
        if (bArr.length > 44) {
            int i3 = 0;
            while (i3 < bArr.length) {
                int i10 = i3 + 42;
                int i11 = i3 + 44;
                if (bArr.length <= i11) {
                    break;
                }
                int iBytesToInt = CHexConver.bytesToInt(bArr, i10, 2);
                JL_Log.d(this.tag, "parseNfcMsgList", d1.k(iBytesToInt, i10, "nfcHeadLen = ", ", start = "));
                if (bArr.length < i11 + iBytesToInt) {
                    break;
                }
                int i12 = iBytesToInt + 44;
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, i3, bArr2, 0, i12);
                i3 += i12;
                NfcMsg nfcMsg = NfcMsg.parseNfcMsg(bArr2);
                JL_Log.d(this.tag, "parseNfcMsgList", "nfcMsg = " + nfcMsg);
                if (nfcMsg != null) {
                    arrayList.add(nfcMsg);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(byte[] bArr) {
        if (!isRun() || bArr == null || bArr.length == 0) {
            return;
        }
        this.f23241f.removeMessages(4386);
        try {
            JL_Log.d(this.tag, "onData", "outputStream size =  " + this.f23239d.size() + ", data = " + CHexConver.byte2HexStr(bArr));
            this.f23239d.write(bArr);
            this.f23241f.sendEmptyMessageDelayed(4386, (long) TaskBase.TIMEOUT);
        } catch (IOException e10) {
            e10.printStackTrace();
            callbackError(16389, "IO Exception = " + e10.getMessage());
        }
    }
}
