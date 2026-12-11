package com.realsil.sdk.bbpro.multilink;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class MultiLinkInfo implements Parcelable {
    public static final Parcelable.Creator<MultiLinkInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25781a;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MultiLinkInfo createFromParcel(Parcel parcel) {
            return new MultiLinkInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MultiLinkInfo[] newArray(int i3) {
            return new MultiLinkInfo[i3];
        }
    }

    public MultiLinkInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getConnNum() {
        return this.f25781a;
    }

    public void setConnNum(int i3) {
        this.f25781a = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MultiLinkInfo {");
        Locale locale = Locale.US;
        sb2.append("\n\tconnNum=" + this.f25781a);
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25781a);
    }

    public MultiLinkInfo(Parcel parcel) {
        this.f25781a = parcel.readInt();
    }
}
