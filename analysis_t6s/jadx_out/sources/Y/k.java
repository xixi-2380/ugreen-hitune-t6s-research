package Y;

import androidx.constraintlayout.core.widgets.analyzer.p;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public e[] f5941q0 = new e[4];

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f5942r0 = 0;

    public final void R(int i3, p pVar, ArrayList arrayList) {
        for (int i10 = 0; i10 < this.f5942r0; i10++) {
            e eVar = this.f5941q0[i10];
            ArrayList arrayList2 = pVar.f12600a;
            if (!arrayList2.contains(eVar)) {
                arrayList2.add(eVar);
            }
        }
        for (int i11 = 0; i11 < this.f5942r0; i11++) {
            androidx.constraintlayout.core.widgets.analyzer.h.b(this.f5941q0[i11], i3, arrayList, pVar);
        }
    }

    public void S() {
    }
}
