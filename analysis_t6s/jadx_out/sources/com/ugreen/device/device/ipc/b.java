package com.ugreen.device.device.ipc;

import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f28166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f28167b;
    public final short c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28168d;

    public b(byte b10, byte b11, short s10, byte[] bArr) {
        this.f28166a = b10;
        this.f28167b = b11;
        this.c = s10;
        this.f28168d = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!b.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        h.e(obj, "null cannot be cast to non-null type com.ugreen.device.device.ipc.DevRespPacket");
        b bVar = (b) obj;
        return this.f28166a == bVar.f28166a && this.f28167b == bVar.f28167b && this.c == bVar.c && Arrays.equals(this.f28168d, bVar.f28168d);
    }

    public final int hashCode() {
        int iHashCode = (Short.hashCode(this.c) + ((Byte.hashCode(this.f28167b) + (Byte.hashCode(this.f28166a) * 31)) * 31)) * 31;
        byte[] bArr = this.f28168d;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final String toString() {
        String strA = kotlin.h.a(this.f28166a);
        String strA2 = kotlin.h.a(this.f28167b);
        byte[] bArr = this.f28168d;
        String strD = bArr != null ? kotlin.text.g.d(bArr) : null;
        StringBuilder sbO = androidx.media3.common.d.o("DevRespPacket(cmd=", strA, ", seq=", strA2, ", status=");
        sbO.append((int) this.c);
        sbO.append(", data=");
        sbO.append(strD);
        sbO.append(")");
        return sbO.toString();
    }
}
