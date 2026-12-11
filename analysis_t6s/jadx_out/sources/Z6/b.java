package Z6;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6653b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6659i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f6660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f6661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f6662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f6663o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f6664p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public S6.c f6665q;

    public final boolean a(int i3) {
        int i10;
        boolean z10 = i3 > 3 ? i3 == 4 || i3 == 8 || i3 == 6 ? (i10 = this.f6656f) == 4 || i10 == 8 || i10 == 6 : i3 == this.f6656f : this.f6656f <= 3;
        if (!z10) {
            F6.b.k(String.format("ic conflict: 0x%02X, 0x%02X", Integer.valueOf(i3), Integer.valueOf(this.f6656f)));
            b(4101);
        }
        return z10;
    }

    public final void b(int i3) {
        this.f6659i = false;
        this.f6658h = i3;
    }

    public final void c(int i3, int i10) {
        Locale locale = Locale.US;
        F6.b.i("nonConfigVersionFlag=" + i3 + ", configVersionFlag=" + i10);
        if (i3 < 0) {
            F6.b.k("all code image version must >= active image version");
            b(4114);
        } else {
            if (i3 != 0 || i10 > 0) {
                return;
            }
            F6.b.d("there must be at least one data image version> active image version");
            b(4113);
        }
    }

    public final void d(int i3, int i10, boolean z10) {
        Locale locale = Locale.US;
        F6.b.i("nonConfigVersionFlag=" + i3 + ", configVersionFlag=" + i10);
        if (i3 < 0) {
            F6.b.k("all code image version must >= active image version");
            b(4114);
            return;
        }
        if (i3 == 0) {
            if (i10 < 0) {
                F6.b.d("there must be at least one data image version> active image version");
                b(4113);
            } else {
                if (i10 != 0 || z10) {
                    return;
                }
                F6.b.d("there must be at least one data image version> active image version");
                b(4113);
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinInfo{\n");
        sb2.append("path=" + this.f6652a + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        Locale locale = Locale.US;
        sb2.append("fileName=" + this.f6653b + ", fileSize=" + this.c + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(String.format(locale, "fileType=0x%02X, isPackFile=%b, bankIndicator=0x%02X, updateBank=0x%02X\n", Integer.valueOf(this.f6654d), Boolean.valueOf(this.f6655e), Integer.valueOf(this.j), Integer.valueOf(this.k)));
        sb2.append(String.format(locale, "icType=0x%02X, updateEnabled=%b, status=%d\n", Integer.valueOf(this.f6656f), Boolean.valueOf(this.f6659i), Integer.valueOf(this.f6658h)));
        if (this.f6655e) {
            ArrayList arrayList = this.f6660l;
            sb2.append("subFileInfos.size=" + (arrayList != null ? arrayList.size() : 0) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            ArrayList arrayList2 = this.f6662n;
            sb2.append("subFileInfos1.size=" + (arrayList2 != null ? arrayList2.size() : 0) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            ArrayList arrayList3 = this.f6663o;
            sb2.append("supportSubFileInfos.size=" + (arrayList3 != null ? arrayList3.size() : 0) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        } else {
            ArrayList arrayList4 = this.f6661m;
            sb2.append("subBinInputStreams.size=" + (arrayList4 != null ? arrayList4.size() : 0) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            ArrayList arrayList5 = this.f6664p;
            sb2.append("supportBinInputStreams.size=" + (arrayList5 != null ? arrayList5.size() : 0) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb2.append("version=" + this.f6657g + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
