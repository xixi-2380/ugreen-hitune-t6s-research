package org.bouncycastle.pqc.crypto.lms;

import com.swmansion.rnscreens.Y;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements org.bouncycastle.util.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f36610b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[][] f36611d;

    public j(int i3, e eVar, k kVar, byte[][] bArr) {
        this.f36609a = i3;
        this.f36610b = eVar;
        this.c = kVar;
        this.f36611d = bArr;
    }

    public static j a(Object obj) throws Throwable {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i3 = dataInputStream.readInt();
            e eVarA = e.a(obj);
            int i10 = dataInputStream.readInt();
            k kVar = (k) ((HashMap) k.f36617i).get(Integer.valueOf(i10));
            int i11 = kVar.f36619b;
            byte[][] bArr = new byte[i11][];
            for (int i12 = 0; i12 < i11; i12++) {
                byte[] bArr2 = new byte[32];
                bArr[i12] = bArr2;
                dataInputStream.readFully(bArr2);
            }
            return new j(i3, eVarA, kVar, bArr);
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
                j jVarA = a(dataInputStream3);
                dataInputStream3.close();
                return jVarA;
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
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        k kVar = jVar.c;
        e eVar = jVar.f36610b;
        if (this.f36609a != jVar.f36609a) {
            return false;
        }
        e eVar2 = this.f36610b;
        if (eVar2 == null ? eVar != null : !eVar2.equals(eVar)) {
            return false;
        }
        k kVar2 = this.c;
        if (kVar2 == null ? kVar == null : kVar2.equals(kVar)) {
            return Arrays.deepEquals(this.f36611d, jVar.f36611d);
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        Y y6 = new Y(22);
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) y6.f26121b;
        y6.j(this.f36609a);
        y6.c(this.f36610b.getEncoded());
        y6.j(this.c.f36618a);
        try {
            for (byte[] bArr : this.f36611d) {
                byteArrayOutputStream.write(bArr);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public final int hashCode() {
        int i3 = this.f36609a * 31;
        e eVar = this.f36610b;
        int iHashCode = (i3 + (eVar != null ? eVar.hashCode() : 0)) * 31;
        k kVar = this.c;
        return Arrays.deepHashCode(this.f36611d) + ((iHashCode + (kVar != null ? kVar.hashCode() : 0)) * 31);
    }
}
