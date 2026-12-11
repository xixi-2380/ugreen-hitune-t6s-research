package M4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.C0313a1;
import androidx.appcompat.widget.r1;
import androidx.fragment.app.G;
import p085g5.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3360a;

    public /* synthetic */ b(int i3) {
        this.f3360a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f3360a) {
            case 0:
                return new c(parcel, null);
            case 1:
                return new N4.b(parcel, null);
            case 2:
                return new X4.j(parcel, null);
            case 3:
                return new C0313a1(parcel, null);
            case 4:
                return new r1(parcel, null);
            case 5:
                return new androidx.drawerlayout.widget.f(parcel, null);
            case 6:
                return new G(parcel, null);
            case 7:
                return new p026c0.g(parcel, null);
            case 8:
                return new com.google.android.material.internal.a(parcel, null);
            case 9:
                return new com.google.android.material.internal.f(parcel, null);
            case 10:
                return new d5.c(parcel, null);
            case 11:
                return new z(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return p240t0.b.f37713b;
                }
                throw new IllegalStateException("superState must be null");
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f3360a) {
            case 0:
                return new c[i3];
            case 1:
                return new N4.b[i3];
            case 2:
                return new X4.j[i3];
            case 3:
                return new C0313a1[i3];
            case 4:
                return new r1[i3];
            case 5:
                return new androidx.drawerlayout.widget.f[i3];
            case 6:
                return new G[i3];
            case 7:
                return new p026c0.g[i3];
            case 8:
                return new com.google.android.material.internal.a[i3];
            case 9:
                return new com.google.android.material.internal.f[i3];
            case 10:
                return new d5.c[i3];
            case 11:
                return new z[i3];
            default:
                return new p240t0.b[i3];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f3360a) {
            case 0:
                return new c(parcel, classLoader);
            case 1:
                return new N4.b(parcel, classLoader);
            case 2:
                return new X4.j(parcel, classLoader);
            case 3:
                return new C0313a1(parcel, classLoader);
            case 4:
                return new r1(parcel, classLoader);
            case 5:
                return new androidx.drawerlayout.widget.f(parcel, classLoader);
            case 6:
                return new G(parcel, classLoader);
            case 7:
                return new p026c0.g(parcel, classLoader);
            case 8:
                return new com.google.android.material.internal.a(parcel, classLoader);
            case 9:
                return new com.google.android.material.internal.f(parcel, classLoader);
            case 10:
                return new d5.c(parcel, classLoader);
            case 11:
                return new z(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return p240t0.b.f37713b;
                }
                throw new IllegalStateException("superState must be null");
        }
    }
}
