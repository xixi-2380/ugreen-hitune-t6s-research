package com.jieli.jl_rcsp.util;

import com.jieli.jl_rcsp.model.LtvBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DataUtil {
    public static List<LtvBean> parseLTVData2(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 + 1 < bArr.length) {
            int iBytesToInt = CHexConver.bytesToInt(bArr, i3, 2);
            int i10 = i3 + 2;
            if (i10 + iBytesToInt > bArr.length) {
                break;
            }
            int iByteToInt = CHexConver.byteToInt(bArr[i10]);
            int i11 = i3 + 3;
            int i12 = iBytesToInt - 1;
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            i3 = i11 + i12;
            arrayList.add(new LtvBean(iBytesToInt, iByteToInt, bArr2));
        }
        return arrayList;
    }
}
