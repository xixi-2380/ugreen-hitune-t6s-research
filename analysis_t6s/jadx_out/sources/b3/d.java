package b3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f13812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f13813b;
    public static volatile c c;

    static {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        f13812a = ((long) iMin) > 16777216 ? (iMin / 4) * 3 : iMin / 2;
        f13813b = 384;
    }
}
