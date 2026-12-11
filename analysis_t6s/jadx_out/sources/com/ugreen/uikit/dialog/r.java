package com.ugreen.uikit.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29785a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f29785a) {
            case 0:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new C1719s();
            case 1:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new C1720t();
            case 2:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new C1721u();
            case 3:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                return new C1722v(parcel.readSerializable());
            case 4:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new C1723w();
            case 5:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new C1724x();
            case 6:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                parcel.readInt();
                return new C1725y();
            case 7:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                String string = parcel.readString();
                int i3 = parcel.readInt();
                CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                boolean z10 = false;
                if (parcel.readInt() != 0) {
                    z10 = true;
                }
                return new A(string, i3, charSequence, z10, parcel.readInt() != 0);
            default:
                kotlin.jvm.internal.h.g(parcel, "parcel");
                return new a0(parcel.readString(), (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f29785a) {
            case 0:
                return new C1719s[i3];
            case 1:
                return new C1720t[i3];
            case 2:
                return new C1721u[i3];
            case 3:
                return new C1722v[i3];
            case 4:
                return new C1723w[i3];
            case 5:
                return new C1724x[i3];
            case 6:
                return new C1725y[i3];
            case 7:
                return new A[i3];
            default:
                return new a0[i3];
        }
    }
}
