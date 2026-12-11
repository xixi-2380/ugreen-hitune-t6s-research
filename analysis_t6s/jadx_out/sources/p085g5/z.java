package p085g5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p240t0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends b {
    public static final Parcelable.Creator<z> CREATOR = new M4.b(11);
    public CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f30593d;

    public z(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f30593d = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.c) + "}";
    }

    @Override // p240t0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        TextUtils.writeToParcel(this.c, parcel, i3);
        parcel.writeInt(this.f30593d ? 1 : 0);
    }
}
