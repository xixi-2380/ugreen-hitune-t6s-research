package com.jieli.jl_rcsp.task.smallfile;

import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.command.file_op.SmallFileTransferCmd;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class UpdateFileTask extends AddFileTask {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Param f23267d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends AddFileTask.Param {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final short f23268d;

        public Param(byte b10, short s10, byte[] bArr) {
            super(b10, bArr);
            this.f23268d = s10;
        }

        public short getId() {
            return this.f23268d;
        }
    }

    public UpdateFileTask(RcspOpImpl rcspOpImpl, Param param) throws RuntimeException {
        super(rcspOpImpl, param);
        this.f23267d = param;
        this.c = new QueryFileTask.File(param.type, param.f23268d, param.size);
    }

    @Override // com.jieli.jl_rcsp.task.smallfile.AddFileTask
    public SmallFileTransferCmd.Param a(short s10, short s11, byte[] bArr, short s12) {
        Param param = this.f23267d;
        return new SmallFileTransferCmd.UpdateFileParam(param.type, param.f23268d, s10, s11, bArr, s12);
    }
}
