package p182o4;

import C4.AbstractC0166a;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f36248r = new b("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f36249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f36250b;
    public final Layout.Alignment c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f36251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f36252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f36254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f36255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36256i;
    public final float j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f36257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f36258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f36259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f36260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f36261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f36262q;

    public b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i3, int i10, float f11, int i11, int i12, float f12, float f13, float f14, boolean z10, int i13, int i14, float f15) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            AbstractC0166a.e(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f36249a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f36249a = charSequence.toString();
        } else {
            this.f36249a = null;
        }
        this.f36250b = alignment;
        this.c = alignment2;
        this.f36251d = bitmap;
        this.f36252e = f10;
        this.f36253f = i3;
        this.f36254g = i10;
        this.f36255h = f11;
        this.f36256i = i11;
        this.j = f13;
        this.k = f14;
        this.f36257l = z10;
        this.f36258m = i13;
        this.f36259n = i12;
        this.f36260o = f12;
        this.f36261p = i14;
        this.f36262q = f15;
    }

    public final a a() {
        a aVar = new a();
        aVar.f36234a = this.f36249a;
        aVar.f36235b = this.f36251d;
        aVar.c = this.f36250b;
        aVar.f36236d = this.c;
        aVar.f36237e = this.f36252e;
        aVar.f36238f = this.f36253f;
        aVar.f36239g = this.f36254g;
        aVar.f36240h = this.f36255h;
        aVar.f36241i = this.f36256i;
        aVar.j = this.f36259n;
        aVar.k = this.f36260o;
        aVar.f36242l = this.j;
        aVar.f36243m = this.k;
        aVar.f36244n = this.f36257l;
        aVar.f36245o = this.f36258m;
        aVar.f36246p = this.f36261p;
        aVar.f36247q = this.f36262q;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        Bitmap bitmap = bVar.f36251d;
        if (!TextUtils.equals(this.f36249a, bVar.f36249a) || this.f36250b != bVar.f36250b || this.c != bVar.c) {
            return false;
        }
        Bitmap bitmap2 = this.f36251d;
        if (bitmap2 == null) {
            if (bitmap != null) {
                return false;
            }
        } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
            return false;
        }
        return this.f36252e == bVar.f36252e && this.f36253f == bVar.f36253f && this.f36254g == bVar.f36254g && this.f36255h == bVar.f36255h && this.f36256i == bVar.f36256i && this.j == bVar.j && this.k == bVar.k && this.f36257l == bVar.f36257l && this.f36258m == bVar.f36258m && this.f36259n == bVar.f36259n && this.f36260o == bVar.f36260o && this.f36261p == bVar.f36261p && this.f36262q == bVar.f36262q;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f36249a, this.f36250b, this.c, this.f36251d, Float.valueOf(this.f36252e), Integer.valueOf(this.f36253f), Integer.valueOf(this.f36254g), Float.valueOf(this.f36255h), Integer.valueOf(this.f36256i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.f36257l), Integer.valueOf(this.f36258m), Integer.valueOf(this.f36259n), Float.valueOf(this.f36260o), Integer.valueOf(this.f36261p), Float.valueOf(this.f36262q)});
    }
}
