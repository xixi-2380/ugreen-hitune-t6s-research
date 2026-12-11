package p144l1;

import C4.w;
import java.util.Arrays;
import p017b4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f35445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f35446b;
    public byte[] c;

    public final e a() {
        return this.f35445a;
    }

    public final String toString() {
        return "BleData{header=" + this.f35445a + ", blePayload=" + this.f35446b + ", CRC=" + Arrays.toString(this.c) + '}';
    }
}
