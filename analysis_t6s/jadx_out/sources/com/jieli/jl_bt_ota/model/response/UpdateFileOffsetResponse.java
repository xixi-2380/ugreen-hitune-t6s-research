package com.jieli.jl_bt_ota.model.response;

import D0.c;
import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class UpdateFileOffsetResponse extends CommonResponse {
    private int updateFileFlagLen;
    private int updateFileFlagOffset;

    public int getUpdateFileFlagLen() {
        return this.updateFileFlagLen;
    }

    public int getUpdateFileFlagOffset() {
        return this.updateFileFlagOffset;
    }

    public UpdateFileOffsetResponse setUpdateFileFlagLen(int i3) {
        this.updateFileFlagLen = i3;
        return this;
    }

    public UpdateFileOffsetResponse setUpdateFileFlagOffset(int i3) {
        this.updateFileFlagOffset = i3;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        StringBuilder sb2 = new StringBuilder("UpdateFileOffsetResponse{updateFileFlagOffset=");
        sb2.append(this.updateFileFlagOffset);
        sb2.append(", updateFileFlagLen=");
        return c.m(sb2, this.updateFileFlagLen, '}');
    }
}
