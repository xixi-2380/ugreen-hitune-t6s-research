package S6;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4676b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4679f;

    public final String toString() {
        return String.format("packVersion=0x%02X, dualBank=%b", Integer.valueOf(this.f4675a), Boolean.valueOf(this.f4678e)).concat(String.format(", icType=0x%02X, compressed=%b,useLongAddrSize=%b", Integer.valueOf(this.f4679f), Boolean.valueOf(this.c), Boolean.valueOf(this.f4676b)));
    }
}
