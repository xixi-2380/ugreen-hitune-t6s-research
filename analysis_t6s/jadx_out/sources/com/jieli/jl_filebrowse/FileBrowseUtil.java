package com.jieli.jl_filebrowse;

import androidx.appcompat.widget.d1;
import com.jieli.jl_filebrowse.bean.FileStruct;
import com.jieli.jl_filebrowse.bean.PathData;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FileBrowseUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f22981a = "FileBrowseUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static byte f22982b = 0;
    public static final byte[] c = {-2, -36, -70};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte f22983d = -17;

    public static byte[] coverPathDataToCmd(PathData pathData) {
        if (pathData == null) {
            return new byte[0];
        }
        byte[] data = pathData.toData();
        if (data == null || data.length == 0) {
            return new byte[0];
        }
        short length = (short) (data.length + 1);
        byte[] bArr = new byte[length + 8];
        System.arraycopy(c, 0, bArr, 0, 3);
        bArr[3] = Mmi.AU_MMI_SD_PLAYBACK_SWITCH;
        bArr[4] = 12;
        bArr[5] = (byte) (length >> 8);
        bArr[6] = (byte) (length & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        byte b10 = f22982b;
        f22982b = (byte) (b10 + 1);
        bArr[7] = b10;
        System.arraycopy(data, 0, bArr, 8, data.length);
        bArr[length + 7] = -17;
        JL_Log.d(f22981a, "coverPathDataToCmd", "data : " + CHexConver.byte2HexStr(bArr));
        return bArr;
    }

    public static String getDevName(int i3) {
        switch (i3) {
            case 0:
                return "USB";
            case 1:
                return "SD Card 0";
            case 2:
                return "SD Card 1";
            case 3:
                return "Flash";
            case 4:
                return "LineIn";
            case 5:
                return "Flash2";
            case 6:
                return "Flash3";
            default:
                Locale locale = Locale.ENGLISH;
                return d1.m(i3, "Unknown Type[", "]");
        }
    }

    public static List<FileStruct> parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        FileStruct.parseFileStruct(bArr, 0, arrayList);
        return arrayList;
    }

    public static List<FileStruct> parseDataHasPacket(byte[] bArr) {
        if (bArr == null || bArr.length < 10) {
            return new ArrayList();
        }
        int length = bArr.length - 10;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 9, bArr2, 0, length);
        return parseData(bArr2);
    }
}
