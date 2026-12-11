package org.apache.commons.codec.binary;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Base64InputStream extends BaseNCodecInputStream {
    public Base64InputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    public Base64InputStream(InputStream inputStream, boolean z10) {
        super(inputStream, new Base64(false), z10);
    }

    public Base64InputStream(InputStream inputStream, boolean z10, int i3, byte[] bArr) {
        super(inputStream, new Base64(i3, bArr), z10);
    }
}
