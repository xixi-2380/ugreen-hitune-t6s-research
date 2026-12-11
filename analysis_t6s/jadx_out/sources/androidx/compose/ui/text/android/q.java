package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f12194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12195b;
    public final TextPaint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextDirectionHeuristic f12197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Layout.Alignment f12198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextUtils.TruncateAt f12200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12201i;
    public final int j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f12204n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f12205o;

    public q(CharSequence charSequence, int i3, TextPaint textPaint, int i10, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, boolean z10, int i14, int i15, int i16, int i17) {
        this.f12194a = charSequence;
        this.f12195b = i3;
        this.c = textPaint;
        this.f12196d = i10;
        this.f12197e = textDirectionHeuristic;
        this.f12198f = alignment;
        this.f12199g = i11;
        this.f12200h = truncateAt;
        this.f12201i = i12;
        this.j = i13;
        this.k = z10;
        this.f12202l = i14;
        this.f12203m = i15;
        this.f12204n = i16;
        this.f12205o = i17;
        if (i3 < 0) {
            throw new IllegalArgumentException("invalid start value");
        }
        int length = charSequence.length();
        if (i3 < 0 || i3 > length) {
            throw new IllegalArgumentException("invalid end value");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("invalid maxLines value");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("invalid width value");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("invalid ellipsizedWidth value");
        }
    }
}
