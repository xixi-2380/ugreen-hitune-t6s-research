package com.startburst.sdk.common.okhttp.callback;

import com.startburst.sdk.common.okhttp.OkHttpUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class FileCallBack extends Callback<File> {
    private String destFileDir;
    private String destFileName;

    public FileCallBack(String str, String str2) {
        this.destFileDir = str;
        this.destFileName = str2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.startburst.sdk.common.okhttp.callback.Callback
    public File parseNetworkResponse(Response response, int i3) {
        return saveFile(response, i3);
    }

    public File saveFile(Response response, int i3) throws Throwable {
        Throwable th;
        InputStream inputStreamByteStream;
        byte[] bArr = new byte[2048];
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamByteStream = response.body().byteStream();
            try {
                final long contentLength = response.body().getContentLength();
                File file = new File(this.destFileDir);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, this.destFileName);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                long j = 0;
                while (true) {
                    try {
                        int i10 = inputStreamByteStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        final long j2 = ((long) i10) + j;
                        fileOutputStream2.write(bArr, 0, i10);
                        final int i11 = i3;
                        OkHttpUtils.getInstance().getDelivery().execute(new Runnable() { // from class: com.startburst.sdk.common.okhttp.callback.FileCallBack.1
                            @Override // java.lang.Runnable
                            public void run() {
                                FileCallBack fileCallBack = FileCallBack.this;
                                float f10 = j2 * 1.0f;
                                long j3 = contentLength;
                                fileCallBack.inProgress(f10 / j3, j3, i11);
                            }
                        });
                        j = j2;
                        i3 = i11;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        try {
                            response.body().close();
                            if (inputStreamByteStream != null) {
                                inputStreamByteStream.close();
                            }
                        } catch (IOException unused) {
                        }
                        if (fileOutputStream == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                }
                fileOutputStream2.flush();
                try {
                    response.body().close();
                    inputStreamByteStream.close();
                } catch (IOException unused3) {
                }
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                return file2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamByteStream = null;
        }
    }
}
