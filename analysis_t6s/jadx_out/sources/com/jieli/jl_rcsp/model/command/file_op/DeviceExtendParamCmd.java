package com.jieli.jl_rcsp.model.command.file_op;

import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class DeviceExtendParamCmd extends CommandWithParamAndResponse<Param, Response> {
    public static final byte OP_DELETE_FILE = 1;
    public static final byte OP_FILE_TRANSFER = 0;
    public static final byte OP_READ_FILE = 2;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeleteFileParam extends DevParam {
        public DeleteFileParam(byte[] bArr) {
            super(bArr);
        }

        public DeleteFileParam(int i3) {
            super((byte) 1, i3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DevParam extends Param {
        private int dev;

        public DevParam(byte[] bArr) {
            super(bArr);
        }

        public int getDev() {
            return this.dev;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i3;
            int i10 = super.parse(bArr);
            if (i10 == 0 || (i3 = i10 + 4) > bArr.length) {
                return i10;
            }
            this.dev = CHexConver.bytesToInt(bArr, i10, 4);
            return i3;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.dev));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            StringBuilder sb2 = new StringBuilder("DevParam{op=");
            sb2.append((int) getOp());
            sb2.append(", dev=");
            return o.p(sb2, this.dev, "} ");
        }

        public DevParam(byte b10, int i3) {
            super(b10);
            this.dev = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FileTransferParam extends DevParam {
        private boolean hasCrc16;

        public FileTransferParam(byte[] bArr) {
            super(bArr);
        }

        public boolean isHasCrc16() {
            return this.hasCrc16;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i3;
            int i10 = super.parse(bArr);
            if (i10 == 0 || (i3 = i10 + 1) > bArr.length) {
                return i10;
            }
            this.hasCrc16 = CHexConver.byteToInt(bArr[i10]) == 1;
            return i3;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(this.hasCrc16 ? 1 : 0);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "FileTransferParam{hasCrc16=" + this.hasCrc16 + ", dev=" + getDev() + ", op=" + ((int) getOp()) + "} ";
        }

        public FileTransferParam(int i3, boolean z10) {
            super((byte) 0, i3);
            this.hasCrc16 = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FileTransferResponse extends Response {
        public boolean hasCrc16;

        public FileTransferResponse(byte[] bArr) {
            super(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i3;
            int i10 = super.parse(bArr);
            if (i10 == 0 || (i3 = i10 + 1) > bArr.length) {
                return i10;
            }
            this.hasCrc16 = CHexConver.byteToInt(bArr[i10]) == 1;
            return i3;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.DeviceExtendParamCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(this.hasCrc16 ? 1 : 0);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return AbstractC1141j.q(new StringBuilder("FileTransferResponse{hasCrc16="), this.hasCrc16, "} ");
        }

        public FileTransferResponse(boolean z10) {
            super((byte) 0);
            this.hasCrc16 = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadFileParam extends DevParam {
        public ReadFileParam(byte[] bArr) {
            super(bArr);
        }

        public ReadFileParam(int i3) {
            super((byte) 2, i3);
        }
    }

    public DeviceExtendParamCmd(Param param) {
        super(39, "DeviceExtendParamCmd", param);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter implements IDataOp {
        private byte op;

        public Param(byte[] bArr) {
            parse(bArr);
        }

        public byte getOp() {
            return this.op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public int parse(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.op = bArr[0];
            return 1;
        }

        public byte[] toData() {
            return new byte[]{this.op};
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return o.p(new StringBuilder("Param{op="), this.op, "} ");
        }

        public Param(byte b10) {
            this.op = b10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Response extends CommonResponse implements IDataOp {
        private byte op;

        public Response(byte[] bArr) {
            parse(bArr);
        }

        public byte getOp() {
            return this.op;
        }

        public int parse(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.op = bArr[0];
            return 1;
        }

        public byte[] toData() {
            return new byte[]{this.op};
        }

        public Response(byte b10) {
            this.op = b10;
        }
    }
}
