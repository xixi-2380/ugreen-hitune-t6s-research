package B8;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Calendar;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Cloneable, Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a(0);
    public static boolean j = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f349b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f355i;

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        h.e(objClone, "null cannot be cast to non-null type com.topstep.fitcloud.sdk.v2.model.settings.FcAlarm");
        return (b) objClone;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcAlarm{id:");
        sb2.append(this.f348a);
        sb2.append(" year:");
        sb2.append(this.f349b);
        sb2.append(" month:");
        sb2.append(this.c);
        sb2.append(" day:");
        sb2.append(this.f350d);
        sb2.append(" hour:");
        sb2.append(this.f351e);
        sb2.append(" minute:");
        sb2.append(this.f352f);
        sb2.append(" repeat:");
        int i3 = this.f353g;
        sb2.append(i3);
        sb2.append(" label:");
        sb2.append(this.f355i);
        sb2.append(" isEnabled:");
        if (j && i3 == 0 && this.f354h) {
            Calendar calendar = Calendar.getInstance();
            long timeInMillis = calendar.getTimeInMillis();
            calendar.set(this.f349b, this.c, this.f350d, this.f351e, this.f352f, 0);
            if (timeInMillis > calendar.getTimeInMillis()) {
                this.f354h = false;
            }
        }
        boolean z10 = this.f354h;
        sb2.append(z10);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        h.g(parcel, "parcel");
        parcel.writeInt(this.f348a);
        parcel.writeInt(this.f349b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f350d);
        parcel.writeInt(this.f351e);
        parcel.writeInt(this.f352f);
        parcel.writeInt(this.f353g);
        parcel.writeInt(this.f354h ? 1 : 0);
        parcel.writeString(this.f355i);
    }
}
