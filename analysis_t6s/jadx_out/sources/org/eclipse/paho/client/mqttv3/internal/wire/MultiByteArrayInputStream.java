package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MultiByteArrayInputStream extends InputStream {
    private byte[] bytesA;
    private byte[] bytesB;
    private int lengthA;
    private int lengthB;
    private int offsetA;
    private int offsetB;
    private int pos = 0;

    public MultiByteArrayInputStream(byte[] bArr, int i3, int i10, byte[] bArr2, int i11, int i12) {
        this.bytesA = bArr;
        this.bytesB = bArr2;
        this.offsetA = i3;
        this.offsetB = i11;
        this.lengthA = i10;
        this.lengthB = i12;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i3;
        int i10 = this.pos;
        int i11 = this.lengthA;
        if (i10 < i11) {
            i3 = this.bytesA[this.offsetA + i10];
        } else {
            if (i10 >= this.lengthB + i11) {
                return -1;
            }
            i3 = this.bytesB[(this.offsetB + i10) - i11];
        }
        if (i3 < 0) {
            i3 += 256;
        }
        this.pos = i10 + 1;
        return i3;
    }
}
