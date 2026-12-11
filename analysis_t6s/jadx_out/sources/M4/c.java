package M4;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends p240t0.b {
    public static final Parcelable.Creator<c> CREATOR = new b(0);
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3364g;

    public c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readInt();
        this.f3361d = parcel.readInt();
        this.f3362e = parcel.readInt() == 1;
        this.f3363f = parcel.readInt() == 1;
        this.f3364g = parcel.readInt() == 1;
    }

    @Override // p240t0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f3361d);
        parcel.writeInt(this.f3362e ? 1 : 0);
        parcel.writeInt(this.f3363f ? 1 : 0);
        parcel.writeInt(this.f3364g ? 1 : 0);
    }

    public c(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.c = bottomSheetBehavior.f21071L;
        this.f3361d = bottomSheetBehavior.f21092e;
        this.f3362e = bottomSheetBehavior.f21087b;
        this.f3363f = bottomSheetBehavior.f21068I;
        this.f3364g = bottomSheetBehavior.f21069J;
    }
}
