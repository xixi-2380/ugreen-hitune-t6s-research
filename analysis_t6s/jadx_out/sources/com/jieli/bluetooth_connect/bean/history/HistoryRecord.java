package com.jieli.bluetooth_connect.bean.history;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HistoryRecord implements Parcelable {
    public static final Parcelable.Creator<HistoryRecord> CREATOR = new Parcelable.Creator<HistoryRecord>() { // from class: com.jieli.bluetooth_connect.bean.history.HistoryRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryRecord createFromParcel(Parcel parcel) {
            return new HistoryRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryRecord[] newArray(int i3) {
            return new HistoryRecord[i3];
        }
    };
    private String address;
    private int connectType;
    private int devType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f22630id;
    private double leftDevLatitude;
    private double leftDevLongitude;
    private long leftDevUpdateTime;
    private String mappedAddress;
    private String name;
    private long onlineTime;
    private int pid;
    private double rightDevLatitude;
    private double rightDevLongitude;
    private long rightDevUpdateTime;
    private int sdkFlag;
    private int uid;
    private String updateAddress;
    private int vid;

    public HistoryRecord() {
        this.address = "11:22:33:44:55:66";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            HistoryRecord historyRecord = (HistoryRecord) obj;
            if (this.connectType == historyRecord.connectType && this.sdkFlag == historyRecord.sdkFlag && this.vid == historyRecord.vid && this.uid == historyRecord.uid && this.pid == historyRecord.pid && Objects.equals(this.address, historyRecord.address) && Objects.equals(this.mappedAddress, historyRecord.mappedAddress)) {
                return true;
            }
        }
        return false;
    }

    public String getAddress() {
        return this.address;
    }

    public int getConnectType() {
        return this.connectType;
    }

    public int getDevType() {
        return this.devType;
    }

    public int getId() {
        return this.f22630id;
    }

    public double getLeftDevLatitude() {
        return this.leftDevLatitude;
    }

    public double getLeftDevLongitude() {
        return this.leftDevLongitude;
    }

    public long getLeftDevUpdateTime() {
        return this.leftDevUpdateTime;
    }

    public String getMappedAddress() {
        return this.mappedAddress;
    }

    public String getName() {
        return this.name;
    }

    public long getOnlineTime() {
        return this.onlineTime;
    }

    public int getPid() {
        return this.pid;
    }

    public double getRightDevLatitude() {
        return this.rightDevLatitude;
    }

    public double getRightDevLongitude() {
        return this.rightDevLongitude;
    }

    public long getRightDevUpdateTime() {
        return this.rightDevUpdateTime;
    }

    public int getSdkFlag() {
        return this.sdkFlag;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUpdateAddress() {
        return this.updateAddress;
    }

    public int getVid() {
        return this.vid;
    }

    public int hashCode() {
        return Objects.hash(this.address, this.mappedAddress, Integer.valueOf(this.connectType), Integer.valueOf(this.sdkFlag), Integer.valueOf(this.vid), Integer.valueOf(this.uid), Integer.valueOf(this.pid));
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setConnectType(int i3) {
        this.connectType = i3;
    }

    public void setDevType(int i3) {
        this.devType = i3;
    }

    public void setId(int i3) {
        this.f22630id = i3;
    }

    public void setLeftDevLatitude(double d10) {
        this.leftDevLatitude = d10;
    }

    public void setLeftDevLongitude(double d10) {
        this.leftDevLongitude = d10;
    }

    public void setLeftDevUpdateTime(long j) {
        this.leftDevUpdateTime = j;
    }

    public void setMappedAddress(String str) {
        this.mappedAddress = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOnlineTime(long j) {
        this.onlineTime = j;
    }

    public void setPid(int i3) {
        this.pid = i3;
    }

    public void setRightDevLatitude(double d10) {
        this.rightDevLatitude = d10;
    }

    public void setRightDevLongitude(double d10) {
        this.rightDevLongitude = d10;
    }

    public void setRightDevUpdateTime(long j) {
        this.rightDevUpdateTime = j;
    }

    public void setSdkFlag(int i3) {
        this.sdkFlag = i3;
    }

    public void setUid(int i3) {
        this.uid = i3;
    }

    public void setUpdateAddress(String str) {
        this.updateAddress = str;
    }

    public void setVid(int i3) {
        this.vid = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HistoryRecord{id=");
        sb2.append(this.f22630id);
        sb2.append(", name='");
        sb2.append(this.name);
        sb2.append("', address='");
        sb2.append(this.address);
        sb2.append("', mappedAddress='");
        sb2.append(this.mappedAddress);
        sb2.append("', updateAddress='");
        sb2.append(this.updateAddress);
        sb2.append("', devType=");
        sb2.append(this.devType);
        sb2.append(", connectType=");
        sb2.append(this.connectType);
        sb2.append(", sdkFlag=");
        sb2.append(this.sdkFlag);
        sb2.append(", vid=");
        sb2.append(this.vid);
        sb2.append(", uid=");
        sb2.append(this.uid);
        sb2.append(", pid=");
        sb2.append(this.pid);
        sb2.append(", leftDevLatitude=");
        sb2.append(this.leftDevLatitude);
        sb2.append(", leftDevLongitude=");
        sb2.append(this.leftDevLongitude);
        sb2.append(", leftDevUpdateTime=");
        sb2.append(this.leftDevUpdateTime);
        sb2.append(", rightDevLatitude=");
        sb2.append(this.rightDevLatitude);
        sb2.append(", rightDevLongitude=");
        sb2.append(this.rightDevLongitude);
        sb2.append(", rightDevUpdateTime=");
        sb2.append(this.rightDevUpdateTime);
        sb2.append(", onlineTime=");
        return d1.s(sb2, this.onlineTime, '}');
    }

    public void updateLeftDevGpsInfo(double d10, double d11, long j) {
        this.leftDevLatitude = d10;
        this.leftDevLongitude = d11;
        this.leftDevUpdateTime = j;
    }

    public void updateRightDevGpsInfo(double d10, double d11, long j) {
        this.rightDevLatitude = d10;
        this.rightDevLongitude = d11;
        this.rightDevUpdateTime = j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f22630id);
        parcel.writeString(this.name);
        parcel.writeString(this.address);
        parcel.writeString(this.mappedAddress);
        parcel.writeInt(this.devType);
        parcel.writeInt(this.connectType);
        parcel.writeInt(this.sdkFlag);
        parcel.writeInt(this.vid);
        parcel.writeInt(this.uid);
        parcel.writeInt(this.pid);
        parcel.writeDouble(this.leftDevLatitude);
        parcel.writeDouble(this.leftDevLongitude);
        parcel.writeLong(this.leftDevUpdateTime);
        parcel.writeDouble(this.rightDevLatitude);
        parcel.writeDouble(this.rightDevLongitude);
        parcel.writeLong(this.rightDevUpdateTime);
        parcel.writeLong(this.onlineTime);
        parcel.writeString(this.updateAddress);
    }

    public HistoryRecord(Parcel parcel) {
        this.address = "11:22:33:44:55:66";
        this.f22630id = parcel.readInt();
        this.name = parcel.readString();
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.address = string;
        this.mappedAddress = parcel.readString();
        this.devType = parcel.readInt();
        this.connectType = parcel.readInt();
        this.sdkFlag = parcel.readInt();
        this.vid = parcel.readInt();
        this.uid = parcel.readInt();
        this.pid = parcel.readInt();
        this.leftDevLatitude = parcel.readDouble();
        this.leftDevLongitude = parcel.readDouble();
        this.leftDevUpdateTime = parcel.readLong();
        this.rightDevLatitude = parcel.readDouble();
        this.rightDevLongitude = parcel.readDouble();
        this.rightDevUpdateTime = parcel.readLong();
        this.onlineTime = parcel.readLong();
        this.updateAddress = parcel.readString();
    }
}
