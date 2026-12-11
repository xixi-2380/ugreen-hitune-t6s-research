package com.realsil.sdk.bbpro.k;

import com.realsil.sdk.bbpro.model.FwVersionInfo;
import com.realsil.sdk.bbpro.model.ImageVersionInfo;
import com.realsil.sdk.bbpro.model.OtaFwVersionInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FwVersionInfo f25574b;
    public FwVersionInfo c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OtaFwVersionInfo f25575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OtaFwVersionInfo f25576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageVersionInfo f25577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageVersionInfo f25578g;

    public b(byte b10) {
        this.f25573a = b10;
    }

    public static b a(byte[] bArr) {
        if ((bArr != null ? bArr.length : 0) < 1) {
            return null;
        }
        byte b10 = bArr[0];
        b bVar = new b(b10);
        if (b10 == 0) {
            bVar.f25574b = new FwVersionInfo(bArr);
            return bVar;
        }
        if (b10 == 1) {
            bVar.c = new FwVersionInfo(bArr);
            return bVar;
        }
        if (b10 == 2) {
            bVar.f25575d = new OtaFwVersionInfo(bArr);
            return bVar;
        }
        if (b10 == 3) {
            bVar.f25576e = new OtaFwVersionInfo(bArr);
            return bVar;
        }
        if (b10 == 4) {
            bVar.f25577f = new ImageVersionInfo(bArr);
            return bVar;
        }
        if (b10 == 5) {
            bVar.f25578g = new ImageVersionInfo(bArr);
        }
        return bVar;
    }

    public String toString() {
        ImageVersionInfo imageVersionInfo;
        StringBuilder sb2 = new StringBuilder("FwVersionInfo{");
        sb2.append(String.format("type=0x%02X, version=", Byte.valueOf(this.f25573a)));
        byte b10 = this.f25573a;
        if (b10 != 0 && b10 != 1 && b10 != 2 && b10 != 3) {
            if (b10 == 4) {
                ImageVersionInfo imageVersionInfo2 = this.f25577f;
                if (imageVersionInfo2 != null) {
                    sb2.append(imageVersionInfo2.getFormattedVersion());
                }
            } else if (b10 == 5 && (imageVersionInfo = this.f25578g) != null) {
                sb2.append(imageVersionInfo.getFormattedVersion());
            }
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
