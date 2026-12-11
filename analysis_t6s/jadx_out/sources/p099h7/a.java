package p099h7;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f30812b;

    public a(int i3, byte b10) {
        this.f30811a = i3;
        this.f30812b = b10;
    }

    public final String toString() {
        return String.format("imageId=0x%04X, status=0x%02X", Integer.valueOf(this.f30811a), Byte.valueOf(this.f30812b));
    }
}
