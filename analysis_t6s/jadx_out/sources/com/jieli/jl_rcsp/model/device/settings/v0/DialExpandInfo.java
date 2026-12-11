package com.jieli.jl_rcsp.model.device.settings.v0;

import D0.c;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DialExpandInfo extends SettingFunction {
    public static final Parcelable.Creator<DialExpandInfo> CREATOR = new Parcelable.Creator<DialExpandInfo>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.DialExpandInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DialExpandInfo createFromParcel(Parcel parcel) {
            return new DialExpandInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DialExpandInfo[] newArray(int i3) {
            return new DialExpandInfo[i3];
        }
    };
    public static final int SHAPE_CIRCULAR = 1;
    public static final int SHAPE_RECTANGLE = 2;
    public static final int SHAPE_ROUNDED_RECTANGLE = 3;
    private int color;
    private int radius;
    private int shape;

    public DialExpandInfo(byte[] bArr) {
        super(bArr);
    }

    public static int argb(byte b10, byte b11, byte b12, byte b13) {
        return Color.argb(b10 & 255, b11 & 255, b12 & 255, b13 & 255);
    }

    public static byte[] int2Argb(int i3) {
        return CHexConver.intToBigBytes(i3);
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getColor() {
        return this.color;
    }

    public int getRadius() {
        return this.radius;
    }

    public int getShape() {
        return this.shape;
    }

    public boolean isCircular() {
        return this.shape <= 1;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i3 = super.parse(bArr);
        if (i3 > 0) {
            byte[] payload = getPayload();
            if (payload.length >= 7) {
                this.shape = CHexConver.byteToInt(payload[0]);
                this.radius = CHexConver.bytesToInt(payload, 1, 2);
                byte[] bArr2 = new byte[4];
                System.arraycopy(payload, 3, bArr2, 0, 4);
                this.color = argb(bArr2[0], bArr2[1], bArr2[2], bArr2[3]);
                return i3;
            }
        }
        return i3;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DialExpandInfo{shape=");
        sb2.append(this.shape);
        sb2.append(", radius=");
        sb2.append(this.radius);
        sb2.append(", color=");
        return c.m(sb2, this.color, '}');
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.shape);
        parcel.writeInt(this.radius);
        parcel.writeInt(this.color);
    }

    public DialExpandInfo() {
        super(7, 0, 0, new byte[0]);
    }

    public DialExpandInfo(Parcel parcel) {
        super(parcel);
        this.shape = parcel.readInt();
        this.radius = parcel.readInt();
        this.color = parcel.readInt();
    }
}
