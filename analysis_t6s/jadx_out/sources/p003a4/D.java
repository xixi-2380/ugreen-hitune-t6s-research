package p003a4;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.compose.material3.C0644w0;
import androidx.compose.material3.N0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.input.E;
import androidx.compose.ui.text.input.G;
import com.google.android.exoplayer2.AbstractC1141j;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import p000a.a;
import p119ic.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7131b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7133e;

    public D(int i3, int i10) {
        this(Integer.MIN_VALUE, i3, i10);
    }

    @Override // androidx.compose.ui.text.input.G
    public E a(f fVar) {
        String strSubstring = fVar.f12237a;
        int length = strSubstring.length();
        int i3 = this.c;
        int i10 = 0;
        if (length > i3) {
            i range = a.D0(0, i3);
            h.g(strSubstring, "<this>");
            h.g(range, "range");
            strSubstring = strSubstring.substring(range.f31153a, range.f31154b + 1);
            h.f(strSubstring, "substring(...)");
        }
        String string = "";
        int i11 = 0;
        while (i10 < strSubstring.length()) {
            int i12 = i11 + 1;
            string = string + strSubstring.charAt(i10);
            if (i12 == this.f7130a || i11 + 2 == this.f7131b) {
                StringBuilder sbW = o.w(string);
                sbW.append(((C0644w0) this.f7132d).f10530b);
                string = sbW.toString();
            }
            i10++;
            i11 = i12;
        }
        return new E(new f(6, string, null), (N0) this.f7133e);
    }

    public void b() {
        int i3 = this.c;
        int i10 = i3 == Integer.MIN_VALUE ? this.f7130a : i3 + this.f7131b;
        this.c = i10;
        String str = (String) this.f7132d;
        this.f7133e = c.i(AbstractC1141j.b(11, str), i10, str);
    }

    public void c() {
        if (this.c == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public D(int i3, int i10, int i11) {
        String string;
        if (i3 != Integer.MIN_VALUE) {
            StringBuilder sb2 = new StringBuilder(12);
            sb2.append(i3);
            sb2.append("/");
            string = sb2.toString();
        } else {
            string = "";
        }
        this.f7132d = string;
        this.f7130a = i10;
        this.f7131b = i11;
        this.c = Integer.MIN_VALUE;
        this.f7133e = "";
    }

    public D(C0644w0 c0644w0) {
        this.f7132d = c0644w0;
        String str = c0644w0.f10529a;
        char c = c0644w0.f10530b;
        this.f7130a = q.K0(str, c, 0, 6);
        this.f7131b = q.P0(c0644w0.f10529a, c, 0, 6);
        this.c = c0644w0.c.length();
        this.f7133e = new N0(this);
    }
}
