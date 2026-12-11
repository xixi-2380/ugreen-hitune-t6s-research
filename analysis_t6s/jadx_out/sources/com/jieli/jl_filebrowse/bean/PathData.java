package com.jieli.jl_filebrowse.bean;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PathData implements IDataOp, Parcelable {
    public static final Parcelable.Creator<PathData> CREATOR = new Parcelable.Creator<PathData>() { // from class: com.jieli.jl_filebrowse.bean.PathData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PathData createFromParcel(Parcel parcel) {
            return new PathData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PathData[] newArray(int i3) {
            return new PathData[i3];
        }
    };
    public static final byte PATH_TYPE_FILE = 1;
    public static final byte PATH_TYPE_FlODER = 0;
    private int devHandler;
    private final List<Integer> path;
    private byte readNum;
    private int repeatTimes;
    private short startIndex;
    private byte type;

    public PathData() {
        this.type = (byte) 0;
        this.readNum = (byte) 10;
        this.startIndex = (short) 1;
        this.devHandler = 0;
        this.repeatTimes = 3;
        ArrayList arrayList = new ArrayList();
        this.path = arrayList;
        arrayList.add(0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDevHandler() {
        return this.devHandler;
    }

    public List<Integer> getPath() {
        return this.path;
    }

    public byte getReadNum() {
        return this.readNum;
    }

    public int getRepeatTimes() {
        return this.repeatTimes;
    }

    public short getStartIndex() {
        return this.startIndex;
    }

    public byte getType() {
        return this.type;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public int parse(byte[] bArr) {
        int i3;
        int i10 = 0;
        if (bArr == null || bArr.length < 10) {
            return 0;
        }
        this.type = bArr[0];
        this.readNum = bArr[1];
        this.startIndex = (short) CHexConver.bytesToInt(bArr, 2, 2);
        this.devHandler = CHexConver.bytesToInt(bArr, 4, 4);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 8, 2);
        this.path.clear();
        if (iBytesToInt <= 0 || (i3 = iBytesToInt + 10) > bArr.length) {
            return 10;
        }
        byte[] bArr2 = new byte[iBytesToInt];
        System.arraycopy(bArr, 10, bArr2, 0, iBytesToInt);
        while (true) {
            int i11 = i10 + 4;
            if (i11 > iBytesToInt) {
                return i3;
            }
            this.path.add(Integer.valueOf(CHexConver.bytesToInt(bArr2, i10, 4)));
            i10 = i11;
        }
    }

    public void setRepeatTimes(int i3) {
        this.repeatTimes = i3;
    }

    @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(this.readNum);
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.startIndex));
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandler));
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            for (Integer num : this.path) {
                if (num != null) {
                    byteArrayOutputStream2.write(CHexConver.intToBigBytes(num.intValue()));
                }
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            byteArrayOutputStream.write(CHexConver.int2byte2(byteArray.length));
            byteArrayOutputStream.write(byteArray);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PathData{type=");
        sb2.append((int) this.type);
        sb2.append(", readNum=");
        sb2.append((int) this.readNum);
        sb2.append(", startIndex=");
        sb2.append((int) this.startIndex);
        sb2.append(", devHandler=");
        sb2.append(this.devHandler);
        sb2.append(", path=");
        sb2.append(this.path);
        sb2.append(", repeatTimes=");
        return c.m(sb2, this.repeatTimes, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.type);
        parcel.writeByte(this.readNum);
        parcel.writeInt(this.startIndex);
        parcel.writeInt(this.devHandler);
        parcel.writeInt(this.repeatTimes);
        int[] iArr = new int[this.path.size()];
        for (int i10 = 0; i10 < this.path.size(); i10++) {
            iArr[i10] = this.path.get(i10).intValue();
        }
        parcel.writeIntArray(iArr);
    }

    public PathData(byte b10, byte b11, short s10, int i3, List<Integer> list) {
        this.repeatTimes = 3;
        this.type = b10;
        this.readNum = b11;
        this.startIndex = s10;
        this.devHandler = i3;
        this.path = list;
    }

    public PathData(Parcel parcel) {
        this.type = (byte) 0;
        this.readNum = (byte) 10;
        this.startIndex = (short) 1;
        this.devHandler = 0;
        this.repeatTimes = 3;
        this.type = parcel.readByte();
        this.readNum = parcel.readByte();
        this.startIndex = (short) parcel.readInt();
        this.devHandler = parcel.readInt();
        this.repeatTimes = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        iArrCreateIntArray = iArrCreateIntArray == null ? new int[0] : iArrCreateIntArray;
        this.path = new ArrayList();
        for (int i3 : iArrCreateIntArray) {
            this.path.add(Integer.valueOf(i3));
        }
    }
}
