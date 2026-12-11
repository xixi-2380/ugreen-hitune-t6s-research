package com.jieli.jl_rcsp.model.device.settings.v0;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NetworkOTAState extends NetworkBase {
    public static final Parcelable.Creator<NetworkOTAState> CREATOR = new Parcelable.Creator<NetworkOTAState>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.NetworkOTAState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkOTAState createFromParcel(Parcel parcel) {
            return new NetworkOTAState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkOTAState[] newArray(int i3) {
            return new NetworkOTAState[i3];
        }
    };
    public static final int RESULT_UPGRADE_FAILED = 1;
    public static final int RESULT_UPGRADE_SUCCESS = 0;
    public static final int RESULT_UPGRADE_TIMEOUT = 2;
    public static final int STATE_TRANSFERRING = 2;
    public static final int STATE_UPGRADE_END = 0;
    public static final int STATE_UPGRADE_START = 1;
    private int code;
    private int state;

    public NetworkOTAState(byte[] bArr) {
        super(bArr);
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCode() {
        return this.code;
    }

    public int getState() {
        return this.state;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        this.type = -1;
        this.state = -1;
        this.code = -1;
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        this.type = CHexConver.byteToInt(bArr[0]);
        this.state = CHexConver.byteToInt(bArr[1]);
        if (bArr.length <= 2) {
            return 2;
        }
        this.code = CHexConver.byteToInt(bArr[2]);
        return 3;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        int i3 = this.state;
        return i3 == 0 ? new byte[]{(byte) this.type, (byte) i3, (byte) this.code} : new byte[]{(byte) this.type, (byte) i3};
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkOTAState{state=");
        sb2.append(this.state);
        sb2.append(", code=");
        return c.m(sb2, this.code, '}');
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.NetworkBase, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.state);
        parcel.writeInt(this.code);
    }

    public NetworkOTAState(int i3, int i10) {
        super(1);
        this.state = i3;
        this.code = i10;
    }

    public NetworkOTAState(Parcel parcel) {
        super(parcel);
        this.state = parcel.readInt();
        this.code = parcel.readInt();
    }
}
