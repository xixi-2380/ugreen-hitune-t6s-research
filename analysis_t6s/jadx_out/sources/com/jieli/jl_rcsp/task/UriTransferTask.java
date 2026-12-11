package com.jieli.jl_rcsp.task;

import android.content.Context;
import android.net.Uri;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.util.JLFileIOUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class UriTransferTask extends TransferTask {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f23192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f23193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f23194i;

    public UriTransferTask(Context context, RcspOpImpl rcspOpImpl, String str, String str2, TransferTask.Param param) {
        super(rcspOpImpl, "", param);
        setPath(context.getExternalCacheDir() + File.separator + str2);
        this.f23193h = str;
        this.f23194i = str2;
        this.f23192g = context;
    }

    public final /* synthetic */ void l() {
        try {
            InputStream inputStreamOpenInputStream = this.f23192g.getContentResolver().openInputStream(Uri.parse(this.f23193h));
            JLFileIOUtil.isToFile(getPath(), inputStreamOpenInputStream);
            inputStreamOpenInputStream.close();
            if (isRun()) {
                return;
            }
            super.start();
        } catch (IOException e10) {
            e10.printStackTrace();
            onError(4097, "Failed to read file . uri = " + this.f23193h);
        }
    }

    @Override // com.jieli.jl_rcsp.task.TransferTask
    public void release() {
        super.release();
        File file = new File(getPath());
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // com.jieli.jl_rcsp.task.TransferTask, com.jieli.jl_rcsp.task.ITask
    public void start() {
        if (new File(getPath()).exists()) {
            super.start();
        } else {
            this.executor.execute(new com.facebook.react.packagerconnection.a(this, 14));
        }
    }
}
