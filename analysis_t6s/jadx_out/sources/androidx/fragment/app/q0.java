package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements Parcelable {
    public static final Parcelable.Creator<q0> CREATOR = new androidx.activity.result.a(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13080b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f13084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13086i;
    public final boolean j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f13087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f13088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f13089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f13090o;

    public q0(H h10) {
        this.f13079a = h10.getClass().getName();
        this.f13080b = h10.mWho;
        this.c = h10.mFromLayout;
        this.f13081d = h10.mInDynamicContainer;
        this.f13082e = h10.mFragmentId;
        this.f13083f = h10.mContainerId;
        this.f13084g = h10.mTag;
        this.f13085h = h10.mRetainInstance;
        this.f13086i = h10.mRemoving;
        this.j = h10.mDetached;
        this.k = h10.mHidden;
        this.f13087l = h10.mMaxState.ordinal();
        this.f13088m = h10.mTargetWho;
        this.f13089n = h10.mTargetRequestCode;
        this.f13090o = h10.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f13079a);
        sb2.append(" (");
        sb2.append(this.f13080b);
        sb2.append(")}:");
        if (this.c) {
            sb2.append(" fromLayout");
        }
        if (this.f13081d) {
            sb2.append(" dynamicContainer");
        }
        int i3 = this.f13083f;
        if (i3 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i3));
        }
        String str = this.f13084g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f13085h) {
            sb2.append(" retainInstance");
        }
        if (this.f13086i) {
            sb2.append(" removing");
        }
        if (this.j) {
            sb2.append(" detached");
        }
        if (this.k) {
            sb2.append(" hidden");
        }
        String str2 = this.f13088m;
        if (str2 != null) {
            sb2.append(" targetWho=");
            sb2.append(str2);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f13089n);
        }
        if (this.f13090o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f13079a);
        parcel.writeString(this.f13080b);
        parcel.writeInt(this.c ? 1 : 0);
        parcel.writeInt(this.f13081d ? 1 : 0);
        parcel.writeInt(this.f13082e);
        parcel.writeInt(this.f13083f);
        parcel.writeString(this.f13084g);
        parcel.writeInt(this.f13085h ? 1 : 0);
        parcel.writeInt(this.f13086i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(this.f13087l);
        parcel.writeString(this.f13088m);
        parcel.writeInt(this.f13089n);
        parcel.writeInt(this.f13090o ? 1 : 0);
    }

    public q0(Parcel parcel) {
        this.f13079a = parcel.readString();
        this.f13080b = parcel.readString();
        this.c = parcel.readInt() != 0;
        this.f13081d = parcel.readInt() != 0;
        this.f13082e = parcel.readInt();
        this.f13083f = parcel.readInt();
        this.f13084g = parcel.readString();
        this.f13085h = parcel.readInt() != 0;
        this.f13086i = parcel.readInt() != 0;
        this.j = parcel.readInt() != 0;
        this.k = parcel.readInt() != 0;
        this.f13087l = parcel.readInt();
        this.f13088m = parcel.readString();
        this.f13089n = parcel.readInt();
        this.f13090o = parcel.readInt() != 0;
    }
}
