package com.jieli.jl_rcsp.model.parameter;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.model.base.BaseParameter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PhoneCallRequestParam extends BaseParameter {
    public static final int TYPE_LAST_NUMBER = 0;
    public static final int TYPE_SPECIAL_NUMBER = 1;
    private String number;
    private int type;

    public PhoneCallRequestParam(String str) {
        this.number = str;
    }

    public String getNumber() {
        return this.number;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        if (TextUtils.isEmpty(this.number)) {
            return new byte[]{0};
        }
        byte[] bytes = this.number.getBytes();
        byte[] bArr = new byte[bytes.length + 1];
        bArr[0] = 1;
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        return bArr;
    }

    public int getType() {
        return this.type;
    }

    public PhoneCallRequestParam setNumber(String str) {
        this.number = str;
        return this;
    }

    public PhoneCallRequestParam setType(int i3) {
        this.type = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PhoneCallRequestParam{type=");
        sb2.append(this.type);
        sb2.append(", number='");
        return d1.p(this.number, "'}", sb2);
    }
}
