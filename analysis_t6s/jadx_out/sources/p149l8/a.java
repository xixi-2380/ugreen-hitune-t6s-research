package p149l8;

import Q8.l;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f35644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f35645b;
    public final byte[] c;

    public a(byte b10, byte b11, byte[] bArr) {
        this.f35644a = b10;
        this.f35645b = b11;
        this.c = bArr;
    }

    public final boolean a(a aVar) {
        return this.f35644a == aVar.f35644a && this.f35645b == aVar.f35645b;
    }

    public final String toString() {
        String strC;
        Locale locale = Locale.US;
        Byte bValueOf = Byte.valueOf(this.f35644a);
        Byte bValueOf2 = Byte.valueOf(this.f35645b);
        byte[] bArr = this.c;
        if (bArr == null) {
            strC = "";
        } else {
            strC = l.c(bArr);
            h.f(strC, "bytes2HexStr(keyData)");
        }
        return String.format(locale, "FcProtocolPacket(cmdId=%#x, keyId=%#x, keyData=[%s])", Arrays.copyOf(new Object[]{bValueOf, bValueOf2, strC}, 3));
    }
}
