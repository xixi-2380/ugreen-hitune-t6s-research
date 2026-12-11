package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NotifyFileStructureChangeCmd extends CommandWithParam<Param> {
    public static final int OP_CREATE = 2;
    public static final int OP_DELETE = 1;
    public static final int OP_MODIFY = 0;

    public NotifyFileStructureChangeCmd(Param param) {
        super(Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, "NotifyFileStructureChangeCmd", param);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter implements IDataOp {
        private int cluster;
        private int devHandle;
        private String filePath;
        private int op;

        public Param(int i3, int i10, int i11, String str) {
            this.devHandle = i3;
            this.op = i10;
            this.cluster = i11;
            this.filePath = str;
        }

        public int getCluster() {
            return this.cluster;
        }

        public int getDevHandle() {
            return this.devHandle;
        }

        public String getFilePath() {
            return this.filePath;
        }

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            this.filePath = "";
            if (bArr == null || bArr.length == 0 || bArr.length < 11) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
            this.devHandle = byteBufferWrap.getInt();
            this.op = CHexConver.byteToInt(byteBufferWrap.get());
            this.cluster = byteBufferWrap.getInt();
            int iMin = Math.min((int) byteBufferWrap.getShort(), byteBufferWrap.remaining());
            if (iMin > 0) {
                try {
                    byte[] bArr2 = new byte[iMin];
                    byteBufferWrap.get(bArr2);
                    this.filePath = new String(bArr2);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            int iPosition = byteBufferWrap.position();
            byteBufferWrap.reset();
            return iPosition;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandle));
                byteArrayOutputStream.write(this.op);
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.cluster));
                String str = this.filePath;
                int length = str == null ? 0 : str.length();
                byteArrayOutputStream.write(CHexConver.int2byte2(length));
                if (length > 0) {
                    byteArrayOutputStream.write(this.filePath.getBytes());
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public Param(byte[] bArr) {
            parse(bArr);
        }
    }
}
