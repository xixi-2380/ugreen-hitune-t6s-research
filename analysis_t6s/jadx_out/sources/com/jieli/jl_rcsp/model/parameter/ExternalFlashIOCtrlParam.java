package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ExternalFlashIOCtrlParam extends BaseParameter {
    private short crc16;
    private byte[] data;
    private String filePath;
    private int flag;
    private int offset;
    private int op;
    private int size;
    private boolean isFinalData = true;
    private boolean isOpEnd = false;
    private int watchOp = 0;

    private int getParamSize() {
        String str;
        String str2;
        int i3 = this.op;
        if (i3 == 8) {
            return 4;
        }
        if (i3 != 11) {
            if (i3 == 0) {
                byte[] bArr = this.data;
                if (bArr != null) {
                    return bArr.length + 6;
                }
                return 6;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        int i10 = this.watchOp;
                        if ((i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) && (str = this.filePath) != null) {
                            return 2 + str.getBytes().length;
                        }
                    } else if (i3 != 4) {
                        if (i3 == 5 && !this.isOpEnd && (str2 = this.filePath) != null) {
                            return str2.getBytes().length + 2;
                        }
                    }
                } else if (!this.isOpEnd) {
                    String str3 = this.filePath;
                    if (str3 != null) {
                        return str3.getBytes().length + 6;
                    }
                    return 6;
                }
            }
            return 8;
        }
        String str4 = this.filePath;
        if (str4 != null) {
            return str4.getBytes().length + 2;
        }
        return 2;
    }

    public short getCrc16() {
        return this.crc16;
    }

    public byte[] getData() {
        return this.data;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getOp() {
        return this.op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        String str;
        String str2;
        byte[] bArr = new byte[getParamSize()];
        bArr[0] = CHexConver.intToByte(this.op);
        bArr[1] = CHexConver.intToByte(this.flag);
        int i3 = this.op;
        if (i3 == 8) {
            System.arraycopy(CHexConver.shortToBigBytes(this.crc16), 0, bArr, 2, 2);
            return bArr;
        }
        if (i3 == 11) {
            String str3 = this.filePath;
            if (str3 != null && str3.getBytes().length > 0) {
                System.arraycopy(this.filePath.getBytes(), 0, bArr, 2, this.filePath.getBytes().length);
            }
        } else {
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            int i10 = this.watchOp;
                            if ((i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) && (str = this.filePath) != null && str.getBytes().length > 0) {
                                System.arraycopy(this.filePath.getBytes(), 0, bArr, 2, this.filePath.getBytes().length);
                                return bArr;
                            }
                        } else if (i3 != 4) {
                            if (i3 == 5 && !this.isOpEnd && (str2 = this.filePath) != null && str2.getBytes().length > 0) {
                                System.arraycopy(this.filePath.getBytes(), 0, bArr, 2, this.filePath.getBytes().length);
                                return bArr;
                            }
                        }
                    } else if (!this.isOpEnd) {
                        System.arraycopy(CHexConver.intToBigBytes(this.size), 0, bArr, 2, 4);
                        String str4 = this.filePath;
                        if (str4 != null && str4.getBytes().length > 0) {
                            System.arraycopy(this.filePath.getBytes(), 0, bArr, 6, this.filePath.getBytes().length);
                            return bArr;
                        }
                    }
                }
                System.arraycopy(CHexConver.intToBigBytes(this.offset), 0, bArr, 2, 4);
                System.arraycopy(CHexConver.int2byte2(this.size), 0, bArr, 6, 2);
                return bArr;
            }
            System.arraycopy(CHexConver.intToBigBytes(this.offset), 0, bArr, 2, 4);
            byte[] bArr2 = this.data;
            if (bArr2 != null && bArr2.length > 0) {
                System.arraycopy(bArr2, 0, bArr, 6, bArr2.length);
                return bArr;
            }
        }
        return bArr;
    }

    public int getSize() {
        return this.size;
    }

    public int getWatchOp() {
        return this.watchOp;
    }

    public boolean isFinalData() {
        return this.isFinalData;
    }

    public boolean isOpEnd() {
        return this.isOpEnd;
    }

    public ExternalFlashIOCtrlParam setCrc16(short s10) {
        this.crc16 = s10;
        return this;
    }

    public ExternalFlashIOCtrlParam setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    public ExternalFlashIOCtrlParam setFilePath(String str) {
        this.filePath = str;
        return this;
    }

    public ExternalFlashIOCtrlParam setFinalData(boolean z10) {
        this.isFinalData = z10;
        return this;
    }

    public ExternalFlashIOCtrlParam setFlag(int i3) {
        this.flag = i3;
        boolean z10 = (i3 & 1) == 0;
        int i10 = this.op;
        if (i10 == 0 || i10 == 1) {
            setFinalData(z10);
            return this;
        }
        if (i10 != 2) {
            if (i10 == 3) {
                setWatchOp(i3);
                return this;
            }
            if (i10 != 5 && i10 != 6 && i10 != 7 && i10 != 9) {
                return this;
            }
        }
        setOpEnd(z10);
        return this;
    }

    public ExternalFlashIOCtrlParam setOffset(int i3) {
        this.offset = i3;
        return this;
    }

    public ExternalFlashIOCtrlParam setOp(int i3) {
        this.op = i3;
        return this;
    }

    public ExternalFlashIOCtrlParam setOpEnd(boolean z10) {
        this.isOpEnd = z10;
        return this;
    }

    public ExternalFlashIOCtrlParam setSize(int i3) {
        this.size = i3;
        return this;
    }

    public ExternalFlashIOCtrlParam setWatchOp(int i3) {
        this.watchOp = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "ExternalFlashIOCtrlParam{op=" + this.op + ", flag=" + this.flag + ", offset=" + this.offset + ", size=" + this.size + ", filePath='" + this.filePath + "', isFinalData=" + this.isFinalData + ", isOpEnd=" + this.isOpEnd + ", watchOp=" + this.watchOp + ", crc16=" + CHexConver.byte2HexStr(CHexConver.shortToBigBytes(this.crc16)) + "} " + super.toString();
    }
}
