package com.jieli.jl_rcsp.task.format;

import android.content.Context;
import androidx.appcompat.widget.d1;
import com.jieli.jl_filebrowse.bean.SDCardBean;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.task.CallTransferTask;
import com.jieli.jl_rcsp.task.GetFileByNameTask;
import com.jieli.jl_rcsp.task.ITask;
import com.jieli.jl_rcsp.task.TaskBase;
import com.jieli.jl_rcsp.task.TaskListener;
import com.jieli.jl_rcsp.task.TransferTask;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.File;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FormatTask extends TaskBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f23222b;
    public final SDCardBean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Queue<ITask> f23223d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class AddTaskListener extends NextListener {
        public final ITask c;

        public AddTaskListener(ITask iTask, String str) {
            super(str);
            this.c = iTask;
        }

        @Override // com.jieli.jl_rcsp.task.format.FormatTask.NextListener, com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            FormatTask.this.f23223d.add(this.c);
            super.onFinish();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class ErrorStopListener extends NextListener {
        public ErrorStopListener(String str) {
            super(str);
        }

        @Override // com.jieli.jl_rcsp.task.format.FormatTask.NextListener, com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i3, String str) {
            JL_Log.w(((TaskBase) FormatTask.this).tag, "onError", "Formatting process stopped：task is --》" + this.f23225a);
            FormatTask.this.callbackError(i3, str);
        }
    }

    public FormatTask(RcspOpImpl rcspOpImpl, Context context, SDCardBean sDCardBean) throws RuntimeException {
        super(rcspOpImpl);
        this.f23223d = new ArrayBlockingQueue(6);
        if (context == null) {
            throw new RuntimeException("Context can not be null.");
        }
        if (sDCardBean == null) {
            throw new RuntimeException("Device storage can not be null.");
        }
        this.f23222b = context;
        this.c = sDCardBean;
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void cancel(byte b10) {
        throw new RuntimeException("can not cancel");
    }

    @Override // com.jieli.jl_rcsp.task.ITask
    public void start() {
        callbackBegin();
        int devHandler = this.c.getDevHandler();
        FormatBatchCmdTask formatBatchCmdTask = new FormatBatchCmdTask(this.mRcspOp, (byte) 0);
        FormatBatchCmdTask formatBatchCmdTask2 = new FormatBatchCmdTask(this.mRcspOp, (byte) -128);
        FormatCmdTask formatCmdTask = new FormatCmdTask(this.mRcspOp, (byte) -128, devHandler);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f23222b.getCacheDir());
        String str = File.separator;
        String strP = d1.p(str, "WMEM.BIN", sb2);
        GetFileByNameTask getFileByNameTask = new GetFileByNameTask(this.mRcspOp, new GetFileByNameTask.Param(devHandler, "WMEM.BIN", strP, false));
        String str2 = this.f23222b.getCacheDir() + str + "call.txt";
        GetFileByNameTask getFileByNameTask2 = new GetFileByNameTask(this.mRcspOp, new GetFileByNameTask.Param(devHandler, "call.txt", str2, false));
        TransferTask.Param param = new TransferTask.Param();
        param.devHandler = devHandler;
        param.useFlash = this.c.getType() == 2;
        TransferTask transferTask = new TransferTask(this.mRcspOp, strP, param);
        transferTask.setListener(new NextListener("wmenSave task"));
        CallTransferTask callTransferTask = new CallTransferTask(this.mRcspOp, str2, param);
        callTransferTask.setListener(new NextListener("callSave task"));
        this.f23223d.add(formatBatchCmdTask);
        this.f23223d.add(getFileByNameTask);
        this.f23223d.add(getFileByNameTask2);
        this.f23223d.add(formatCmdTask);
        formatBatchCmdTask.setListener(new ErrorStopListener("start format batch cmd task"));
        getFileByNameTask.setListener(new AddTaskListener(transferTask, "wmen read task"));
        getFileByNameTask2.setListener(new AddTaskListener(callTransferTask, "call read  task"));
        formatCmdTask.setListener(new AddTaskListener(formatBatchCmdTask2, "  format cmd task"));
        formatBatchCmdTask2.setListener(new ErrorStopListener("stop format batch cmd task"));
        a();
    }

    public final void a() {
        ITask iTaskPeek = this.f23223d.peek();
        if (iTaskPeek != null) {
            iTaskPeek.start();
            this.f23223d.poll();
        } else {
            callbackFinish();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class NextListener implements TaskListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f23225a;

        public NextListener(String str) {
            this.f23225a = str;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            JL_Log.i(((TaskBase) FormatTask.this).tag, "onBegin", " Task begin :" + this.f23225a);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i3) {
            onError(i3, "cancel");
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i3, String str) {
            JL_Log.w(((TaskBase) FormatTask.this).tag, "onError", "The formatting task is error, do next task: error task --》" + this.f23225a);
            FormatTask.this.a();
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            FormatTask.this.a();
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i3) {
        }
    }
}
