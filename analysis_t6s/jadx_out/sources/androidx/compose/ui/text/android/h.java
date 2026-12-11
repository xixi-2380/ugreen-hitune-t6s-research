package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Layout f12183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12184b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f12185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f12186e;

    public h(Layout layout) {
        this.f12183a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iK0 = kotlin.text.q.K0(this.f12183a.getText(), '\n', length, 4);
            length = iK0 < 0 ? this.f12183a.getText().length() : iK0 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f12183a.getText().length());
        this.f12184b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(null);
        }
        this.c = arrayList2;
        this.f12185d = new boolean[this.f12184b.size()];
        this.f12184b.size();
    }

    public final float a(int i3, boolean z10) {
        Layout layout = this.f12183a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i3));
        if (i3 > lineEnd) {
            i3 = lineEnd;
        }
        return z10 ? layout.getPrimaryHorizontal(i3) : layout.getSecondaryHorizontal(i3);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    public final float b(int i3, boolean z10, boolean z11) {
        boolean z12;
        int i10;
        Bidi bidi;
        Bidi bidi2;
        char[] cArr;
        boolean z13;
        int iC = i3;
        if (!z11) {
            return a(i3, z10);
        }
        Layout layout = this.f12183a;
        int iB = o.b(layout, iC, z11);
        int lineStart = layout.getLineStart(iB);
        int lineEnd = layout.getLineEnd(iB);
        if (iC != lineStart && iC != lineEnd) {
            return a(i3, z10);
        }
        if (iC == 0 || iC == layout.getText().length()) {
            return a(i3, z10);
        }
        Integer numValueOf = Integer.valueOf(iC);
        ArrayList arrayList = this.f12184b;
        int iY = kotlin.collections.t.Y(arrayList, numValueOf);
        int i11 = iY < 0 ? -(iY + 1) : iY + 1;
        if (z11 && i11 > 0) {
            int i12 = i11 - 1;
            if (iC == ((Number) arrayList.get(i12)).intValue()) {
                i11 = i12;
            }
        }
        boolean z14 = layout.getParagraphDirection(layout.getLineForOffset(i11 == 0 ? 0 : ((Number) arrayList.get(i11 + (-1))).intValue())) == -1;
        int iC2 = c(lineEnd, lineStart);
        int iIntValue = i11 == 0 ? 0 : ((Number) arrayList.get(i11 - 1)).intValue();
        int i13 = lineStart - iIntValue;
        int i14 = iC2 - iIntValue;
        boolean[] zArr = this.f12185d;
        boolean z15 = zArr[i11];
        ArrayList arrayList2 = this.c;
        if (z15) {
            bidi2 = (Bidi) arrayList2.get(i11);
            i10 = -1;
        } else {
            int iIntValue2 = i11 == 0 ? 0 : ((Number) arrayList.get(i11 - 1)).intValue();
            int iIntValue3 = ((Number) arrayList.get(i11)).intValue();
            int i15 = iIntValue3 - iIntValue2;
            char[] cArr2 = this.f12186e;
            if (cArr2 == null || cArr2.length < i15) {
                cArr2 = new char[i15];
            }
            TextUtils.getChars(layout.getText(), iIntValue2, iIntValue3, cArr2, 0);
            if (Bidi.requiresBidi(cArr2, 0, i15)) {
                i10 = -1;
                Bidi bidi3 = new Bidi(cArr2, 0, null, 0, i15, layout.getParagraphDirection(layout.getLineForOffset(i11 == 0 ? 0 : ((Number) arrayList.get(i11 + (-1))).intValue())) == -1 ? 1 : 0);
                z12 = true;
                if (bidi3.getRunCount() != 1) {
                    bidi = bidi3;
                }
                arrayList2.set(i11, bidi);
                zArr[i11] = z12;
                if (bidi != null) {
                    cArr = this.f12186e;
                    if (cArr2 == cArr) {
                        cArr2 = null;
                    } else {
                        cArr2 = cArr;
                    }
                }
                this.f12186e = cArr2;
                bidi2 = bidi;
            } else {
                z12 = true;
                i10 = -1;
            }
            bidi = null;
            arrayList2.set(i11, bidi);
            zArr[i11] = z12;
            if (bidi != null) {
                cArr = this.f12186e;
                if (cArr2 == cArr) {
                    cArr2 = null;
                } else {
                    cArr2 = cArr;
                }
            }
            this.f12186e = cArr2;
            bidi2 = bidi;
        }
        Bidi bidiCreateLineBidi = bidi2 != null ? bidi2.createLineBidi(i13, i14) : null;
        if (bidiCreateLineBidi == null) {
            z13 = true;
        } else {
            if (bidiCreateLineBidi.getRunCount() != 1) {
                int runCount = bidiCreateLineBidi.getRunCount();
                g[] gVarArr = new g[runCount];
                for (int i16 = 0; i16 < runCount; i16++) {
                    gVarArr[i16] = new g(bidiCreateLineBidi.getRunStart(i16) + lineStart, bidiCreateLineBidi.getRunLimit(i16) + lineStart, bidiCreateLineBidi.getRunLevel(i16) % 2 == 1);
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i17 = 0; i17 < runCount2; i17++) {
                    bArr[i17] = (byte) bidiCreateLineBidi.getRunLevel(i17);
                }
                Bidi.reorderVisually(bArr, 0, gVarArr, 0, runCount);
                if (iC == lineStart) {
                    int i18 = 0;
                    while (true) {
                        if (i18 >= runCount) {
                            i18 = i10;
                            break;
                        }
                        if (gVarArr[i18].f12181a == iC) {
                            break;
                        }
                        i18++;
                    }
                    g gVar = gVarArr[i18];
                    if (z10 || z14 == gVar.c) {
                        z14 = !z14;
                    }
                    if (i18 == 0 && z14) {
                        return layout.getLineLeft(iB);
                    }
                    if (i18 != runCount - 1 || z14) {
                        return z14 ? layout.getPrimaryHorizontal(gVarArr[i18 - 1].f12181a) : layout.getPrimaryHorizontal(gVarArr[i18 + 1].f12181a);
                    }
                    return layout.getLineRight(iB);
                }
                if (iC > iC2) {
                    iC = c(iC, lineStart);
                }
                int i19 = 0;
                while (true) {
                    if (i19 >= runCount) {
                        i19 = i10;
                        break;
                    }
                    if (gVarArr[i19].f12182b == iC) {
                        break;
                    }
                    i19++;
                }
                g gVar2 = gVarArr[i19];
                if (!z10 && z14 != gVar2.c) {
                    z14 = !z14;
                }
                if (i19 == 0 && z14) {
                    return layout.getLineLeft(iB);
                }
                if (i19 != runCount - 1 || z14) {
                    return z14 ? layout.getPrimaryHorizontal(gVarArr[i19 - 1].f12182b) : layout.getPrimaryHorizontal(gVarArr[i19 + 1].f12182b);
                }
                return layout.getLineRight(iB);
            }
            z13 = true;
        }
        boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
        if (z10 || z14 == zIsRtlCharAt) {
            z14 = !z14 ? z13 : false;
        }
        return iC == lineStart ? z14 : !z14 ? z13 : false ? layout.getLineLeft(iB) : layout.getLineRight(iB);
    }

    public final int c(int i3, int i10) {
        while (i3 > i10) {
            char cCharAt = this.f12183a.getText().charAt(i3 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((kotlin.jvm.internal.h.i(cCharAt, 8192) < 0 || kotlin.jvm.internal.h.i(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i3;
            }
            i3--;
        }
        return i3;
    }
}
