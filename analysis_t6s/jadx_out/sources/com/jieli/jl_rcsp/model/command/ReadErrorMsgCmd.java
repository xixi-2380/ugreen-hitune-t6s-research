package com.jieli.jl_rcsp.model.command;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReadErrorMsgCmd extends CommandWithParamAndResponse<ReadErrorMsgParam, ReadErrorMsgResponse> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadErrorMsgParam extends BaseParameter {
        public static final int READ_START = 0;
        public static final int READ_STOP = 1;
        private int op;

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{CHexConver.intToByte(this.op)};
        }

        public void parseData(byte[] bArr) {
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            setOp(CHexConver.byteToInt(bArr[0]));
        }

        public void setOp(int i3) {
            this.op = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadErrorMsgResponse extends CommonResponse {
        private short crc;
        private int size;

        public short getCrc() {
            return this.crc;
        }

        public int getSize() {
            return this.size;
        }

        public void parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 4) {
                return;
            }
            setSize(CHexConver.bytesToInt(bArr, 0, 4));
            if (6 > bArr.length) {
                return;
            }
            setCrc(CHexConver.bytesToShort(bArr[4], bArr[5]));
        }

        public void setCrc(short s10) {
            this.crc = s10;
        }

        public void setSize(int i3) {
            this.size = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ResponseReadResult extends ReadErrorMsgParam {
        private short crc;
        private int size;

        public short getCrc() {
            return this.crc;
        }

        @Override // com.jieli.jl_rcsp.model.command.ReadErrorMsgCmd.ReadErrorMsgParam, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.size));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.crc));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public int getSize() {
            return this.size;
        }

        public void setCrc(short s10) {
            this.crc = s10;
        }

        public void setSize(int i3) {
            this.size = i3;
        }
    }

    public ReadErrorMsgCmd(ReadErrorMsgParam readErrorMsgParam) {
        super(41, "ReadErrorMsgCmd", readErrorMsgParam);
    }
}
