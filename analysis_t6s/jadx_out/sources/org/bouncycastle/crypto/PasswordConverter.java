package org.bouncycastle.crypto;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.util.h;

/* JADX INFO: loaded from: classes5.dex */
public enum PasswordConverter implements a {
    ASCII { // from class: org.bouncycastle.crypto.PasswordConverter.1
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.a
        public byte[] convert(char[] cArr) {
            if (cArr == null) {
                return new byte[0];
            }
            int length = cArr.length;
            byte[] bArr = new byte[length];
            for (int i3 = 0; i3 != length; i3++) {
                bArr[i3] = (byte) cArr[i3];
            }
            return bArr;
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.a
        public String getType() {
            return "ASCII";
        }
    },
    UTF8 { // from class: org.bouncycastle.crypto.PasswordConverter.2
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.a
        public byte[] convert(char[] cArr) {
            if (cArr == null) {
                return new byte[0];
            }
            String str = h.f36694a;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                h.d(cArr, byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                throw new IllegalStateException("cannot encode string to byte array!");
            }
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.a
        public String getType() {
            return "UTF8";
        }
    },
    PKCS12 { // from class: org.bouncycastle.crypto.PasswordConverter.3
        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.a
        public byte[] convert(char[] cArr) {
            return Gd.a.d(cArr);
        }

        @Override // org.bouncycastle.crypto.PasswordConverter, org.bouncycastle.crypto.a
        public String getType() {
            return "PKCS12";
        }
    };

    @Override // org.bouncycastle.crypto.a
    public abstract /* synthetic */ byte[] convert(char[] cArr);

    @Override // org.bouncycastle.crypto.a
    public abstract /* synthetic */ String getType();
}
