package Y0;

import java.util.ArrayList;

/* JADX INFO: renamed from: Y0.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0286l extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6002b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0288n f6004e;

    public C0286l(C0288n c0288n, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f6004e = c0288n;
        this.f6001a = obj;
        this.f6002b = arrayList;
        this.c = obj2;
        this.f6003d = arrayList2;
    }

    @Override // Y0.y, Y0.u
    public final void a(x xVar) {
        xVar.B(this);
    }

    @Override // Y0.y, Y0.u
    public final void c(x xVar) {
        C0288n c0288n = this.f6004e;
        Object obj = this.f6001a;
        if (obj != null) {
            c0288n.z(obj, this.f6002b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            c0288n.z(obj2, this.f6003d, null);
        }
    }
}
