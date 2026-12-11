package android.support.v4.media;

import B8.a;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7396b;

    public RatingCompat(int i3, float f10) {
        this.f7395a = i3;
        this.f7396b = f10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f7395a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f7395a);
        sb2.append(" rating=");
        float f10 = this.f7396b;
        sb2.append(f10 < CropImageView.DEFAULT_ASPECT_RATIO ? "unrated" : String.valueOf(f10));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f7395a);
        parcel.writeFloat(this.f7396b);
    }
}
