package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.InterfaceC0755l;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LayoutOrientation f8687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0457h f8688b;
    public final InterfaceC0459j c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SizeMode f8689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AbstractC0451b f8690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f8691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.layout.V[] f8692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c0[] f8693h;

    public b0(LayoutOrientation layoutOrientation, InterfaceC0457h interfaceC0457h, InterfaceC0459j interfaceC0459j, float f10, SizeMode sizeMode, AbstractC0451b abstractC0451b, List list, androidx.compose.ui.layout.V[] vArr) {
        this.f8687a = layoutOrientation;
        this.f8688b = interfaceC0457h;
        this.c = interfaceC0459j;
        this.f8689d = sizeMode;
        this.f8690e = abstractC0451b;
        this.f8691f = list;
        this.f8692g = vArr;
        int size = list.size();
        c0[] c0VarArr = new c0[size];
        for (int i3 = 0; i3 < size; i3++) {
            Object objQ = ((InterfaceC0755l) this.f8691f.get(i3)).q();
            c0VarArr[i3] = objQ instanceof c0 ? (c0) objQ : null;
        }
        this.f8693h = c0VarArr;
    }
}
