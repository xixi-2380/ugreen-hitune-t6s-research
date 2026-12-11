package androidx.compose.animation;

import androidx.compose.animation.core.InterfaceC0394w;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.animation.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0411q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.i f8293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f8294b;
    public final InterfaceC0394w c;

    public C0411q(InterfaceC0394w interfaceC0394w, androidx.compose.ui.i iVar, Function1 function1) {
        this.f8293a = iVar;
        this.f8294b = function1;
        this.c = interfaceC0394w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0411q)) {
            return false;
        }
        C0411q c0411q = (C0411q) obj;
        return this.f8293a.equals(c0411q.f8293a) && kotlin.jvm.internal.h.b(this.f8294b, c0411q.f8294b) && kotlin.jvm.internal.h.b(this.c, c0411q.c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.c.hashCode() + ((this.f8294b.hashCode() + (this.f8293a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f8293a + ", size=" + this.f8294b + ", animationSpec=" + this.c + ", clip=true)";
    }
}
