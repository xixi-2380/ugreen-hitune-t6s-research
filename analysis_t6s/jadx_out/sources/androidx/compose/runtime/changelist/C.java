package androidx.compose.runtime.changelist;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.B0;
import androidx.compose.runtime.InterfaceC0671d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10687b;

    public C(int i3, int i10) {
        this.f10686a = i3;
        this.f10687b = i10;
    }

    public abstract void a(D d10, InterfaceC0671d interfaceC0671d, B0 b10, androidx.compose.runtime.r rVar);

    public String b(int i3) {
        return d1.o("IntParameter(", i3, ')');
    }

    public String c(int i3) {
        return d1.o("ObjectParameter(", i3, ')');
    }

    public final String toString() {
        String strW = kotlin.jvm.internal.k.f33897a.b(getClass()).w();
        return strW == null ? "" : strW;
    }

    public /* synthetic */ C(int i3, int i10, int i11) {
        this((i11 & 1) != 0 ? 0 : i3, (i11 & 2) != 0 ? 0 : i10);
    }
}
