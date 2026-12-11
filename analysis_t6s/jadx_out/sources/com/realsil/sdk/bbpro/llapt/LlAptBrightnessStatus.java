package com.realsil.sdk.bbpro.llapt;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class LlAptBrightnessStatus implements Parcelable {
    public static final Parcelable.Creator<LlAptBrightnessStatus> CREATOR = new a();
    public static final byte INVALID_MAIN_LEVEL = -1;
    public static final short INVALID_SUB_VOLUME = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25600b;
    public short c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short f25601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25602e;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBrightnessStatus createFromParcel(Parcel parcel) {
            return new LlAptBrightnessStatus(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBrightnessStatus[] newArray(int i3) {
            return new LlAptBrightnessStatus[i3];
        }
    }

    public LlAptBrightnessStatus(byte b10, byte b11, short s10, short s11, boolean z10) {
        this.f25599a = b10;
        this.f25600b = b11;
        this.c = s10;
        this.f25601d = s11;
        this.f25602e = z10;
    }

    public static LlAptBrightnessStatus builder(byte[] bArr) {
        if (bArr == null || bArr.length < 6) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return new LlAptBrightnessStatus(byteBufferWrap.get(), byteBufferWrap.get(), byteBufferWrap.getShort(), byteBufferWrap.getShort(), bArr.length >= 7 && (byteBufferWrap.get() & 1) == 1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getMainLchLevel() {
        return this.f25599a;
    }

    public byte getMainRchLevel() {
        return this.f25600b;
    }

    public short getSubLchLevel() {
        return this.c;
    }

    public short getSubRchLevel() {
        return this.f25601d;
    }

    public boolean isRwsSyncEnabled() {
        return this.f25602e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LlAptBrightnessStatus{");
        Locale locale = Locale.US;
        byte b10 = this.f25599a;
        short s10 = this.c;
        byte b11 = this.f25600b;
        short s11 = this.f25601d;
        boolean z10 = this.f25602e;
        StringBuilder sbL = d.l(b10, s10, "\n\nL=", "(", "), R=");
        d.B(sbL, b11, "(", s11, "), rwsSyncEnabled=");
        sbL.append(z10);
        sb2.append(sbL.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25599a);
        parcel.writeByte(this.f25600b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25601d);
        parcel.writeByte(this.f25602e ? (byte) 1 : (byte) 0);
    }

    public LlAptBrightnessStatus(Parcel parcel) {
        this.f25602e = false;
        this.f25599a = parcel.readByte();
        this.f25600b = parcel.readByte();
        this.c = (short) parcel.readInt();
        this.f25601d = (short) parcel.readInt();
        this.f25602e = parcel.readByte() != 0;
    }
}
