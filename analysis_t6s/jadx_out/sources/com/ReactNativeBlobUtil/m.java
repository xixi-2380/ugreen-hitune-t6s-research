package com.ReactNativeBlobUtil;

import com.facebook.react.bridge.Promise;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f14518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14519b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f14520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f14521e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Promise f14522f;

    public m(String str, String str2, String str3, boolean z10, boolean z11, Promise promise) {
        this.f14518a = str;
        this.f14519b = str2;
        this.c = str3;
        this.f14520d = z10;
        this.f14521e = z11;
        this.f14522f = promise;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int length;
        FileOutputStream fileOutputStream;
        String str = this.f14518a;
        String str2 = this.f14519b;
        Promise promise = this.f14522f;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                    promise.reject("EUNSPECIFIED", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            boolean zEqualsIgnoreCase = str2.equalsIgnoreCase("uri");
            String str3 = this.c;
            boolean z10 = this.f14521e;
            if (zEqualsIgnoreCase) {
                String strB = v.b(str3);
                File file2 = new File(strB);
                if (!file2.exists()) {
                    promise.reject("ENOENT", "No such file '" + str + "' ('" + strB + "')");
                    return;
                }
                byte[] bArr = new byte[10240];
                FileInputStream fileInputStream = null;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                    try {
                        fileOutputStream = new FileOutputStream(file, z10);
                        length = 0;
                        while (true) {
                            try {
                                int i3 = fileInputStream2.read(bArr);
                                if (i3 <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i3);
                                length += i3;
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                throw th;
                            }
                        }
                        fileInputStream2.close();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } else {
                byte[] bArrC = v.c(str3, str2);
                if (this.f14520d) {
                    throw new IllegalStateException("Write file with transform was specified but the shared file transformer is not set");
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z10);
                try {
                    fileOutputStream2.write(bArrC);
                    length = bArrC.length;
                    fileOutputStream2.close();
                } catch (Throwable th4) {
                    fileOutputStream2.close();
                    throw th4;
                }
            }
            promise.resolve(Integer.valueOf(length));
        } catch (FileNotFoundException unused) {
            promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created, or it is a directory");
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }
}
