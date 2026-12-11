package com.quick.qt.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class cv extends cx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected InputStream f24249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected OutputStream f24250b;

    public cv() {
        this.f24249a = null;
        this.f24250b = null;
    }

    @Override // com.quick.qt.analytics.pro.cx
    public boolean a() {
        return true;
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void b() throws cy {
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void c() {
        InputStream inputStream = this.f24249a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            this.f24249a = null;
        }
        OutputStream outputStream = this.f24250b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            this.f24250b = null;
        }
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void d() throws cy {
        OutputStream outputStream = this.f24250b;
        if (outputStream == null) {
            throw new cy(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e10) {
            throw new cy(0, e10);
        }
    }

    @Override // com.quick.qt.analytics.pro.cx
    public int a(byte[] bArr, int i3, int i10) throws cy {
        InputStream inputStream = this.f24249a;
        if (inputStream == null) {
            throw new cy(1, "Cannot read from null inputStream");
        }
        try {
            int i11 = inputStream.read(bArr, i3, i10);
            if (i11 >= 0) {
                return i11;
            }
            throw new cy(4);
        } catch (IOException e10) {
            throw new cy(0, e10);
        }
    }

    @Override // com.quick.qt.analytics.pro.cx
    public void b(byte[] bArr, int i3, int i10) throws cy {
        OutputStream outputStream = this.f24250b;
        if (outputStream == null) {
            throw new cy(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i3, i10);
        } catch (IOException e10) {
            throw new cy(0, e10);
        }
    }

    public cv(InputStream inputStream) {
        this.f24250b = null;
        this.f24249a = inputStream;
    }

    public cv(OutputStream outputStream) {
        this.f24249a = null;
        this.f24250b = outputStream;
    }

    public cv(InputStream inputStream, OutputStream outputStream) {
        this.f24249a = inputStream;
        this.f24250b = outputStream;
    }
}
