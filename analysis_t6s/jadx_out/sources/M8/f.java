package M8;

import Z5.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f3426b;

    public /* synthetic */ f(j jVar, int i3) {
        this.f3425a = i3;
        this.f3426b = jVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f3425a) {
            case 0:
                p126j6.c it = (p126j6.c) obj;
                kotlin.jvm.internal.h.g(it, "it");
                p019b6.d dVar = it.f33455a;
                Ne.b bVar = Ne.d.f3853a;
                j jVar = this.f3426b;
                bVar.o(jVar.f3443i);
                bVar.e("rxFoundConnect found device %s", dVar.f13884a.getAddress());
                K8.a aVar = jVar.c;
                String address = dVar.f13884a.getAddress();
                kotlin.jvm.internal.h.f(address, "device.macAddress");
                k kVar = (k) aVar;
                kVar.getClass();
                kVar.f3459e.add(address);
                return dVar;
            case 1:
                p019b6.d it2 = (p019b6.d) obj;
                kotlin.jvm.internal.h.g(it2, "it");
                return this.f3426b.d(it2);
            default:
                s it3 = (s) obj;
                kotlin.jvm.internal.h.g(it3, "it");
                return it3.a(this.f3426b.f3439e);
        }
    }
}
