package com.aliyun.alink.linksdk.channel.core.a;

import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import com.aliyun.alink.linksdk.id2.Id2Itls;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Id2Itls f15274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15275b;
    private final Object c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15277e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15278f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f15276d = new byte[1024];

    public b(Id2Itls id2Itls, long j) {
        this.f15274a = id2Itls;
        this.f15275b = j;
    }

    private void a() throws IOException {
        try {
            com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSInputStream", "read dataLen=" + this.f15278f + ", byteIndex=" + this.f15277e + ",handleId=" + this.f15275b);
            this.f15277e = -1;
            this.f15278f = 0;
            Id2Itls id2Itls = this.f15274a;
            if (id2Itls != null) {
                this.f15278f = id2Itls.itlsRead(this.f15275b, this.f15276d, 1024, MqttConfigure.itlsReadTimeout);
            }
            com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSInputStream", "read dataLen=" + this.f15278f + ", byteIndex=" + this.f15277e + ",handleId=" + this.f15275b);
        } catch (Exception e10) {
            this.f15278f = 0;
            e10.printStackTrace();
        }
        if (this.f15278f >= 0) {
            return;
        }
        throw new IOException(String.valueOf(32109), new Throwable("itlsReadErrorDataLen=" + this.f15278f));
    }

    @Override // java.io.InputStream
    public int available() {
        return super.available();
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        int i3;
        synchronized (this.c) {
            try {
                int i10 = this.f15277e;
                if (i10 < 0 || i10 >= this.f15278f - 1) {
                    this.f15277e = -1;
                    this.f15278f = 0;
                    a();
                }
                if (this.f15278f <= 0) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    throw new SocketTimeoutException("NoData");
                }
                int i11 = this.f15277e + 1;
                this.f15277e = i11;
                i3 = this.f15276d[i11] & 255;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i3;
    }
}
