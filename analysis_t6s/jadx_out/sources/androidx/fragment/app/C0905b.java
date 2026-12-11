package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0905b implements Parcelable {
    public static final Parcelable.Creator<C0905b> CREATOR = new androidx.activity.result.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f12963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12964b;
    public final int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f12965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f12966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f12970i;
    public final int j;
    public final CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f12971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f12972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f12973n;

    public C0905b(C0903a c0903a) {
        int size = c0903a.c.size();
        this.f12963a = new int[size * 6];
        if (!c0903a.f13122i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f12964b = new ArrayList(size);
        this.c = new int[size];
        this.f12965d = new int[size];
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            v0 v0Var = (v0) c0903a.c.get(i10);
            int i11 = i3 + 1;
            this.f12963a[i3] = v0Var.f13107a;
            ArrayList arrayList = this.f12964b;
            H h10 = v0Var.f13108b;
            arrayList.add(h10 != null ? h10.mWho : null);
            int[] iArr = this.f12963a;
            iArr[i11] = v0Var.c ? 1 : 0;
            iArr[i3 + 2] = v0Var.f13109d;
            iArr[i3 + 3] = v0Var.f13110e;
            int i12 = i3 + 5;
            iArr[i3 + 4] = v0Var.f13111f;
            i3 += 6;
            iArr[i12] = v0Var.f13112g;
            this.c[i10] = v0Var.f13113h.ordinal();
            this.f12965d[i10] = v0Var.f13114i.ordinal();
        }
        this.f12966e = c0903a.f13121h;
        this.f12967f = c0903a.k;
        this.f12968g = c0903a.f12960v;
        this.f12969h = c0903a.f13123l;
        this.f12970i = c0903a.f13124m;
        this.j = c0903a.f13125n;
        this.k = c0903a.f13126o;
        this.f12971l = c0903a.f13127p;
        this.f12972m = c0903a.f13128q;
        this.f12973n = c0903a.f13129r;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeIntArray(this.f12963a);
        parcel.writeStringList(this.f12964b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.f12965d);
        parcel.writeInt(this.f12966e);
        parcel.writeString(this.f12967f);
        parcel.writeInt(this.f12968g);
        parcel.writeInt(this.f12969h);
        TextUtils.writeToParcel(this.f12970i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.f12971l);
        parcel.writeStringList(this.f12972m);
        parcel.writeInt(this.f12973n ? 1 : 0);
    }

    public C0905b(Parcel parcel) {
        this.f12963a = parcel.createIntArray();
        this.f12964b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.f12965d = parcel.createIntArray();
        this.f12966e = parcel.readInt();
        this.f12967f = parcel.readString();
        this.f12968g = parcel.readInt();
        this.f12969h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f12970i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) creator.createFromParcel(parcel);
        this.f12971l = parcel.createStringArrayList();
        this.f12972m = parcel.createStringArrayList();
        this.f12973n = parcel.readInt() != 0;
    }
}
