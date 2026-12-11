package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.text.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final j c = new j(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0759p f9326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f9327b;

    public j(InterfaceC0759p interfaceC0759p, z zVar) {
        this.f9326a = interfaceC0759p;
        this.f9327b = zVar;
    }

    public static j a(j jVar, Y y6, z zVar, int i3) {
        InterfaceC0759p interfaceC0759p = y6;
        if ((i3 & 1) != 0) {
            interfaceC0759p = jVar.f9326a;
        }
        if ((i3 & 2) != 0) {
            zVar = jVar.f9327b;
        }
        return new j(interfaceC0759p, zVar);
    }
}
