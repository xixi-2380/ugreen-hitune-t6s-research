package com.jieli.jl_rcsp.task.contacts;

import android.content.Context;
import androidx.appcompat.widget.d1;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.util.DeviceChoseUtil;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.task.CallTransferTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class UpdateContactsTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23214b;
    public final List<DeviceContacts> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ITask f23215d;

    public UpdateContactsTask(RcspOpImpl rcspOpImpl, String str, List<DeviceContacts> list) throws RuntimeException {
        super(rcspOpImpl);
        if (list == null) {
            throw new RuntimeException("contacts can not be null.");
        }
        this.f23214b = str;
        this.c = list;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            ITask iTask = this.f23215d;
            if (iTask == null) {
                callbackCancel(b10);
            } else {
                iTask.cancel(b10);
            }
        }
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase, com.jieli.jl_rcsp.task.ITask
    public boolean isRun() {
        ITask iTask = this.f23215d;
        return iTask == null ? super.isRun() : iTask.isRun();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() throws Throwable {
        ITask iTask;
        if (isRun()) {
            JL_Log.w(this.tag, "start", "Task is in progress.");
            return;
        }
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo();
        if (deviceInfo == null) {
            callbackError(8192);
            return;
        }
        if (deviceInfo.isContactsTransferBySmallFile()) {
            this.f23215d = new UpdateContactsBySmallFileTask(this.mRcspOp, this.c);
        } else {
            SDCardBean targetDevFlash2First = DeviceChoseUtil.getTargetDevFlash2First();
            if (targetDevFlash2First == null) {
                callbackError(16384);
                return;
            }
            TransferTask.Param param = new TransferTask.Param();
            param.devHandler = targetDevFlash2First.getDevHandler();
            param.useFlash = targetDevFlash2First.getType() == 2;
            ?? r3 = 0;
            r3 = 0;
            r3 = 0;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(this.f23214b);
                        try {
                            byte[] data = DeviceContacts.toData(this.c);
                            if (data.length == 0) {
                                data = new byte[20];
                            }
                            fileOutputStream.write(data);
                            CallTransferTask callTransferTask = new CallTransferTask(this.mRcspOp, this.f23214b, param);
                            this.f23215d = callTransferTask;
                            fileOutputStream.close();
                            r3 = callTransferTask;
                        } catch (IOException e10) {
                            e = e10;
                            r3 = fileOutputStream;
                            e.printStackTrace();
                            callbackError(16389, "IO Exception = " + e.getMessage());
                            if (r3 != 0) {
                                r3.close();
                                r3 = r3;
                            }
                            iTask = this.f23215d;
                            if (iTask != null) {
                                iTask.setListener(this.listener);
                                this.f23215d.start();
                            }
                        } catch (Throwable th) {
                            th = th;
                            r3 = fileOutputStream;
                            if (r3 != 0) {
                                try {
                                    r3.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                } catch (IOException e13) {
                    e = e13;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        iTask = this.f23215d;
        if (iTask != null) {
            iTask.setListener(this.listener);
            this.f23215d.start();
        }
    }

    @Deprecated
    public UpdateContactsTask(RcspOpImpl rcspOpImpl, Context context, List<DeviceContacts> list) throws RuntimeException {
        super(rcspOpImpl);
        if (list != null) {
            if (context == null) {
                this.f23214b = null;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(context.getExternalCacheDir());
                this.f23214b = d1.p(File.separator, "CALL.TXT", sb2);
            }
            this.c = list;
            return;
        }
        throw new RuntimeException("contacts can not be null.");
    }
}
