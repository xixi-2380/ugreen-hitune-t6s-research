package org.apache.commons.codec.binary;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Base32OutputStream extends BaseNCodecOutputStream {
    public Base32OutputStream(OutputStream outputStream) {
        this(outputStream, true);
    }

    public Base32OutputStream(OutputStream outputStream, boolean z10) {
        super(outputStream, new Base32(false), z10);
    }

    public Base32OutputStream(OutputStream outputStream, boolean z10, int i3, byte[] bArr) {
        super(outputStream, new Base32(i3, bArr), z10);
    }
}
