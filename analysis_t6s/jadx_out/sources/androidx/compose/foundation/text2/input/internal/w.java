package androidx.compose.foundation.text2.input.internal;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f9695e = new u(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f9696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.text.B f9697b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9698d;

    public w(C c, androidx.compose.ui.text.B b10, boolean z10, boolean z11) {
        this.f9696a = c;
        this.f9697b = b10;
        this.c = z10;
        this.f9698d = z11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NonMeasureInputs(textFieldState=");
        sb2.append(this.f9696a);
        sb2.append(", textStyle=");
        sb2.append(this.f9697b);
        sb2.append(", singleLine=");
        sb2.append(this.c);
        sb2.append(", softWrap=");
        return d1.u(sb2, this.f9698d, ')');
    }
}
