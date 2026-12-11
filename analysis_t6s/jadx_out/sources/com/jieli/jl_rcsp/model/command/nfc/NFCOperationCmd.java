package com.jieli.jl_rcsp.model.command.nfc;

import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class NFCOperationCmd extends CommandWithParamAndResponse<Param, Response> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DefaultNfcParam extends Param {
        private final int flag;
        private final byte[] value;

        public DefaultNfcParam(int i3, int i10, byte[] bArr) {
            super(i3, 5);
            this.flag = i10;
            this.value = bArr;
        }

        public int getFlag() {
            return this.flag;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write((byte) this.flag);
                byte[] bArr = this.value;
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DeleteMsgParam extends Param {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final short f23140id;

        public DeleteMsgParam(int i3, short s10) {
            super(i3, 3);
            this.f23140id = s10;
        }

        public short getId() {
            return this.f23140id;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.f23140id));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetDefaultNfcParam extends DefaultNfcParam {
        public GetDefaultNfcParam(int i3) {
            super(i3, 0, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GetDefaultNfcResponse extends Response {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final short f23141id;

        public GetDefaultNfcResponse(int i3, short s10) {
            super(i3);
            this.f23141id = s10;
        }

        public short getId() {
            return this.f23141id;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class InsertFileEndParam extends Param {
        private final String fileName;

        public InsertFileEndParam(int i3, String str) {
            super(i3, 7);
            this.fileName = str;
        }

        public String getFileName() {
            return this.fileName;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                String str = this.fileName;
                if (str != null) {
                    byteArrayOutputStream.write(str.getBytes());
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class InsertFileParam extends Param {
        private final String fileName;
        private final int fileSize;

        public InsertFileParam(int i3, int i10, String str) {
            super(i3, 6);
            this.fileSize = i10;
            this.fileName = str;
        }

        public String getFileName() {
            return this.fileName;
        }

        public int getFileSize() {
            return this.fileSize;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.fileSize));
                String str = this.fileName;
                if (str != null) {
                    byteArrayOutputStream.write(str.getBytes());
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ModifyMsgParam extends Param {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final short f23142id;
        private final int mask;
        private final byte[] value;

        public ModifyMsgParam(int i3, short s10, int i10, byte[] bArr) {
            super(i3, 2);
            this.f23142id = s10;
            this.mask = i10;
            this.value = bArr;
        }

        public short getId() {
            return this.f23142id;
        }

        public int getMask() {
            return this.mask;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.f23142id));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.mask));
                byte[] bArr = this.value;
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class NotifyNfcParam extends Param {
        public NotifyNfcParam(int i3) {
            super(i3, 4);
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return super.getParamData();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter {
        private final int devHandler;
        private final int op;

        public Param(int i3, int i10) {
            this.devHandler = i3;
            this.op = i10;
        }

        public int getDevHandler() {
            return this.devHandler;
        }

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandler));
                byteArrayOutputStream.write((byte) getOp());
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Response extends CommonResponse {
        private final int result;

        public Response(int i3) {
            this.result = i3;
        }

        public int getResult() {
            return this.result;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SetDefaultNfcParam extends DefaultNfcParam {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final short f23143id;

        public SetDefaultNfcParam(int i3, short s10) {
            super(i3, 1, CHexConver.shortToBigBytes(s10));
            this.f23143id = s10;
        }

        public short getId() {
            return this.f23143id;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StartSyncParam extends Param {
        public StartSyncParam(int i3) {
            super(i3, 0);
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return super.getParamData();
        }
    }

    public NFCOperationCmd(Param param) {
        super(Command.CMD_NFC_OPERATION, "NFCOperationCmd", param);
    }
}
