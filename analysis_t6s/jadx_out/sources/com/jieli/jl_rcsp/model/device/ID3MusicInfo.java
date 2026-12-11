package com.jieli.jl_rcsp.model.device;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ID3MusicInfo implements Parcelable {
    public static final Parcelable.Creator<ID3MusicInfo> CREATOR = new Parcelable.Creator<ID3MusicInfo>() { // from class: com.jieli.jl_rcsp.model.device.ID3MusicInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ID3MusicInfo createFromParcel(Parcel parcel) {
            return new ID3MusicInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ID3MusicInfo[] newArray(int i3) {
            return new ID3MusicInfo[i3];
        }
    };
    private String album;
    private String artist;
    private int currentTime;
    private String genre;
    private int number;
    private boolean playStatus;
    private String title;
    private int total;
    private int totalTime;

    public ID3MusicInfo() {
        this.number = -1;
        this.currentTime = -1;
    }

    public static ID3MusicInfo cloneMySelf(ID3MusicInfo iD3MusicInfo) {
        ID3MusicInfo iD3MusicInfo2 = new ID3MusicInfo();
        iD3MusicInfo2.setTotal(iD3MusicInfo.getTotal());
        iD3MusicInfo2.setCurrentTime(iD3MusicInfo.getCurrentTime());
        iD3MusicInfo2.setPlayStatus(iD3MusicInfo.isPlayStatus());
        iD3MusicInfo2.setAlbum(iD3MusicInfo.getAlbum());
        iD3MusicInfo2.setArtist(iD3MusicInfo.getArtist());
        iD3MusicInfo2.setTitle(iD3MusicInfo.getTitle());
        iD3MusicInfo2.setGenre(iD3MusicInfo.getGenre());
        iD3MusicInfo2.setNumber(iD3MusicInfo.getNumber());
        iD3MusicInfo2.setTotalTime(iD3MusicInfo.getTotalTime());
        return iD3MusicInfo2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAlbum() {
        return this.album;
    }

    public String getArtist() {
        return this.artist;
    }

    public int getCurrentTime() {
        return this.currentTime;
    }

    public String getGenre() {
        return this.genre;
    }

    public int getNumber() {
        return this.number;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTotal() {
        return this.total;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public boolean isPlayStatus() {
        return this.playStatus;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setArtist(String str) {
        this.artist = str;
    }

    public void setCurrentTime(int i3) {
        this.currentTime = i3;
    }

    public void setGenre(String str) {
        this.genre = str;
    }

    public void setNumber(int i3) {
        this.number = i3;
    }

    public void setPlayStatus(boolean z10) {
        this.playStatus = z10;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTotal(int i3) {
        this.total = i3;
    }

    public void setTotalTime(int i3) {
        this.totalTime = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ID3MusicInfo{title=");
        sb2.append(this.title);
        sb2.append(", artist='");
        sb2.append(this.artist);
        sb2.append("', album=");
        sb2.append(this.album);
        sb2.append(", number=");
        sb2.append(this.number);
        sb2.append(", total=");
        sb2.append(this.total);
        sb2.append(", totalTime=");
        sb2.append(this.totalTime);
        sb2.append(", genre='");
        sb2.append(this.genre);
        sb2.append("', currentTime='");
        sb2.append(this.currentTime);
        sb2.append("', playStatus='");
        return AbstractC1141j.q(sb2, this.playStatus, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.title);
        parcel.writeString(this.artist);
        parcel.writeString(this.album);
        parcel.writeInt(this.number);
        parcel.writeInt(this.total);
        parcel.writeInt(this.totalTime);
        parcel.writeString(this.genre);
        parcel.writeInt(this.currentTime);
        parcel.writeByte(this.playStatus ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ID3MusicInfo m484clone() throws CloneNotSupportedException {
        return (ID3MusicInfo) super.clone();
    }

    public ID3MusicInfo(Parcel parcel) {
        this.number = -1;
        this.currentTime = -1;
        this.title = parcel.readString();
        this.artist = parcel.readString();
        this.album = parcel.readString();
        this.number = parcel.readInt();
        this.total = parcel.readInt();
        this.totalTime = parcel.readInt();
        this.genre = parcel.readString();
        this.currentTime = parcel.readInt();
        this.playStatus = parcel.readByte() != 0;
    }
}
