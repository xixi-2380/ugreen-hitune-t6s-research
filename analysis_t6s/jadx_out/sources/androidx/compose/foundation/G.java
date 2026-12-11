package androidx.compose.foundation;

import androidx.compose.ui.node.InterfaceC0777i;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends androidx.compose.ui.o implements InterfaceC0777i, androidx.compose.ui.node.a0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.foundation.lazy.layout.A f8349n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8350o;

    @Override // androidx.compose.ui.o
    public final void H0() {
        androidx.compose.foundation.lazy.layout.A a2 = this.f8349n;
        if (a2 != null) {
            a2.b();
        }
        this.f8349n = null;
    }

    @Override // androidx.compose.ui.node.a0
    public final void J() {
        androidx.compose.foundation.lazy.layout.A a2;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        androidx.compose.ui.node.E.x(this, new FocusablePinnableContainerNode$retrievePinnableContainer$1(ref$ObjectRef, this));
        androidx.compose.ui.layout.S s10 = (androidx.compose.ui.layout.S) ref$ObjectRef.element;
        if (this.f8350o) {
            androidx.compose.foundation.lazy.layout.A a10 = this.f8349n;
            if (a10 != null) {
                a10.b();
            }
            if (s10 != null) {
                a2 = (androidx.compose.foundation.lazy.layout.A) s10;
                a2.a();
            } else {
                a2 = null;
            }
            this.f8349n = a2;
        }
    }
}
