package p301z4;

import C4.G;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.google.android.exoplayer2.C1155y;
import com.google.common.collect.AbstractC1253n3;
import com.google.common.collect.AbstractC1265q0;
import com.google.common.collect.ImmutableList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39498b;
    public final e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f39499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f39503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39504i;
    public final boolean j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f39505l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f39506m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f39507n;

    /* JADX WARN: Multi-variable type inference failed */
    public c(C1155y c1155y, e eVar, int i3) {
        ImmutableList immutableList;
        int i10;
        int iE1;
        String[] strArrSplit;
        int iE2;
        ImmutableList immutableList2 = eVar.f39573m;
        this.c = eVar;
        this.f39498b = j.I1(c1155y.c);
        this.f39499d = j.G1(i3, false);
        int i11 = 0;
        while (true) {
            immutableList = eVar.f39577q;
            i10 = Integer.MAX_VALUE;
            if (i11 >= immutableList2.size()) {
                iE1 = 0;
                i11 = Integer.MAX_VALUE;
                break;
            } else {
                iE1 = j.E1(c1155y, (String) immutableList2.get(i11), false);
                if (iE1 > 0) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        this.f39501f = i11;
        this.f39500e = iE1;
        this.f39502g = Integer.bitCount(c1155y.f20964e & eVar.f39574n);
        boolean z10 = true;
        this.j = (c1155y.f20963d & 1) != 0;
        int i12 = c1155y.f20980y;
        this.k = i12;
        this.f39505l = c1155y.f20981z;
        int i13 = c1155y.f20967h;
        this.f39506m = i13;
        if ((i13 != -1 && i13 > eVar.f39576p) || (i12 != -1 && i12 > eVar.f39575o)) {
            z10 = false;
        }
        this.f39497a = z10;
        int i14 = G.f575a;
        Configuration configuration = Resources.getSystem().getConfiguration();
        int i15 = G.f575a;
        if (i15 >= 24) {
            strArrSplit = configuration.getLocales().toLanguageTags().split(",", -1);
        } else {
            Locale locale = configuration.locale;
            strArrSplit = new String[]{i15 >= 21 ? locale.toLanguageTag() : locale.toString()};
        }
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            strArrSplit[i16] = G.r(strArrSplit[i16]);
        }
        int i17 = 0;
        while (true) {
            if (i17 >= strArrSplit.length) {
                iE2 = 0;
                i17 = Integer.MAX_VALUE;
                break;
            } else {
                iE2 = j.E1(c1155y, strArrSplit[i17], false);
                if (iE2 > 0) {
                    break;
                } else {
                    i17++;
                }
            }
        }
        this.f39503h = i17;
        this.f39504i = iE2;
        for (int i18 = 0; i18 < immutableList.size(); i18++) {
            String str = c1155y.f20969l;
            if (str != null && str.equals(immutableList.get(i18))) {
                i10 = i18;
                break;
            }
        }
        this.f39507n = i10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(c cVar) {
        boolean z10 = this.f39499d;
        boolean z11 = this.f39497a;
        AbstractC1253n3 abstractC1253n3Reverse = (z11 && z10) ? j.f39556f : j.f39556f.reverse();
        boolean z12 = cVar.f39499d;
        int i3 = cVar.f39506m;
        AbstractC1265q0 abstractC1265q0C = AbstractC1265q0.f21945a.d(z10, z12).c(Integer.valueOf(this.f39501f), Integer.valueOf(cVar.f39501f), AbstractC1253n3.natural().reverse()).a(this.f39500e, cVar.f39500e).a(this.f39502g, cVar.f39502g).d(z11, cVar.f39497a).c(Integer.valueOf(this.f39507n), Integer.valueOf(cVar.f39507n), AbstractC1253n3.natural().reverse());
        int i10 = this.f39506m;
        AbstractC1265q0 abstractC1265q0C2 = abstractC1265q0C.c(Integer.valueOf(i10), Integer.valueOf(i3), this.c.f39581u ? j.f39556f.reverse() : j.f39557g).d(this.j, cVar.j).c(Integer.valueOf(this.f39503h), Integer.valueOf(cVar.f39503h), AbstractC1253n3.natural().reverse()).a(this.f39504i, cVar.f39504i).c(Integer.valueOf(this.k), Integer.valueOf(cVar.k), abstractC1253n3Reverse).c(Integer.valueOf(this.f39505l), Integer.valueOf(cVar.f39505l), abstractC1253n3Reverse);
        Integer numValueOf = Integer.valueOf(i10);
        Integer numValueOf2 = Integer.valueOf(i3);
        if (!G.a(this.f39498b, cVar.f39498b)) {
            abstractC1253n3Reverse = j.f39557g;
        }
        return abstractC1265q0C2.c(numValueOf, numValueOf2, abstractC1253n3Reverse).f();
    }
}
