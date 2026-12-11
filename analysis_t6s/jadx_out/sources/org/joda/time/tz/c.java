package org.joda.time.tz;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f36911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f36912b;
    public final int c;

    public c(b bVar, String str, int i3) {
        this.f36911a = bVar;
        this.f36912b = str;
        this.c = i3;
    }

    public static c c(DataInput dataInput) {
        return new c(new b((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) d.b(dataInput)), dataInput.readUTF(), (int) d.b(dataInput));
    }

    public final long a(int i3, int i10, long j) {
        b bVar = this.f36911a;
        int i11 = bVar.f36907b;
        char c = bVar.f36906a;
        if (c == 'w') {
            i3 += i10;
        } else if (c != 's') {
            i3 = 0;
        }
        long j2 = i3;
        long j3 = j + j2;
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        long jB = bVar.b(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j3, i11), 0), bVar.f36910f));
        if (bVar.f36908d != 0) {
            jB = bVar.d(instanceUTC, jB);
            if (jB <= j3) {
                jB = bVar.d(instanceUTC, bVar.b(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(jB, 1), i11)));
            }
        } else if (jB <= j3) {
            jB = bVar.b(instanceUTC, instanceUTC.year().add(jB, 1));
        }
        return jB - j2;
    }

    public final long b(int i3, int i10, long j) {
        b bVar = this.f36911a;
        int i11 = bVar.f36907b;
        char c = bVar.f36906a;
        if (c == 'w') {
            i3 += i10;
        } else if (c != 's') {
            i3 = 0;
        }
        long j2 = i3;
        long j3 = j + j2;
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        long jC = bVar.c(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j3, i11), 0), bVar.f36910f));
        if (bVar.f36908d != 0) {
            jC = bVar.d(instanceUTC, jC);
            if (jC >= j3) {
                jC = bVar.d(instanceUTC, bVar.c(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(jC, -1), i11)));
            }
        } else if (jC >= j3) {
            jC = bVar.c(instanceUTC, instanceUTC.year().add(jC, -1));
        }
        return jC - j2;
    }

    public final c d() {
        return new c(this.f36911a, (this.f36912b + "-Summer").intern(), this.c);
    }

    public final void e(DataOutput dataOutput) throws IOException {
        b bVar = this.f36911a;
        dataOutput.writeByte(bVar.f36906a);
        dataOutput.writeByte(bVar.f36907b);
        dataOutput.writeByte(bVar.c);
        dataOutput.writeByte(bVar.f36908d);
        dataOutput.writeBoolean(bVar.f36909e);
        d.c(dataOutput, bVar.f36910f);
        dataOutput.writeUTF(this.f36912b);
        d.c(dataOutput, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.c == cVar.c && this.f36912b.equals(cVar.f36912b) && this.f36911a.equals(cVar.f36911a)) {
                return true;
            }
        }
        return false;
    }
}
