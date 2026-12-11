package com.jieli.jl_rcsp.util;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Build;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mapapi.UIMsg;
import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.device.AttrBean;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RcspUtil {
    public static byte[] addressCovertToByteArray(String str) {
        if (!TextUtils.isEmpty(str) && str.contains(":")) {
            String strReplace = str.replace(":", "");
            int length = strReplace.length() / 2;
            byte[] bArr = new byte[length];
            if (length == 6) {
                for (int i3 = 0; i3 < length; i3++) {
                    int i10 = i3 * 2;
                    int i11 = i10 + 2;
                    if (i11 <= strReplace.length()) {
                        try {
                            bArr[i3] = (byte) Integer.valueOf(strReplace.substring(i10, i11), 16).intValue();
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            return null;
                        }
                    }
                }
                return bArr;
            }
        }
        return null;
    }

    public static byte[] attrs2Bytes(List<AttrBean> list) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(list.size() * 128);
        for (AttrBean attrBean : list) {
            byteBufferAllocate.put((byte) (attrBean.getAttrData().length + 1)).put(attrBean.getType()).put(attrBean.getAttrData());
        }
        byte[] bArr = new byte[byteBufferAllocate.position()];
        byteBufferAllocate.flip();
        byteBufferAllocate.get(bArr);
        return bArr;
    }

    public static int changeConnectStatus(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? 0 : 1;
        }
        return 3;
    }

    public static boolean checkMaskHasBit(int i3, byte b10) {
        if (b10 > 32) {
            return false;
        }
        byte bIntToByte = CHexConver.intToByte((int) Math.pow(2.0d, CHexConver.byteToInt(b10)));
        return (i3 & bIntToByte) == bIntToByte;
    }

    public static boolean deviceEquals(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        return (bluetoothDevice == null || bluetoothDevice2 == null || !bluetoothDevice.getAddress().equals(bluetoothDevice2.getAddress())) ? false : true;
    }

    public static int formatBleMtu(int i3) {
        if (i3 < 20) {
            i3 = 20;
        }
        if (i3 > 509) {
            return 509;
        }
        return i3;
    }

    public static String formatString(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static byte[] getData(String str, int i3) {
        if (str == null || i3 <= 0) {
            return null;
        }
        return getData(str.getBytes(), i3);
    }

    public static BluetoothDevice getRemoteDevice(String str) {
        BluetoothAdapter defaultAdapter;
        if (!BluetoothAdapter.checkBluetoothAddress(str) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return null;
        }
        try {
            return defaultAdapter.getRemoteDevice(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static long intToTime(int i3) {
        int i10 = ((i3 >> 26) & 63) + UIMsg.m_AppUI.V_WM_PERMCHECK;
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, i10);
        calendar.set(2, ((i3 >> 22) & 15) - 1);
        calendar.set(5, (i3 >> 17) & 31);
        calendar.set(11, (i3 >> 12) & 31);
        calendar.set(12, (i3 >> 6) & 63);
        calendar.set(13, i3 & 63);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static byte[] packLTVPacket(int i3, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i10 = length + 1;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = CHexConver.intToByte(i10);
        bArr2[1] = CHexConver.intToByte(i3);
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        return bArr2;
    }

    public static byte[] packLTVPacket2(int i3, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i10 = length + 1;
        byte[] bArr2 = new byte[length + 3];
        byte[] bArrInt2byte2 = CHexConver.int2byte2(i10);
        System.arraycopy(bArrInt2byte2, 0, bArr2, 0, bArrInt2byte2.length);
        bArr2[2] = CHexConver.intToByte(i3);
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        return bArr2;
    }

    public static List<LtvBean> parseLTVData(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 < bArr.length) {
            int i10 = bArr[i3];
            int i11 = i3 + 1;
            if (i11 + i10 > bArr.length) {
                break;
            }
            int iByteToInt = CHexConver.byteToInt(bArr[i11]);
            int i12 = i3 + 2;
            int i13 = i10 - 1;
            byte[] bArr2 = new byte[i13];
            System.arraycopy(bArr, i12, bArr2, 0, i13);
            i3 = i12 + i13;
            arrayList.add(new LtvBean(i10, iByteToInt, bArr2));
        }
        return arrayList;
    }

    @SuppressLint({"MissingPermission"})
    public static String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            return Build.VERSION.SDK_INT > 30 ? bluetoothDevice.toString() : formatString("device:{ name : %s,type : %d, address : %s }", bluetoothDevice.getName(), Integer.valueOf(bluetoothDevice.getType()), bluetoothDevice.getAddress());
        }
        return TmpConstant.GROUP_ROLE_UNKNOWN;
    }

    public static int time2Int(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i3 = calendar.get(1) - 2010;
        int i10 = calendar.get(2) + 1;
        return (calendar.get(5) << 17) | (i3 << 26) | (i10 << 22) | (calendar.get(11) << 12) | (calendar.get(12) << 6) | calendar.get(13);
    }

    public static byte[] getData(byte[] bArr, int i3) {
        if (bArr == null || i3 <= 0) {
            return null;
        }
        if (bArr.length <= i3) {
            return bArr;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, 0, bArr2, 0, i3);
        return bArr2;
    }
}
