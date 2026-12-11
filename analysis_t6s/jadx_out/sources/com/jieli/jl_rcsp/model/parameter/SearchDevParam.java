package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SearchDevParam extends BaseParameter {
    private int op;
    private int player = 0;
    private int timeoutSec;
    private int type;
    private int way;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SearchDevResultParam extends SearchDevParam {
        private final int result;

        public SearchDevResultParam(int i3) {
            this.result = i3;
        }

        @Override // com.jieli.jl_rcsp.model.parameter.SearchDevParam, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{CHexConver.intToByte(this.result)};
        }

        public int getResult() {
            return this.result;
        }
    }

    public SearchDevParam() {
    }

    public int getOp() {
        return this.op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        byte[] bArrInt2byte2 = CHexConver.int2byte2(this.timeoutSec);
        byte[] bArr = {CHexConver.intToByte(this.type), CHexConver.intToByte(this.op), 0, 0, CHexConver.intToByte(this.way), CHexConver.intToByte(this.player)};
        System.arraycopy(bArrInt2byte2, 0, bArr, 2, bArrInt2byte2.length);
        return bArr;
    }

    public int getPlayer() {
        return this.player;
    }

    public int getTimeoutSec() {
        return this.timeoutSec;
    }

    public int getType() {
        return this.type;
    }

    public int getWay() {
        return this.way;
    }

    public SearchDevParam setOp(int i3) {
        this.op = i3;
        return this;
    }

    public SearchDevParam setPlayer(int i3) {
        this.player = i3;
        return this;
    }

    public SearchDevParam setTimeoutSec(int i3) {
        this.timeoutSec = i3;
        return this;
    }

    public SearchDevParam setType(int i3) {
        this.type = i3;
        return this;
    }

    public SearchDevParam setWay(int i3) {
        this.way = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "SearchDevParam{type=" + this.type + ", op=" + this.op + ", timeoutSec=" + this.timeoutSec + "} " + super.toString();
    }

    public SearchDevParam(int i3, int i10, int i11) {
        setType(i3).setOp(i10).setTimeoutSec(i11);
    }
}
