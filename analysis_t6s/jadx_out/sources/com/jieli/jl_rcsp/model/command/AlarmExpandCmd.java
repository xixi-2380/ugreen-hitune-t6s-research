package com.jieli.jl_rcsp.model.command;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import com.realsil.sdk.bbpro.params.Mmi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AlarmExpandCmd extends CommandWithParamAndResponse<Param, Response> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class BellArg {
        public final byte[] data;

        public BellArg(byte[] bArr) {
            this.data = bArr;
        }

        private static byte enable(boolean z10, byte b10) {
            return (byte) (z10 ? b10 | 128 : b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT);
        }

        public byte getAlarmBellTime() {
            return (byte) (this.data[4] & 31);
        }

        public byte getCount() {
            return (byte) (this.data[2] & 15);
        }

        public byte[] getData() {
            return this.data;
        }

        public byte getIndex() {
            return this.data[1];
        }

        public byte getInterval() {
            return (byte) (this.data[3] & 31);
        }

        public boolean isCanSetAlarmBellTime() {
            return (this.data[4] & 128) == 128;
        }

        public boolean isCanSetCount() {
            return (this.data[2] & 128) == 128;
        }

        public boolean isCanSetInterval() {
            return (this.data[3] & 128) == 128;
        }

        public BellArg setAlarmBellTime(byte b10) {
            byte[] bArr = this.data;
            bArr[4] = (byte) (b10 | (bArr[4] & 224));
            return this;
        }

        public BellArg setCanSetAlarmTime(boolean z10) {
            byte[] bArr = this.data;
            bArr[4] = enable(z10, bArr[4]);
            return this;
        }

        public BellArg setCanSetCount(boolean z10) {
            byte[] bArr = this.data;
            bArr[2] = enable(z10, bArr[2]);
            return this;
        }

        public BellArg setCanSetInterval(boolean z10) {
            byte[] bArr = this.data;
            bArr[3] = enable(z10, bArr[3]);
            return this;
        }

        public BellArg setCount(byte b10) {
            byte[] bArr = this.data;
            bArr[2] = (byte) (b10 | (bArr[2] & Mmi.AU_MMI_START_ROLESWAP));
            return this;
        }

        public BellArg setInterval(byte b10) {
            byte[] bArr = this.data;
            bArr[3] = (byte) (b10 | (bArr[3] & 224));
            return this;
        }

        public String toString() {
            return "BellArgs{data=" + CHexConver.byte2HexStr(this.data) + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter {
        private final byte[] data;
        private final byte op;

        public Param(byte b10, byte[] bArr) {
            this.op = b10;
            this.data = bArr;
        }

        public byte[] getData() {
            return this.data;
        }

        public byte getOp() {
            return this.op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            byte[] bArr = this.data;
            int length = bArr == null ? 0 : bArr.length;
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = this.op;
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, 1, length);
            }
            return bArr2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadRtcBellArgsParams extends Param {
        private final byte mask;

        public ReadRtcBellArgsParams(byte b10) {
            super((byte) 0, new byte[]{b10});
            this.mask = b10;
        }

        public byte getMask() {
            return this.mask;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadRtcBellArgsResponse extends Response {
        private final List<BellArg> bellArgs;

        public ReadRtcBellArgsResponse(byte b10, byte[] bArr) {
            super(b10);
            this.bellArgs = fromBytes(bArr);
        }

        public static List<BellArg> fromBytes(byte[] bArr) {
            int i3;
            int i10;
            ArrayList arrayList = new ArrayList();
            if (bArr != null && bArr.length >= 1) {
                int i11 = 0;
                while (i11 < bArr.length && (i10 = (i3 = bArr[i11] + 1) + i11) <= bArr.length && i3 > 1) {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, i11, bArr2, 0, i3);
                    arrayList.add(new BellArg(bArr2));
                    i11 = i10;
                }
            }
            return arrayList;
        }

        public List<BellArg> getBellArg() {
            return this.bellArgs;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            List<BellArg> list = this.bellArgs;
            if (list != null) {
                Iterator<BellArg> it = list.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().toString());
                    sb2.append("\t");
                }
            }
            return "ReadRtcBellArgsResponse{bellArgs=" + ((Object) sb2) + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Response extends CommonResponse {
        private final byte op;

        public Response(byte b10) {
            this.op = b10;
        }

        public byte getOp() {
            return this.op;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SetRtcBellArgsParams extends Param {
        private final BellArg bellArg;

        public SetRtcBellArgsParams(BellArg bellArg) {
            super((byte) 1, bellArg.data);
            this.bellArg = bellArg;
        }

        public BellArg getBellArg() {
            return this.bellArg;
        }
    }

    public AlarmExpandCmd(Param param) {
        super(37, "AlarmExpandCmd", param);
    }
}
