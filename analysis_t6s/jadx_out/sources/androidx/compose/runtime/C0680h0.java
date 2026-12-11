package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;

/* JADX INFO: renamed from: androidx.compose.runtime.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0680h0 implements Parcelable.ClassLoaderCreator {
    public static C0682i0 a(Parcel parcel, ClassLoader classLoader) {
        T t3;
        if (classLoader == null) {
            classLoader = C0680h0.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i3 = parcel.readInt();
        if (i3 == 0) {
            t3 = T.c;
        } else if (i3 == 1) {
            t3 = T.f10671f;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException(d1.m(i3, "Unsupported MutableState policy ", " was restored"));
            }
            t3 = T.f10669d;
        }
        return new C0682i0(value, t3);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new C0682i0[i3];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
