package com.jieli.jl_rcsp.model.parameter;

import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AIOperateParam extends BaseParameter {
    private Integer aiDialFunUIState;
    private String aiDialStyle;
    private int flag;
    private int op;
    private Integer scaleZoomHeight;
    private Integer scaleZoomWidth;
    private String thumbPath;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AIOperateResultParam extends AIOperateParam {
        private final int result;

        public AIOperateResultParam(int i3) {
            this.result = i3;
        }

        @Override // com.jieli.jl_rcsp.model.parameter.AIOperateParam, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{CHexConver.intToByte(this.result)};
        }

        public int getResult() {
            return this.result;
        }
    }

    private int getParamSize() {
        String str;
        int length;
        if (this.op == 0) {
            int i3 = this.flag;
            if (i3 == 0) {
                String str2 = this.aiDialStyle;
                if (str2 != null) {
                    length = str2.getBytes().length;
                    return length + 2;
                }
            } else if (i3 == 1) {
                if (this.aiDialFunUIState != null) {
                    return 3;
                }
            } else if (i3 == 4 && (str = this.thumbPath) != null) {
                length = str.getBytes().length;
                return length + 2;
            }
        }
        return 2;
    }

    public Integer getAiDialFunUIState() {
        return this.aiDialFunUIState;
    }

    public String getAiDialStyle() {
        return this.aiDialStyle;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getOp() {
        return this.op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        String str;
        byte[] bArr = new byte[getParamSize()];
        bArr[0] = CHexConver.intToByte(this.op);
        bArr[1] = CHexConver.intToByte(this.flag);
        if (this.op == 0) {
            int i3 = this.flag;
            if (i3 == 0) {
                String str2 = this.aiDialStyle;
                if (str2 != null) {
                    byte[] bytes = str2.getBytes();
                    System.arraycopy(bytes, 0, bArr, 2, bytes.length);
                    return bArr;
                }
            } else if (i3 == 1) {
                Integer num = this.aiDialFunUIState;
                if (num != null) {
                    bArr[2] = CHexConver.intToByte(num.intValue());
                    return bArr;
                }
            } else if (i3 == 4 && (str = this.thumbPath) != null) {
                byte[] bytes2 = str.getBytes();
                System.arraycopy(bytes2, 0, bArr, 2, bytes2.length);
            }
        }
        return bArr;
    }

    public Integer getScaleZoomHeight() {
        return this.scaleZoomHeight;
    }

    public Integer getScaleZoomWidth() {
        return this.scaleZoomWidth;
    }

    public String getThumbPath() {
        return this.thumbPath;
    }

    public AIOperateParam setAiDialFunUIState(Integer num) {
        this.aiDialFunUIState = num;
        return this;
    }

    public AIOperateParam setAiDialStyle(String str) {
        this.aiDialStyle = str;
        return this;
    }

    public AIOperateParam setFlag(int i3) {
        this.flag = i3;
        return this;
    }

    public AIOperateParam setOp(int i3) {
        this.op = i3;
        return this;
    }

    public AIOperateParam setScaleZoomHeight(Integer num) {
        this.scaleZoomHeight = num;
        return this;
    }

    public AIOperateParam setScaleZoomWidth(Integer num) {
        this.scaleZoomWidth = num;
        return this;
    }

    public AIOperateParam setThumbPath(String str) {
        this.thumbPath = str;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AIOperateParam{op=");
        sb2.append(this.op);
        sb2.append(", flag=");
        sb2.append(this.flag);
        sb2.append(", aiDialStyle='");
        sb2.append(this.aiDialStyle);
        sb2.append("', aiDialFunUIState=");
        sb2.append(this.aiDialFunUIState);
        sb2.append(", thumbPath='");
        return d1.p(this.thumbPath, "'}", sb2);
    }
}
