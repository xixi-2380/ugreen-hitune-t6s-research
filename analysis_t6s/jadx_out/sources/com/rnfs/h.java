package com.rnfs;

import android.os.AsyncTask;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RNFSManager f25865a;

    public h(RNFSManager rNFSManager) {
        this.f25865a = rNFSManager;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        String[] strArr = (String[]) objArr;
        RNFSManager rNFSManager = this.f25865a;
        try {
            String str = strArr[0];
            String str2 = strArr[1];
            InputStream inputStream = rNFSManager.getInputStream(str);
            OutputStream outputStream = rNFSManager.getOutputStream(str2, false);
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 <= 0) {
                    inputStream.close();
                    outputStream.close();
                    return null;
                }
                outputStream.write(bArr, 0, i3);
                Thread.yield();
            }
        } catch (Exception e10) {
            return e10;
        }
    }
}
