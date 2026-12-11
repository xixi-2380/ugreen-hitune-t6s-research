package com.baidu.bbalbscesium.c.d;

import java.security.InvalidKeyException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f15857a;

    private a() {
    }

    public static a a() throws NoSuchPaddingException {
        a aVar = new a();
        c cVar = new c();
        aVar.f15857a = cVar;
        cVar.a("PKCS1Padding");
        return aVar;
    }

    public void a(int i3, d dVar) throws InvalidKeyException {
        this.f15857a.a(i3, dVar, b.f15858a);
    }

    public final byte[] a(byte[] bArr) {
        if (bArr != null) {
            return this.f15857a.a(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("Null input buffer");
    }
}
