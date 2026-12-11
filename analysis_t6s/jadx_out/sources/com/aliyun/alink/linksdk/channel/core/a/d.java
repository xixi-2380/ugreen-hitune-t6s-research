package com.aliyun.alink.linksdk.channel.core.a;

import com.aliyun.alink.linksdk.channel.core.persistent.mqtt.MqttConfigure;
import com.aliyun.alink.linksdk.id2.Id2Itls;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Id2Itls f15283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15284b;
    private byte[] c = new byte[1024];

    public d(Id2Itls id2Itls, long j) {
        this.f15283a = id2Itls;
        this.f15284b = j;
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i3) {
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i3, int i10) {
        int i11;
        if (bArr == null) {
            return;
        }
        try {
            if (i3 >= 0) {
                try {
                    try {
                        if (i3 <= bArr.length && i10 >= 0 && (i11 = i3 + i10) <= bArr.length && i11 >= 0) {
                            if (i10 == 0) {
                                return;
                            }
                            com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSOutputStream", "b.len=" + bArr.length + ", off=" + i3 + ", len=" + i10);
                            for (int i12 = 0; i12 < i10; i12 += 1024) {
                                int iMin = Math.min(1024, i10 - i12);
                                System.arraycopy(bArr, i12, this.c, 0, iMin);
                                int iItlsWrite = this.f15283a.itlsWrite(this.f15284b, this.c, iMin, MqttConfigure.itlsWriteTimeout);
                                com.aliyun.alink.linksdk.channel.core.b.a.a("ITLSOutputStream", "result=" + iItlsWrite + ", length=" + iMin);
                                if (iItlsWrite < iMin) {
                                    throw new IOException(String.valueOf(32109), new Throwable("itlsWriteErrorDataLen=" + iItlsWrite));
                                }
                            }
                            super.write(bArr, i3, i10);
                            return;
                        }
                    } catch (NullPointerException e10) {
                        e10.printStackTrace();
                    } catch (Exception e11) {
                        com.aliyun.alink.linksdk.channel.core.b.a.d("ITLSOutputStream", "itls write exception " + e11);
                    }
                } catch (IOException e12) {
                    throw e12;
                } catch (IndexOutOfBoundsException e13) {
                    e13.printStackTrace();
                }
            }
            throw new IndexOutOfBoundsException();
        } catch (Throwable th) {
            throw th;
        }
    }
}
