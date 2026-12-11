package p278x4;

import C4.G;
import C4.w;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.base.h;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import p182o4.b;
import p182o4.c;
import p182o4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f38392m = new w(0, (byte) 0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f38393n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f38394o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f38395p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f38396q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f38397r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f38398s;

    public a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f38394o = 0;
            this.f38395p = -1;
            this.f38396q = "sans-serif";
            this.f38393n = false;
            this.f38397r = 0.85f;
            this.f38398s = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f38394o = bArr[24];
        this.f38395p = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f38396q = "Serif".equals(new String(bArr, 43, bArr.length - 43, h.c)) ? "serif" : "sans-serif";
        int i3 = bArr[25] * 20;
        this.f38398s = i3;
        boolean z10 = (bArr[0] & 32) != 0;
        this.f38393n = z10;
        if (z10) {
            this.f38397r = G.f(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i3, CropImageView.DEFAULT_ASPECT_RATIO, 0.95f);
        } else {
            this.f38397r = 0.85f;
        }
    }

    public static void h(SpannableStringBuilder spannableStringBuilder, int i3, int i10, int i11, int i12, int i13) {
        if (i3 != i10) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i3 >>> 8) | ((i3 & 255) << 24)), i11, i12, i13 | 33);
        }
    }

    public static void i(SpannableStringBuilder spannableStringBuilder, int i3, int i10, int i11, int i12, int i13) {
        if (i3 != i10) {
            int i14 = i13 | 33;
            boolean z10 = (i3 & 1) != 0;
            boolean z11 = (i3 & 2) != 0;
            if (z10) {
                if (z11) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i11, i12, i14);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i11, i12, i14);
                }
            } else if (z11) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i11, i12, i14);
            }
            boolean z12 = (i3 & 4) != 0;
            if (z12) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, i12, i14);
            }
            if (z12 || z10 || z11) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i11, i12, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    @Override // p182o4.c
    public final e f(int i3, byte[] bArr, boolean z10) throws SubtitleDecoderException {
        String strO;
        float f10;
        w wVar = this.f38392m;
        wVar.y(i3, bArr);
        int i10 = 2;
        if (wVar.b() < 2) {
            throw new SubtitleDecoderException("Unexpected subtitle format.");
        }
        int iV = wVar.v();
        int i11 = 8;
        int i12 = 1;
        if (iV == 0) {
            strO = "";
        } else if (wVar.b() >= 2) {
            byte[] bArr2 = wVar.f646b;
            int i13 = wVar.c;
            char c = (char) ((bArr2[i13 + 1] & 255) | ((bArr2[i13] & 255) << 8));
            if (c == 65279 || c == 65534) {
                strO = wVar.o(iV, h.f21520d);
            } else {
                strO = wVar.o(iV, h.c);
            }
        } else {
            strO = wVar.o(iV, h.c);
        }
        if (strO.isEmpty()) {
            return b.f38399b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strO);
        i(spannableStringBuilder, this.f38394o, 0, 0, spannableStringBuilder.length(), 16711680);
        h(spannableStringBuilder, this.f38395p, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        int i14 = 0;
        String str = this.f38396q;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f11 = this.f38397r;
        while (wVar.b() >= i11) {
            int i15 = wVar.c;
            int iF = wVar.f();
            int iF2 = wVar.f();
            if (iF2 != 1937013100) {
                f10 = f11;
                if (iF2 == 1952608120 && this.f38393n) {
                    i10 = 2;
                    if (wVar.b() < 2) {
                        throw new SubtitleDecoderException("Unexpected subtitle format.");
                    }
                    f11 = G.f(wVar.v() / this.f38398s, CropImageView.DEFAULT_ASPECT_RATIO, 0.95f);
                } else {
                    i10 = 2;
                }
                wVar.A(i15 + iF);
                i11 = 8;
                i12 = 1;
                i14 = 0;
            } else {
                if (wVar.b() < i10) {
                    throw new SubtitleDecoderException("Unexpected subtitle format.");
                }
                int iV2 = wVar.v();
                int i16 = i14;
                while (i16 < iV2) {
                    if (wVar.b() < 12) {
                        throw new SubtitleDecoderException("Unexpected subtitle format.");
                    }
                    int iV3 = wVar.v();
                    int iV4 = wVar.v();
                    wVar.B(i10);
                    int i17 = iV2;
                    int iQ = wVar.q();
                    wVar.B(i12);
                    int iF3 = wVar.f();
                    if (iV4 > spannableStringBuilder.length()) {
                        int length2 = spannableStringBuilder.length();
                        StringBuilder sb2 = new StringBuilder(68);
                        sb2.append("Truncating styl end (");
                        sb2.append(iV4);
                        sb2.append(") to cueText.length() (");
                        sb2.append(length2);
                        sb2.append(").");
                        Log.w("Tx3gDecoder", sb2.toString());
                        iV4 = spannableStringBuilder.length();
                    }
                    if (iV3 >= iV4) {
                        StringBuilder sb3 = new StringBuilder(60);
                        sb3.append("Ignoring styl with start (");
                        sb3.append(iV3);
                        sb3.append(") >= end (");
                        sb3.append(iV4);
                        sb3.append(").");
                        Log.w("Tx3gDecoder", sb3.toString());
                    } else {
                        i(spannableStringBuilder, iQ, this.f38394o, iV3, iV4, 0);
                        h(spannableStringBuilder, iF3, this.f38395p, iV3, iV4, 0);
                    }
                    i16++;
                    iV2 = i17;
                    f11 = f11;
                    i10 = 2;
                    i12 = 1;
                }
                f10 = f11;
            }
            f11 = f10;
            wVar.A(i15 + iF);
            i11 = 8;
            i12 = 1;
            i14 = 0;
        }
        return new b(new b(spannableStringBuilder, null, null, null, f11, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO));
    }
}
