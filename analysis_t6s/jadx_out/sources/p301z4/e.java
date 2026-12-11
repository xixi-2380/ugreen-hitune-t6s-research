package p301z4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Map;
import p134k4.f;
import p146l4.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends n {
    public static final Parcelable.Creator<e> CREATOR;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f39510A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f39511B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final boolean f39512C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f39513D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f39514E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f39515F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final boolean f39516G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final SparseArray f39517H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final SparseBooleanArray f39518I;
    public final int w;
    public final boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f39519y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f39520z;

    static {
        ImmutableList.of();
        ImmutableList.of();
        ImmutableList.of();
        ImmutableList.of();
        new SparseArray();
        new SparseBooleanArray();
        CREATOR = new f(10);
    }

    public e(f fVar) {
        super(fVar);
        this.x = fVar.f39532o;
        this.f39519y = false;
        this.f39520z = fVar.f39533p;
        this.f39510A = fVar.f39534q;
        this.f39511B = false;
        this.f39512C = false;
        this.f39513D = false;
        this.w = 0;
        this.f39514E = fVar.f39535r;
        this.f39515F = false;
        this.f39516G = fVar.f39536s;
        this.f39517H = fVar.f39537t;
        this.f39518I = fVar.f39538u;
    }

    @Override // p301z4.n, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p301z4.n
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (super.equals(eVar) && this.x == eVar.x && this.f39519y == eVar.f39519y && this.f39520z == eVar.f39520z && this.f39510A == eVar.f39510A && this.f39511B == eVar.f39511B && this.f39512C == eVar.f39512C && this.f39513D == eVar.f39513D && this.w == eVar.w && this.f39514E == eVar.f39514E && this.f39515F == eVar.f39515F && this.f39516G == eVar.f39516G) {
                SparseBooleanArray sparseBooleanArray = eVar.f39518I;
                SparseBooleanArray sparseBooleanArray2 = this.f39518I;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i3 = 0; i3 < size; i3++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i3)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = eVar.f39517H;
                    SparseArray sparseArray2 = this.f39517H;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i10 = 0; i10 < size2; i10++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i10));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i10);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        L l3 = (L) entry.getKey();
                                        if (!map2.containsKey(l3) || !G.a(entry.getValue(), map2.get(l3))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p301z4.n
    public final int hashCode() {
        return ((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.x ? 1 : 0)) * 31) + (this.f39519y ? 1 : 0)) * 31) + (this.f39520z ? 1 : 0)) * 31) + (this.f39510A ? 1 : 0)) * 31) + (this.f39511B ? 1 : 0)) * 31) + (this.f39512C ? 1 : 0)) * 31) + (this.f39513D ? 1 : 0)) * 31) + this.w) * 31) + (this.f39514E ? 1 : 0)) * 31) + (this.f39515F ? 1 : 0)) * 31) + (this.f39516G ? 1 : 0);
    }

    @Override // p301z4.n, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        int i10 = G.f575a;
        parcel.writeInt(this.x ? 1 : 0);
        parcel.writeInt(this.f39519y ? 1 : 0);
        parcel.writeInt(this.f39520z ? 1 : 0);
        parcel.writeInt(this.f39510A ? 1 : 0);
        parcel.writeInt(this.f39511B ? 1 : 0);
        parcel.writeInt(this.f39512C ? 1 : 0);
        parcel.writeInt(this.f39513D ? 1 : 0);
        parcel.writeInt(this.w);
        parcel.writeInt(this.f39514E ? 1 : 0);
        parcel.writeInt(this.f39515F ? 1 : 0);
        parcel.writeInt(this.f39516G ? 1 : 0);
        SparseArray sparseArray = this.f39517H;
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = sparseArray.keyAt(i11);
            Map map = (Map) sparseArray.valueAt(i11);
            int size2 = map.size();
            parcel.writeInt(iKeyAt);
            parcel.writeInt(size2);
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeParcelable((Parcelable) entry.getKey(), 0);
                parcel.writeParcelable((Parcelable) entry.getValue(), 0);
            }
        }
        parcel.writeSparseBooleanArray(this.f39518I);
    }

    public e(Parcel parcel) {
        super(parcel);
        int i3 = G.f575a;
        this.x = parcel.readInt() != 0;
        this.f39519y = parcel.readInt() != 0;
        this.f39520z = parcel.readInt() != 0;
        this.f39510A = parcel.readInt() != 0;
        this.f39511B = parcel.readInt() != 0;
        this.f39512C = parcel.readInt() != 0;
        this.f39513D = parcel.readInt() != 0;
        this.w = parcel.readInt();
        this.f39514E = parcel.readInt() != 0;
        this.f39515F = parcel.readInt() != 0;
        this.f39516G = parcel.readInt() != 0;
        int i10 = parcel.readInt();
        SparseArray sparseArray = new SparseArray(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = parcel.readInt();
            int i13 = parcel.readInt();
            HashMap map = new HashMap(i13);
            for (int i14 = 0; i14 < i13; i14++) {
                L l3 = (L) parcel.readParcelable(L.class.getClassLoader());
                l3.getClass();
                map.put(l3, (g) parcel.readParcelable(g.class.getClassLoader()));
            }
            sparseArray.put(i12, map);
        }
        this.f39517H = sparseArray;
        this.f39518I = parcel.readSparseBooleanArray();
    }
}
