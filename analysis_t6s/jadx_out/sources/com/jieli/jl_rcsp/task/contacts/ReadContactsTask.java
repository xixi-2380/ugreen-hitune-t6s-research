package com.jieli.jl_rcsp.task.contacts;

import android.content.Context;
import androidx.appcompat.widget.d1;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_filebrowse.util.DeviceChoseUtil;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.task.GetFileByNameTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadContactsTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23207b;
    public ITask c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<DeviceContacts> f23208d;

    public ReadContactsTask(RcspOpImpl rcspOpImpl, String str) throws RuntimeException {
        super(rcspOpImpl);
        this.f23207b = str;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        if (isRun()) {
            ITask iTask = this.c;
            if (iTask == null) {
                callbackCancel(b10);
            } else {
                iTask.cancel(b10);
            }
        }
    }

    public List<DeviceContacts> getContacts() {
        return this.f23208d;
    }

    @Override // com.jieli.jl_rcsp.task.TaskBase, com.jieli.jl_rcsp.task.ITask
    public boolean isRun() {
        ITask iTask = this.c;
        return iTask == null ? super.isRun() : iTask.isRun();
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        DeviceInfo deviceInfo = this.mRcspOp.getDeviceInfo();
        if (deviceInfo == null) {
            JL_Log.e(this.tag, "start", "Device is disconnected.");
            callbackError(8192);
            return;
        }
        if (deviceInfo.isContactsTransferBySmallFile()) {
            this.c = new ReadContactsBySmallFileTask(this.mRcspOp);
        } else {
            SDCardBean targetDevFlash2First = DeviceChoseUtil.getTargetDevFlash2First();
            if (targetDevFlash2First == null) {
                JL_Log.e(this.tag, "start", "no target dev");
                callbackError(16384);
                return;
            } else {
                this.c = new GetFileByNameTask(this.mRcspOp, new GetFileByNameTask.Param(targetDevFlash2First.getDevHandler(), "CALL.TXT", this.f23207b, false));
            }
        }
        this.c.setListener(new TaskListener() { // from class: com.jieli.jl_rcsp.task.contacts.ReadContactsTask.1
            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onBegin() {
                ReadContactsTask.this.callbackBegin();
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onCancel(int i3) {
                ReadContactsTask.this.callbackCancel(i3);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onError(int i3, String str) {
                ReadContactsTask.this.callbackError(i3, str);
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onFinish() throws Throwable {
                FileInputStream fileInputStream;
                IOException e10;
                if (ReadContactsTask.this.c instanceof ReadContactsBySmallFileTask) {
                    ReadContactsTask.this.f23208d = ((ReadContactsBySmallFileTask) ReadContactsTask.this.c).getContacts();
                } else {
                    try {
                        try {
                            try {
                                fileInputStream = new FileInputStream(ReadContactsTask.this.f23207b);
                                try {
                                    byte[] bArr = new byte[fileInputStream.available()];
                                    int iMax = Math.max(fileInputStream.read(bArr), 0);
                                    byte[] bArr2 = new byte[iMax];
                                    System.arraycopy(bArr, 0, bArr2, 0, iMax);
                                    ReadContactsTask.this.f23208d = DeviceContacts.fromData((short) 0, bArr2);
                                    fileInputStream.close();
                                } catch (IOException e11) {
                                    e10 = e11;
                                    e10.printStackTrace();
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    ReadContactsTask.this.callbackFinish();
                                }
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        } catch (IOException e13) {
                            fileInputStream = null;
                            e10 = e13;
                        } catch (Throwable th) {
                            fileInputStream = null;
                            th = th;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                ReadContactsTask.this.callbackFinish();
            }

            @Override // com.jieli.jl_rcsp.task.TaskListener
            public void onProgress(int i3) {
                ReadContactsTask.this.callbackProgress(i3);
            }
        });
        this.c.start();
    }

    @Deprecated
    public ReadContactsTask(RcspOpImpl rcspOpImpl, Context context) {
        super(rcspOpImpl);
        if (context == null) {
            this.f23207b = "";
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getExternalCacheDir());
        this.f23207b = d1.p(File.separator, "read_call.txt", sb2);
    }
}
