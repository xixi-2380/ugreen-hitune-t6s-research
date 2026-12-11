package com.jieli.jl_rcsp.model.command.watch;

import com.jieli.jl_rcsp.exception.ParseDataException;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParam;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReceiveHealthDataCmd extends CommandWithParam<Param> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter implements IDataOp {
        public byte[] data;
        public byte packageCount;
        public byte packageId;
        public byte version;

        public Param(byte[] bArr) throws ParseDataException {
            int i3 = parse(bArr);
            if (i3 < 0) {
                throw new ParseDataException(1, B.b(i3, "Failed to parse data. size = "), bArr);
            }
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            this.data = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            if (bArr.length < 3) {
                return -1;
            }
            this.version = bArr[0];
            this.packageCount = bArr[1];
            this.packageId = bArr[2];
            if (bArr.length > 3) {
                int length = bArr.length - 3;
                byte[] bArr2 = new byte[length];
                this.data = bArr2;
                System.arraycopy(bArr, 3, bArr2, 0, length);
            }
            return bArr.length;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.version);
            byteArrayOutputStream.write(this.packageCount);
            byteArrayOutputStream.write(this.packageId);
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
    }

    public ReceiveHealthDataCmd(Param param) {
        super(162, "ReceiveHealthDataCmd", param);
    }
}
