package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7407b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f7411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f7413i;
    public final long j;
    public final Bundle k;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f7415b;
        public final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f7416d;

        public CustomAction(Parcel parcel) {
            this.f7414a = parcel.readString();
            this.f7415b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.c = parcel.readInt();
            this.f7416d = parcel.readBundle(b.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f7415b) + ", mIcon=" + this.c + ", mExtras=" + this.f7416d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            parcel.writeString(this.f7414a);
            TextUtils.writeToParcel(this.f7415b, parcel, i3);
            parcel.writeInt(this.c);
            parcel.writeBundle(this.f7416d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f7406a = parcel.readInt();
        this.f7407b = parcel.readLong();
        this.f7408d = parcel.readFloat();
        this.f7412h = parcel.readLong();
        this.c = parcel.readLong();
        this.f7409e = parcel.readLong();
        this.f7411g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f7413i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.j = parcel.readLong();
        this.k = parcel.readBundle(b.class.getClassLoader());
        this.f7410f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f7406a);
        sb2.append(", position=");
        sb2.append(this.f7407b);
        sb2.append(", buffered position=");
        sb2.append(this.c);
        sb2.append(", speed=");
        sb2.append(this.f7408d);
        sb2.append(", updated=");
        sb2.append(this.f7412h);
        sb2.append(", actions=");
        sb2.append(this.f7409e);
        sb2.append(", error code=");
        sb2.append(this.f7410f);
        sb2.append(", error message=");
        sb2.append(this.f7411g);
        sb2.append(", custom actions=");
        sb2.append(this.f7413i);
        sb2.append(", active item id=");
        return D0.c.n(sb2, "}", this.j);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f7406a);
        parcel.writeLong(this.f7407b);
        parcel.writeFloat(this.f7408d);
        parcel.writeLong(this.f7412h);
        parcel.writeLong(this.c);
        parcel.writeLong(this.f7409e);
        TextUtils.writeToParcel(this.f7411g, parcel, i3);
        parcel.writeTypedList(this.f7413i);
        parcel.writeLong(this.j);
        parcel.writeBundle(this.k);
        parcel.writeInt(this.f7410f);
    }
}
