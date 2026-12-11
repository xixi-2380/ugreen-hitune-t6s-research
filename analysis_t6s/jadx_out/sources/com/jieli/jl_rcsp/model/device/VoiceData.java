package com.jieli.jl_rcsp.model.device;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class VoiceData implements Parcelable {
    public static final int CHANNEL_MONO = 1;
    public static final int CHANNEL_STEREO = 2;
    public static final Parcelable.Creator<VoiceData> CREATOR = new Parcelable.Creator<VoiceData>() { // from class: com.jieli.jl_rcsp.model.device.VoiceData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoiceData createFromParcel(Parcel parcel) {
            return new VoiceData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VoiceData[] newArray(int i3) {
            return new VoiceData[i3];
        }
    };
    public static final int ENCODING_PCM_16BIT = 2;
    public static final int ENCODING_PCM_8BIT = 1;
    public static final int VOICE_TYPE_OPUS = 2;
    public static final int VOICE_TYPE_PCM = 0;
    public static final int VOICE_TYPE_SPEEX = 1;
    private int channel;
    private byte[] data;
    private int dataType;
    private int format;
    private int sampleRate;

    public VoiceData() {
        this.sampleRate = 16000;
        this.format = 2;
        this.channel = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof VoiceData) {
            VoiceData voiceData = (VoiceData) obj;
            if (this.dataType == voiceData.dataType && this.sampleRate == voiceData.sampleRate && this.format == voiceData.format && this.channel == voiceData.channel) {
                return true;
            }
        }
        return false;
    }

    public int getChannel() {
        return this.channel;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getDataType() {
        return this.dataType;
    }

    public int getFormat() {
        return this.format;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public int hashCode() {
        return this.dataType + this.sampleRate + this.format + this.channel;
    }

    public VoiceData setChannel(int i3) {
        this.channel = i3;
        return this;
    }

    public VoiceData setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    public VoiceData setDataType(int i3) {
        this.dataType = i3;
        return this;
    }

    public VoiceData setFormat(int i3) {
        this.format = i3;
        return this;
    }

    public VoiceData setSampleRate(int i3) {
        this.sampleRate = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VoiceData{dataType=");
        sb2.append(this.dataType);
        sb2.append(", data=");
        sb2.append(CHexConver.byte2HexStr(this.data));
        sb2.append(", sampleRate=");
        sb2.append(this.sampleRate);
        sb2.append(", format=");
        sb2.append(this.format);
        sb2.append(", channel=");
        return c.m(sb2, this.channel, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.dataType);
        parcel.writeByteArray(this.data);
        parcel.writeInt(this.sampleRate);
        parcel.writeInt(this.format);
        parcel.writeInt(this.channel);
    }

    public VoiceData(Parcel parcel) {
        this.sampleRate = 16000;
        this.format = 2;
        this.channel = 1;
        this.dataType = parcel.readInt();
        this.data = parcel.createByteArray();
        this.sampleRate = parcel.readInt();
        this.format = parcel.readInt();
        this.channel = parcel.readInt();
    }
}
