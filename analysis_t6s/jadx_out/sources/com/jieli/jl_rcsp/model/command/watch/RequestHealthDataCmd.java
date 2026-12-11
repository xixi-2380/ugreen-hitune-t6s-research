package com.jieli.jl_rcsp.model.command.watch;

import com.jieli.jl_rcsp.exception.ParseDataException;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class RequestHealthDataCmd extends CommandBase<Param, Response> {
    public RequestHealthDataCmd(Param param) {
        this(2, param);
    }

    public RequestHealthDataCmd(int i3, Param param) {
        super(160, "RequestHealthDataCmd", i3);
        setParam(param);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter implements IDataOp {
        public int mask;
        public byte[] subMask;
        public byte version;

        public Param(byte[] bArr) throws ParseDataException {
            int i3 = parse(bArr);
            if (i3 < 0) {
                throw new ParseDataException(1, B.b(i3, "Failure to parse data. size = "), bArr);
            }
        }

        private void checkMaskAndSubMaskRelation(int i3, byte[] bArr) {
            int i10 = 0;
            for (int i11 = 0; i11 < 32; i11++) {
                if (CHexConver.getBitByPosition(i3, i11) == 1) {
                    i10++;
                }
            }
            if (i10 == 0) {
                throw new IllegalArgumentException("mask must not be 0x00");
            }
            if (bArr.length != i10) {
                throw new IllegalArgumentException("mask set count not equal to subMask length");
            }
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            this.subMask = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            if (bArr.length < 5) {
                return -1;
            }
            this.mask = CHexConver.bytesToInt(bArr, 0, 4);
            this.version = bArr[4];
            if (5 >= bArr.length) {
                return 5;
            }
            int length = bArr.length - 5;
            byte[] bArr2 = new byte[length];
            this.subMask = bArr2;
            System.arraycopy(bArr, 5, bArr2, 0, length);
            return this.subMask.length + 5;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            byte[] bArr = new byte[this.subMask.length + 5];
            byte[] bArrIntToBigBytes = CHexConver.intToBigBytes(this.mask);
            System.arraycopy(bArrIntToBigBytes, 0, bArr, 0, bArrIntToBigBytes.length);
            bArr[4] = this.version;
            byte[] bArr2 = this.subMask;
            System.arraycopy(bArr2, 0, bArr, 5, bArr2.length);
            return bArr;
        }

        public Param(int i3, byte b10, byte... bArr) {
            checkMaskAndSubMaskRelation(i3, bArr);
            this.mask = i3;
            this.version = b10;
            this.subMask = bArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Response extends CommonResponse implements IDataOp {
        public byte[] data;
        public byte flag;
        public byte ret;

        public Response(byte[] bArr) throws ParseDataException {
            int i3 = parse(bArr);
            if (i3 < 0) {
                throw new ParseDataException(1, B.b(i3, "Failed to parse data. size = "), this.data);
            }
            setRawData(bArr);
        }

        public byte[] getData() {
            return this.data;
        }

        public byte getFlag() {
            return this.flag;
        }

        public byte getRet() {
            return this.ret;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            this.data = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            if (bArr.length < 2) {
                return -1;
            }
            this.ret = bArr[0];
            this.flag = bArr[1];
            if (2 >= bArr.length) {
                return 2;
            }
            int length = bArr.length - 2;
            byte[] bArr2 = new byte[length];
            this.data = bArr2;
            System.arraycopy(bArr, 2, bArr2, 0, length);
            return this.data.length + 2;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.ret);
            byteArrayOutputStream.write(this.flag);
            byte[] bArr = this.data;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        public Response(byte b10, byte b11, byte[] bArr) {
            this.ret = b10;
            this.flag = b11;
            this.data = bArr;
        }
    }
}
