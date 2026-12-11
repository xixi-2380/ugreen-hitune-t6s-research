package org.bouncycastle.crypto.util;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ByteArrayOutputStream {
    public final void a() {
        Arrays.fill(((ByteArrayOutputStream) this).buf, (byte) 0);
    }
}
