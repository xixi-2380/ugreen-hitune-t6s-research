package com.jieli.jl_rcsp.model.device.settings.v0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ResourceInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<ResourceInfo> CREATOR = new Parcelable.Creator<ResourceInfo>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.ResourceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceInfo createFromParcel(Parcel parcel) {
            return new ResourceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ResourceInfo[] newArray(int i3) {
            return new ResourceInfo[i3];
        }
    };
    private int cluster;
    private short crc;
    private int devHandle;
    private String filePath;

    public ResourceInfo(byte[] bArr) {
        parse(bArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCluster() {
        return this.cluster;
    }

    public short getCrc() {
        return this.crc;
    }

    public int getDevHandle() {
        return this.devHandle;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getFilename() {
        int iLastIndexOf = this.filePath.lastIndexOf("/");
        return (iLastIndexOf <= -1 || iLastIndexOf >= this.filePath.length()) ? this.filePath : this.filePath.substring(iLastIndexOf + 1);
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        this.filePath = "";
        if (bArr == null || bArr.length < 12) {
            return 0;
        }
        this.devHandle = CHexConver.bytesToInt(bArr, 0, 4);
        this.cluster = CHexConver.bytesToInt(bArr, 4, 4);
        this.crc = CHexConver.bytesToShort(bArr, 8);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 10, 2);
        int i3 = iBytesToInt + 12;
        if (i3 <= bArr.length) {
            try {
                this.filePath = new String(bArr, 12, iBytesToInt);
                return i3;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return 12;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandle));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.cluster));
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.crc));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.filePath.getBytes().length));
            byteArrayOutputStream.write(this.filePath.getBytes());
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResourceInfo{devHandle=");
        sb2.append(this.devHandle);
        sb2.append(", cluster=");
        sb2.append(this.cluster);
        sb2.append(", crc=");
        sb2.append((int) this.crc);
        sb2.append(", filePath='");
        return d1.p(this.filePath, "'}", sb2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.devHandle);
        parcel.writeInt(this.cluster);
        parcel.writeInt(this.crc);
        parcel.writeString(this.filePath);
    }

    public ResourceInfo(int i3, String str) {
        this(i3, 0, (short) 0, str);
    }

    public ResourceInfo(int i3, int i10, short s10, String str) {
        str = str == null ? "" : str;
        this.devHandle = i3;
        this.cluster = i10;
        this.crc = s10;
        this.filePath = str;
    }

    public ResourceInfo(Parcel parcel) {
        this.devHandle = parcel.readInt();
        this.cluster = parcel.readInt();
        this.crc = (short) parcel.readInt();
        this.filePath = parcel.readString();
    }
}
