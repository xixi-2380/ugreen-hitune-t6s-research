package p255u7;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f37810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f37812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f37813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a[] f37814h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f37816b;

    static {
        a aVar = new a(0, false);
        c = aVar;
        a aVar2 = new a(1, true);
        a aVar3 = new a(2, false);
        f37810d = aVar3;
        a aVar4 = new a(3, true);
        a aVar5 = new a(4, false);
        f37811e = aVar5;
        a aVar6 = new a(5, true);
        a aVar7 = new a(6, false);
        f37812f = aVar7;
        a aVar8 = new a(7, true);
        a aVar9 = new a(8, false);
        a aVar10 = new a(9, true);
        f37813g = aVar10;
        f37814h = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, new a(10, false), new a(10, true)};
    }

    public a(int i3, boolean z10) {
        this.f37815a = i3;
        this.f37816b = z10;
    }

    public final boolean a(a aVar) {
        int i3 = aVar.f37815a;
        int i10 = this.f37815a;
        if (i10 >= i3) {
            return (!this.f37816b || f37813g == this) && i10 == i3;
        }
        return true;
    }
}
