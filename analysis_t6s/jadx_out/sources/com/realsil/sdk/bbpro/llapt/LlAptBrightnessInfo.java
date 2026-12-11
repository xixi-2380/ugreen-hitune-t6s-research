package com.realsil.sdk.bbpro.llapt;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class LlAptBrightnessInfo implements Parcelable {
    public static final Parcelable.Creator<LlAptBrightnessInfo> CREATOR = new a();
    public static final byte INVALID_BRIGHTNESS_LEVEL = -1;
    public static final byte INVALID_BRIGHTNESS_MAIN = -1;
    public static final short INVALID_BRIGHTNESS_SUB = -1;
    public static final short INVALID_BRIGHTNESS_WEIGHT = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25593b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short f25595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short f25596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25598h;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBrightnessInfo createFromParcel(Parcel parcel) {
            return new LlAptBrightnessInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBrightnessInfo[] newArray(int i3) {
            return new LlAptBrightnessInfo[i3];
        }
    }

    public LlAptBrightnessInfo(int i3, int i10, byte b10, short s10, byte b11, short s11, boolean z10, boolean z11) {
        this.f25592a = i3;
        this.f25593b = b10;
        this.c = b11;
        this.f25594d = i10;
        this.f25595e = s10;
        this.f25596f = s11;
        this.f25597g = z10;
        this.f25598h = z11;
    }

    public static LlAptBrightnessInfo builder(byte[] bArr) {
        boolean z10;
        boolean z11;
        if (bArr == null || bArr.length < 9) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int i3 = byteBufferWrap.get() & 255;
        int i10 = byteBufferWrap.getShort() & 65535;
        byte b10 = byteBufferWrap.get();
        short s10 = byteBufferWrap.getShort();
        byte b11 = byteBufferWrap.get();
        short s11 = byteBufferWrap.getShort();
        if (bArr.length >= 10) {
            z10 = true;
            if ((byteBufferWrap.get() & 1) != 1) {
                z11 = false;
            }
            return new LlAptBrightnessInfo(i3, i10, b10, s10, b11, s11, z10, z11);
        }
        z10 = false;
        z11 = z10;
        return new LlAptBrightnessInfo(i3, i10, b10, s10, b11, s11, z10, z11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLchMinLevel() {
        return 0;
    }

    public int getLchMinWeight() {
        return 0;
    }

    public int getMainLchLevel() {
        byte b10 = this.f25593b;
        if (b10 == -1) {
            return 0;
        }
        return b10;
    }

    public int getMainMaxLevel() {
        return this.f25592a;
    }

    public int getMainRchLevel() {
        byte b10 = this.c;
        if (b10 == -1) {
            return 0;
        }
        return b10;
    }

    public int getSubLchLevel() {
        short s10 = this.f25595e;
        if (s10 == -1) {
            return 0;
        }
        return s10;
    }

    public int getSubMaxLevel() {
        return this.f25594d;
    }

    public int getSubRchLevel() {
        short s10 = this.f25596f;
        if (s10 == -1) {
            return 0;
        }
        return s10;
    }

    public boolean isRwsSyncEnabled() {
        return this.f25598h;
    }

    public boolean isRwsSyncSupported() {
        return this.f25597g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LlAptBrightnessInfo {");
        if (this.f25597g) {
            sb2.append("\n\trwsSyncEnabled=" + this.f25598h);
        } else {
            sb2.append("\n\trwsSyncSupported=" + Boolean.FALSE);
        }
        Locale locale = Locale.US;
        byte b10 = this.f25593b;
        byte b11 = this.c;
        int i3 = this.f25592a;
        StringBuilder sbL = d.l(b10, b11, "\n\tMain (L:", ",R:", ")/");
        sbL.append(i3);
        sbL.append(",");
        sb2.append(sbL.toString());
        short s10 = this.f25595e;
        short s11 = this.f25596f;
        int i10 = this.f25594d;
        StringBuilder sbL2 = d.l(s10, s11, "\n\tSub (L:", ",R:", ")/");
        sbL2.append(i10);
        sbL2.append(",");
        sb2.append(sbL2.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public void updateLlAptBrighenessStatus(LlAptBrightnessStatus llAptBrightnessStatus) {
        boolean zIsRwsSyncEnabled = llAptBrightnessStatus.isRwsSyncEnabled();
        this.f25598h = zIsRwsSyncEnabled;
        if (!zIsRwsSyncEnabled) {
            if (llAptBrightnessStatus.getMainLchLevel() != -1) {
                this.f25593b = llAptBrightnessStatus.getMainLchLevel();
            }
            if (llAptBrightnessStatus.getMainRchLevel() != -1) {
                this.c = llAptBrightnessStatus.getMainRchLevel();
            }
            if (llAptBrightnessStatus.getSubLchLevel() != -1) {
                this.f25595e = llAptBrightnessStatus.getSubLchLevel();
            }
            if (llAptBrightnessStatus.getSubRchLevel() != -1) {
                this.f25596f = llAptBrightnessStatus.getSubRchLevel();
                return;
            }
            return;
        }
        if (llAptBrightnessStatus.getMainLchLevel() != -1) {
            this.f25593b = llAptBrightnessStatus.getMainLchLevel();
            this.c = llAptBrightnessStatus.getMainLchLevel();
        } else {
            this.f25593b = llAptBrightnessStatus.getMainRchLevel();
            this.c = llAptBrightnessStatus.getMainRchLevel();
        }
        if (llAptBrightnessStatus.getMainLchLevel() != -1) {
            this.f25595e = llAptBrightnessStatus.getSubLchLevel();
            this.f25596f = llAptBrightnessStatus.getSubLchLevel();
        } else {
            this.f25595e = llAptBrightnessStatus.getSubRchLevel();
            this.f25596f = llAptBrightnessStatus.getSubRchLevel();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25592a);
        parcel.writeByte(this.f25593b);
        parcel.writeByte(this.c);
        parcel.writeInt(this.f25594d);
        parcel.writeInt(this.f25595e);
        parcel.writeInt(this.f25596f);
        parcel.writeByte(this.f25597g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25598h ? (byte) 1 : (byte) 0);
    }

    public LlAptBrightnessInfo(Parcel parcel) {
        this.f25597g = false;
        this.f25598h = false;
        this.f25592a = parcel.readInt();
        this.f25593b = parcel.readByte();
        this.c = parcel.readByte();
        this.f25594d = parcel.readInt();
        this.f25595e = (short) parcel.readInt();
        this.f25596f = (short) parcel.readInt();
        this.f25597g = parcel.readByte() != 0;
        this.f25598h = parcel.readByte() != 0;
    }
}
