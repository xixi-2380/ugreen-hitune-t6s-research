package com.jieli.jl_rcsp.model.device.settings.v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FlashlightSetting extends SettingFunction {
    public static final Parcelable.Creator<FlashlightSetting> CREATOR = new Parcelable.Creator<FlashlightSetting>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.FlashlightSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlashlightSetting createFromParcel(Parcel parcel) {
            return new FlashlightSetting(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlashlightSetting[] newArray(int i3) {
            return new FlashlightSetting[i3];
        }
    };
    private int value;

    public FlashlightSetting(byte[] bArr) {
        super(bArr);
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getValue() {
        return this.value;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i3 = super.parse(bArr);
        if (i3 != 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                this.value = CHexConver.byteToInt(payload[0]);
                return i3;
            }
        }
        return i3;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.value);
    }

    public FlashlightSetting(int i3, Integer num) {
        super(2, 0, i3, num == null ? new byte[0] : new byte[]{CHexConver.intToByte(num.intValue())});
        if (num != null) {
            this.value = num.intValue();
        }
    }

    public FlashlightSetting(Parcel parcel) {
        super(parcel);
        this.value = parcel.readInt();
    }
}
