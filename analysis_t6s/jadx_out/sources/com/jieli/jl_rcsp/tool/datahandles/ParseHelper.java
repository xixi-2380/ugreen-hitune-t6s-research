package com.jieli.jl_rcsp.tool.datahandles;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.interfaces.cmd.ICmdHandler;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.cmdHandler.RcspCmdHandler;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.model.parameter.NotifyAdvInfoParam;
import com.jieli.jl_rcsp.model.response.ADVInfoResponse;
import com.jieli.jl_rcsp.model.response.SysInfoResponse;
import com.jieli.jl_rcsp.model.response.TargetInfoResponse;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.quick.qt.analytics.pro.az;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ParseHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23418a = "ParseHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f23419b = CHexConver.f23459b.toCharArray();

    public static int a(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxCommunicationMtu(bluetoothDevice);
    }

    public static List<ADVInfoResponse.KeySettings> b(byte[] bArr) {
        int i3;
        if (bArr == null || bArr.length < 3) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr2 = new byte[3];
        int i10 = 0;
        while (i10 < bArr.length && (i3 = i10 + 3) <= bArr.length) {
            System.arraycopy(bArr, i10, bArr2, 0, 3);
            ADVInfoResponse.KeySettings keySettings = new ADVInfoResponse.KeySettings();
            keySettings.setKeyNum(CHexConver.byteToInt(bArr2[0]));
            keySettings.setAction(CHexConver.byteToInt(bArr2[1]));
            keySettings.setFunction(CHexConver.byteToInt(bArr2[2]));
            arrayList.add(keySettings);
            i10 = i3;
        }
        return arrayList;
    }

    public static List<ADVInfoResponse.LedSettings> c(byte[] bArr) {
        int i3;
        ArrayList arrayList = null;
        if (bArr != null && bArr.length >= 2) {
            byte[] bArr2 = new byte[2];
            int i10 = 0;
            while (i10 < bArr.length && (i3 = i10 + 2) <= bArr.length) {
                System.arraycopy(bArr, i10, bArr2, 0, 2);
                ADVInfoResponse.LedSettings ledSettings = new ADVInfoResponse.LedSettings();
                ledSettings.setScene(CHexConver.byteToInt(bArr2[0]));
                ledSettings.setEffect(CHexConver.byteToInt(bArr2[1]));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(ledSettings);
                i10 = i3;
            }
        }
        return arrayList;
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

    public static CommandBase convert2Command(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        ICmdHandler iCmdHandler;
        if (basePacket == null) {
            return null;
        }
        Map<Integer, ICmdHandler> validCommandList = Command.getValidCommandList();
        return (validCommandList == null || (iCmdHandler = validCommandList.get(Integer.valueOf(basePacket.getOpCode()))) == null) ? new RcspCmdHandler().parseDataToCmd(bluetoothDevice, basePacket) : iCmdHandler.parseDataToCmd(bluetoothDevice, basePacket);
    }

    public static int convertVersionByString(String str) {
        if (!TextUtils.isEmpty(str)) {
            JL_Log.d(f23418a, "convertVersionByString", "version = " + str);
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
                byte[] booleanArray = CHexConver.getBooleanArray((byte) iArr[0]);
                byte[] booleanArray2 = CHexConver.getBooleanArray((byte) iArr[1]);
                byte[] bArr = new byte[8];
                System.arraycopy(booleanArray, 4, bArr, 0, 4);
                System.arraycopy(booleanArray2, 4, bArr, 4, 4);
                byte bA = (byte) a(bArr);
                byte[] booleanArray3 = CHexConver.getBooleanArray((byte) iArr[2]);
                byte[] booleanArray4 = CHexConver.getBooleanArray((byte) iArr[3]);
                byte[] bArr2 = new byte[8];
                System.arraycopy(booleanArray3, 4, bArr2, 0, 4);
                System.arraycopy(booleanArray4, 4, bArr2, 4, 4);
                byte bA2 = (byte) a(bArr2);
                JL_Log.d(f23418a, "convertVersionByString", "versionCode : 0, heightValue : " + CHexConver.byte2HexStr(bArr, 8) + ", lowValue : " + CHexConver.byte2HexStr(bArr2, 8));
                return CHexConver.bytesToInt(bA, bA2);
            }
        }
        return 0;
    }

    public static List<AttrBean> coverParamDataToAttrBeans(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < bArr.length) {
            int i10 = i3 + 1;
            int iByteToInt = CHexConver.byteToInt(bArr[i3]);
            if (iByteToInt < 1) {
                break;
            }
            AttrBean attrBean = new AttrBean();
            int i11 = i3 + 2;
            attrBean.setType(bArr[i10]);
            int i12 = iByteToInt - 1;
            byte[] bArr2 = new byte[i12];
            if (bArr.length - i11 < i12) {
                break;
            }
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            attrBean.setAttrData(bArr2);
            i3 = i11 + i12;
            arrayList.add(attrBean);
        }
        return arrayList;
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = f23419b;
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
        bArr3[0] = 0;
        if (basePacket.getType() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 128);
        }
        if (basePacket.getHasResponse() == 1) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        bArr3[1] = (byte) basePacket.getOpCode();
        byte[] bArrInt2byte2 = CHexConver.int2byte2(paramLen);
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
            if (basePacket.getParamData() != null) {
                String str = f23418a;
                StringBuilder sb2 = new StringBuilder("data len : ");
                d.B(sb2, basePacket.getParamData().length, " ,index : ", i3, ", paramLen : ");
                sb2.append(paramLen);
                JL_Log.d(str, "packSendBasePacket", sb2.toString());
                i10 = paramLen - i3;
                if (basePacket.getParamData().length >= i10) {
                    System.arraycopy(basePacket.getParamData(), 0, bArr4, i3, i10);
                    i3 += i10;
                }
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
                i10 = paramLen - i3;
                System.arraycopy(basePacket.getParamData(), 0, bArr4, i3, i10);
                i3 += i10;
            }
        }
        if (i3 != paramLen) {
            JL_Log.e(f23418a, "packSendBasePacket", d1.k(i3, paramLen, "param data is error. index : ", ", paramLen : "));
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

    public static void parseADVInfo(BluetoothDevice bluetoothDevice, ADVInfoResponse aDVInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || paramData.length <= 0) {
            return;
        }
        int length = paramData.length;
        int i3 = 0;
        while (true) {
            int i10 = i3 + 2;
            if (i10 > length) {
                return;
            }
            int iByteToInt = CHexConver.byteToInt(paramData[i3]);
            if (iByteToInt <= 0 || iByteToInt >= a(bluetoothDevice)) {
                JL_Log.e(f23418a, "parseADVInfo", RcspUtil.formatString("data length[%d] over MAX_COMMUNICATION_MTU[%d], cast away", Integer.valueOf(iByteToInt), Integer.valueOf(a(bluetoothDevice))));
                return;
            }
            int iByteToInt2 = CHexConver.byteToInt(paramData[i3 + 1]);
            int i11 = iByteToInt - 1;
            byte[] bArr = new byte[i11];
            if (i11 > 0 && i11 + i3 + 2 <= length) {
                System.arraycopy(paramData, i10, bArr, 0, i11);
                i3 += iByteToInt + 1;
                String str = f23418a;
                JL_Log.d(str, "parseADVInfo", "data : " + CHexConver.byte2HexStr(bArr));
                if (aDVInfoResponse == null) {
                    aDVInfoResponse = new ADVInfoResponse();
                }
                switch (iByteToInt2) {
                    case 0:
                        byte b10 = bArr[0];
                        int i12 = (b10 >> 7) & 1;
                        int i13 = b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                        aDVInfoResponse.setLeftCharging(i12 == 1);
                        aDVInfoResponse.setLeftDeviceQuantity(i13);
                        if (i11 >= 2) {
                            byte b11 = bArr[1];
                            int i14 = (b11 >> 7) & 1;
                            int i15 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                            aDVInfoResponse.setRightCharging(i14 == 1);
                            aDVInfoResponse.setRightDeviceQuantity(i15);
                            if (i11 >= 3) {
                                byte b12 = bArr[2];
                                int i16 = (b12 >> 7) & 1;
                                int i17 = b12 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                                aDVInfoResponse.setDeviceCharging(i16 == 1);
                                aDVInfoResponse.setChargingBinQuantity(i17);
                            }
                        }
                        break;
                    case 1:
                        try {
                            aDVInfoResponse.setDeviceName(new String(bArr));
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        break;
                    case 2:
                        aDVInfoResponse.setKeySettingsList(b(bArr));
                        break;
                    case 3:
                        aDVInfoResponse.setLedSettingsList(c(bArr));
                        break;
                    case 4:
                        aDVInfoResponse.setMicChannel(CHexConver.byteToInt(bArr[0]));
                        break;
                    case 5:
                        aDVInfoResponse.setWorkModel(CHexConver.byteToInt(bArr[0]));
                        break;
                    case 6:
                        if (i11 >= 6) {
                            int iBytesToInt = CHexConver.bytesToInt(bArr[0], bArr[1]);
                            int iBytesToInt2 = CHexConver.bytesToInt(bArr[2], bArr[3]);
                            int iBytesToInt3 = CHexConver.bytesToInt(bArr[4], bArr[5]);
                            aDVInfoResponse.setVid(iBytesToInt);
                            aDVInfoResponse.setUid(iBytesToInt2);
                            aDVInfoResponse.setPid(iBytesToInt3);
                        }
                        break;
                    case 7:
                    default:
                        JL_Log.w(str, "parseADVInfo", "unknown type : " + iByteToInt2);
                        break;
                    case 8:
                        aDVInfoResponse.setInEarSettings(CHexConver.byteToInt(paramData[0]));
                        break;
                    case 9:
                        try {
                            aDVInfoResponse.setLanguage(new String(bArr));
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                        break;
                    case 10:
                        if (i11 >= 4) {
                            int iBytesToInt4 = CHexConver.bytesToInt(bArr, 0, 4);
                            ArrayList arrayList = new ArrayList();
                            for (int i18 = 0; i18 < 32; i18++) {
                                if (((iBytesToInt4 >> i18) & 1) == 1) {
                                    arrayList.add(Integer.valueOf(i18));
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                byte[] bArr2 = new byte[arrayList.size()];
                                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                                    Integer num = (Integer) arrayList.get(i19);
                                    if (num != null) {
                                        bArr2[i19] = num.byteValue();
                                    }
                                }
                                aDVInfoResponse.setModes(bArr2);
                            }
                        }
                        break;
                }
            } else if (i11 != 0) {
                JL_Log.w(f23418a, "parseADVInfo", "data over limit.");
                return;
            } else {
                JL_Log.w(f23418a, "parseADVInfo", "data is empty.");
                i3 = i10;
            }
        }
    }

    public static void parseNotifyADVInfo(NotifyAdvInfoParam notifyAdvInfoParam, BasePacket basePacket) {
        byte[] paramData;
        if (basePacket == null || (paramData = basePacket.getParamData()) == null || paramData.length < 18) {
            return;
        }
        byte[] bArr = new byte[2];
        System.arraycopy(paramData, 0, bArr, 0, 2);
        int iBytesToInt = CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 2, bArr, 0, 2);
        int iBytesToInt2 = CHexConver.bytesToInt(bArr[0], bArr[1]);
        System.arraycopy(paramData, 4, bArr, 0, 2);
        int iBytesToInt3 = CHexConver.bytesToInt(bArr[0], bArr[1]);
        byte b10 = paramData[6];
        byte[] bArr2 = new byte[6];
        System.arraycopy(paramData, 7, bArr2, 0, 6);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        int iByteToInt = CHexConver.byteToInt(paramData[13]);
        byte b11 = paramData[14];
        int i3 = (b11 >> 7) & 1;
        int i10 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b12 = paramData[15];
        int i11 = (b12 >> 7) & 1;
        int i12 = b12 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b13 = paramData[16];
        int i13 = (b13 >> 7) & 1;
        notifyAdvInfoParam.setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b10 >> 4) & 255).setVersion(b10 & 15).setEdrAddr(strHexDataCovetToAddress).setAction(iByteToInt).setLeftCharging(i3 == 1).setLeftDeviceQuantity(i10).setRightCharging(i11 == 1).setRightDeviceQuantity(i12).setDeviceCharging(i13 == 1).setChargingBinQuantity(b13 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT).setSeq(CHexConver.byteToInt(paramData[17]));
    }

    public static void parseSysInfo(SysInfoResponse sysInfoResponse, BasePacket basePacket) {
        byte[] paramData = basePacket.getParamData();
        if (paramData == null || sysInfoResponse == null || paramData.length <= 0) {
            return;
        }
        byte b10 = paramData[0];
        if (paramData.length > 1) {
            int length = paramData.length - 1;
            byte[] bArr = new byte[length];
            System.arraycopy(paramData, 1, bArr, 0, length);
            List<AttrBean> listCoverParamDataToAttrBeans = coverParamDataToAttrBeans(bArr);
            sysInfoResponse.setFunction(b10);
            sysInfoResponse.setAttrs(listCoverParamDataToAttrBeans);
        }
    }

    public static void parseTargetInfo(BluetoothDevice bluetoothDevice, TargetInfoResponse targetInfoResponse, BasePacket basePacket) {
        String str;
        String str2;
        String str3;
        String str4;
        byte[] paramData = basePacket.getParamData();
        if (paramData != null && paramData.length > 0) {
            int length = paramData.length;
            int i3 = 0;
            while (true) {
                int i10 = i3 + 2;
                if (i10 <= length) {
                    int iByteToInt = CHexConver.byteToInt(paramData[i3]);
                    if (iByteToInt <= 0 || iByteToInt >= a(bluetoothDevice)) {
                        JL_Log.e(f23418a, "parseTargetInfo", RcspUtil.formatString("data length[%d] over MAX_COMMUNICATION_MTU[%d], cast away", Integer.valueOf(iByteToInt), Integer.valueOf(a(bluetoothDevice))));
                        return;
                    }
                    int iByteToInt2 = CHexConver.byteToInt(paramData[i3 + 1]);
                    int i11 = iByteToInt - 1;
                    byte[] bArr = new byte[i11];
                    if (i11 > 0 && i11 + i3 + 2 <= length) {
                        System.arraycopy(paramData, i10, bArr, 0, i11);
                        i10 = iByteToInt + 1 + i3;
                        boolean z10 = true;
                        if (iByteToInt2 == 21) {
                            int iBytesToInt = CHexConver.bytesToInt(bArr);
                            targetInfoResponse.setSupportPackageCrc16((iBytesToInt & 1) == 1).setGetFileByNameWithDev((iBytesToInt & 2) == 2).setContactsTransferBySmallFile((iBytesToInt & 4) == 4);
                        } else if (iByteToInt2 != 31) {
                            switch (iByteToInt2) {
                                case 0:
                                    byte b10 = bArr[0];
                                    targetInfoResponse.setProtocolVersion("V_" + ((b10 >> 4) & 15) + "." + (b10 & 15));
                                    break;
                                case 1:
                                    if (i11 >= 3) {
                                        targetInfoResponse.setQuantity(CHexConver.byteToInt(bArr[0]));
                                        targetInfoResponse.setVolume(bArr[1]);
                                        targetInfoResponse.setMaxVol(bArr[2]);
                                        if (i11 > 3) {
                                            targetInfoResponse.setSupportVolumeSync((bArr[3] & 1) == 1);
                                        }
                                        if (i11 > 4) {
                                            targetInfoResponse.setLowPowerLimit(CHexConver.byteToInt(bArr[4]));
                                        }
                                    }
                                    break;
                                case 2:
                                    if (i11 >= 6) {
                                        byte[] bArr2 = new byte[6];
                                        System.arraycopy(bArr, 0, bArr2, 0, 6);
                                        targetInfoResponse.setEdrAddr(hexDataCovetToAddress(bArr2));
                                        if (i11 >= 8) {
                                            targetInfoResponse.setEdrProfile(bArr[6]).setEdrStatus(bArr[7]);
                                        }
                                    }
                                    break;
                                case 3:
                                    if (i11 > 8) {
                                        targetInfoResponse.setPlatform(bArr[0]);
                                        try {
                                            str4 = new String(bArr, 1, iByteToInt - 2);
                                        } catch (Exception e10) {
                                            e10.printStackTrace();
                                            str4 = null;
                                        }
                                        targetInfoResponse.setLicense(str4);
                                    }
                                    break;
                                case 4:
                                    if (i11 >= 5) {
                                        byte[] bArr3 = new byte[4];
                                        System.arraycopy(bArr, 0, bArr3, 0, 4);
                                        targetInfoResponse.setFunctionMask(CHexConver.bytesToInt(bArr3)).setCurFunction(bArr[4]);
                                        if (i11 > 5) {
                                            byte b11 = bArr[5];
                                            targetInfoResponse.setSupportOfflineShow((b11 & 1) == 1).setSupportUsb((b11 & 2) == 2).setSupportSd0((b11 & 4) == 4).setSupportSd1((b11 & 8) == 8).setHideNetRadio((b11 & 16) == 16);
                                        }
                                    }
                                    break;
                                case 5:
                                    if (i11 >= 2) {
                                        int iBytesToInt2 = CHexConver.bytesToInt(bArr[0], bArr[1]);
                                        targetInfoResponse.setVersionCode(iBytesToInt2).setVersionName(o.h((iBytesToInt2 >> 4) & 15, iBytesToInt2 & 15, ".", d.l((iBytesToInt2 >> 12) & 15, (iBytesToInt2 >> 8) & 15, "V_", ".", ".")));
                                    }
                                    break;
                                case 6:
                                    targetInfoResponse.setSdkType(CHexConver.byteToInt(bArr[0]));
                                    if (!targetInfoResponse.isSupportVolumeSync()) {
                                        if (targetInfoResponse.getSdkType() != 2 && targetInfoResponse.getSdkType() != 4) {
                                            z10 = false;
                                        }
                                        targetInfoResponse.setSupportVolumeSync(z10);
                                    }
                                    break;
                                case 7:
                                    if (i11 != 2) {
                                        String strReplace = new String(bArr).replace("V", "").replace(az.aE, "");
                                        targetInfoResponse.setUbootVersionName(strReplace);
                                        char[] charArray = strReplace.replace(".", "").toCharArray();
                                        if (charArray.length >= 4) {
                                            targetInfoResponse.setUbootVersionCode(CHexConver.bytesToInt(CHexConver.decodeHexChar(charArray[0], charArray[1]), CHexConver.decodeHexChar(charArray[2], charArray[3])));
                                        }
                                    } else {
                                        byte[] booleanArray = CHexConver.getBooleanArray(bArr[0]);
                                        byte[] booleanArray2 = CHexConver.getBooleanArray(bArr[1]);
                                        StringBuilder sb2 = new StringBuilder();
                                        byte[] bArr4 = new byte[8];
                                        System.arraycopy(booleanArray, 0, bArr4, 4, 4);
                                        sb2.append(a(bArr4));
                                        sb2.append(".");
                                        System.arraycopy(booleanArray, 4, bArr4, 4, 4);
                                        sb2.append(a(bArr4));
                                        sb2.append(".");
                                        System.arraycopy(booleanArray2, 0, bArr4, 4, 4);
                                        sb2.append(a(bArr4));
                                        sb2.append(".");
                                        System.arraycopy(booleanArray2, 4, bArr4, 4, 4);
                                        sb2.append(a(bArr4));
                                        targetInfoResponse.setUbootVersionName(sb2.toString());
                                        targetInfoResponse.setUbootVersionCode(CHexConver.bytesToInt(bArr[0], bArr[1]));
                                    }
                                    break;
                                case 8:
                                    targetInfoResponse.setSupportDoubleBackup(CHexConver.byteToInt(bArr[0]) == 1);
                                    if (i11 >= 2) {
                                        targetInfoResponse.setNeedBootLoader(CHexConver.byteToInt(bArr[1]) == 1);
                                        if (i11 >= 3) {
                                            targetInfoResponse.setSingleBackupOtaWay(CHexConver.byteToInt(bArr[2]));
                                        }
                                    }
                                    break;
                                case 9:
                                    targetInfoResponse.setMandatoryUpgradeFlag(CHexConver.byteToInt(bArr[0]));
                                    if (i11 >= 2) {
                                        targetInfoResponse.setRequestOtaFlag(CHexConver.byteToInt(bArr[1]));
                                        if (i11 >= 3) {
                                            targetInfoResponse.setExpandMode(CHexConver.byteToInt(bArr[2]));
                                        }
                                    }
                                    break;
                                case 10:
                                    if (i11 >= 4) {
                                        targetInfoResponse.setVid(BluetoothConstant.JL_VID).setUid(CHexConver.bytesToInt(bArr[0], bArr[1])).setPid(CHexConver.bytesToInt(bArr[2], bArr[3]));
                                        if (i11 >= 6) {
                                            targetInfoResponse.setVid(CHexConver.bytesToInt(bArr[0], bArr[1])).setPid(CHexConver.bytesToInt(bArr[2], bArr[3])).setUid(CHexConver.bytesToInt(bArr[4], bArr[5]));
                                        }
                                    }
                                    break;
                                case 11:
                                    try {
                                        str3 = new String(bArr);
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                        str3 = null;
                                    }
                                    targetInfoResponse.setAuthKey(str3);
                                    break;
                                case 12:
                                    try {
                                        str2 = new String(bArr);
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                        str2 = null;
                                    }
                                    targetInfoResponse.setProjectCode(str2);
                                    break;
                                case 13:
                                    if (i11 >= 2) {
                                        int iBytesToInt3 = CHexConver.bytesToInt(bArr[0], bArr[1]);
                                        if (iBytesToInt3 > 0) {
                                            DeviceStatusManager.getInstance().updateDeviceMaxCommunicationMtu(bluetoothDevice, iBytesToInt3);
                                            DeviceStatusManager.getInstance().updateDeviceMaxReceiveMtu(bluetoothDevice, iBytesToInt3);
                                        }
                                        if (i11 >= 4) {
                                            int iBytesToInt4 = CHexConver.bytesToInt(bArr[2], bArr[3]);
                                            if (iBytesToInt3 > 0) {
                                                DeviceStatusManager.getInstance().updateDeviceMaxReceiveMtu(bluetoothDevice, iBytesToInt3);
                                            }
                                            if (iBytesToInt4 > 0) {
                                                DeviceStatusManager.getInstance().updateDeviceMaxCommunicationMtu(bluetoothDevice, iBytesToInt4);
                                            }
                                        }
                                    }
                                    break;
                                case 14:
                                    targetInfoResponse.setAllowConnectFlag(CHexConver.byteToInt(bArr[0]));
                                    break;
                                default:
                                    switch (iByteToInt2) {
                                        case 16:
                                            try {
                                                targetInfoResponse.setName(new String(bArr));
                                            } catch (Exception e13) {
                                                e13.printStackTrace();
                                            }
                                            break;
                                        case 17:
                                            targetInfoResponse.setBleOnly(bArr[0] == 1);
                                            if (i11 > 6) {
                                                byte[] bArr5 = new byte[6];
                                                System.arraycopy(bArr, 1, bArr5, 0, 6);
                                                targetInfoResponse.setBleAddr(hexDataCovetToAddress(bArr5));
                                            }
                                            if (i11 > 7) {
                                                targetInfoResponse.setBLEToSppWay((bArr[7] & 1) == 1);
                                            }
                                            break;
                                        case 18:
                                            byte b12 = bArr[0];
                                            targetInfoResponse.setEmitterStatus((b12 >> 4) & 15).setEmitterSupport((b12 & 15) == 1);
                                            break;
                                        case 19:
                                            targetInfoResponse.setExpandFunc(bArr);
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            try {
                                str = new String(bArr);
                            } catch (Exception e14) {
                                e14.printStackTrace();
                                str = null;
                            }
                            targetInfoResponse.setCustomVersionMsg(str);
                        }
                    } else {
                        if (i11 != 0) {
                            JL_Log.w(f23418a, "parseTargetInfo", "over limit.");
                            return;
                        }
                        JL_Log.w(f23418a, "parseTargetInfo", "dataBuf is empty.");
                    }
                    i3 = i10;
                }
            }
        }
        JL_Log.w(f23418a, "parseTargetInfo", "end ....... = " + targetInfoResponse);
    }

    public static int setDeviceMaxReceiveMtu(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxReceiveMtu(bluetoothDevice);
    }

    public static int a(byte[] bArr) {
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
