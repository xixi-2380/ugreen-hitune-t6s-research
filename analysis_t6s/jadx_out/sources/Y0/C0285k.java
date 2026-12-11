package Y0;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: Y0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0285k implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f5999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6000b;

    public C0285k(View view, ArrayList arrayList) {
        this.f5999a = view;
        this.f6000b = arrayList;
    }

    @Override // Y0.u
    public final void a(x xVar) {
        xVar.B(this);
        this.f5999a.setVisibility(8);
        ArrayList arrayList = this.f6000b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((View) arrayList.get(i3)).setVisibility(0);
        }
    }

    @Override // Y0.u
    public final void c(x xVar) {
        xVar.B(this);
        xVar.b(this);
    }

    @Override // Y0.u
    public final void b() {
    }

    @Override // Y0.u
    public final void d() {
    }

    @Override // Y0.u
    public final void e(x xVar) {
    }
}
