package android.support.v4.media;

import B8.a;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f7387b;
    public final CharSequence c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f7388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f7389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f7390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f7391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uri f7392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaDescription f7393i;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f7386a = str;
        this.f7387b = charSequence;
        this.c = charSequence2;
        this.f7388d = charSequence3;
        this.f7389e = bitmap;
        this.f7390f = uri;
        this.f7391g = bundle;
        this.f7392h = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f7387b) + ", " + ((Object) this.c) + ", " + ((Object) this.f7388d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        MediaDescription mediaDescriptionBuild = this.f7393i;
        if (mediaDescriptionBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f7386a);
            builder.setTitle(this.f7387b);
            builder.setSubtitle(this.c);
            builder.setDescription(this.f7388d);
            builder.setIconBitmap(this.f7389e);
            builder.setIconUri(this.f7390f);
            builder.setExtras(this.f7391g);
            builder.setMediaUri(this.f7392h);
            mediaDescriptionBuild = builder.build();
            this.f7393i = mediaDescriptionBuild;
        }
        mediaDescriptionBuild.writeToParcel(parcel, i3);
    }
}
