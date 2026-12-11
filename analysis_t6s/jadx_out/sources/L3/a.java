package L3;

import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements p298z1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3172b;

    public a() {
        this.f3172b = new HashSet();
        this.f3171a = 1;
    }

    public void a(float f10) {
        if (f10 == this.f3171a) {
            return;
        }
        this.f3171a = f10;
        for (d dVar : (HashSet) this.f3172b) {
            float f11 = this.f3171a;
            e eVar = dVar.f3176a;
            i iVar = eVar.f3178b.c;
            int layoutPosition = eVar.getLayoutPosition();
            if (layoutPosition != -1 && layoutPosition >= iVar.f3185e.findFirstVisibleItemPosition() && layoutPosition <= iVar.f3185e.findLastVisibleItemPosition()) {
                eVar.b(f11, layoutPosition);
            }
        }
    }

    @Override // p298z1.b
    public boolean c(float f10) {
        if (this.f3171a == f10) {
            return true;
        }
        this.f3171a = f10;
        return false;
    }

    @Override // p298z1.b
    public J1.a e() {
        return (J1.a) this.f3172b;
    }

    @Override // p298z1.b
    public boolean f(float f10) {
        return !((J1.a) this.f3172b).c();
    }

    @Override // p298z1.b
    public float h() {
        return ((J1.a) this.f3172b).b();
    }

    @Override // p298z1.b
    public boolean isEmpty() {
        return false;
    }

    @Override // p298z1.b
    public float n() {
        return ((J1.a) this.f3172b).a();
    }

    public a(List list) {
        this.f3171a = -1.0f;
        this.f3172b = (J1.a) list.get(0);
    }
}
