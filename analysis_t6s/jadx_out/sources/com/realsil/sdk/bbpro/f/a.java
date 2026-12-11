package com.realsil.sdk.bbpro.f;

import com.realsil.sdk.bbpro.model.KeyMmiSettings;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static List a(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length > 0) {
            int i3 = bArr[0] & 255;
            if (bArr.length >= (i3 * 4) + 1) {
                for (int i10 = 0; i10 < i3; i10++) {
                    KeyMmiSettings keyMmiSettings = new KeyMmiSettings();
                    int i11 = i10 * 4;
                    keyMmiSettings.setBud(bArr[i11 + 1]);
                    keyMmiSettings.setScenario(bArr[i11 + 2]);
                    keyMmiSettings.setClickType(bArr[i11 + 3]);
                    keyMmiSettings.setMmiIndex(bArr[i11 + 4]);
                    arrayList.add(keyMmiSettings);
                }
            }
        }
        return arrayList;
    }
}
