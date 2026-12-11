package com.google.zxing.datamatrix.decoder;

import com.th3rdwave.safeareacontext.g;
import java.util.Locale;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22138b;
    public byte[] c;

    public byte[] a() {
        byte[] bArr = this.c;
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 2];
        int i3 = this.f22138b;
        bArr2[0] = (byte) (i3 & 255);
        bArr2[1] = (byte) (i3 >> 8);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return bArr2;
    }

    public com.ugreen.unisdk.h6magic.utlis.c b() {
        int i3 = this.f22138b;
        byte[] bArr = this.c;
        com.ugreen.unisdk.h6magic.utlis.c cVar = null;
        if (i3 < bArr.length) {
            int i10 = i3 + 1;
            this.f22138b = i10;
            byte b10 = bArr[i3];
            if (i10 < bArr.length) {
                int i11 = i3 + 2;
                this.f22138b = i11;
                int i12 = bArr[i10] & 255;
                if (i12 > 0 && bArr.length >= i11 + i12) {
                    byte[] bArr2 = new byte[i12];
                    System.arraycopy(bArr, i11, bArr2, 0, i12);
                    cVar = new com.ugreen.unisdk.h6magic.utlis.c(b10, bArr2);
                }
                this.f22138b += i12;
                return cVar;
            }
        }
        return null;
    }

    public String toString() {
        switch (this.f22137a) {
            case 2:
                StringBuilder sb2 = new StringBuilder();
                Locale locale = Locale.US;
                sb2.append("\n\tnumber=" + this.f22138b);
                byte[] bArr = this.c;
                if (bArr != null) {
                    sb2.append("\n\tsha256=(" + bArr.length + ")" + g.d(bArr));
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a(int i3, int i10, byte[] bArr) {
        this.f22137a = i10;
        this.f22138b = i3;
        this.c = bArr;
    }

    public a(byte[] data) {
        this.f22137a = 3;
        h.g(data, "data");
        this.c = data;
    }
}
