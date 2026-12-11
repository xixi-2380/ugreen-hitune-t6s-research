package com.jieli.jl_rcsp.model.command.file_op;

import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class LargeFileTransferGetNameCmd extends CommandWithParamAndResponse<Param, CommonResponse> {
    private static final String TAG = "LargeFileTransferGetNameCmd";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter {
        private String encodeType = StandardCharsets.UTF_16LE.name();
        private boolean isOtherEncode;
        public final String name;
        public final int renameTime;

        public Param(String str, int i3) {
            this.name = str;
            this.renameTime = i3;
        }

        private byte[] getNameData(String str, int i3) {
            return this.isOtherEncode ? getNameDataByOther(str, i3) : getNameDataByDefault(str, i3);
        }

        private byte[] getNameDataByDefault(String str, int i3) {
            byte[] bytes;
            byte[] bytes2;
            String strSubstring = "";
            String strReplaceAll = str.replaceAll("[\\x00-\\x1f\\x2f\\x3a\\x3c\\x3e\\x5c\\x22]", "");
            int iLastIndexOf = strReplaceAll.lastIndexOf(46);
            String strSubstring2 = iLastIndexOf != -1 ? strReplaceAll.substring(0, iLastIndexOf) : strReplaceAll;
            String strSubstring3 = iLastIndexOf != -1 ? strReplaceAll.substring(iLastIndexOf) : "";
            if (i3 > 0) {
                String strB = B.b(i3, "000");
                strSubstring = strB.substring(strB.length() - 3);
            }
            String strM = o.m(strSubstring2, strSubstring);
            try {
                bytes = strM.getBytes("gbk");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                bytes = strM.getBytes();
            }
            if (bytes.length < 9 && strSubstring3.length() < 5) {
                String strM2 = o.m(strM, strSubstring3);
                try {
                    bytes2 = strM2.getBytes("gbk");
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                    bytes2 = strM2.getBytes();
                }
                StringBuilder sbN = d.n("获取文件名称 \tretryName = ", i3, "\tname = ", strReplaceAll, "\tshortName = ");
                sbN.append(strM2);
                JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", sbN.toString());
                byte[] bArr = new byte[bytes2.length + 2];
                System.arraycopy(bytes2, 0, bArr, 0, bytes2.length);
                return bArr;
            }
            String strO = o.o(strSubstring2, strSubstring, strSubstring3);
            StringBuilder sbN2 = d.n("获取文件名称 \tretryName = ", i3, "\tname = ", strReplaceAll, "\tlenName = ");
            sbN2.append(strO);
            JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", sbN2.toString());
            byte[] bytes3 = "\\U".getBytes();
            byte[] bytes4 = strO.getBytes(StandardCharsets.UTF_16LE);
            byte[] bArr2 = new byte[bytes3.length + bytes4.length + 2];
            System.arraycopy(bytes3, 0, bArr2, 0, bytes3.length);
            System.arraycopy(bytes4, 0, bArr2, bytes3.length, bytes4.length);
            JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", "data : " + CHexConver.byte2HexStr(bArr2));
            return bArr2;
        }

        private byte[] getNameDataByOther(String str, int i3) {
            String strName = TextUtils.isEmpty(this.encodeType) ? StandardCharsets.UTF_16LE.name() : this.encodeType;
            String strSubstring = "";
            String strReplaceAll = str.replaceAll("[\\x00-\\x1f\\x2f\\x3a\\x3c\\x3e\\x5c\\x22]", "");
            int iLastIndexOf = strReplaceAll.lastIndexOf(46);
            String strSubstring2 = iLastIndexOf != -1 ? strReplaceAll.substring(0, iLastIndexOf) : strReplaceAll;
            String strSubstring3 = iLastIndexOf != -1 ? strReplaceAll.substring(iLastIndexOf) : "";
            if (i3 > 0) {
                String strB = B.b(i3, "000");
                strSubstring = strB.substring(strB.length() - 3);
            }
            try {
                String str2 = strSubstring2 + strSubstring + strSubstring3;
                JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByOther", "获取文件名称 \tretryName = " + i3 + "\tname = " + strReplaceAll + "\tlenName = " + str2);
                byte[] bytes = "\\U".getBytes();
                byte[] bytes2 = str2.getBytes(strName);
                byte[] bArr = new byte[bytes.length + bytes2.length + 2];
                System.arraycopy(bytes, 0, bArr, 0, bytes.length);
                System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
                JL_Log.i(LargeFileTransferGetNameCmd.TAG, "getNameDataByOther", "data : " + CHexConver.byte2HexStr(bArr));
                return bArr;
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                return new byte[0];
            }
        }

        public String getEncodeType() {
            return this.encodeType;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            String str = this.name;
            return (str == null || str.isEmpty()) ? super.getParamData() : getNameData(this.name, this.renameTime);
        }

        public boolean isOtherEncode() {
            return this.isOtherEncode;
        }

        public Param setEncodeType(String str) {
            this.encodeType = str;
            return this;
        }

        public Param setOtherEncode(boolean z10) {
            this.isOtherEncode = z10;
            return this;
        }
    }

    public LargeFileTransferGetNameCmd(Param param) {
        super(32, TAG, param);
    }
}
