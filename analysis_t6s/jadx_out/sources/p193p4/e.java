package p193p4;

import C4.AbstractC0166a;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f37007A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final boolean[] f37008B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f37009C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f37010D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f37011E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f37012F;
    public static final int w = c(2, 2, 2, 0);
    public static final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f37013y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f37014z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f37015a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f37016b = new SpannableStringBuilder();
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f37020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f37021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f37022i;
    public int j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f37024m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f37025n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f37026o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f37027p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f37028q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f37029r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f37030s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f37031t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f37032u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f37033v;

    static {
        int iC = c(0, 0, 0, 0);
        x = iC;
        int iC2 = c(0, 0, 0, 3);
        f37013y = new int[]{0, 0, 0, 0, 0, 2, 0};
        f37014z = new int[]{0, 0, 0, 0, 0, 0, 2};
        f37007A = new int[]{3, 3, 3, 3, 3, 3, 1};
        f37008B = new boolean[]{false, false, false, true, true, true, false};
        f37009C = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
        f37010D = new int[]{0, 1, 2, 3, 4, 3, 4};
        f37011E = new int[]{0, 0, 0, 0, 0, 3, 3};
        f37012F = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
    }

    public e() {
        d();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public static int c(int i3, int i10, int i11, int i12) {
        int i13;
        AbstractC0166a.h(i3, 4);
        AbstractC0166a.h(i10, 4);
        AbstractC0166a.h(i11, 4);
        AbstractC0166a.h(i12, 4);
        if (i12 == 0 || i12 == 1) {
            i13 = 255;
        } else if (i12 == 2) {
            i13 = 127;
        } else if (i12 != 3) {
            i13 = 255;
        } else {
            i13 = 0;
        }
        return Color.argb(i13, i3 > 1 ? 255 : 0, i10 > 1 ? 255 : 0, i11 <= 1 ? 0 : 255);
    }

    public final void a(char c) {
        SpannableStringBuilder spannableStringBuilder = this.f37016b;
        if (c != '\n') {
            spannableStringBuilder.append(c);
            return;
        }
        SpannableString spannableStringB = b();
        ArrayList arrayList = this.f37015a;
        arrayList.add(spannableStringB);
        spannableStringBuilder.clear();
        if (this.f37027p != -1) {
            this.f37027p = 0;
        }
        if (this.f37028q != -1) {
            this.f37028q = 0;
        }
        if (this.f37029r != -1) {
            this.f37029r = 0;
        }
        if (this.f37031t != -1) {
            this.f37031t = 0;
        }
        while (true) {
            if ((!this.k || arrayList.size() < this.j) && arrayList.size() < 15) {
                return;
            } else {
                arrayList.remove(0);
            }
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f37016b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f37027p != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f37027p, length, 33);
            }
            if (this.f37028q != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f37028q, length, 33);
            }
            if (this.f37029r != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f37030s), this.f37029r, length, 33);
            }
            if (this.f37031t != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f37032u), this.f37031t, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f37015a.clear();
        this.f37016b.clear();
        this.f37027p = -1;
        this.f37028q = -1;
        this.f37029r = -1;
        this.f37031t = -1;
        this.f37033v = 0;
        this.c = false;
        this.f37017d = false;
        this.f37018e = 4;
        this.f37019f = false;
        this.f37020g = 0;
        this.f37021h = 0;
        this.f37022i = 0;
        this.j = 15;
        this.k = true;
        this.f37023l = 0;
        this.f37024m = 0;
        this.f37025n = 0;
        int i3 = x;
        this.f37026o = i3;
        this.f37030s = w;
        this.f37032u = i3;
    }

    public final void e(boolean z10, boolean z11) {
        int i3 = this.f37027p;
        SpannableStringBuilder spannableStringBuilder = this.f37016b;
        if (i3 != -1) {
            if (!z10) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f37027p, spannableStringBuilder.length(), 33);
                this.f37027p = -1;
            }
        } else if (z10) {
            this.f37027p = spannableStringBuilder.length();
        }
        if (this.f37028q == -1) {
            if (z11) {
                this.f37028q = spannableStringBuilder.length();
            }
        } else {
            if (z11) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f37028q, spannableStringBuilder.length(), 33);
            this.f37028q = -1;
        }
    }

    public final void f(int i3, int i10) {
        int i11 = this.f37029r;
        SpannableStringBuilder spannableStringBuilder = this.f37016b;
        if (i11 != -1 && this.f37030s != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f37030s), this.f37029r, spannableStringBuilder.length(), 33);
        }
        if (i3 != w) {
            this.f37029r = spannableStringBuilder.length();
            this.f37030s = i3;
        }
        if (this.f37031t != -1 && this.f37032u != i10) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f37032u), this.f37031t, spannableStringBuilder.length(), 33);
        }
        if (i10 != x) {
            this.f37031t = spannableStringBuilder.length();
            this.f37032u = i10;
        }
    }
}
