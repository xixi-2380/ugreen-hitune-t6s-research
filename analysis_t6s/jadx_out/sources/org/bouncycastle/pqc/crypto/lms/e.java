package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements org.bouncycastle.util.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f36594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f36595b;
    public final byte[] c;

    public e(d dVar, byte[] bArr, byte[] bArr2) {
        this.f36594a = dVar;
        this.f36595b = bArr;
        this.c = bArr2;
    }

    public static e a(Object obj) throws Throwable {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i3 = dataInputStream.readInt();
            d dVar = (d) ((HashMap) d.j).get(Integer.valueOf(i3));
            dVar.getClass();
            byte[] bArr = new byte[32];
            dataInputStream.readFully(bArr);
            byte[] bArr2 = new byte[dVar.c * 32];
            dataInputStream.readFully(bArr2);
            return new e(dVar, bArr, bArr2);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(kotlin.reflect.full.a.P((InputStream) obj));
            }
            throw new IllegalArgumentException(androidx.media3.common.d.f(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                e eVarA = a(dataInputStream3);
                dataInputStream3.close();
                return eVarA;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        d dVar = eVar.f36594a;
        d dVar2 = this.f36594a;
        if (dVar2 == null ? dVar != null : !dVar2.equals(dVar)) {
            return false;
        }
        if (Arrays.equals(this.f36595b, eVar.f36595b)) {
            return Arrays.equals(this.c, eVar.c);
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i3 = this.f36594a.f36590a;
        byteArrayOutputStream.write((byte) 0);
        byteArrayOutputStream.write((byte) 0);
        byteArrayOutputStream.write((byte) 0);
        byteArrayOutputStream.write((byte) i3);
        try {
            byteArrayOutputStream.write(this.f36595b);
            try {
                byteArrayOutputStream.write(this.c);
                return byteArrayOutputStream.toByteArray();
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    public final int hashCode() {
        d dVar = this.f36594a;
        return Arrays.hashCode(this.c) + ((Arrays.hashCode(this.f36595b) + ((dVar != null ? dVar.hashCode() : 0) * 31)) * 31);
    }
}
