package com.google.android.exoplayer2;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.exoplayer2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1155y implements Parcelable {
    public static final Parcelable.Creator<C1155y> CREATOR = new androidx.activity.result.a(12);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f20955A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f20956B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f20957C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f20958D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Class f20959E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f20960F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20962b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f20968i;
    public final p044d4.c j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f20969l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f20970m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f20971n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Q3.d f20972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f20973p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f20974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f20975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f20976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f20977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f20978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final byte[] f20979v;
    public final int w;
    public final D4.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f20980y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f20981z;

    public C1155y(C1154x c1154x) {
        this.f20961a = c1154x.f20934a;
        this.f20962b = c1154x.f20935b;
        this.c = C4.G.r(c1154x.c);
        this.f20963d = c1154x.f20936d;
        this.f20964e = c1154x.f20937e;
        int i3 = c1154x.f20938f;
        this.f20965f = i3;
        int i10 = c1154x.f20939g;
        this.f20966g = i10;
        this.f20967h = i10 != -1 ? i10 : i3;
        this.f20968i = c1154x.f20940h;
        this.j = c1154x.f20941i;
        this.k = c1154x.j;
        this.f20969l = c1154x.k;
        this.f20970m = c1154x.f20942l;
        List list = c1154x.f20943m;
        this.f20971n = list == null ? Collections.EMPTY_LIST : list;
        Q3.d dVar = c1154x.f20944n;
        this.f20972o = dVar;
        this.f20973p = c1154x.f20945o;
        this.f20974q = c1154x.f20946p;
        this.f20975r = c1154x.f20947q;
        this.f20976s = c1154x.f20948r;
        int i11 = c1154x.f20949s;
        this.f20977t = i11 == -1 ? 0 : i11;
        float f10 = c1154x.f20950t;
        this.f20978u = f10 == -1.0f ? 1.0f : f10;
        this.f20979v = c1154x.f20951u;
        this.w = c1154x.f20952v;
        this.x = c1154x.w;
        this.f20980y = c1154x.x;
        this.f20981z = c1154x.f20953y;
        this.f20955A = c1154x.f20954z;
        int i12 = c1154x.f20930A;
        this.f20956B = i12 == -1 ? 0 : i12;
        int i13 = c1154x.f20931B;
        this.f20957C = i13 != -1 ? i13 : 0;
        this.f20958D = c1154x.f20932C;
        Class cls = c1154x.f20933D;
        if (cls != null || dVar == null) {
            this.f20959E = cls;
        } else {
            this.f20959E = Q3.l.class;
        }
    }

    public final C1154x a() {
        C1154x c1154x = new C1154x();
        c1154x.f20934a = this.f20961a;
        c1154x.f20935b = this.f20962b;
        c1154x.c = this.c;
        c1154x.f20936d = this.f20963d;
        c1154x.f20937e = this.f20964e;
        c1154x.f20938f = this.f20965f;
        c1154x.f20939g = this.f20966g;
        c1154x.f20940h = this.f20968i;
        c1154x.f20941i = this.j;
        c1154x.j = this.k;
        c1154x.k = this.f20969l;
        c1154x.f20942l = this.f20970m;
        c1154x.f20943m = this.f20971n;
        c1154x.f20944n = this.f20972o;
        c1154x.f20945o = this.f20973p;
        c1154x.f20946p = this.f20974q;
        c1154x.f20947q = this.f20975r;
        c1154x.f20948r = this.f20976s;
        c1154x.f20949s = this.f20977t;
        c1154x.f20950t = this.f20978u;
        c1154x.f20951u = this.f20979v;
        c1154x.f20952v = this.w;
        c1154x.w = this.x;
        c1154x.x = this.f20980y;
        c1154x.f20953y = this.f20981z;
        c1154x.f20954z = this.f20955A;
        c1154x.f20930A = this.f20956B;
        c1154x.f20931B = this.f20957C;
        c1154x.f20932C = this.f20958D;
        c1154x.f20933D = this.f20959E;
        return c1154x;
    }

    public final boolean b(C1155y c1155y) {
        List list = this.f20971n;
        if (list.size() != c1155y.f20971n.size()) {
            return false;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!Arrays.equals((byte[]) list.get(i3), (byte[]) c1155y.f20971n.get(i3))) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        int i3;
        if (this == obj) {
            return true;
        }
        if (obj != null && C1155y.class == obj.getClass()) {
            C1155y c1155y = (C1155y) obj;
            int i10 = this.f20960F;
            if ((i10 == 0 || (i3 = c1155y.f20960F) == 0 || i10 == i3) && this.f20963d == c1155y.f20963d && this.f20964e == c1155y.f20964e && this.f20965f == c1155y.f20965f && this.f20966g == c1155y.f20966g && this.f20970m == c1155y.f20970m && this.f20973p == c1155y.f20973p && this.f20974q == c1155y.f20974q && this.f20975r == c1155y.f20975r && this.f20977t == c1155y.f20977t && this.w == c1155y.w && this.f20980y == c1155y.f20980y && this.f20981z == c1155y.f20981z && this.f20955A == c1155y.f20955A && this.f20956B == c1155y.f20956B && this.f20957C == c1155y.f20957C && this.f20958D == c1155y.f20958D && Float.compare(this.f20976s, c1155y.f20976s) == 0 && Float.compare(this.f20978u, c1155y.f20978u) == 0 && C4.G.a(this.f20959E, c1155y.f20959E) && C4.G.a(this.f20961a, c1155y.f20961a) && C4.G.a(this.f20962b, c1155y.f20962b) && C4.G.a(this.f20968i, c1155y.f20968i) && C4.G.a(this.k, c1155y.k) && C4.G.a(this.f20969l, c1155y.f20969l) && C4.G.a(this.c, c1155y.c) && Arrays.equals(this.f20979v, c1155y.f20979v) && C4.G.a(this.j, c1155y.j) && C4.G.a(this.x, c1155y.x) && C4.G.a(this.f20972o, c1155y.f20972o) && b(c1155y)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f20960F == 0) {
            String str = this.f20961a;
            int iHashCode = (BuildConfig.VERSION_CODE + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f20962b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.c;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f20963d) * 31) + this.f20964e) * 31) + this.f20965f) * 31) + this.f20966g) * 31;
            String str4 = this.f20968i;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            p044d4.c cVar = this.j;
            int iHashCode5 = (iHashCode4 + (cVar == null ? 0 : Arrays.hashCode(cVar.f30001a))) * 31;
            String str5 = this.k;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f20969l;
            int iFloatToIntBits = (((((((((((((((Float.floatToIntBits(this.f20978u) + ((((Float.floatToIntBits(this.f20976s) + ((((((((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.f20970m) * 31) + ((int) this.f20973p)) * 31) + this.f20974q) * 31) + this.f20975r) * 31)) * 31) + this.f20977t) * 31)) * 31) + this.w) * 31) + this.f20980y) * 31) + this.f20981z) * 31) + this.f20955A) * 31) + this.f20956B) * 31) + this.f20957C) * 31) + this.f20958D) * 31;
            Class cls = this.f20959E;
            this.f20960F = iFloatToIntBits + (cls != null ? cls.hashCode() : 0);
        }
        return this.f20960F;
    }

    public final String toString() {
        String str = this.f20961a;
        int iB = AbstractC1141j.b(104, str);
        String str2 = this.f20962b;
        int iB2 = AbstractC1141j.b(iB, str2);
        String str3 = this.k;
        int iB3 = AbstractC1141j.b(iB2, str3);
        String str4 = this.f20969l;
        int iB4 = AbstractC1141j.b(iB3, str4);
        String str5 = this.f20968i;
        int iB5 = AbstractC1141j.b(iB4, str5);
        String str6 = this.c;
        StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(iB5, str6));
        sb2.append("Format(");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str2);
        D0.c.C(sb2, ", ", str3, ", ", str4);
        sb2.append(", ");
        sb2.append(str5);
        sb2.append(", ");
        sb2.append(this.f20967h);
        sb2.append(", ");
        sb2.append(str6);
        sb2.append(", [");
        sb2.append(this.f20974q);
        sb2.append(", ");
        sb2.append(this.f20975r);
        sb2.append(", ");
        sb2.append(this.f20976s);
        sb2.append("], [");
        sb2.append(this.f20980y);
        sb2.append(", ");
        sb2.append(this.f20981z);
        sb2.append("])");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f20961a);
        parcel.writeString(this.f20962b);
        parcel.writeString(this.c);
        parcel.writeInt(this.f20963d);
        parcel.writeInt(this.f20964e);
        parcel.writeInt(this.f20965f);
        parcel.writeInt(this.f20966g);
        parcel.writeString(this.f20968i);
        parcel.writeParcelable(this.j, 0);
        parcel.writeString(this.k);
        parcel.writeString(this.f20969l);
        parcel.writeInt(this.f20970m);
        List list = this.f20971n;
        int size = list.size();
        parcel.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            parcel.writeByteArray((byte[]) list.get(i10));
        }
        parcel.writeParcelable(this.f20972o, 0);
        parcel.writeLong(this.f20973p);
        parcel.writeInt(this.f20974q);
        parcel.writeInt(this.f20975r);
        parcel.writeFloat(this.f20976s);
        parcel.writeInt(this.f20977t);
        parcel.writeFloat(this.f20978u);
        byte[] bArr = this.f20979v;
        int i11 = bArr != null ? 1 : 0;
        int i12 = C4.G.f575a;
        parcel.writeInt(i11);
        if (bArr != null) {
            parcel.writeByteArray(bArr);
        }
        parcel.writeInt(this.w);
        parcel.writeParcelable(this.x, i3);
        parcel.writeInt(this.f20980y);
        parcel.writeInt(this.f20981z);
        parcel.writeInt(this.f20955A);
        parcel.writeInt(this.f20956B);
        parcel.writeInt(this.f20957C);
        parcel.writeInt(this.f20958D);
    }

    public C1155y(Parcel parcel) {
        this.f20961a = parcel.readString();
        this.f20962b = parcel.readString();
        this.c = parcel.readString();
        this.f20963d = parcel.readInt();
        this.f20964e = parcel.readInt();
        int i3 = parcel.readInt();
        this.f20965f = i3;
        int i10 = parcel.readInt();
        this.f20966g = i10;
        this.f20967h = i10 != -1 ? i10 : i3;
        this.f20968i = parcel.readString();
        this.j = (p044d4.c) parcel.readParcelable(p044d4.c.class.getClassLoader());
        this.k = parcel.readString();
        this.f20969l = parcel.readString();
        this.f20970m = parcel.readInt();
        int i11 = parcel.readInt();
        this.f20971n = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            List list = this.f20971n;
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bArrCreateByteArray.getClass();
            list.add(bArrCreateByteArray);
        }
        Q3.d dVar = (Q3.d) parcel.readParcelable(Q3.d.class.getClassLoader());
        this.f20972o = dVar;
        this.f20973p = parcel.readLong();
        this.f20974q = parcel.readInt();
        this.f20975r = parcel.readInt();
        this.f20976s = parcel.readFloat();
        this.f20977t = parcel.readInt();
        this.f20978u = parcel.readFloat();
        int i13 = C4.G.f575a;
        this.f20979v = parcel.readInt() != 0 ? parcel.createByteArray() : null;
        this.w = parcel.readInt();
        this.x = (D4.b) parcel.readParcelable(D4.b.class.getClassLoader());
        this.f20980y = parcel.readInt();
        this.f20981z = parcel.readInt();
        this.f20955A = parcel.readInt();
        this.f20956B = parcel.readInt();
        this.f20957C = parcel.readInt();
        this.f20958D = parcel.readInt();
        this.f20959E = dVar != null ? Q3.l.class : null;
    }
}
