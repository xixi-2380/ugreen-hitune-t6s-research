package com.jieli.jl_rcsp.model.device.settings.v0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BoundDeviceState extends SettingFunction {
    public static final Parcelable.Creator<BoundDeviceState> CREATOR = new Parcelable.Creator<BoundDeviceState>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.BoundDeviceState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoundDeviceState createFromParcel(Parcel parcel) {
            return new BoundDeviceState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoundDeviceState[] newArray(int i3) {
            return new BoundDeviceState[i3];
        }
    };
    public static final int STATE_CONNECTED = 1;
    public static final int STATE_CONNECTING = 2;
    public static final int STATE_DISCONNECTED = 0;
    public static final int STATE_UNCONNECTABLE = 255;
    public static final int TYPE_CHARGING_CASE = 2;
    public static final int TYPE_TWS_HEADSET = 1;
    private DeviceState state;

    public BoundDeviceState(byte[] bArr) {
        super(bArr);
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeviceState getState() {
        return this.state;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i3 = super.parse(bArr);
        if (i3 != 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                this.state = new DeviceState(payload);
                return i3;
            }
        }
        return i3;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeParcelable(this.state, i3);
    }

    public BoundDeviceState(int i3, DeviceState deviceState) {
        super(3, 0, i3, deviceState == null ? new byte[0] : deviceState.toData());
    }

    public BoundDeviceState(Parcel parcel) {
        super(parcel);
        this.state = (DeviceState) parcel.readParcelable(DeviceState.class.getClassLoader());
    }
}
