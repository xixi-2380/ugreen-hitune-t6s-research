package org.bouncycastle.util.test;

/* JADX INFO: loaded from: classes5.dex */
public class TestRandomData extends FixedSecureRandom {
    public TestRandomData(String str) {
        super(new c[]{new b(se.b.a(str))});
    }

    public TestRandomData(byte[] bArr) {
        super(new c[]{new b(bArr)});
    }
}
