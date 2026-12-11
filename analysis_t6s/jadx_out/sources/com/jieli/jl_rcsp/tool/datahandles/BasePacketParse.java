package com.jieli.jl_rcsp.tool.datahandles;

import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class BasePacketParse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23387a = "BasePacketParse";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteArrayOutputStream f23388b = new ByteArrayOutputStream();
    public final byte[] c = {-2, -36, -70};

    public final byte[] a(byte[] bArr) {
        int length = bArr.length;
        byte[] byteArray = this.f23388b.toByteArray();
        int length2 = byteArray.length;
        if (length2 <= 0) {
            return (byte[]) bArr.clone();
        }
        byte[] bArr2 = new byte[length2 + length];
        System.arraycopy(byteArray, 0, bArr2, 0, length2);
        System.arraycopy(bArr, 0, bArr2, length2, length);
        this.f23388b.reset();
        return bArr2;
    }

    public final BasePacket b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i3 = 4;
        if (bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(bArr[0]);
        int iByteToInt = CHexConver.byteToInt(bArr[1]);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 2, 2);
        BasePacket basePacket = new BasePacket();
        int iByteToInt2 = CHexConver.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = CHexConver.byteToInt(booleanArrayBig[6]);
        basePacket.setType(iByteToInt2);
        basePacket.setHasResponse(iByteToInt3);
        basePacket.setOpCode(iByteToInt);
        basePacket.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                basePacket.setStatus(CHexConver.byteToInt(bArr[4]));
                i3 = 5;
            }
            basePacket.setOpCodeSn(CHexConver.byteToInt(bArr[i3]));
            int i10 = i3 + 1;
            if (iByteToInt == 1) {
                basePacket.setXmOpCode(CHexConver.byteToInt(bArr[i10]));
                i10 = i3 + 2;
            }
            int i11 = iBytesToInt - (i10 - 4);
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            basePacket.setParamData(bArr2);
            JL_Log.d(this.f23387a, "parsePacketData", RcspUtil.formatString("packet type : %d, opCode : %d(0x%X), sn :%d", Integer.valueOf(basePacket.getType()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCodeSn())));
        }
        return basePacket;
    }

    public ArrayList<BasePacket> findPacketData(int i3, byte[] bArr) {
        if (i3 == 0 || bArr == null || bArr.length == 0) {
            return null;
        }
        ArrayList<BasePacket> arrayList = new ArrayList<>();
        byte[] bArrA = a(bArr);
        int length = bArrA.length;
        JL_Log.d(this.f23387a, "findPacketData", "protocol mtu : " + i3);
        int iA = 0;
        while (iA < length) {
            int iA2 = a(bArrA, iA, i3);
            if (iA2 < this.c.length) {
                JL_Log.i(this.f23387a, "findPacketData", "No header data found.");
                return arrayList;
            }
            int iBytesToInt = CHexConver.bytesToInt(bArrA, iA2 + 2, 2);
            JL_Log.d(this.f23387a, "findPacketData", d1.k(iA2, iBytesToInt, "prefixIndex = ", ", paramLen = "));
            int i10 = iBytesToInt + 4;
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArrA, iA2, bArr2, 0, i10);
            BasePacket basePacketB = b(bArr2);
            if (basePacketB != null) {
                arrayList.add(basePacketB);
            }
            iA = D0.c.a(iA2, 4, iBytesToInt, 1);
        }
        return arrayList;
    }

    public void release() {
        this.f23388b.reset();
    }

    public final int a(byte[] bArr, int i3, int i10) {
        int length = bArr.length;
        while (i3 < length) {
            if (bArr[i3] == -2) {
                int i11 = length - i3;
                byte[] bArr2 = this.c;
                if (i11 < bArr2.length) {
                    b(bArr, i3, i11);
                    return -1;
                }
                int length2 = bArr2.length;
                byte[] bArr3 = new byte[length2];
                System.arraycopy(bArr, i3, bArr3, 0, length2);
                if (Arrays.equals(bArr3, this.c)) {
                    byte[] bArr4 = this.c;
                    if (i11 <= bArr4.length + 4) {
                        b(bArr, i3, i11);
                        return -1;
                    }
                    int length3 = bArr4.length + i3;
                    byte[] bArr5 = new byte[2];
                    System.arraycopy(bArr, length3 + 2, bArr5, 0, 2);
                    int iBytesToInt = CHexConver.bytesToInt(bArr5[0], bArr5[1]);
                    if (iBytesToInt > i10 - 8) {
                        JL_Log.w(this.f23387a, "findValidRcspHeadIndex", RcspUtil.formatString("data length[%d] over MAX_RECEIVE_MTU[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(i10)));
                    } else {
                        if (i11 <= this.c.length + 4 + iBytesToInt) {
                            b(bArr, i3, i11);
                            return -1;
                        }
                        if (bArr[length3 + 4 + iBytesToInt] == -17) {
                            return length3;
                        }
                    }
                    i3 = length3 - 1;
                } else {
                    continue;
                }
            }
            i3++;
        }
        return -1;
    }

    public final void b(byte[] bArr, int i3, int i10) {
        int i11;
        if (bArr == null || bArr.length <= 0 || i3 < 0 || i10 <= 0 || (i11 = i10 + i3) > bArr.length) {
            return;
        }
        try {
            this.f23388b.write(Arrays.copyOfRange(bArr, i3, i11));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
