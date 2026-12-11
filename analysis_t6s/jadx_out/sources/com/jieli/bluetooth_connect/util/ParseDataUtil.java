package com.jieli.bluetooth_connect.util;

import android.text.TextUtils;
import com.jieli.bluetooth_connect.bean.BluetoothOption;
import com.jieli.bluetooth_connect.bean.ble.BleScanMessage;
import com.jieli.bt.decryption.HashDecryption;
import com.jieli.jl_rcsp.util.CHexConver;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ParseDataUtil {
    private static final String TAG = "ParseDataUtil";
    private static final char[] mChars = CHexConver.f23459b.toCharArray();

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = mChars;
                sb2.append(cArr[(bArr[i3] & 255) >> 4]);
                sb2.append(cArr[bArr[i3] & 15]);
                if (i3 != bArr.length - 1) {
                    sb2.append(":");
                }
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a3 A[RETURN] */
    public static BleScanMessage isFilterBleDevice(BluetoothOption bluetoothOption, byte[] bArr) {
        char c;
        if (bluetoothOption != null && bArr != null && bArr.length > 0) {
            int length = bArr.length;
            int i3 = 0;
            while (true) {
                int i10 = i3 + 2;
                if (i10 > length) {
                    break;
                }
                int iByteToInt = CHexConverter.byteToInt(bArr[i3]);
                if (iByteToInt == 0) {
                    i3++;
                } else {
                    if (iByteToInt < 1 || iByteToInt >= length - i3) {
                        break;
                    }
                    int i11 = i3 + 1;
                    if (CHexConverter.byteToInt(bArr[i11]) == 255) {
                        if (i11 + iByteToInt <= length) {
                            int i12 = iByteToInt - 1;
                            byte[] bArr2 = new byte[i12];
                            System.arraycopy(bArr, i10, bArr2, 0, i12);
                            if (i12 <= 2) {
                                break;
                            }
                            byte[] bArr3 = new byte[2];
                            System.arraycopy(bArr2, 0, bArr3, 0, 2);
                            int iBytesToInt = CHexConverter.bytesToInt(bArr3[1], bArr3[0]);
                            int i13 = iByteToInt - 3;
                            byte[] bArr4 = new byte[i13];
                            System.arraycopy(bArr2, 2, bArr4, 0, i13);
                            BleScanMessage withOTAFlagFilter = parseWithOTAFlagFilter(bArr2, bluetoothOption.getOtaScanFilterData());
                            if (withOTAFlagFilter == null) {
                                int bleScanStrategy = bluetoothOption.getBleScanStrategy();
                                if (bleScanStrategy != 1) {
                                    if (bleScanStrategy == 2) {
                                        withOTAFlagFilter = parseBleScanMsg(2, bArr4, bArr2);
                                    } else if (bleScanStrategy == 3) {
                                        withOTAFlagFilter = parseBleScanMsg(3, bArr4, bArr2);
                                        c = 3;
                                    }
                                    c = 2;
                                } else {
                                    withOTAFlagFilter = parseBleScanMsg(3, bArr4, bArr2);
                                    if (withOTAFlagFilter == null) {
                                        withOTAFlagFilter = parseBleScanMsg(2, bArr4, bArr2);
                                        c = 2;
                                    } else {
                                        c = 3;
                                    }
                                }
                                if (withOTAFlagFilter == null) {
                                    break;
                                }
                                if (c != 2) {
                                    if (c != 3) {
                                        break;
                                    }
                                    return withOTAFlagFilter;
                                }
                                withOTAFlagFilter.setVid(iBytesToInt);
                                String flagContent = withOTAFlagFilter.getFlagContent();
                                if (TextUtils.isEmpty(flagContent) || !flagContent.equals(bluetoothOption.getScanFilterData())) {
                                    break;
                                }
                                return withOTAFlagFilter;
                            }
                            return withOTAFlagFilter;
                        }
                        JL_Log.e(TAG, "isFilterBleDevice", "totalLen is error.");
                        return null;
                    }
                    i3 += iByteToInt + 1;
                }
            }
        }
        return null;
    }

    private static BleScanMessage parseBleScanMsg(int i3, byte[] bArr, byte[] bArr2) {
        if (i3 == 2) {
            return parseWithFlagFilter(bArr);
        }
        if (i3 != 3) {
            return null;
        }
        return parseWithHashFilter(bArr2);
    }

    public static BleScanMessage parseOTAFlagFilterWithBroad(byte[] bArr, String str) {
        BleScanMessage withOTAFlagFilter = null;
        if (bArr != null && bArr.length > 2) {
            int i3 = 0;
            while (true) {
                int i10 = i3 + 2;
                if (i10 <= bArr.length) {
                    int iByteToInt = CHexConverter.byteToInt(bArr[i3]);
                    if (iByteToInt != 0) {
                        if (iByteToInt < 1) {
                            break;
                        }
                        int i11 = i3 + 1;
                        if (i11 + iByteToInt >= bArr.length) {
                            break;
                        }
                        if (CHexConverter.byteToInt(bArr[i11]) == 255) {
                            int i12 = iByteToInt - 1;
                            byte[] bArr2 = new byte[i12];
                            System.arraycopy(bArr, i10, bArr2, 0, i12);
                            withOTAFlagFilter = parseWithOTAFlagFilter(bArr2, str);
                            if (withOTAFlagFilter != null) {
                                return withOTAFlagFilter;
                            }
                        }
                        i3 += iByteToInt + 1;
                    } else {
                        i3++;
                    }
                } else {
                    break;
                }
            }
        }
        return withOTAFlagFilter;
    }

    private static BleScanMessage parseTwsADV(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bArr == null || bleScanMessage == null) {
            return null;
        }
        int deviceType = bleScanMessage.getDeviceType();
        if (deviceType != 0) {
            if (deviceType == 1) {
                return parseWithChargingBin(bArr, bleScanMessage);
            }
            if (deviceType != 2) {
                if (deviceType == 3) {
                    return parseWithTwsVer2(bArr, bleScanMessage);
                }
                if (deviceType != 4) {
                    if (deviceType != 5) {
                        return null;
                    }
                    return parseWithWatch(bArr, bleScanMessage);
                }
            }
        }
        return parseWithTwsVer1(bArr, bleScanMessage);
    }

    private static BleScanMessage parseWithChargingBin(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bleScanMessage == null || bleScanMessage.getVersion() > 1 || (bleScanMessage.getVersion() == 0 && bArr.length != 29)) {
            return null;
        }
        if (bArr.length < 16) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte[] bArr2 = new byte[6];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        byte b10 = byteBuffer.get();
        int i3 = (b10 >> 7) & 1;
        int i10 = (b10 >> 6) & 1;
        int i11 = b10 & 15;
        byte b11 = byteBuffer.get();
        int i12 = (b11 >> 7) & 1;
        int i13 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b12 = byteBuffer.get();
        int i14 = (b12 >> 7) & 1;
        int i15 = b12 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b13 = byteBuffer.get();
        int i16 = (b13 >> 7) & 1;
        int i17 = b13 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        int iByteToInt = CHexConverter.byteToInt(byteBuffer.get());
        if (bleScanMessage.getVersion() != 0) {
            byteBuffer.rewind();
            bleScanMessage.setEdrAddr(strHexDataCovetToAddress).setSeq(iByteToInt).setTwsFlag(i3).setChargingBinStatus(i10).setAction(i11).setEdrStatus(i11).setLeftCharging(i12 == 1).setLeftDeviceQuantity(i13).setRightCharging(i14 == 1).setRightDeviceQuantity(i15).setDeviceCharging(i16 == 1).setChargingBinQuantity(i17);
            return bleScanMessage;
        }
        int i18 = (byteBuffer.get() >> 7) & 1;
        byte[] bArr3 = new byte[8];
        byteBuffer.get(new byte[2]).get(bArr3).rewind();
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr, 0, bArr4, 0, 16);
        byte[] bArr5 = new byte[16];
        HashDecryption.decrypt(bArr4, 16, new byte[]{b10, b11, b12, b13}, 4, bArr5);
        byte[] bArr6 = new byte[8];
        int i19 = 0;
        while (i19 < 8) {
            int i20 = i19 + 1;
            bArr6[i19] = bArr5[i19 + i20];
            i19 = i20;
        }
        if (!Arrays.equals(bArr3, bArr6)) {
            return null;
        }
        bleScanMessage.setEdrAddr(strHexDataCovetToAddress).setSeq(iByteToInt).setTwsFlag(i3).setChargingBinStatus(i10).setAction(i11).setEdrStatus(i11).setLeftCharging(i12 == 1).setLeftDeviceQuantity(i13).setRightCharging(i14 == 1).setRightDeviceQuantity(i15).setDeviceCharging(i16 == 1).setChargingBinQuantity(i17).setChargingBinMode(i18).setHash(bArr3);
        return bleScanMessage;
    }

    private static BleScanMessage parseWithFlagFilter(byte[] bArr) {
        int iByteToInt;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        int length = bArr.length;
        BleScanMessage bleScanMessage = null;
        int i3 = 0;
        while (true) {
            int i10 = i3 + 2;
            if (i10 > length || (iByteToInt = CHexConverter.byteToInt(bArr[i3])) <= 0) {
                break;
            }
            int iByteToInt2 = CHexConverter.byteToInt(bArr[i3 + 1]);
            int i11 = iByteToInt - 1;
            byte[] bArr2 = new byte[i11];
            if (i11 <= 0 || i11 + i3 + 2 > length) {
                return null;
            }
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            i3 += iByteToInt + 1;
            if (bleScanMessage == null) {
                bleScanMessage = new BleScanMessage();
            }
            if (iByteToInt2 != 0) {
                if (iByteToInt2 != 1) {
                    if (iByteToInt2 == 2) {
                        bleScanMessage.setPhoneVirtualAddress(bArr2);
                    } else if (iByteToInt2 != 3) {
                        if (iByteToInt2 == 4 && i11 >= 6) {
                            byte[] bArr3 = new byte[6];
                            System.arraycopy(bArr2, 0, bArr3, 0, 6);
                            bleScanMessage.setEdrAddr(hexDataCovetToAddress(bArr3));
                            if (i11 >= 7) {
                                bleScanMessage.setEdrStatus(CHexConverter.byteToInt(bArr2[6]));
                                if (i11 >= 8) {
                                    byte b10 = bArr2[7];
                                    int i12 = (b10 >> 7) & 1;
                                    int i13 = b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                                    bleScanMessage.setLeftCharging(i12 == 1);
                                    bleScanMessage.setLeftDeviceQuantity(i13);
                                }
                            }
                        }
                    } else if (i11 >= 3) {
                        bleScanMessage.setPid(CHexConverter.bytesToInt(bArr2[1], bArr2[0]));
                        bleScanMessage.setShowDialog(CHexConverter.byteToInt(bArr2[2]) == 1);
                    }
                } else if (i11 == 1) {
                    bleScanMessage.setPairedFlag(CHexConverter.byteToInt(bArr2[0]));
                }
            } else {
                bleScanMessage.setFlagContent(new String(bArr2));
            }
        }
        return bleScanMessage;
    }

    private static BleScanMessage parseWithHashFilter(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            return null;
        }
        byte[] bArr2 = new byte[2];
        ByteBuffer byteBuffer = ByteBuffer.wrap(bArr).get(bArr2);
        int iBytesToInt = CHexConverter.bytesToInt(bArr2[1], bArr2[0]);
        ByteBuffer byteBuffer2 = byteBuffer.get(bArr2);
        int iBytesToInt2 = CHexConverter.bytesToInt(bArr2[1], bArr2[0]);
        ByteBuffer byteBuffer3 = byteBuffer2.get(bArr2);
        int iBytesToInt3 = CHexConverter.bytesToInt(bArr2[1], bArr2[0]);
        byte b10 = byteBuffer3.get();
        BleScanMessage showDialog = new BleScanMessage().setVid(iBytesToInt).setUid(iBytesToInt2).setPid(iBytesToInt3).setDeviceType((b10 >> 4) & 255).setVersion(b10 & 15).setShowDialog(true);
        if (bArr.length > 7) {
            return parseTwsADV(bArr, showDialog);
        }
        return null;
    }

    public static BleScanMessage parseWithOTAFlagFilter(byte[] bArr, String str) {
        if (bArr == null || str == null || str.length() == 0 || bArr.length <= str.getBytes().length + 2) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        short s10 = byteBufferWrap.getShort();
        byte[] bArr2 = new byte[str.getBytes().length];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        if (!Arrays.equals(reverseBuf(bArr2), str.getBytes())) {
            return null;
        }
        int iByteToInt = CHexConverter.byteToInt(byteBuffer.get());
        JL_Log.d(TAG, "parseWithOTAFlagFilter", "version :" + iByteToInt);
        if (iByteToInt == 0) {
            byte[] bArr3 = new byte[6];
            ByteBuffer byteBuffer2 = byteBuffer.get(bArr3);
            String strHexDataCovetToAddress = hexDataCovetToAddress(reverseBuf(bArr3));
            byte[] bArr4 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr4);
            return new BleScanMessage().setOTA(true).setVid(s10).setOtaADVVersion(iByteToInt).setOtaBleAddress(strHexDataCovetToAddress).setOtaADVReserve(bArr4);
        }
        if (iByteToInt != 1) {
            JL_Log.i(TAG, "parseWithOTAFlagFilter", "Not support version : " + iByteToInt);
            return null;
        }
        byte[] bArr5 = new byte[6];
        ByteBuffer byteBuffer3 = byteBuffer.get(bArr5);
        String strHexDataCovetToAddress2 = hexDataCovetToAddress(reverseBuf(bArr5));
        short s11 = byteBuffer3.getShort();
        short s12 = byteBuffer3.getShort();
        byte b10 = byteBuffer3.get();
        int iByteToInt2 = CHexConverter.byteToInt(byteBuffer3.get());
        byte[] bArr6 = new byte[byteBuffer3.remaining()];
        byteBuffer3.get(bArr6);
        return new BleScanMessage().setOTA(true).setOtaADVVersion(iByteToInt).setOtaBleAddress(strHexDataCovetToAddress2).setVid(s10).setUid(s11).setPid(s12).setDeviceType((b10 >> 4) & 255).setVersion(b10 & 15).setLeftDeviceQuantity(iByteToInt2).setOtaADVReserve(bArr6);
    }

    private static BleScanMessage parseWithTwsVer1(byte[] bArr, BleScanMessage bleScanMessage) {
        int i3;
        if (bArr.length != 29) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte[] bArr2 = new byte[6];
        ByteBuffer byteBuffer = byteBufferWrap.get(bArr2);
        String strHexDataCovetToAddress = hexDataCovetToAddress(bArr2);
        byte b10 = byteBuffer.get();
        int iByteToInt = CHexConverter.byteToInt(b10);
        byte b11 = byteBuffer.get();
        int i10 = (b11 >> 7) & 1;
        int i11 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b12 = byteBuffer.get();
        int i12 = (b12 >> 7) & 1;
        int i13 = b12 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b13 = byteBuffer.get();
        int i14 = (b13 >> 7) & 1;
        int i15 = b13 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        int iByteToInt2 = CHexConverter.byteToInt(byteBuffer.get());
        byte b14 = (bleScanMessage.getVersion() == 1 || bleScanMessage.getVersion() == 2) ? byteBuffer.get() : (byte) 0;
        if (bleScanMessage.getVersion() != 1) {
            i3 = bleScanMessage.getVersion() == 2 ? 2 : 3;
        } else {
            i3 = 2;
        }
        byte[] bArr3 = new byte[8];
        byteBuffer.get(new byte[i3]).get(bArr3).rewind();
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr, 0, bArr4, 0, 16);
        byte[] bArr5 = {b10, b11, b12, b13};
        byte b15 = b14;
        byte[] bArr6 = new byte[16];
        HashDecryption.decrypt(bArr4, 16, bArr5, 4, bArr6);
        byte[] bArr7 = new byte[8];
        int i16 = 0;
        while (i16 < 8) {
            int i17 = i16 + 1;
            bArr7[i16] = bArr6[i16 + i17];
            i16 = i17;
        }
        if (!Arrays.equals(bArr3, bArr7)) {
            return null;
        }
        bleScanMessage.setEdrAddr(strHexDataCovetToAddress).setSeq(iByteToInt2).setAction(iByteToInt).setEdrStatus(iByteToInt).setLeftCharging(i10 == 1).setLeftDeviceQuantity(i11).setRightCharging(i12 == 1).setRightDeviceQuantity(i13).setDeviceCharging(i14 == 1).setChargingBinQuantity(i15).setHash(bArr3);
        if (bleScanMessage.getVersion() == 1) {
            bleScanMessage.setEnableConnect(CHexConverter.checkBitValue(b15, 0)).setSupportChargingCase(CHexConverter.checkBitValue(b15, 1));
            return bleScanMessage;
        }
        if (bleScanMessage.getVersion() == 2) {
            bleScanMessage.setConnectWay(CHexConverter.checkBitValue(b15, 0) ? 1 : 0).setSupportChargingCase(CHexConverter.checkBitValue(b15, 1));
        }
        return bleScanMessage;
    }

    private static BleScanMessage parseWithTwsVer2(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bArr.length < 10) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get(new byte[7]);
        byte b10 = byteBufferWrap.get();
        int i3 = (b10 >> 7) & 1;
        int i10 = b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b11 = byteBufferWrap.get();
        int i11 = (b11 >> 7) & 1;
        int i12 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
        byte b12 = byteBufferWrap.get();
        bleScanMessage.setTwsFlag((b12 >> 7) & 1).setMainDevFlag((b12 >> 6) & 1).setEnableConnect(((b12 >> 5) & 1) == 1).setAction(b12 & 15).setLeftCharging(i3 == 1).setLeftDeviceQuantity(i10).setRightCharging(i11 == 1).setRightDeviceQuantity(i12);
        return bleScanMessage;
    }

    private static BleScanMessage parseWithWatch(byte[] bArr, BleScanMessage bleScanMessage) {
        if (bArr.length < 14) {
            return null;
        }
        byte[] bArr2 = new byte[6];
        System.arraycopy(bArr, 7, bArr2, 0, 6);
        bleScanMessage.setEdrAddr(hexDataCovetToAddress(bArr2));
        int i3 = bArr[13];
        bleScanMessage.setConnectWay((i3 >> 7) & 1);
        bleScanMessage.setAction(i3 & 15);
        return bleScanMessage;
    }

    private static byte[] reverseBuf(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr2[i3] = bArr[(bArr.length - i3) - 1];
        }
        return bArr2;
    }
}
