package p193p4;

import C4.G;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f36976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f36977b;
    public final StringBuilder c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36982h;

    public b(int i3, int i10) {
        ArrayList arrayList = new ArrayList();
        this.f36976a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f36977b = arrayList2;
        StringBuilder sb2 = new StringBuilder();
        this.c = sb2;
        this.f36981g = i3;
        arrayList.clear();
        arrayList2.clear();
        sb2.setLength(0);
        this.f36978d = 15;
        this.f36979e = 0;
        this.f36980f = 0;
        this.f36982h = i10;
    }

    public final void a(char c) {
        StringBuilder sb2 = this.c;
        if (sb2.length() < 32) {
            sb2.append(c);
        }
    }

    public final void b() {
        StringBuilder sb2 = this.c;
        int length = sb2.length();
        if (length > 0) {
            sb2.delete(length - 1, length);
            ArrayList arrayList = this.f36976a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) arrayList.get(size);
                int i3 = aVar.c;
                if (i3 != length) {
                    return;
                }
                aVar.c = i3 - 1;
            }
        }
    }

    public final p182o4.b c(int i3) {
        int i10;
        float f10;
        int i11 = this.f36979e + this.f36980f;
        int i12 = 32 - i11;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i13 = 0;
        while (true) {
            ArrayList arrayList = this.f36977b;
            if (i13 >= arrayList.size()) {
                break;
            }
            CharSequence charSequenceSubSequence = (CharSequence) arrayList.get(i13);
            int i14 = G.f575a;
            if (charSequenceSubSequence.length() > i12) {
                charSequenceSubSequence = charSequenceSubSequence.subSequence(0, i12);
            }
            spannableStringBuilder.append(charSequenceSubSequence);
            spannableStringBuilder.append('\n');
            i13++;
        }
        SpannableString spannableStringD = d();
        int i15 = G.f575a;
        int length = spannableStringD.length();
        SpannableString spannableStringSubSequence = spannableStringD;
        if (length > i12) {
            spannableStringSubSequence = spannableStringD.subSequence(0, i12);
        }
        spannableStringBuilder.append((CharSequence) spannableStringSubSequence);
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int length2 = i12 - spannableStringBuilder.length();
        int i16 = i11 - length2;
        if (i3 != Integer.MIN_VALUE) {
            i10 = i3;
        } else if (this.f36981g != 2 || (Math.abs(i16) >= 3 && length2 >= 0)) {
            i10 = (this.f36981g != 2 || i16 <= 0) ? 0 : 2;
        } else {
            i10 = 1;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                i11 = 32 - length2;
            }
            f10 = ((i11 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f10 = 0.5f;
        }
        float f11 = f10;
        int i17 = this.f36978d;
        if (i17 > 7) {
            i17 -= 17;
        } else if (this.f36981g == 1) {
            i17 -= this.f36982h - 1;
        }
        return new p182o4.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i17, 1, Integer.MIN_VALUE, f11, i10, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
        int length = spannableStringBuilder.length();
        int i3 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = 0;
        int i14 = 0;
        boolean z10 = false;
        while (true) {
            ArrayList arrayList = this.f36976a;
            if (i13 >= arrayList.size()) {
                break;
            }
            a aVar = (a) arrayList.get(i13);
            boolean z11 = aVar.f36975b;
            int i15 = aVar.f36974a;
            if (i15 != 8) {
                boolean z12 = i15 == 7;
                if (i15 != 7) {
                    i12 = c.f36983A[i15];
                }
                z10 = z12;
            }
            int i16 = aVar.c;
            i13++;
            if (i16 != (i13 < arrayList.size() ? ((a) arrayList.get(i13)).c : length)) {
                if (i3 != -1 && !z11) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i16, 33);
                    i3 = -1;
                } else if (i3 == -1 && z11) {
                    i3 = i16;
                }
                if (i10 != -1 && !z10) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i10, i16, 33);
                    i10 = -1;
                } else if (i10 == -1 && z10) {
                    i10 = i16;
                }
                if (i12 != i11) {
                    if (i11 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), i14, i16, 33);
                    }
                    i11 = i12;
                    i14 = i16;
                }
            }
        }
        if (i3 != -1 && i3 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, length, 33);
        }
        if (i10 != -1 && i10 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, length, 33);
        }
        if (i14 != length && i11 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i11), i14, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f36976a.isEmpty() && this.f36977b.isEmpty() && this.c.length() == 0;
    }
}
