package com.jieli.jl_bt_ota.thread;

import A0.a;
import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.util.FileUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadFileThread extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IActionCallback<byte[]> f22806b;
    private final Handler c = new Handler(Looper.getMainLooper());

    public ReadFileThread(String str, IActionCallback<byte[]> iActionCallback) {
        this.f22805a = str;
        this.f22806b = iActionCallback;
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.c.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        ?? r3;
        Throwable th;
        FileInputStream fileInputStream;
        FileNotFoundException e10;
        JL_Log.d("ReadFileThread", "file path : " + this.f22805a);
        if (!FileUtil.checkFileExist(this.f22805a)) {
            b(OTAError.buildError(4097, "File path does not exist."));
            return;
        }
        ?? e11 = 0;
        e11 = 0;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(this.f22805a);
                    try {
                        byte[] bArr = new byte[fileInputStream2.available()];
                        int i3 = fileInputStream2.read(bArr);
                        if (i3 >= 0) {
                            byte[] bArr2 = new byte[i3];
                            System.arraycopy(bArr, 0, bArr2, 0, i3);
                            b(bArr2);
                        } else {
                            b(OTAError.buildError(ErrorCode.SUB_ERR_DATA_NOT_FOUND));
                        }
                        fileInputStream2.close();
                    } catch (FileNotFoundException e12) {
                        e10 = e12;
                        fileInputStream = fileInputStream2;
                        try {
                            e10.printStackTrace();
                            BaseError baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_FILE_NOT_FOUND);
                            b(baseErrorBuildError);
                            if (fileInputStream != null) {
                                fileInputStream.close();
                                e11 = baseErrorBuildError;
                            }
                        } catch (Throwable th2) {
                            FileInputStream fileInputStream3 = fileInputStream;
                            th = th2;
                            e11 = fileInputStream3;
                            Throwable th3 = th;
                            r3 = e11;
                            th = th3;
                            if (r3 != 0) {
                                throw th;
                            }
                            try {
                                r3.close();
                                throw th;
                            } catch (IOException e13) {
                                e13.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (IOException e14) {
                        e = e14;
                        e11 = fileInputStream2;
                        e.printStackTrace();
                        b(OTAError.buildError(ErrorCode.SUB_ERR_IO_EXCEPTION, e.getMessage()));
                        if (e11 != 0) {
                            e11.close();
                            e11 = e11;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r3 = fileInputStream2;
                        if (r3 != 0) {
                            throw th;
                        }
                        r3.close();
                        throw th;
                    }
                } catch (IOException e15) {
                    e11 = e15;
                    e11.printStackTrace();
                }
            } catch (FileNotFoundException e16) {
                fileInputStream = null;
                e10 = e16;
            } catch (IOException e17) {
                e = e17;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(byte[] bArr) {
        IActionCallback<byte[]> iActionCallback = this.f22806b;
        if (iActionCallback != null) {
            iActionCallback.onSuccess(bArr);
        }
    }

    private void b(byte[] bArr) {
        this.c.post(new a(6, this, bArr));
    }

    private void b(BaseError baseError) {
        if (baseError == null) {
            return;
        }
        this.c.post(new a(5, this, baseError));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BaseError baseError) {
        IActionCallback<byte[]> iActionCallback = this.f22806b;
        if (iActionCallback != null) {
            iActionCallback.onError(baseError);
        }
    }
}
