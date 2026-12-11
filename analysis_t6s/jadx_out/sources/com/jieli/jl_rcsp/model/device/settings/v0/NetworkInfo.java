package com.jieli.jl_rcsp.model.device.settings.v0;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkInfo extends NetworkBase {
    public static final Parcelable.Creator<NetworkInfo> CREATOR = new Parcelable.Creator<NetworkInfo>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.NetworkInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkInfo createFromParcel(Parcel parcel) {
            return new NetworkInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkInfo[] newArray(int i3) {
            return new NetworkInfo[i3];
        }
    };
    private boolean isMandatoryOTA;
    private int startOtaTimeout;
    private int stopOtaTimeout;
    private String version;
    private int vid;

    public NetworkInfo(byte[] bArr) {
        super(bArr);
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getStartOtaTimeout() {
        return this.startOtaTimeout;
    }

    public int getStopOtaTimeout() {
        return this.stopOtaTimeout;
    }

    public String getVersion() {
        return this.version;
    }

    public int getVid() {
        return this.vid;
    }

    public boolean isMandatoryOTA() {
        return this.isMandatoryOTA;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        this.type = -1;
        this.vid = -1;
        this.version = "";
        this.startOtaTimeout = 60;
        this.stopOtaTimeout = 240;
        if (bArr != null) {
            int i3 = 4;
            if (bArr.length >= 4) {
                this.type = CHexConver.byteToInt(bArr[0]);
                this.vid = CHexConver.byteToInt(bArr[1]);
                this.isMandatoryOTA = CHexConver.byteToInt(bArr[2]) == 1;
                int iByteToInt = CHexConver.byteToInt(bArr[3]);
                int i10 = iByteToInt + 4;
                if (i10 <= bArr.length) {
                    try {
                        this.version = new String(bArr, 4, iByteToInt);
                        i3 = i10;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                int i11 = i3 + 2;
                if (i11 <= bArr.length) {
                    this.startOtaTimeout = CHexConver.bytesToInt(bArr, i3, 2);
                    i3 = i11;
                }
                int i12 = i3 + 2;
                if (i12 > bArr.length) {
                    return i3;
                }
                this.stopOtaTimeout = CHexConver.bytesToInt(bArr, i3, 2);
                return i12;
            }
        }
        return 0;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(this.vid);
            byteArrayOutputStream.write(this.isMandatoryOTA ? 1 : 0);
            String str = this.version;
            int length = str == null ? 0 : str.getBytes().length;
            byteArrayOutputStream.write(length);
            if (length > 0) {
                byteArrayOutputStream.write(this.version.getBytes());
            }
            byteArrayOutputStream.write(CHexConver.int2byte2(this.startOtaTimeout));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.stopOtaTimeout));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkInfo{vid=");
        sb2.append(this.vid);
        sb2.append(", isMandatoryOTA=");
        sb2.append(this.isMandatoryOTA);
        sb2.append(", version='");
        sb2.append(this.version);
        sb2.append("', startOtaTimeout=");
        sb2.append(this.startOtaTimeout);
        sb2.append(", stopOtaTimeout=");
        return c.m(sb2, this.stopOtaTimeout, '}');
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.vid);
        parcel.writeInt(this.isMandatoryOTA ? 1 : 0);
        parcel.writeString(this.version);
        parcel.writeInt(this.startOtaTimeout);
        parcel.writeInt(this.stopOtaTimeout);
    }

    public NetworkInfo(int i3, boolean z10, String str, int i10, int i11) {
        super(0);
        this.vid = i3;
        this.isMandatoryOTA = z10;
        this.version = str == null ? "" : str;
        this.startOtaTimeout = i10;
        this.stopOtaTimeout = i11;
    }

    public NetworkInfo(Parcel parcel) {
        super(parcel);
        this.vid = parcel.readInt();
        this.isMandatoryOTA = parcel.readInt() == 1;
        this.version = parcel.readString();
        this.startOtaTimeout = parcel.readInt();
        this.stopOtaTimeout = parcel.readInt();
    }
}
