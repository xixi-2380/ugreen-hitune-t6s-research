package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new androidx.activity.result.a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f21163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f21164b;
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f21165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f21168g;

    public b(p pVar, p pVar2, d dVar, p pVar3, int i3) {
        Objects.requireNonNull(pVar, "start cannot be null");
        Objects.requireNonNull(pVar2, "end cannot be null");
        Objects.requireNonNull(dVar, "validator cannot be null");
        this.f21163a = pVar;
        this.f21164b = pVar2;
        this.f21165d = pVar3;
        this.f21166e = i3;
        this.c = dVar;
        if (pVar3 != null && pVar.f21209a.compareTo(pVar3.f21209a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (pVar3 != null && pVar3.f21209a.compareTo(pVar2.f21209a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i3 < 0 || i3 > w.c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f21168g = pVar.f(pVar2) + 1;
        this.f21167f = (pVar2.c - pVar.c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f21163a.equals(bVar.f21163a) && this.f21164b.equals(bVar.f21164b) && Objects.equals(this.f21165d, bVar.f21165d) && this.f21166e == bVar.f21166e && this.c.equals(bVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21163a, this.f21164b, this.f21165d, Integer.valueOf(this.f21166e), this.c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f21163a, 0);
        parcel.writeParcelable(this.f21164b, 0);
        parcel.writeParcelable(this.f21165d, 0);
        parcel.writeParcelable(this.c, 0);
        parcel.writeInt(this.f21166e);
    }
}
