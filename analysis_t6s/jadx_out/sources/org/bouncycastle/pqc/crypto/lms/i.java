package org.bouncycastle.pqc.crypto.lms;

import com.swmansion.rnscreens.Y;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36606b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f36608e;

    public i(k kVar, d dVar, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f36606b = kVar;
        this.c = dVar;
        this.f36607d = org.bouncycastle.util.d.b(bArr2);
        this.f36608e = org.bouncycastle.util.d.b(bArr);
    }

    public static i a(Object obj) throws Throwable {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            int i3 = dataInputStream.readInt();
            k kVar = (k) ((HashMap) k.f36617i).get(Integer.valueOf(i3));
            int i10 = dataInputStream.readInt();
            d dVar = (d) ((HashMap) d.j).get(Integer.valueOf(i10));
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            kVar.getClass();
            byte[] bArr2 = new byte[32];
            dataInputStream.readFully(bArr2);
            return new i(kVar, dVar, bArr2, bArr);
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
                i iVarA = a(dataInputStream3);
                dataInputStream3.close();
                return iVarA;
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

    public final byte[] b() {
        Y y6 = new Y(22);
        y6.j(this.f36606b.f36618a);
        y6.j(this.c.f36590a);
        y6.c(this.f36607d);
        y6.c(this.f36608e);
        return ((ByteArrayOutputStream) y6.f26121b).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f36606b.equals(iVar.f36606b) && this.c.equals(iVar.c) && Arrays.equals(this.f36607d, iVar.f36607d)) {
            return Arrays.equals(this.f36608e, iVar.f36608e);
        }
        return false;
    }

    @Override // org.bouncycastle.util.c
    public final byte[] getEncoded() {
        return b();
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.h(this.f36608e) + ((org.bouncycastle.util.d.h(this.f36607d) + ((this.c.hashCode() + (this.f36606b.hashCode() * 31)) * 31)) * 31);
    }
}
