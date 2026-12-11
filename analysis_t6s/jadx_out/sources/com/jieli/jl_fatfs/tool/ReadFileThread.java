package com.jieli.jl_fatfs.tool;

import A0.a;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadFileThread extends Thread {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f22944d = "ReadFileThread";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnFatFsOpResultListener<byte[]> f22946b;
    public final Handler c = new Handler(Looper.getMainLooper());

    public ReadFileThread(String str, OnFatFsOpResultListener<byte[]> onFatFsOpResultListener) {
        this.f22945a = str;
        this.f22946b = onFatFsOpResultListener;
    }

    public final /* synthetic */ void a(byte[] bArr) {
        OnFatFsOpResultListener<byte[]> onFatFsOpResultListener = this.f22946b;
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(bArr);
        }
    }

    public final void b(byte[] bArr) {
        this.c.post(new a(9, this, bArr));
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.c.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileInputStream] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        IOException e10;
        FileInputStream fileInputStream;
        Log.d("ReadFileThread", "mUpgradeFilePath : " + this.f22945a);
        File file = new File(this.f22945a);
        FileInputStream fileInputStream2 = null;
        if (file.exists()) {
            ?? IsFile = file.isFile();
            try {
                try {
                    if (IsFile != 0) {
                        try {
                            fileInputStream = new FileInputStream(this.f22945a);
                            try {
                                byte[] bArr = new byte[fileInputStream.available()];
                                int i3 = fileInputStream.read(bArr);
                                if (i3 > 0) {
                                    byte[] bArr2 = new byte[i3];
                                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                                    b(bArr2);
                                }
                                fileInputStream.close();
                                return;
                            } catch (FileNotFoundException e11) {
                                e = e11;
                                try {
                                    e.printStackTrace();
                                    Log.w(f22944d, "file not found");
                                    b(null);
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream2 = fileInputStream;
                                    IsFile = fileInputStream2;
                                    if (IsFile != 0) {
                                        try {
                                            IsFile.close();
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e13) {
                                e10 = e13;
                                e10.printStackTrace();
                                Log.w(f22944d, "error : " + e10.getMessage());
                                b(null);
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                    return;
                                }
                                return;
                            }
                        } catch (FileNotFoundException e14) {
                            e = e14;
                            fileInputStream = null;
                        } catch (IOException e15) {
                            e10 = e15;
                            fileInputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            IsFile = fileInputStream2;
                            if (IsFile != 0) {
                                IsFile.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e16) {
                e16.printStackTrace();
                return;
            }
        }
        Log.w(f22944d, "file path not exist.");
        b(null);
    }
}
