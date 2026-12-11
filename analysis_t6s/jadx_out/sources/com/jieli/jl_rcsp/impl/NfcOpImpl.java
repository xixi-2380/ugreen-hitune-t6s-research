package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import androidx.compose.foundation.text.o;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.nfc.INfcOp;
import com.jieli.jl_rcsp.interfaces.nfc.OnNfcEventCallback;
import com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener;
import com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd;
import com.jieli.jl_rcsp.model.command.nfc.NFCOperationNoResponseCmd;
import com.jieli.jl_rcsp.model.device.NfcMsg;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.SimpleTaskListener;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.task.nfc.NfcSyncTask;
import com.jieli.jl_rcsp.tool.BooleanNfcActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.NfcEventCbHelper;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NfcOpImpl implements INfcOp {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f23032g = "NfcOpImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f23033a;
    public ITask c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<NfcMsg> f23035d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OnRcspCallback f23037f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NfcEventCbHelper f23034b = new NfcEventCbHelper();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short f23036e = Http2CodecUtil.MAX_UNSIGNED_BYTE;

    /* JADX INFO: renamed from: com.jieli.jl_rcsp.impl.NfcOpImpl$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AnonymousClass7 implements TaskListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TaskListener f23054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BluetoothDevice f23055b;
        public final /* synthetic */ int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f23056d;

        public AnonymousClass7(TaskListener taskListener, BluetoothDevice bluetoothDevice, int i3, String str) {
            this.f23054a = taskListener;
            this.f23055b = bluetoothDevice;
            this.c = i3;
            this.f23056d = str;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            JL_Log.e(NfcOpImpl.f23032g, "startTransferTask", "onBegin >> ");
            TaskListener taskListener = this.f23054a;
            if (taskListener != null) {
                taskListener.onBegin();
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i3) {
            TaskListener taskListener = this.f23054a;
            if (taskListener != null) {
                taskListener.onCancel(i3);
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i3, String str) {
            JL_Log.e(NfcOpImpl.f23032g, "startTransferTask", androidx.media3.common.d.d(i3, "onError = ", ", msg = ", str));
            NfcOpImpl.this.c = null;
            TaskListener taskListener = this.f23054a;
            if (taskListener != null) {
                taskListener.onError(i3, str);
            }
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            JL_Log.e(NfcOpImpl.f23032g, "startTransferTask", "onFinish >> ");
            NfcOpImpl.this.c = null;
            NfcOpImpl.this.f23033a.sendRcspCommand(this.f23055b, CommandBuilder.buildInsertNfcFileEndCmd(this.c, NfcOpImpl.this.a(this.f23056d)), new BooleanNfcActionCallback("InsertNfcFileEnd", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.7.1
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    TaskListener taskListener = AnonymousClass7.this.f23054a;
                    if (taskListener != null) {
                        taskListener.onError(baseError.getSubCode(), baseError.getMessage());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                    NfcOpImpl.this.syncNfcMsg(anonymousClass7.f23055b, anonymousClass7.c, new OnSyncNfcMsgListener() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.7.1.1
                        @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
                        public void onError(BaseError baseError) {
                            TaskListener taskListener = AnonymousClass7.this.f23054a;
                            if (taskListener != null) {
                                taskListener.onError(baseError.getSubCode(), baseError.getMessage());
                            }
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
                        public void onFinish(List<NfcMsg> list) {
                            JL_Log.e(NfcOpImpl.f23032g, "startTransferTask", "success >> list = " + list.size());
                            TaskListener taskListener = AnonymousClass7.this.f23054a;
                            if (taskListener != null) {
                                taskListener.onFinish();
                            }
                        }

                        @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
                        public void onStart() {
                        }
                    });
                }
            }));
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i3) {
            TaskListener taskListener = this.f23054a;
            if (taskListener != null) {
                taskListener.onProgress(i3);
            }
        }
    }

    public NfcOpImpl(RcspOpImpl rcspOpImpl) {
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase.getId() == 164 && (commandBase instanceof NFCOperationNoResponseCmd)) {
                    NFCOperationNoResponseCmd.Param param = (NFCOperationNoResponseCmd.Param) ((NFCOperationNoResponseCmd) commandBase).getParam();
                    if (param instanceof NFCOperationNoResponseCmd.NotifyDefaultNfcParam) {
                        NfcOpImpl.this.f23036e = ((NFCOperationNoResponseCmd.NotifyDefaultNfcParam) param).getId();
                        NfcOpImpl.this.f23034b.onDefaultNfc(bluetoothDevice, NfcOpImpl.this.f23036e);
                    }
                }
            }
        };
        this.f23037f = onRcspCallback;
        if (rcspOpImpl == null) {
            throw new NullPointerException("RcspOpImpl can not be null.");
        }
        this.f23033a = rcspOpImpl;
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void addNfcFile(final BluetoothDevice bluetoothDevice, final String str, final int i3, final TaskListener taskListener) {
        JL_Log.i(f23032g, "addNfcFile", "path : " + str);
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            this.f23033a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildInsertNfcFileCmd(i3, (int) file.length(), file.getName()), new BooleanNfcActionCallback("addNfcFile", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.2
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    JL_Log.i(NfcOpImpl.f23032g, "addNfcFile", "onFailed :: " + baseError);
                    TaskListener taskListener2 = taskListener;
                    if (taskListener2 != null) {
                        taskListener2.onError(baseError.getSubCode(), baseError.getMessage());
                    }
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(Boolean bool) {
                    JL_Log.i(NfcOpImpl.f23032g, "addNfcFile", "onSuccess :: " + bool);
                    NfcOpImpl.this.a(bluetoothDevice, str, i3, taskListener);
                }
            }));
        } else if (taskListener != null) {
            taskListener.onError(4, "File not found.");
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void addOnNfcEventCallback(OnNfcEventCallback onNfcEventCallback) {
        this.f23034b.registerCallback(onNfcEventCallback);
    }

    public void destroy() {
        b();
        this.f23033a.unregisterOnRcspCallback(this.f23037f);
        this.f23034b.release();
        this.f23035d.clear();
        this.f23036e = Http2CodecUtil.MAX_UNSIGNED_BYTE;
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void getDefaultNfc(BluetoothDevice bluetoothDevice, int i3, OnOperationCallback<Short> onOperationCallback) {
        this.f23033a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDefaultNfcOpCmd(i3), new CustomRcspActionCallback("getDefaultNfc", onOperationCallback, new IHandleResult<Short, NFCOperationCmd>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public Short handleResult(BluetoothDevice bluetoothDevice2, NFCOperationCmd nFCOperationCmd) {
                NfcOpImpl.this.f23036e = ((NFCOperationCmd.GetDefaultNfcResponse) nFCOperationCmd.getResponse()).getId();
                NfcOpImpl.this.f23034b.onDefaultNfc(bluetoothDevice2, NfcOpImpl.this.f23036e);
                return Short.valueOf(NfcOpImpl.this.f23036e);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice2, NFCOperationCmd nFCOperationCmd) {
                if (nFCOperationCmd == null) {
                    return 1;
                }
                if (nFCOperationCmd.getStatus() != 1) {
                    return nFCOperationCmd.getStatus();
                }
                if (nFCOperationCmd.getResponse() == 0) {
                    return 1;
                }
                return ((NFCOperationCmd.Response) nFCOperationCmd.getResponse()).getResult();
            }
        }));
    }

    public short getDefaultNfcId() {
        return this.f23036e;
    }

    public NfcMsg getNfcMsgByID(short s10) {
        List<NfcMsg> list = this.f23035d;
        if (list == null) {
            return null;
        }
        for (NfcMsg nfcMsg : list) {
            if (nfcMsg.getId() == s10) {
                return nfcMsg;
            }
        }
        return null;
    }

    public List<NfcMsg> getNfcMsgList() {
        return this.f23035d;
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void modifyNfcMsg(final BluetoothDevice bluetoothDevice, final NFCOperationCmd.ModifyMsgParam modifyMsgParam, final OnOperationCallback<Boolean> onOperationCallback) {
        this.f23033a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildModifyNFCInfoCmd(modifyMsgParam), new BooleanNfcActionCallback("modifyNfcMsg", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.3
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcOpImpl.this.a(bluetoothDevice, modifyMsgParam);
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(bool);
                }
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void removeNfcMsg(final BluetoothDevice bluetoothDevice, int i3, final short s10, final OnOperationCallback<Boolean> onOperationCallback) {
        this.f23033a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildDeleteNFCInfoSyncCmd(i3, s10), new BooleanNfcActionCallback("removeNfcMsg", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.4
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcOpImpl.this.a(bluetoothDevice, s10);
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(bool);
                }
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void removeOnNfcEventCallback(OnNfcEventCallback onNfcEventCallback) {
        this.f23034b.registerCallback(onNfcEventCallback);
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void setDefaultNfc(final BluetoothDevice bluetoothDevice, int i3, final short s10, final OnOperationCallback<Boolean> onOperationCallback) {
        this.f23033a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetDefaultNfcOpCmd(i3, s10), new BooleanNfcActionCallback("setDefaultNfc", new OnOperationCallback<Boolean>() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.6
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onFailed(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(Boolean bool) {
                NfcOpImpl.this.f23036e = s10;
                NfcOpImpl.this.f23034b.onDefaultNfc(bluetoothDevice, NfcOpImpl.this.f23036e);
                OnOperationCallback onOperationCallback2 = onOperationCallback;
                if (onOperationCallback2 != null) {
                    onOperationCallback2.onSuccess(bool);
                }
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.nfc.INfcOp
    public void syncNfcMsg(final BluetoothDevice bluetoothDevice, int i3, final OnSyncNfcMsgListener onSyncNfcMsgListener) {
        a(bluetoothDevice, i3, new OnSyncNfcMsgListener() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.1
            @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
            public void onError(BaseError baseError) {
                OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                if (onSyncNfcMsgListener2 != null) {
                    onSyncNfcMsgListener2.onError(baseError);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
            public void onFinish(List<NfcMsg> list) {
                NfcOpImpl.this.f23035d = list;
                OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                if (onSyncNfcMsgListener2 != null) {
                    onSyncNfcMsgListener2.onFinish(list);
                }
                NfcOpImpl.this.f23034b.onNfcMsgChange(bluetoothDevice, list);
                String str = NfcOpImpl.f23032g;
                StringBuilder sb2 = new StringBuilder("onFinish =  ");
                sb2.append(list == null ? 0 : list.size());
                JL_Log.e(str, "syncNfcMsg", sb2.toString());
            }

            @Override // com.jieli.jl_rcsp.interfaces.nfc.OnSyncNfcMsgListener
            public void onStart() {
                JL_Log.i(NfcOpImpl.f23032g, "syncNfcMsg", "onStart >>>>>>");
                OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                if (onSyncNfcMsgListener2 != null) {
                    onSyncNfcMsgListener2.onStart();
                }
            }
        });
    }

    public final void b() {
        ITask iTask = this.c;
        if (iTask != null) {
            if (iTask.isRun()) {
                this.c.cancel((byte) 0);
            }
            this.c = null;
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, String str, int i3, TaskListener taskListener) {
        ITask iTask = this.c;
        if (iTask != null && iTask.isRun()) {
            if (this.c.isRun()) {
                if (taskListener != null) {
                    taskListener.onError(4352, "Operation is in operation.");
                    return;
                }
                return;
            }
        } else {
            TransferTask.Param param = new TransferTask.Param();
            param.devHandler = i3;
            this.c = new TransferTask(this.f23033a, str, param);
        }
        this.c.setListener(new AnonymousClass7(taskListener, bluetoothDevice, i3, str));
        ((TransferTask) this.c).setPath(str);
        JL_Log.e(f23032g, "startTransferTask", "Task =  " + this.c + " start");
        this.c.start();
    }

    public final String a(String str) {
        if (str == null) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            return str;
        }
        return iLastIndexOf == str.length() + (-1) ? "" : str.substring(iLastIndexOf + 1);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, final OnSyncNfcMsgListener onSyncNfcMsgListener) {
        ITask iTask = this.c;
        if (iTask == null || !iTask.isRun()) {
            NfcSyncTask nfcSyncTask = new NfcSyncTask(this.f23033a, bluetoothDevice, i3);
            this.c = nfcSyncTask;
            nfcSyncTask.setListener(new SimpleTaskListener() { // from class: com.jieli.jl_rcsp.impl.NfcOpImpl.8
                @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                public void onBegin() {
                    OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                    if (onSyncNfcMsgListener2 != null) {
                        onSyncNfcMsgListener2.onStart();
                    }
                }

                @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                public void onError(int i10, String str) {
                    OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                    if (onSyncNfcMsgListener2 != null) {
                        onSyncNfcMsgListener2.onError(new BaseError(i10, str));
                    }
                }

                @Override // com.jieli.jl_rcsp.task.SimpleTaskListener, com.jieli.jl_rcsp.task.TaskListener
                public void onFinish() {
                    OnSyncNfcMsgListener onSyncNfcMsgListener2 = onSyncNfcMsgListener;
                    if (onSyncNfcMsgListener2 != null) {
                        onSyncNfcMsgListener2.onFinish(((NfcSyncTask) NfcOpImpl.this.c).getNfcMsgs());
                    }
                }
            });
        }
        this.c.start();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    public final void a(BluetoothDevice bluetoothDevice, NFCOperationCmd.ModifyMsgParam modifyMsgParam) {
        NfcMsg nfcMsgByID;
        boolean z10;
        String strTrim;
        if (this.f23035d == null || modifyMsgParam == null || modifyMsgParam.getValue() == null || (nfcMsgByID = getNfcMsgByID(modifyMsgParam.getId())) == null) {
            return;
        }
        int i3 = 0;
        boolean zCheckMaskHasBit = RcspUtil.checkMaskHasBit(modifyMsgParam.getMask(), (byte) 0);
        boolean z11 = true;
        boolean zCheckMaskHasBit2 = RcspUtil.checkMaskHasBit(modifyMsgParam.getMask(), (byte) 1);
        byte[] value = modifyMsgParam.getValue();
        String str = f23032g;
        StringBuilder sbQ = androidx.media3.common.d.q("hasTime : ", ", hasNickname = ", ",  value : ", zCheckMaskHasBit, zCheckMaskHasBit2);
        sbQ.append(value.length);
        JL_Log.i(str, "modifyNfcMsg", sbQ.toString());
        if (!zCheckMaskHasBit || 4 > value.length) {
            z10 = false;
        } else {
            long jIntToTime = RcspUtil.intToTime(CHexConver.bytesToInt(value, 0, 4));
            StringBuilder sbV = o.v(jIntToTime, "realTime : ", ", UpdateTime = ");
            sbV.append(nfcMsgByID.getUpdateTime());
            JL_Log.i(str, "modifyNfcMsg", sbV.toString());
            if (nfcMsgByID.getUpdateTime() != jIntToTime) {
                nfcMsgByID.setUpdateTime(jIntToTime);
                z10 = true;
            } else {
                z10 = false;
            }
            i3 = 4;
        }
        if (!zCheckMaskHasBit2 || i3 + 24 > value.length) {
            z11 = z10;
        } else {
            try {
                strTrim = new String(value, i3, 24).trim();
            } catch (Exception e10) {
                e10.printStackTrace();
                strTrim = null;
            }
            String str2 = f23032g;
            StringBuilder sbS = D0.c.s("name : ", strTrim, ", Nickname = ");
            sbS.append(nfcMsgByID.getNickname());
            JL_Log.i(str2, "modifyNfcMsg", sbS.toString());
            if (strTrim == null || strTrim.equalsIgnoreCase(nfcMsgByID.getNickname())) {
                z11 = z10;
            } else {
                nfcMsgByID.setNickname(strTrim);
            }
        }
        if (z11) {
            JL_Log.i(f23032g, "modifyNfcMsg", "nfcMsg = " + nfcMsgByID);
            this.f23034b.onModifyNfcMsg(bluetoothDevice, nfcMsgByID);
            this.f23034b.onNfcMsgChange(bluetoothDevice, this.f23035d);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, short s10) {
        NfcMsg nfcMsgByID;
        if (this.f23035d == null || (nfcMsgByID = getNfcMsgByID(s10)) == null || !this.f23035d.remove(nfcMsgByID)) {
            return;
        }
        this.f23034b.onNfcMsgChange(bluetoothDevice, this.f23035d);
    }
}
