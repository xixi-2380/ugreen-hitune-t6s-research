package com.jieli.jl_rcsp.model.device.settings.v0;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkFunction extends SettingFunction {
    public NetworkBase networkBase;

    public NetworkFunction(byte[] bArr) {
        super(bArr);
    }

    public NetworkBase getNetworkBase() {
        return this.networkBase;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i3 = super.parse(bArr);
        if (i3 > 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                if (getOp() == 1) {
                    this.networkBase = new NetworkOTA(payload);
                    return i3;
                }
                NetworkBase networkBase = new NetworkBase(payload);
                this.networkBase = networkBase;
                int type = networkBase.getType();
                if (type == 0) {
                    this.networkBase = new NetworkInfo(payload);
                    return i3;
                }
                if (type == 1) {
                    this.networkBase = new NetworkOTAState(payload);
                    return i3;
                }
            }
        }
        return i3;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData
    public String toString() {
        return "NetworkFunction{networkBase=" + this.networkBase + '}';
    }

    public NetworkFunction(int i3, NetworkBase networkBase) {
        super(5, 0, i3, networkBase == null ? new byte[0] : networkBase.toData());
        this.networkBase = networkBase;
    }

    public NetworkFunction(Parcel parcel) {
        super(parcel);
        this.networkBase = (NetworkBase) parcel.readParcelable(NetworkBase.class.getClassLoader());
    }
}
