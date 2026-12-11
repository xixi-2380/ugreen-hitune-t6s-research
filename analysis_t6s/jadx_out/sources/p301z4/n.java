package p301z4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p134k4.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class n implements Parcelable {
    public static final Parcelable.Creator<n> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39565b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f39567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f39568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f39570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f39571i;
    public final int j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ImmutableList f39572l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImmutableList f39573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f39574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f39575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f39576p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ImmutableList f39577q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ImmutableList f39578r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f39579s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f39580t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f39581u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f39582v;

    static {
        ImmutableList.of();
        ImmutableList.of();
        ImmutableList.of();
        ImmutableList.of();
        CREATOR = new f(12);
    }

    public n(f fVar) {
        this.f39564a = fVar.f39521a;
        this.f39565b = fVar.f39522b;
        this.c = fVar.c;
        this.f39566d = fVar.f39523d;
        this.f39567e = 0;
        this.f39568f = 0;
        this.f39569g = 0;
        this.f39570h = 0;
        this.f39571i = fVar.f39524e;
        this.j = fVar.f39525f;
        this.k = fVar.f39526g;
        this.f39572l = fVar.f39527h;
        this.f39573m = fVar.f39528i;
        this.f39574n = 0;
        this.f39575o = fVar.j;
        this.f39576p = fVar.k;
        this.f39577q = fVar.f39529l;
        this.f39578r = fVar.f39530m;
        this.f39579s = fVar.f39531n;
        this.f39580t = false;
        this.f39581u = false;
        this.f39582v = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            n nVar = (n) obj;
            if (this.f39564a == nVar.f39564a && this.f39565b == nVar.f39565b && this.c == nVar.c && this.f39566d == nVar.f39566d && this.f39567e == nVar.f39567e && this.f39568f == nVar.f39568f && this.f39569g == nVar.f39569g && this.f39570h == nVar.f39570h && this.k == nVar.k && this.f39571i == nVar.f39571i && this.j == nVar.j && this.f39572l.equals(nVar.f39572l) && this.f39573m.equals(nVar.f39573m) && this.f39574n == nVar.f39574n && this.f39575o == nVar.f39575o && this.f39576p == nVar.f39576p && this.f39577q.equals(nVar.f39577q) && this.f39578r.equals(nVar.f39578r) && this.f39579s == nVar.f39579s && this.f39580t == nVar.f39580t && this.f39581u == nVar.f39581u && this.f39582v == nVar.f39582v) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.f39578r.hashCode() + ((this.f39577q.hashCode() + ((((((((this.f39573m.hashCode() + ((this.f39572l.hashCode() + ((((((((((((((((((((((this.f39564a + 31) * 31) + this.f39565b) * 31) + this.c) * 31) + this.f39566d) * 31) + this.f39567e) * 31) + this.f39568f) * 31) + this.f39569g) * 31) + this.f39570h) * 31) + (this.k ? 1 : 0)) * 31) + this.f39571i) * 31) + this.j) * 31)) * 31)) * 31) + this.f39574n) * 31) + this.f39575o) * 31) + this.f39576p) * 31)) * 31)) * 31) + this.f39579s) * 31) + (this.f39580t ? 1 : 0)) * 31) + (this.f39581u ? 1 : 0)) * 31) + (this.f39582v ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeList(this.f39573m);
        parcel.writeInt(this.f39574n);
        parcel.writeList(this.f39578r);
        parcel.writeInt(this.f39579s);
        int i10 = G.f575a;
        parcel.writeInt(this.f39580t ? 1 : 0);
        parcel.writeInt(this.f39564a);
        parcel.writeInt(this.f39565b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f39566d);
        parcel.writeInt(this.f39567e);
        parcel.writeInt(this.f39568f);
        parcel.writeInt(this.f39569g);
        parcel.writeInt(this.f39570h);
        parcel.writeInt(this.f39571i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeList(this.f39572l);
        parcel.writeInt(this.f39575o);
        parcel.writeInt(this.f39576p);
        parcel.writeList(this.f39577q);
        parcel.writeInt(this.f39581u ? 1 : 0);
        parcel.writeInt(this.f39582v ? 1 : 0);
    }

    public n(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, null);
        this.f39573m = ImmutableList.copyOf((Collection) arrayList);
        this.f39574n = parcel.readInt();
        ArrayList arrayList2 = new ArrayList();
        parcel.readList(arrayList2, null);
        this.f39578r = ImmutableList.copyOf((Collection) arrayList2);
        this.f39579s = parcel.readInt();
        int i3 = G.f575a;
        this.f39580t = parcel.readInt() != 0;
        this.f39564a = parcel.readInt();
        this.f39565b = parcel.readInt();
        this.c = parcel.readInt();
        this.f39566d = parcel.readInt();
        this.f39567e = parcel.readInt();
        this.f39568f = parcel.readInt();
        this.f39569g = parcel.readInt();
        this.f39570h = parcel.readInt();
        this.f39571i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt() != 0;
        ArrayList arrayList3 = new ArrayList();
        parcel.readList(arrayList3, null);
        this.f39572l = ImmutableList.copyOf((Collection) arrayList3);
        this.f39575o = parcel.readInt();
        this.f39576p = parcel.readInt();
        ArrayList arrayList4 = new ArrayList();
        parcel.readList(arrayList4, null);
        this.f39577q = ImmutableList.copyOf((Collection) arrayList4);
        this.f39581u = parcel.readInt() != 0;
        this.f39582v = parcel.readInt() != 0;
    }
}
