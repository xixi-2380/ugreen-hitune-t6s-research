package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.jieli.jl_bt_ota.constant.Command;
import com.jieli.jl_bt_ota.interfaces.command.ICmdHandler;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.cmdHandler.RcspCmdHandler;
import com.jieli.jl_bt_ota.model.parameter.tws.NotifyAdvInfoParam;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_rcsp.util.CHexConver;
import com.quick.qt.analytics.pro.az;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ParseHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22853a = "ParseHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte f22854b = -2;
    private static final byte c = -36;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte f22855d = -70;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte f22856e = -17;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static byte[] f22858g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f22857f = {-2, -36, -70};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f22859h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char[] f22860i = CHexConver.f23459b.toCharArray();

    private static int a(byte[] bArr, int i3, int i10) {
        int length = bArr.length;
        while (i3 < length) {
            if (bArr[i3] == -2) {
                int i11 = length - i3;
                byte[] bArr2 = f22857f;
                if (i11 < bArr2.length) {
                    b(bArr, i3, i11);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i3, bArr3, 0, length2);
                if (!Arrays.equals(bArr3, bArr2)) {
                    continue;
                } else {
                    if (i11 <= bArr2.length + 4) {
                        b(bArr, i3, i11);
                        return -1;
                    }
                    int length3 = bArr2.length + i3;
                    byte[] bArr4 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr4, 0, 2);
                    int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr4[0], bArr4[1]);
                    if (iBytesToInt > i10 - 8) {
                        JL_Log.e(f22853a, "findPacketData", CommonUtil.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i10)));
                    } else {
                        if (i11 <= bArr2.length + 4 + iBytesToInt) {
                            int i12 = length - length3;
                            byte[] bArr5 = new byte[i12];
                            System.arraycopy(bArr, length3, bArr5, 0, i12);
                            int iA = a(bArr5, 0, i10);
                            String str = f22853a;
                            JL_Log.i(str, "findPacketData", "check left data, index = " + iA);
                            if (iA < bArr2.length) {
                                b(bArr, i3, i11);
                                return -1;
                            }
                            int i13 = length3 + iA;
                            JL_Log.w(str, "findPacketData", "found headIndex = " + i13);
                            return i13;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i3 = length3 - 1;
                }
            }
            i3++;
        }
        return -1;
    }

    private static byte[] b(byte[] bArr) {
        int length = bArr.length;
        int i3 = f22859h;
        if (i3 <= 0) {
            return (byte[]) bArr.clone();
        }
        byte[] bArr2 = new byte[i3 + length];
        System.arraycopy(f22858g, 0, bArr2, 0, i3);
        System.arraycopy(bArr, 0, bArr2, f22859h, length);
        f22859h = 0;
        return bArr2;
    }

    private static BasePacket c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i3 = 4;
        if (bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArrayBig(bArr[0]);
        int iByteToInt = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[1]);
        int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr, 2, 2);
        BasePacket basePacket = new BasePacket();
        int iByteToInt2 = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(booleanArrayBig[6]);
        basePacket.setType(iByteToInt2);
        basePacket.setHasResponse(iByteToInt3);
        basePacket.setOpCode(iByteToInt);
        basePacket.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                basePacket.setStatus(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[4]));
                i3 = 5;
            }
            basePacket.setOpCodeSn(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i3]));
            int i10 = i3 + 1;
            if (iByteToInt == 1) {
                basePacket.setXmOpCode(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i10]));
                i10 = i3 + 2;
            }
            int i11 = iBytesToInt - (i10 - 4);
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            basePacket.setParamData(bArr2);
            JL_Log.d(f22853a, "parsePacketData", CommonUtil.formatString("packet type : %d, opCode : %d, sn :%d", Integer.valueOf(basePacket.getType()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCodeSn())));
        }
        return basePacket;
    }

    public static BasePacket convert2BasePacket(CommandBase commandBase, int i3) {
        if (commandBase == null) {
            return null;
        }
        int i10 = 0;
        boolean z10 = i3 == 1;
        int type = commandBase.getType();
        if (z10 && (type == 2 || type == 3)) {
            i10 = 1;
        }
        BasePacket status = new BasePacket().setType(i3).setHasResponse(i10).setOpCode(commandBase.getId()).setOpCodeSn(commandBase.getOpCodeSn()).setStatus(commandBase.getStatus());
        int length = z10 ? 1 : 2;
        if (commandBase.getParam() != null) {
            if (status.getOpCode() == 1) {
                status.setXmOpCode(commandBase.getParam().getXmOpCode());
                length++;
            }
            byte[] paramData = commandBase.getParam().getParamData();
            if (paramData != null && paramData.length > 0) {
                status.setParamData(paramData);
                length += paramData.length;
            }
        }
        status.setParamLen(length);
        return status;
    }

    public static CommandBase convert2Command(BasePacket basePacket, CommandBase commandBase) {
        if (basePacket == null) {
            return null;
        }
        CommandBase commandBaseA = a(basePacket, commandBase);
        return commandBaseA != null ? commandBaseA : new RcspCmdHandler().parseDataToCmd(basePacket, commandBase);
    }

    public static int convertVersionByString(String str) {
        if (!TextUtils.isEmpty(str)) {
            JL_Log.i(f22853a, "convertVersionByString", "version = " + str);
            String[] strArrSplit = str.replace("V", "").replace(az.aE, "").split("\\.");
            int length = strArrSplit.length;
            int[] iArr = new int[length];
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                String str2 = strArrSplit[i3];
                if (TextUtils.isDigitsOnly(str2)) {
                    iArr[i3] = Integer.parseInt(str2);
                }
            }
            if (length == 4) {
                byte[] booleanArray = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[0]);
                byte[] booleanArray2 = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[1]);
                byte[] bArr = new byte[8];
                System.arraycopy(booleanArray, 4, bArr, 0, 4);
                System.arraycopy(booleanArray2, 4, bArr, 4, 4);
                byte bA = (byte) a(bArr);
                byte[] booleanArray3 = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[2]);
                byte[] booleanArray4 = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray((byte) iArr[3]);
                byte[] bArr2 = new byte[8];
                System.arraycopy(booleanArray3, 4, bArr2, 0, 4);
                System.arraycopy(booleanArray4, 4, bArr2, 4, 4);
                byte bA2 = (byte) a(bArr2);
                JL_Log.i(f22853a, "convertVersionByString", "versionCode : 0, heightValue : " + com.jieli.jl_bt_ota.util.CHexConver.byte2HexStr(bArr) + ", lowValue : " + com.jieli.jl_bt_ota.util.CHexConver.byte2HexStr(bArr2));
                return com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bA, bA2);
            }
        }
        return 0;
    }

    public static ArrayList<BasePacket> findPacketData(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        return findPacketData(i3, bArr);
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = f22860i;
                sb2.append(cArr[(bArr[i3] & 255) >> 4]);
                sb2.append(cArr[bArr[i3] & 15]);
                if (i3 != bArr.length - 1) {
                    sb2.append(":");
                }
            }
        }
        return sb2.toString();
    }

    public static byte[] packSendBasePacket(BasePacket basePacket) {
        int i3;
        int i10;
        if (basePacket == null) {
            return null;
        }
        int paramLen = basePacket.getParamLen();
        int i11 = paramLen + 4;
        byte[] bArr = new byte[paramLen + 8];
        byte[] bArr2 = new byte[i11];
        byte[] bArr3 = new byte[2];
        if (basePacket.getType() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 128);
        }
        if (basePacket.getHasResponse() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        bArr3[1] = (byte) basePacket.getOpCode();
        byte[] bArrInt2byte2 = com.jieli.jl_bt_ota.util.CHexConver.int2byte2(paramLen);
        byte[] bArr4 = new byte[paramLen];
        byte[] bArr5 = {(byte) basePacket.getStatus()};
        byte[] bArr6 = {(byte) basePacket.getOpCodeSn()};
        if (basePacket.getType() == 1) {
            System.arraycopy(bArr6, 0, bArr4, 0, 1);
            if (basePacket.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) basePacket.getXmOpCode()}, 0, bArr4, 1, 1);
                i3 = 2;
            } else {
                i3 = 1;
            }
            if (basePacket.getParamData() != null && basePacket.getParamData().length >= (i10 = paramLen - i3)) {
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i3, i10);
                i3 += i10;
            }
        } else {
            System.arraycopy(bArr5, 0, bArr4, 0, 1);
            System.arraycopy(bArr6, 0, bArr4, 1, 1);
            if (basePacket.getOpCode() == 1) {
                System.arraycopy(new byte[]{(byte) basePacket.getXmOpCode()}, 0, bArr4, 2, 1);
                i3 = 3;
            } else {
                i3 = 2;
            }
            if (basePacket.getParamData() != null) {
                int i12 = paramLen - i3;
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i3, i12);
                i3 += i12;
            }
        }
        if (i3 != paramLen) {
            JL_Log.e(f22853a, "packSendBasePacket", d1.k(i3, paramLen, "param data is error. index : ", ", paramLen : "));
            return null;
        }
        System.arraycopy(bArr3, 0, bArr2, 0, 2);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 2, 2);
        System.arraycopy(bArr4, 0, bArr2, 4, paramLen);
        System.arraycopy(new byte[]{-2, -36, -70}, 0, bArr, 0, 3);
        System.arraycopy(bArr2, 0, bArr, 3, i11);
        System.arraycopy(new byte[]{-17}, 0, bArr, paramLen + 7, 1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.array();
    }

    public static void parseNotifyADVInfo(NotifyAdvInfoParam notifyAdvInfoParam, BasePacket basePacket) {
        byte[] paramData;
        if (basePacket == null || (paramData = basePacket.getParamData()) == null || paramData.length < 18) {
            return;
        }
        byte[] bArr = new byte[2];
        System.arraycopy(paramData, 0, bArr, 0, 2);
        int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 2, bArr, 0, 2);
        int iBytesToInt2 = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 4, bArr, 0, 2);
        int iBytesToInt3 = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[0], bArr[1]);
        byte b10 = paramData[6];
        byte[] bArr2 = new byte[6];
        System.arraycopy(paramData, 7, bArr2, 0, 6);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        int iByteToInt = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(paramData[13]);
        byte b11 = paramData[14];
        int i3 = (b11 >> 7) & 1;
        int i10 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b12 = paramData[15];
        int i11 = (b12 >> 7) & 1;
        int i12 = b12 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b13 = paramData[16];
        int i13 = (b13 >> 7) & 1;
        notifyAdvInfoParam.setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b10 >> 4) & 255).setVersion(b10 & 15).setEdrAddr(strHexDataCovetToAddress).setAction(iByteToInt).setLeftCharging(i3 == 1).setLeftDeviceQuantity(i10).setRightCharging(i11 == 1).setRightDeviceQuantity(i12).setDeviceCharging(i13 == 1).setChargingBinQuantity(b13 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT).setSeq(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(paramData[17]));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public static void parseTargetInfo(TargetInfoResponse targetInfoResponse, BasePacket basePacket) {
        int i3;
        String str;
        String str2;
        int iBytesToInt;
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length <= 0) {
            return;
        }
        int length = paramData.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 2;
            if (i12 > length) {
                JL_Log.i(f22853a, "parseTargetInfo", "" + targetInfoResponse);
                return;
            }
            int iByteToInt = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(paramData[i11]);
            if (iByteToInt <= 0 || iByteToInt >= length) {
                JL_Log.e(f22853a, "parseTargetInfo", CommonUtil.formatString("data length[%d] over paramDataLen[%d], cast away", Integer.valueOf(iByteToInt), Integer.valueOf(length)));
                return;
            }
            int iByteToInt2 = com.jieli.jl_bt_ota.util.CHexConver.byteToInt(paramData[i11 + 1]);
            int i13 = iByteToInt - 1;
            byte[] bArr = new byte[i13];
            if (i13 <= 0 || i13 + i11 + 2 > length) {
                i3 = i10;
                if (i13 != 0) {
                    JL_Log.w(f22853a, "parseTargetInfo", "over limit.");
                    return;
                }
                JL_Log.w(f22853a, "parseTargetInfo", "dataBuf is empty.");
            } else {
                System.arraycopy(paramData, i12, bArr, i10, i13);
                i12 = iByteToInt + 1 + i11;
                String str3 = f22853a;
                StringBuilder sbP = D0.c.p(iByteToInt2, "type= ", "\t data=");
                sbP.append(com.jieli.jl_bt_ota.util.CHexConver.byte2HexStr(bArr, i13));
                JL_Log.d(str3, "parseTargetInfo", sbP.toString());
                if (iByteToInt2 != 0) {
                    if (iByteToInt2 != 1) {
                        int i14 = i10;
                        if (iByteToInt2 != 2) {
                            if (iByteToInt2 == 16) {
                                try {
                                    targetInfoResponse.setName(new String(bArr));
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                }
                            } else if (iByteToInt2 == 17) {
                                i3 = i14;
                                targetInfoResponse.setBleOnly(bArr[i3] == 1 ? 1 : i3);
                                if (i13 > 6) {
                                    byte[] bArr2 = new byte[6];
                                    System.arraycopy(bArr, 1, bArr2, i3, 6);
                                    targetInfoResponse.setBleAddr(hexDataCovetToAddress(bArr2));
                                }
                            } else if (iByteToInt2 == 19) {
                                byte b10 = bArr[i14];
                                targetInfoResponse.setSupportMD5((b10 & 1) == 1).setGameMode(((b10 >> 1) & 1) == 1);
                            } else if (iByteToInt2 != 31) {
                                switch (iByteToInt2) {
                                    case 4:
                                        if (i13 >= 5) {
                                            byte[] bArr3 = new byte[4];
                                            System.arraycopy(bArr, 0, bArr3, 0, 4);
                                            targetInfoResponse.setFunctionMask(com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr3)).setCurFunction(bArr[4]);
                                        }
                                        break;
                                    case 5:
                                        i3 = i14;
                                        if (i13 >= 2) {
                                            int iBytesToInt2 = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[i3], bArr[1]);
                                            targetInfoResponse.setVersionCode(iBytesToInt2).setVersionName(o.h((iBytesToInt2 >> 4) & 15, iBytesToInt2 & 15, ".", androidx.media3.common.d.l((iBytesToInt2 >> 12) & 15, (iBytesToInt2 >> 8) & 15, "V_", ".", ".")));
                                        }
                                        break;
                                    case 6:
                                        i3 = i14;
                                        targetInfoResponse.setSdkType(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i3]));
                                        break;
                                    case 7:
                                        if (i13 != 2) {
                                            String strReplace = new String(bArr).replace("V", "").replace(az.aE, "");
                                            targetInfoResponse.setUbootVersionName(strReplace);
                                            char[] charArray = strReplace.replace(".", "").toCharArray();
                                            if (charArray.length >= 4) {
                                                i3 = 0;
                                                targetInfoResponse.setUbootVersionCode(com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(com.jieli.jl_bt_ota.util.CHexConver.decodeHexChar(charArray[0], charArray[1]), com.jieli.jl_bt_ota.util.CHexConver.decodeHexChar(charArray[2], charArray[3])));
                                            }
                                        } else {
                                            byte[] booleanArray = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray(bArr[i14]);
                                            byte[] booleanArray2 = com.jieli.jl_bt_ota.util.CHexConver.getBooleanArray(bArr[1]);
                                            StringBuilder sb2 = new StringBuilder();
                                            byte[] bArr4 = new byte[8];
                                            System.arraycopy(booleanArray, i14, bArr4, 4, 4);
                                            sb2.append(a(bArr4));
                                            sb2.append(".");
                                            System.arraycopy(booleanArray, 4, bArr4, 4, 4);
                                            sb2.append(a(bArr4));
                                            sb2.append(".");
                                            System.arraycopy(booleanArray2, i14, bArr4, 4, 4);
                                            sb2.append(a(bArr4));
                                            sb2.append(".");
                                            System.arraycopy(booleanArray2, 4, bArr4, 4, 4);
                                            sb2.append(a(bArr4));
                                            targetInfoResponse.setUbootVersionName(sb2.toString()).setUbootVersionCode(com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[i14], bArr[1]));
                                        }
                                        break;
                                    case 8:
                                        targetInfoResponse.setSupportDoubleBackup(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i14]) == 1 ? 1 : i14);
                                        if (i13 >= 2) {
                                            targetInfoResponse.setNeedBootLoader(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[1]) != 1 ? i14 : 1);
                                        }
                                        if (i13 >= 3) {
                                            targetInfoResponse.setSingleBackupOtaWay(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[2]));
                                        }
                                        i3 = i14;
                                        break;
                                    case 9:
                                        targetInfoResponse.setMandatoryUpgradeFlag(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i14]));
                                        if (i13 >= 2) {
                                            targetInfoResponse.setRequestOtaFlag(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[1]));
                                        }
                                        if (i13 >= 3) {
                                            targetInfoResponse.setExpandMode(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[2]));
                                        }
                                        i3 = i14;
                                        break;
                                    case 10:
                                        if (i13 >= 4) {
                                            targetInfoResponse.setVid(com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[i14], bArr[1])).setPid(com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[2], bArr[3]));
                                            if (i13 >= 6) {
                                                targetInfoResponse.setUid(com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[4], bArr[5]));
                                            } else {
                                                targetInfoResponse.setUid(targetInfoResponse.getVid());
                                            }
                                        }
                                        i3 = i14;
                                        break;
                                    case 11:
                                        try {
                                            str2 = new String(bArr);
                                        } catch (Exception e11) {
                                            e11.printStackTrace();
                                            str2 = null;
                                        }
                                        targetInfoResponse.setAuthKey(str2);
                                        i3 = i14;
                                        break;
                                    case 12:
                                        try {
                                            str = new String(bArr);
                                        } catch (Exception e12) {
                                            e12.printStackTrace();
                                            str = null;
                                        }
                                        targetInfoResponse.setProjectCode(str);
                                        i3 = i14;
                                        break;
                                    case 13:
                                        if (i13 >= 2) {
                                            int iBytesToInt3 = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[i14], bArr[1]);
                                            if (iBytesToInt3 > 0) {
                                                targetInfoResponse.setCommunicationMtu(iBytesToInt3).setReceiveMtu(iBytesToInt3);
                                            }
                                            if (i13 >= 4 && (iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArr[2], bArr[3])) > 0) {
                                                targetInfoResponse.setReceiveMtu(iBytesToInt3);
                                                targetInfoResponse.setCommunicationMtu(iBytesToInt);
                                            }
                                        }
                                        i3 = i14;
                                        break;
                                    case 14:
                                        targetInfoResponse.setAllowConnectFlag(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[i14]));
                                        i3 = i14;
                                        break;
                                    default:
                                        i3 = i14;
                                        break;
                                }
                            } else {
                                try {
                                    targetInfoResponse.setCustomVersionMsg(new String(bArr));
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                }
                            }
                        } else if (i13 >= 6) {
                            byte[] bArr5 = new byte[6];
                            System.arraycopy(bArr, 0, bArr5, 0, 6);
                            targetInfoResponse.setEdrAddr(hexDataCovetToAddress(bArr5));
                            if (i13 >= 8) {
                                targetInfoResponse.setEdrProfile(bArr[6]).setEdrStatus(bArr[7]);
                            }
                        }
                    } else if (i13 >= 3) {
                        targetInfoResponse.setQuantity(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[0])).setVolume(bArr[1]).setMaxVol(bArr[2]);
                        if (i13 > 4) {
                            targetInfoResponse.setLowPowerLimit(com.jieli.jl_bt_ota.util.CHexConver.byteToInt(bArr[4]));
                        }
                    }
                    i3 = 0;
                } else {
                    i3 = i10;
                    byte b11 = bArr[i3];
                    targetInfoResponse.setProtocolVersion("V_" + ((b11 >> 4) & 15) + "." + (b11 & 15));
                }
            }
            i11 = i12;
            i10 = i3;
        }
    }

    public static ArrayList<BasePacket> findPacketData(int i3, byte[] bArr) {
        if (i3 == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<BasePacket> arrayList = new ArrayList<>();
        byte[] bArrB = b(bArr);
        int length = bArrB.length;
        JL_Log.d(f22853a, "findPacketData", "data : " + com.jieli.jl_bt_ota.util.CHexConver.byte2HexStr(bArrB));
        int iA = 0;
        while (iA < length) {
            int iA2 = a(bArrB, iA, i3);
            if (iA2 < f22857f.length) {
                JL_Log.w(f22853a, "findPacketData", "not find head data : ");
                return arrayList;
            }
            JL_Log.i(f22853a, "findPacketData", "prefixIndex = " + iA2);
            int iBytesToInt = com.jieli.jl_bt_ota.util.CHexConver.bytesToInt(bArrB, iA2 + 2, 2);
            int i10 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArrB, iA2, bArr2, 0, i10);
            BasePacket basePacketC = c(bArr2);
            if (basePacketC != null) {
                arrayList.add(basePacketC);
            }
            iA = D0.c.a(iA2, 4, iBytesToInt, 1);
        }
        return arrayList;
    }

    private static void b(byte[] bArr, int i3, int i10) {
        if (bArr == null || bArr.length <= 0 || i3 < 0 || i10 <= 0 || i3 + i10 > bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[i10];
        f22858g = bArr2;
        System.arraycopy(bArr, i3, bArr2, 0, i10);
        f22859h = i10;
    }

    private static CommandBase a(BasePacket basePacket, CommandBase commandBase) {
        Map<Integer, ICmdHandler> validCommandList;
        ICmdHandler iCmdHandler;
        if (basePacket == null || (validCommandList = Command.getValidCommandList()) == null || (iCmdHandler = validCommandList.get(Integer.valueOf(basePacket.getOpCode()))) == null) {
            return null;
        }
        return iCmdHandler.parseDataToCmd(basePacket, commandBase);
    }

    private static int a(byte[] bArr) {
        if (bArr != null && bArr.length == 8) {
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArr) {
                sb2.append(b10 & 255);
            }
            try {
                return Integer.valueOf(sb2.toString(), 2).intValue();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return 0;
    }
}
