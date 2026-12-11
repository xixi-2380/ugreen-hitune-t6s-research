package p253u4;

import C4.AbstractC0166a;
import C4.G;
import C4.w;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.media3.common.d;
import androidx.recyclerview.widget.V0;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.common.base.h;
import com.google.common.base.y;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p182o4.b;
import p182o4.c;
import p182o4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Pattern f37783r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f37784m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final V0 f37785n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinkedHashMap f37786o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f37787p = -3.4028235E38f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f37788q = -3.4028235E38f;

    public a(List list) {
        if (list == null || list.isEmpty()) {
            this.f37784m = false;
            this.f37785n = null;
            return;
        }
        this.f37784m = true;
        byte[] bArr = (byte[]) list.get(0);
        int i3 = G.f575a;
        String str = new String(bArr, h.c);
        AbstractC0166a.e(str.startsWith("Format:"));
        V0 v0B = V0.b(str);
        v0B.getClass();
        this.f37785n = v0B;
        i(new w((byte[]) list.get(1), 0, (byte) 0));
    }

    public static int h(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i3;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i3 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i3 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i3, Long.valueOf(j));
        arrayList2.add(i3, i3 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i3 - 1)));
        return i3;
    }

    public static long j(String str) {
        Matcher matcher = f37783r.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        int i3 = G.f575a;
        return (Long.parseLong(matcher.group(4)) * OkHttpUtils.DEFAULT_MILLISECONDS) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    @Override // p182o4.c
    public final e f(int i3, byte[] bArr, boolean z10) {
        w wVar;
        int i10;
        float f10;
        int i11;
        Layout.Alignment alignment;
        int i12;
        int i13;
        float f11;
        float f12;
        float f13;
        float f14;
        int i14;
        float f15;
        int i15;
        int i16;
        int iA;
        int i17;
        a aVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        w wVar2 = new w(bArr, i3);
        boolean z11 = aVar.f37784m;
        if (!z11) {
            aVar.i(wVar2);
        }
        V0 v0B = z11 ? aVar.f37785n : null;
        while (true) {
            String strG = wVar2.g();
            if (strG == null) {
                return new z(19, arrayList, arrayList2);
            }
            if (strG.startsWith("Format:")) {
                v0B = V0.b(strG);
            } else {
                if (strG.startsWith("Dialogue:")) {
                    if (v0B == null) {
                        Log.w("SsaDecoder", strG.length() != 0 ? "Skipping dialogue line before complete format: ".concat(strG) : new String("Skipping dialogue line before complete format: "));
                    } else {
                        int i18 = v0B.f13432f;
                        AbstractC0166a.e(strG.startsWith("Dialogue:"));
                        String[] strArrSplit = strG.substring(9).split(",", i18);
                        if (strArrSplit.length != i18) {
                            Log.w("SsaDecoder", strG.length() != 0 ? "Skipping dialogue line with fewer columns than format: ".concat(strG) : new String("Skipping dialogue line with fewer columns than format: "));
                        } else {
                            if (j(strArrSplit[v0B.f13429b]) == -9223372036854775807L) {
                                Log.w("SsaDecoder", strG.length() != 0 ? "Skipping invalid timing: ".concat(strG) : new String("Skipping invalid timing: "));
                            } else {
                                long j = j(strArrSplit[v0B.c]);
                                if (j == -9223372036854775807L) {
                                    Log.w("SsaDecoder", strG.length() != 0 ? "Skipping invalid timing: ".concat(strG) : new String("Skipping invalid timing: "));
                                } else {
                                    LinkedHashMap linkedHashMap = aVar.f37786o;
                                    d dVar = (linkedHashMap == null || (i17 = v0B.f13430d) == -1) ? null : (d) linkedHashMap.get(strArrSplit[i17].trim());
                                    String str = strArrSplit[v0B.f13431e];
                                    Matcher matcher = c.f37797a.matcher(str);
                                    int i19 = -1;
                                    PointF pointF = null;
                                    while (matcher.find()) {
                                        w wVar3 = wVar2;
                                        String strGroup = matcher.group(1);
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = c.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused) {
                                        }
                                        try {
                                            Matcher matcher2 = c.f37799d.matcher(strGroup);
                                            if (matcher2.find()) {
                                                String strGroup2 = matcher2.group(1);
                                                strGroup2.getClass();
                                                iA = d.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i19 = iA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        wVar2 = wVar3;
                                    }
                                    wVar = wVar2;
                                    String strReplace = c.f37797a.matcher(str).replaceAll("").replace("\\N", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).replace("\\n", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).replace("\\h", " ");
                                    float f16 = aVar.f37787p;
                                    float f17 = aVar.f37788q;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (dVar != null) {
                                        boolean z12 = dVar.f37804f;
                                        Integer num = dVar.c;
                                        if (num != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f18 = dVar.f37802d;
                                        if (f18 == -3.4028235E38f || f17 == -3.4028235E38f) {
                                            f14 = -3.4028235E38f;
                                            i14 = Integer.MIN_VALUE;
                                        } else {
                                            f14 = f18 / f17;
                                            i14 = 1;
                                        }
                                        boolean z13 = dVar.f37803e;
                                        if (z13 && z12) {
                                            f15 = f14;
                                            i15 = i14;
                                            i16 = 33;
                                            i10 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            f15 = f14;
                                            i15 = i14;
                                            i16 = 33;
                                            i10 = 0;
                                            if (z13) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z12 != 0) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (dVar.f37805g) {
                                            spannableString.setSpan(new UnderlineSpan(), i10, spannableString.length(), i16);
                                        }
                                        if (dVar.f37806h) {
                                            spannableString.setSpan(new StrikethroughSpan(), i10, spannableString.length(), i16);
                                        }
                                        i11 = i15;
                                        f10 = f15;
                                    } else {
                                        v0B = v0B;
                                        f16 = f16;
                                        i10 = 0;
                                        f10 = -3.4028235E38f;
                                        i11 = Integer.MIN_VALUE;
                                    }
                                    int i20 = -1;
                                    if (i19 != -1) {
                                        i20 = i19;
                                    } else if (dVar != null) {
                                        i20 = dVar.f37801b;
                                    }
                                    switch (i20) {
                                        case 0:
                                        default:
                                            d.t(30, i20, "Unknown alignment: ", "SsaDecoder");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    int i21 = Integer.MIN_VALUE;
                                    switch (i20) {
                                        case 0:
                                        default:
                                            d.t(30, i20, "Unknown alignment: ", "SsaDecoder");
                                        case -1:
                                            i10 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i10 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i10 = 2;
                                            break;
                                    }
                                    switch (i20) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            d.t(30, i20, "Unknown alignment: ", "SsaDecoder");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i21 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i21 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i21 = 0;
                                            break;
                                    }
                                    if (pointF == null || f17 == -3.4028235E38f || f16 == -3.4028235E38f) {
                                        float f19 = 0.05f;
                                        if (i10 != 0) {
                                            i13 = 1;
                                            if (i10 != 1) {
                                                i12 = 2;
                                                f11 = i10 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i12 = 2;
                                                f11 = 0.5f;
                                            }
                                        } else {
                                            i12 = 2;
                                            i13 = 1;
                                            f11 = 0.05f;
                                        }
                                        if (i21 != 0) {
                                            f19 = i21 != i13 ? i21 != i12 ? -3.4028235E38f : 0.95f : 0.5f;
                                        }
                                        f12 = f19;
                                        f13 = f11;
                                    } else {
                                        f13 = pointF.x / f16;
                                        f12 = pointF.y / f17;
                                    }
                                    b bVar = new b(spannableString, alignment, null, null, f12, 0, i21, f13, i10, i11, f10, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, CropImageView.DEFAULT_ASPECT_RATIO);
                                    int iH = h(j, arrayList2, arrayList);
                                    for (int iH2 = h(r9, arrayList2, arrayList); iH2 < iH; iH2++) {
                                        ((List) arrayList.get(iH2)).add(bVar);
                                    }
                                }
                            }
                        }
                    }
                    wVar = wVar2;
                    v0B = v0B;
                } else {
                    wVar = wVar2;
                    v0B = v0B;
                }
                aVar = this;
                wVar2 = wVar;
                v0B = v0B;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0298  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void i(w wVar) {
        int i3;
        float f10;
        d dVar;
        float f11;
        while (true) {
            String strG = wVar.g();
            if (strG == null) {
                return;
            }
            int i10 = 2;
            int i11 = 0;
            char c = '[';
            if ("[Script Info]".equalsIgnoreCase(strG)) {
                while (true) {
                    String strG2 = wVar.g();
                    if (strG2 == null || (wVar.b() != 0 && (wVar.f646b[wVar.c] & 255) == 91)) {
                        break;
                    }
                    String[] strArrSplit = strG2.split(":");
                    if (strArrSplit.length == 2) {
                        String strB = y.B(strArrSplit[0].trim());
                        strB.getClass();
                        if (strB.equals("playresx")) {
                            this.f37787p = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strB.equals("playresy")) {
                            try {
                                this.f37788q = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strG)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    b bVar = null;
                    while (true) {
                        String strG3 = wVar.g();
                        if (strG3 != null && (wVar.b() == 0 || (wVar.f646b[wVar.c] & 255) != c)) {
                            if (strG3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strG3.substring(7), ",");
                                int i12 = -1;
                                int i13 = -1;
                                int i14 = -1;
                                int i15 = -1;
                                int i16 = -1;
                                int i17 = -1;
                                int i18 = -1;
                                int i19 = -1;
                                for (int i20 = i11; i20 < strArrSplit2.length; i20++) {
                                    String strB2 = y.B(strArrSplit2[i20].trim());
                                    strB2.getClass();
                                    switch (strB2.hashCode()) {
                                        case -1178781136:
                                            i3 = strB2.equals("italic") ? i11 : -1;
                                            break;
                                        case -1026963764:
                                            i3 = strB2.equals("underline") ? 1 : -1;
                                            break;
                                        case -192095652:
                                            i3 = strB2.equals("strikeout") ? i10 : -1;
                                            break;
                                        case -70925746:
                                            i3 = strB2.equals("primarycolour") ? 3 : -1;
                                            break;
                                        case 3029637:
                                            i3 = strB2.equals("bold") ? 4 : -1;
                                            break;
                                        case 3373707:
                                            i3 = strB2.equals("name") ? 5 : -1;
                                            break;
                                        case 366554320:
                                            i3 = strB2.equals("fontsize") ? 6 : -1;
                                            break;
                                        case 1767875043:
                                            i3 = strB2.equals("alignment") ? 7 : -1;
                                            break;
                                        default:
                                            i3 = -1;
                                            break;
                                    }
                                    switch (i3) {
                                        case 0:
                                            i17 = i20;
                                            break;
                                        case 1:
                                            i18 = i20;
                                            break;
                                        case 2:
                                            i19 = i20;
                                            break;
                                        case 3:
                                            i14 = i20;
                                            break;
                                        case 4:
                                            i16 = i20;
                                            break;
                                        case 5:
                                            i12 = i20;
                                            break;
                                        case 6:
                                            i15 = i20;
                                            break;
                                        case 7:
                                            i13 = i20;
                                            break;
                                    }
                                }
                                if (i12 != -1) {
                                    bVar = new b(i12, i13, i14, i15, i16, i17, i18, i19, strArrSplit2.length);
                                }
                            } else {
                                if (strG3.startsWith("Style:")) {
                                    if (bVar == null) {
                                        Log.w("SsaDecoder", strG3.length() != 0 ? "Skipping 'Style:' line before 'Format:' line: ".concat(strG3) : new String("Skipping 'Style:' line before 'Format:' line: "));
                                    } else {
                                        AbstractC0166a.e(strG3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strG3.substring(6), ",");
                                        int length = strArrSplit3.length;
                                        int i21 = bVar.f37796i;
                                        if (length != i21) {
                                            int length2 = strArrSplit3.length;
                                            int i22 = G.f575a;
                                            Locale locale = Locale.US;
                                            StringBuilder sbL = d.l(i21, length2, "Skipping malformed 'Style:' line (expected ", " values, found ", "): '");
                                            sbL.append(strG3);
                                            sbL.append("'");
                                            Log.w("SsaStyle", sbL.toString());
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[bVar.f37789a].trim();
                                                int i23 = bVar.f37790b;
                                                int iA = i23 != -1 ? d.a(strArrSplit3[i23].trim()) : -1;
                                                int i24 = bVar.c;
                                                Integer numC = i24 != -1 ? d.c(strArrSplit3[i24].trim()) : null;
                                                int i25 = bVar.f37791d;
                                                if (i25 != -1) {
                                                    String strTrim2 = strArrSplit3[i25].trim();
                                                    try {
                                                        f11 = Float.parseFloat(strTrim2);
                                                    } catch (NumberFormatException e10) {
                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(strTrim2).length() + 29);
                                                        sb2.append("Failed to parse font size: '");
                                                        sb2.append(strTrim2);
                                                        sb2.append("'");
                                                        AbstractC0166a.w("SsaStyle", sb2.toString(), e10);
                                                        f11 = -3.4028235E38f;
                                                    }
                                                    f10 = f11;
                                                } else {
                                                    f10 = -3.4028235E38f;
                                                }
                                                int i26 = bVar.f37792e;
                                                boolean z10 = i26 != -1 && d.b(strArrSplit3[i26].trim());
                                                int i27 = bVar.f37793f;
                                                boolean z11 = i27 != -1 && d.b(strArrSplit3[i27].trim());
                                                int i28 = bVar.f37794g;
                                                boolean z12 = i28 != -1 && d.b(strArrSplit3[i28].trim());
                                                int i29 = bVar.f37795h;
                                                dVar = new d(strTrim, iA, numC, f10, z10, z11, z12, i29 != -1 && d.b(strArrSplit3[i29].trim()));
                                            } catch (RuntimeException e11) {
                                                StringBuilder sb3 = new StringBuilder(strG3.length() + 36);
                                                sb3.append("Skipping malformed 'Style:' line: '");
                                                sb3.append(strG3);
                                                sb3.append("'");
                                                AbstractC0166a.w("SsaStyle", sb3.toString(), e11);
                                                dVar = null;
                                            }
                                            if (dVar != null) {
                                                linkedHashMap.put(dVar.f37800a, dVar);
                                            }
                                        }
                                        dVar = null;
                                        if (dVar != null) {
                                            linkedHashMap.put(dVar.f37800a, dVar);
                                        }
                                    }
                                }
                                i10 = 2;
                                i11 = 0;
                                c = '[';
                            }
                        }
                    }
                }
                this.f37786o = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strG)) {
                Log.i("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strG)) {
                return;
            }
        }
    }
}
