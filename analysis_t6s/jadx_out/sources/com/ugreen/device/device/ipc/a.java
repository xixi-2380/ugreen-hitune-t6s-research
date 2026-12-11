package com.ugreen.device.device.ipc;

import androidx.appcompat.widget.d1;
import java.util.Arrays;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IPCCmd f28164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f28165b;
    public final byte[] c;

    public a(IPCCmd cmd, byte b10, byte[] bArr) {
        h.g(cmd, "cmd");
        this.f28164a = cmd;
        this.f28165b = b10;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        h.e(obj, "null cannot be cast to non-null type com.ugreen.device.device.ipc.AppCmdPacket");
        a aVar = (a) obj;
        return this.f28164a == aVar.f28164a && this.f28165b == aVar.f28165b && Arrays.equals(this.c, aVar.c);
    }

    public final int hashCode() {
        int iHashCode = (Byte.hashCode(this.f28165b) + (this.f28164a.hashCode() * 31)) * 31;
        byte[] bArr = this.c;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final String toString() {
        String strA = kotlin.h.a(this.f28165b);
        byte[] bArr = this.c;
        String strD = bArr != null ? kotlin.text.g.d(bArr) : null;
        StringBuilder sb2 = new StringBuilder("AppCmdPacket(cmd=");
        sb2.append(this.f28164a);
        sb2.append(", seq=");
        sb2.append(strA);
        sb2.append(", data=");
        return d1.p(strD, ")", sb2);
    }
}
