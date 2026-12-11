package org.eclipse.paho.client.mqttv3.internal.wire;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class MultiByteInteger {
    private int length;
    private long value;

    public MultiByteInteger(long j) {
        this(j, -1);
    }

    public int getEncodedLength() {
        return this.length;
    }

    public long getValue() {
        return this.value;
    }

    public MultiByteInteger(long j, int i3) {
        this.value = j;
        this.length = i3;
    }
}
