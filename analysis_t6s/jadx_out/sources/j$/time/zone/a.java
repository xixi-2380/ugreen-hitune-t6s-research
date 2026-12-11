package j$.time.zone;

import com.google.protobuf.DescriptorProtos;
import com.realsil.sdk.bbpro.params.Mmi;
import j$.time.ZoneOffset;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f33404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33405b;

    public a() {
    }

    public a(byte b10, Object obj) {
        this.f33404a = b10;
        this.f33405b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b10 = this.f33404a;
        Object obj = this.f33405b;
        objectOutput.writeByte(b10);
        if (b10 != 1) {
            if (b10 == 2) {
                b bVar = (b) obj;
                c(bVar.f33407a, objectOutput);
                d(bVar.c, objectOutput);
                d(bVar.f33409d, objectOutput);
                return;
            }
            if (b10 == 3) {
                ((e) obj).b(objectOutput);
                return;
            } else {
                if (b10 != 100) {
                    throw new InvalidClassException("Unknown serialized type");
                }
                objectOutput.writeUTF(((f) obj).f33427g.getID());
                return;
            }
        }
        f fVar = (f) obj;
        objectOutput.writeInt(fVar.f33422a.length);
        for (long j : fVar.f33422a) {
            c(j, objectOutput);
        }
        for (ZoneOffset zoneOffset : fVar.f33423b) {
            d(zoneOffset, objectOutput);
        }
        objectOutput.writeInt(fVar.c.length);
        for (long j2 : fVar.c) {
            c(j2, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : fVar.f33425e) {
            d(zoneOffset2, objectOutput);
        }
        objectOutput.writeByte(fVar.f33426f.length);
        for (e eVar : fVar.f33426f) {
            eVar.b(objectOutput);
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object fVar;
        byte b10 = objectInput.readByte();
        this.f33404a = b10;
        if (b10 == 1) {
            long[] jArr = f.f33420i;
            int i3 = objectInput.readInt();
            long[] jArr2 = i3 == 0 ? jArr : new long[i3];
            for (int i10 = 0; i10 < i3; i10++) {
                jArr2[i10] = a(objectInput);
            }
            int i11 = i3 + 1;
            ZoneOffset[] zoneOffsetArr = new ZoneOffset[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                zoneOffsetArr[i12] = b(objectInput);
            }
            int i13 = objectInput.readInt();
            if (i13 != 0) {
                jArr = new long[i13];
            }
            long[] jArr3 = jArr;
            for (int i14 = 0; i14 < i13; i14++) {
                jArr3[i14] = a(objectInput);
            }
            int i15 = i13 + 1;
            ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i15];
            for (int i16 = 0; i16 < i15; i16++) {
                zoneOffsetArr2[i16] = b(objectInput);
            }
            int i17 = objectInput.readByte();
            e[] eVarArr = i17 == 0 ? f.j : new e[i17];
            for (int i18 = 0; i18 < i17; i18++) {
                eVarArr[i18] = e.a(objectInput);
            }
            fVar = new f(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, eVarArr);
        } else if (b10 == 2) {
            int i19 = b.f33406e;
            long jA = a(objectInput);
            ZoneOffset zoneOffsetB = b(objectInput);
            ZoneOffset zoneOffsetB2 = b(objectInput);
            if (zoneOffsetB.equals(zoneOffsetB2)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            fVar = new b(jA, zoneOffsetB, zoneOffsetB2);
        } else if (b10 == 3) {
            fVar = e.a(objectInput);
        } else {
            if (b10 != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            fVar = new f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.f33405b = fVar;
    }

    private Object readResolve() {
        return this.f33405b;
    }

    public static ZoneOffset b(DataInput dataInput) throws IOException {
        byte b10 = dataInput.readByte();
        return b10 == 127 ? ZoneOffset.b0(dataInput.readInt()) : ZoneOffset.b0(b10 * Mmi.AU_MMI_AUDIO_PASS_THROUGH_NR_SWITCH);
    }

    public static void c(long j, DataOutput dataOutput) throws IOException {
        if (j >= -4575744000L && j < 10413792000L && j % 900 == 0) {
            int i3 = (int) ((j + 4575744000L) / 900);
            dataOutput.writeByte((i3 >>> 16) & 255);
            dataOutput.writeByte((i3 >>> 8) & 255);
            dataOutput.writeByte(i3 & 255);
            return;
        }
        dataOutput.writeByte(255);
        dataOutput.writeLong(j);
    }

    public static long a(DataInput dataInput) {
        int i3 = dataInput.readByte() & 255;
        if (i3 == 255) {
            return dataInput.readLong();
        }
        return (((long) (((i3 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255))) * 900) - 4575744000L;
    }

    public static void d(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int i3 = zoneOffset.f33182b;
        int i10 = i3 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE == 0 ? i3 / DescriptorProtos.Edition.EDITION_LEGACY_VALUE : 127;
        dataOutput.writeByte(i10);
        if (i10 == 127) {
            dataOutput.writeInt(i3);
        }
    }
}
