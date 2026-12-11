package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class C implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f33189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33190b;

    public C() {
    }

    public C(byte b10, Object obj) {
        this.f33189a = b10;
        this.f33190b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b10 = this.f33189a;
        Object obj = this.f33190b;
        objectOutput.writeByte(b10);
        switch (b10) {
            case 1:
                objectOutput.writeUTF(((AbstractC1892a) obj).p());
                return;
            case 2:
                C1897f c1897f = (C1897f) obj;
                objectOutput.writeObject(c1897f.f33200a);
                objectOutput.writeObject(c1897f.f33201b);
                return;
            case 3:
                j jVar = (j) obj;
                objectOutput.writeObject(jVar.f33208a);
                objectOutput.writeObject(jVar.f33209b);
                objectOutput.writeObject(jVar.c);
                return;
            case 4:
                v vVar = (v) obj;
                vVar.getClass();
                objectOutput.writeInt(vVar.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(vVar.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(vVar.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((w) obj).f33234a);
                return;
            case 6:
                o oVar = (o) obj;
                objectOutput.writeObject(oVar.f33220a);
                objectOutput.writeInt(oVar.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(oVar.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(oVar.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 7:
                A a2 = (A) obj;
                a2.getClass();
                objectOutput.writeInt(a2.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(a2.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(a2.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                G g3 = (G) obj;
                g3.getClass();
                objectOutput.writeInt(g3.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(g3.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(g3.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 9:
                C1898g c1898g = (C1898g) obj;
                objectOutput.writeUTF(c1898g.f33203a.p());
                objectOutput.writeInt(c1898g.f33204b);
                objectOutput.writeInt(c1898g.c);
                objectOutput.writeInt(c1898g.f33205d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objOf;
        byte b10 = objectInput.readByte();
        this.f33189a = b10;
        switch (b10) {
            case 1:
                ConcurrentHashMap concurrentHashMap = AbstractC1892a.f33196a;
                objOf = Chronology.of(objectInput.readUTF());
                break;
            case 2:
                objOf = ((InterfaceC1893b) objectInput.readObject()).L((LocalTime) objectInput.readObject());
                break;
            case 3:
                objOf = ((ChronoLocalDateTime) objectInput.readObject()).E((ZoneOffset) objectInput.readObject()).D((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = v.f33229d;
                int i3 = objectInput.readInt();
                byte b11 = objectInput.readByte();
                byte b12 = objectInput.readByte();
                t.f33227d.getClass();
                objOf = new v(LocalDate.of(i3, b11, b12));
                break;
            case 5:
                w wVar = w.f33232d;
                objOf = w.q(objectInput.readByte());
                break;
            case 6:
                m mVar = (m) objectInput.readObject();
                int i10 = objectInput.readInt();
                byte b13 = objectInput.readByte();
                byte b14 = objectInput.readByte();
                mVar.getClass();
                objOf = new o(mVar, i10, b13, b14);
                break;
            case 7:
                int i11 = objectInput.readInt();
                byte b15 = objectInput.readByte();
                byte b16 = objectInput.readByte();
                y.f33237d.getClass();
                objOf = new A(LocalDate.of(i11 + 1911, b15, b16));
                break;
            case 8:
                int i12 = objectInput.readInt();
                byte b17 = objectInput.readByte();
                byte b18 = objectInput.readByte();
                E.f33192d.getClass();
                objOf = new G(LocalDate.of(i12 - 543, b17, b18));
                break;
            case 9:
                int i13 = C1898g.f33202e;
                objOf = new C1898g(Chronology.of(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f33190b = objOf;
    }

    private Object readResolve() {
        return this.f33190b;
    }
}
