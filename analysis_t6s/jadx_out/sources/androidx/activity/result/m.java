package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f7501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f7502b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7503d;

    public m(IntentSender intentSender, Intent intent, int i3, int i10) {
        this.f7501a = intentSender;
        this.f7502b = intent;
        this.c = i3;
        this.f7503d = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        kotlin.jvm.internal.h.g(dest, "dest");
        dest.writeParcelable(this.f7501a, i3);
        dest.writeParcelable(this.f7502b, i3);
        dest.writeInt(this.c);
        dest.writeInt(this.f7503d);
    }
}
