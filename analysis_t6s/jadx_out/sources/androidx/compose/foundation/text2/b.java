package androidx.compose.foundation.text2;

import androidx.compose.ui.platform.J0;
import androidx.compose.ui.platform.TextToolbarStatus;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0 f9533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J0 f9534b;

    public b(J0 j2) {
        this.f9534b = j2;
        this.f9533a = j2;
    }

    @Override // androidx.compose.ui.platform.J0
    public final void a(F.d dVar, p051dc.a aVar, p051dc.a aVar2, p051dc.a aVar3, p051dc.a aVar4) {
        this.f9534b.a(dVar, null, aVar2, null, aVar4);
    }

    @Override // androidx.compose.ui.platform.J0
    public final TextToolbarStatus getStatus() {
        return this.f9533a.getStatus();
    }

    @Override // androidx.compose.ui.platform.J0
    public final void hide() {
        this.f9533a.hide();
    }
}
