package Z5;

import com.google.common.reflect.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f6609b;
    public final j c = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bleshadow.dagger.internal.c f6610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X1.b f6611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f6612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p123j1.a f6613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p123j1.a f6614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p123j1.a f6615i;
    public final p183o6.a j;

    public j(i iVar, String str) {
        this.f6609b = iVar;
        this.f6608a = str;
        p289y3.a.m(str, "instance cannot be null");
        bleshadow.dagger.internal.c cVar = new bleshadow.dagger.internal.c(str);
        this.f6610d = cVar;
        this.f6611e = new X1.b(25, cVar, iVar.f6596m);
        int i3 = 26;
        this.f6612f = new x(i3, iVar.f6599p, new Ac.e(this, 18), iVar.f6607z);
        p123j1.a aVarA = bleshadow.dagger.internal.a.a(p019b6.b.f13883a);
        this.f6613g = aVarA;
        this.f6614h = bleshadow.dagger.internal.a.a(new p019b6.e(this.f6611e, this.f6612f, aVarA, iVar.f6585D, 0));
        this.f6615i = bleshadow.dagger.internal.a.a(new d(this.f6613g, 3));
        this.j = new p183o6.a(12);
    }

    public final p019b6.d a() {
        return (p019b6.d) this.f6614h.get();
    }
}
