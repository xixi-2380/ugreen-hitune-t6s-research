package androidx.recyclerview.widget;

import C4.AbstractC0166a;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13429b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13432f;

    public static V0 b(String str) {
        AbstractC0166a.e(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i3 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
            String strB = com.google.common.base.y.B(strArrSplit[i13].trim());
            strB.getClass();
            switch (strB) {
                case "end":
                    i10 = i13;
                    break;
                case "text":
                    i12 = i13;
                    break;
                case "start":
                    i3 = i13;
                    break;
                case "style":
                    i11 = i13;
                    break;
            }
        }
        if (i3 == -1 || i10 == -1 || i12 == -1) {
            return null;
        }
        return new V0(i3, i10, i11, i12, strArrSplit.length);
    }

    public boolean a() {
        int i3;
        int i10;
        int i11;
        int i12 = this.f13429b;
        int i13 = 2;
        if ((i12 & 7) != 0) {
            int i14 = this.f13431e;
            int i15 = this.c;
            if (i14 > i15) {
                i11 = 1;
            } else {
                i11 = i14 == i15 ? 2 : 4;
            }
            if ((i11 & i12) == 0) {
                return false;
            }
        }
        if ((i12 & 112) != 0) {
            int i16 = this.f13431e;
            int i17 = this.f13430d;
            if (i16 > i17) {
                i10 = 1;
            } else {
                i10 = i16 == i17 ? 2 : 4;
            }
            if (((i10 << 4) & i12) == 0) {
                return false;
            }
        }
        if ((i12 & 1792) != 0) {
            int i18 = this.f13432f;
            int i19 = this.c;
            if (i18 > i19) {
                i3 = 1;
            } else {
                i3 = i18 == i19 ? 2 : 4;
            }
            if (((i3 << 8) & i12) == 0) {
                return false;
            }
        }
        if ((i12 & 28672) != 0) {
            int i20 = this.f13432f;
            int i21 = this.f13430d;
            if (i20 > i21) {
                i13 = 1;
            } else if (i20 != i21) {
                i13 = 4;
            }
            if ((i12 & (i13 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean c(int i3) {
        return i3 != -1 && this.f13430d == (i3 % 3) * 3;
    }

    public void d() {
        this.f13432f = (this.f13430d / 3) + ((this.f13431e / 30) * 3);
    }

    public String toString() {
        switch (this.f13428a) {
            case 2:
                return this.f13432f + "|" + this.f13431e;
            default:
                return super.toString();
        }
    }

    public V0(int i3, int i10, int i11, int i12, int i13, byte b10) {
        this.f13428a = i13;
        switch (i13) {
            case 2:
                this.f13432f = -1;
                this.f13429b = i3;
                this.c = i10;
                this.f13430d = i11;
                this.f13431e = i12;
                break;
            default:
                this.f13429b = i3;
                this.c = i12;
                this.f13430d = i10;
                this.f13431e = i11;
                this.f13432f = i10 + i11;
                break;
        }
    }

    public V0(int i3, int i10, int i11, int i12, int i13) {
        this.f13428a = 3;
        this.f13429b = i3;
        this.c = i10;
        this.f13430d = i11;
        this.f13431e = i12;
        this.f13432f = i13;
    }
}
