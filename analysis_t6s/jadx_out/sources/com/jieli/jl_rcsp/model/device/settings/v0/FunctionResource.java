package com.jieli.jl_rcsp.model.device.settings.v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FunctionResource extends SettingFunction {
    public static final Parcelable.Creator<FunctionResource> CREATOR = new Parcelable.Creator<FunctionResource>() { // from class: com.jieli.jl_rcsp.model.device.settings.v0.FunctionResource.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FunctionResource createFromParcel(Parcel parcel) {
            return new FunctionResource(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FunctionResource[] newArray(int i3) {
            return new FunctionResource[i3];
        }
    };
    public static final int FUNC_BOOT_ANIM = 2;
    public static final int FUNC_SCREEN_SAVERS = 1;
    private ResourceInfo resourceInfo;
    private int subFunction;

    public FunctionResource(byte[] bArr) {
        super(bArr);
    }

    public static byte[] convertPayload(int i3, ResourceInfo resourceInfo) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            if (resourceInfo != null) {
                byteArrayOutputStream.write(resourceInfo.toData());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResourceInfo getResourceInfo() {
        return this.resourceInfo;
    }

    public int getSubFunction() {
        return this.subFunction;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i3 = super.parse(bArr);
        if (i3 != 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                this.subFunction = CHexConver.byteToInt(payload[0]);
                if (payload.length > 1) {
                    int length = payload.length - 1;
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(payload, 1, bArr2, 0, length);
                    this.resourceInfo = new ResourceInfo(bArr2);
                }
            }
        }
        return i3;
    }

    @Override // com.jieli.jl_rcsp.model.device.settings.v0.SettingFunction, com.jieli.jl_rcsp.model.device.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.subFunction);
        parcel.writeParcelable(this.resourceInfo, i3);
    }

    public FunctionResource(int i3, int i10, ResourceInfo resourceInfo) {
        super(4, 0, i3, convertPayload(i10, resourceInfo));
        this.subFunction = i10;
        this.resourceInfo = resourceInfo;
    }

    public FunctionResource(Parcel parcel) {
        super(parcel);
        this.subFunction = parcel.readInt();
        this.resourceInfo = (ResourceInfo) parcel.readParcelable(ResourceInfo.class.getClassLoader());
    }
}
