package p281x9;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38436a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f38436a) {
            case 0:
                h.g(parcel, "parcel");
                parcel.readInt();
                return g.f38437b;
            case 1:
                h.g(parcel, "parcel");
                parcel.readInt();
                return h.f38438b;
            case 2:
                h.g(parcel, "parcel");
                parcel.readInt();
                return i.f38439b;
            case 3:
                h.g(parcel, "parcel");
                parcel.readInt();
                return r.f38451b;
            case 4:
                h.g(parcel, "parcel");
                parcel.readInt();
                return s.f38452b;
            case 5:
                h.g(parcel, "parcel");
                parcel.readInt();
                return t.f38453b;
            case 6:
                h.g(parcel, "parcel");
                parcel.readInt();
                return u.f38454b;
            default:
                h.g(parcel, "parcel");
                parcel.readInt();
                return v.f38455b;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f38436a) {
            case 0:
                return new g[i3];
            case 1:
                return new h[i3];
            case 2:
                return new i[i3];
            case 3:
                return new r[i3];
            case 4:
                return new s[i3];
            case 5:
                return new t[i3];
            case 6:
                return new u[i3];
            default:
                return new v[i3];
        }
    }
}
