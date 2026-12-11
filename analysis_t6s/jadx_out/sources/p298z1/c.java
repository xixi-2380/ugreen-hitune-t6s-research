package p298z1;

import J1.a;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f39430a;
    public a c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f39432d = -1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f39431b = a(CropImageView.DEFAULT_ASPECT_RATIO);

    public c(List list) {
        this.f39430a = list;
    }

    public final a a(float f10) {
        List list = this.f39430a;
        a aVar = (a) B.a(1, list);
        if (f10 >= aVar.b()) {
            return aVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            a aVar2 = (a) list.get(size);
            if (this.f39431b != aVar2 && f10 >= aVar2.b() && f10 < aVar2.a()) {
                return aVar2;
            }
        }
        return (a) list.get(0);
    }

    @Override // p298z1.b
    public final boolean c(float f10) {
        a aVar = this.c;
        a aVar2 = this.f39431b;
        if (aVar == aVar2 && this.f39432d == f10) {
            return true;
        }
        this.c = aVar2;
        this.f39432d = f10;
        return false;
    }

    @Override // p298z1.b
    public final a e() {
        return this.f39431b;
    }

    @Override // p298z1.b
    public final boolean f(float f10) {
        a aVar = this.f39431b;
        if (f10 >= aVar.b() && f10 < aVar.a()) {
            return !this.f39431b.c();
        }
        this.f39431b = a(f10);
        return true;
    }

    @Override // p298z1.b
    public final float h() {
        return ((a) this.f39430a.get(0)).b();
    }

    @Override // p298z1.b
    public final boolean isEmpty() {
        return false;
    }

    @Override // p298z1.b
    public final float n() {
        return ((a) B.a(1, this.f39430a)).a();
    }
}
