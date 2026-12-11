package com.jieli.jl_rcsp.model.device;

import D0.c;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DevStorageState {
    private int handle;
    private int index;
    private boolean isOnline;

    public int getHandle() {
        return this.handle;
    }

    public int getIndex() {
        return this.index;
    }

    public boolean isOnline() {
        return this.isOnline;
    }

    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        setOnline(CHexConver.byteToInt(bArr[0]) == 1);
        this.index = CHexConver.byteToInt(bArr[1]);
        if (!this.isOnline || bArr.length < 6) {
            return 2;
        }
        setHandle(CHexConver.bytesToInt(bArr, 2, 4));
        return 6;
    }

    public DevStorageState setHandle(int i3) {
        this.handle = i3;
        return this;
    }

    public DevStorageState setIndex(int i3) {
        this.index = i3;
        return this;
    }

    public DevStorageState setOnline(boolean z10) {
        this.isOnline = z10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DevStorageState{isOnline=");
        sb2.append(this.isOnline);
        sb2.append(", index=");
        sb2.append(this.index);
        sb2.append(", handle=");
        return c.m(sb2, this.handle, '}');
    }
}
