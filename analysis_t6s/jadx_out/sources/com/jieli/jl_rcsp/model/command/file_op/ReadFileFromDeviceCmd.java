package com.jieli.jl_rcsp.model.command.file_op;

import D0.c;
import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadFileFromDeviceCmd extends CommandWithParamAndResponse<Param, Response> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CancelParam extends Param {
        public byte reason;

        public CancelParam(byte b10) {
            super((byte) -127);
            this.reason = b10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.op, this.reason};
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            StringBuilder sb2 = new StringBuilder("CancelParam{op=");
            sb2.append((int) this.op);
            sb2.append(", reason=");
            return c.m(sb2, this.reason, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter {
        public static final byte OP_CANCEL = -127;
        public static final byte OP_START_WITH_CLUSTER = 1;
        public static final byte OP_START_WITH_DEV_AND_NAME = 2;
        public static final byte OP_START_WITH_NAME = 0;
        public static final byte OP_STOP = -128;
        public static final byte OP_UNKNOWN = -1;
        public byte op;

        public Param(byte b10) {
            this.op = b10;
        }

        public static byte[] getNameData(String str, boolean z10) {
            if (!z10) {
                return str.getBytes(Charset.forName("gbk"));
            }
            byte[] bytes = "\\U".getBytes();
            byte[] bytes2 = str.getBytes(StandardCharsets.UTF_16LE);
            byte[] bArr = new byte[bytes2.length + bytes.length + 2];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
            return bArr;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.op};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Response extends CommonResponse {
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StartResponse extends Response {
        public int size;

        public StartResponse(int i3) {
            this.size = i3;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return c.m(new StringBuilder("StartResponse{size="), this.size, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StartWithClusterParam extends Param {
        public int cluster;
        public int devHandler;
        public int offset;

        public StartWithClusterParam(int i3, int i10, int i11) {
            super((byte) 1);
            this.offset = i10;
            this.cluster = i11;
            this.devHandler = i3;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
            byteBufferAllocate.put(this.op).putInt(this.devHandler).putInt(this.offset).putInt(this.cluster);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            StringBuilder sb2 = new StringBuilder("StartWithClusterParam{op=");
            sb2.append((int) this.op);
            sb2.append(", offset=");
            sb2.append(this.offset);
            sb2.append(", cluster=");
            return c.m(sb2, this.cluster, '}');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StartWithDevAndNameParam extends Param {
        public int devHandler;
        public String name;
        public int offset;
        public boolean unicode;

        public StartWithDevAndNameParam(int i3, int i10, String str, boolean z10) {
            super((byte) 2);
            this.offset = i10;
            this.devHandler = i3;
            this.name = str;
            this.unicode = z10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            byte[] nameData = Param.getNameData(this.name, this.unicode);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(nameData.length + 10);
            byteBufferAllocate.put(this.op).putInt(this.devHandler).putInt(this.offset).put((byte) nameData.length).put(nameData);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            StringBuilder sb2 = new StringBuilder("StartWithNameParam{offset=");
            sb2.append(this.offset);
            sb2.append(", name='");
            sb2.append(this.name);
            sb2.append("', unicode='");
            return AbstractC1141j.q(sb2, this.unicode, "'}");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Deprecated
    public static class StartWithNameParam extends Param {
        public String name;
        public int offset;
        public boolean unicode;

        public StartWithNameParam(int i3, String str, boolean z10) {
            super((byte) 0);
            this.offset = i3;
            this.name = str;
            this.unicode = z10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            byte[] nameData = Param.getNameData(this.name, this.unicode);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(nameData.length + 5);
            byteBufferAllocate.put(this.op).putInt(this.offset).put(nameData);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            StringBuilder sb2 = new StringBuilder("StartWithNameParam{offset=");
            sb2.append(this.offset);
            sb2.append(", name='");
            sb2.append(this.name);
            sb2.append("', unicode='");
            return AbstractC1141j.q(sb2, this.unicode, "'}");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StopParam extends Param {
        public byte ret;

        public StopParam(byte b10) {
            super((byte) -128);
            this.ret = b10;
        }

        @Override // com.jieli.jl_rcsp.model.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.op, this.ret};
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            StringBuilder sb2 = new StringBuilder("StopParam{op=");
            sb2.append((int) this.op);
            sb2.append(", ret=");
            return c.m(sb2, this.ret, '}');
        }
    }

    public ReadFileFromDeviceCmd(Param param) {
        super(36, ReadFileFromDeviceCmd.class.getCanonicalName(), param);
    }
}
