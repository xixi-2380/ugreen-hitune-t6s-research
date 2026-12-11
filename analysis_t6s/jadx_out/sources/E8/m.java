package E8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends p100h8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f1344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile float f1345b;
    public volatile float c;

    @Override // p100h8.a
    public final p149l8.a d() {
        return null;
    }

    @Override // p100h8.a
    public final p149l8.a f() {
        int i3 = this.f1344a;
        int i10 = ((int) (this.f1345b * 10.0f)) / 5;
        int i11 = ((int) (this.c * 10.0f)) / 5;
        return new p149l8.a((byte) 2, (byte) 5, new byte[]{(byte) (i3 | 128), (byte) (i10 >> 1), (byte) ((i10 << 7) | (i11 >> 3)), (byte) (i11 << 5)});
    }
}
