package Lc;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f3231a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3232b;

    static {
        l lVar = f.c;
        lVar.getClass();
        int i3 = f.k;
        lVar.getClass();
        int i10 = f.f3241i;
        lVar.getClass();
        f3232b = (~(f.j | i10)) & i3;
    }

    @Override // Lc.d
    public final int a() {
        return f3232b;
    }
}
