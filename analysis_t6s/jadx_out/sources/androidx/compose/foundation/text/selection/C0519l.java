package androidx.compose.foundation.text.selection;

import io.netty.util.internal.StringUtil;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0519l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9455b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.z f9458f;

    public C0519l(long j, int i3, int i10, int i11, int i12, androidx.compose.ui.text.z zVar) {
        this.f9454a = j;
        this.f9455b = i3;
        this.c = i10;
        this.f9456d = i11;
        this.f9457e = i12;
        this.f9458f = zVar;
    }

    public final C0520m a(int i3) {
        return new C0520m(AbstractC0508a.u(this.f9458f, i3), i3, this.f9454a);
    }

    public final CrossStatus b() {
        int i3 = this.c;
        int i10 = this.f9456d;
        if (i3 < i10) {
            return CrossStatus.NOT_CROSSED;
        }
        return i3 > i10 ? CrossStatus.CROSSED : CrossStatus.COLLAPSED;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionInfo(id=");
        sb2.append(this.f9454a);
        sb2.append(", range=(");
        int i3 = this.c;
        sb2.append(i3);
        sb2.append(Soundex.SILENT_MARKER);
        androidx.compose.ui.text.z zVar = this.f9458f;
        sb2.append(AbstractC0508a.u(zVar, i3));
        sb2.append(StringUtil.COMMA);
        int i10 = this.f9456d;
        sb2.append(i10);
        sb2.append(Soundex.SILENT_MARKER);
        sb2.append(AbstractC0508a.u(zVar, i10));
        sb2.append("), prevOffset=");
        return D0.c.m(sb2, this.f9457e, ')');
    }
}
