package androidx.compose.foundation.text2;

import androidx.compose.foundation.text.selection.InterfaceC0517j;
import androidx.compose.foundation.text2.input.internal.selection.l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements InterfaceC0517j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f9537b;

    public /* synthetic */ e(l lVar, int i3) {
        this.f9536a = i3;
        this.f9537b = lVar;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC0517j
    public final long a() {
        switch (this.f9536a) {
            case 0:
                return ((androidx.compose.foundation.text2.input.internal.selection.d) this.f9537b.f9679u.getValue()).f9645b;
            default:
                return ((androidx.compose.foundation.text2.input.internal.selection.d) this.f9537b.f9680v.getValue()).f9645b;
        }
    }
}
