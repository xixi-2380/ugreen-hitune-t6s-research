package e6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30244b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p192p2.c f30247f;

    public a(int i3, int i10, int i11, boolean z10, boolean z11, p192p2.c cVar) {
        this.f30243a = i3;
        this.f30244b = i10;
        this.c = i11;
        this.f30245d = z10;
        this.f30246e = z11;
        this.f30247f = cVar;
    }

    public final String toString() {
        return "LoggerSetup{logLevel=" + this.f30243a + ", macAddressLogSetting=" + this.f30244b + ", uuidLogSetting=" + this.c + ", shouldLogAttributeValues=" + this.f30245d + ", shouldLogScannedPeripherals=" + this.f30246e + ", logger=" + this.f30247f + '}';
    }
}
