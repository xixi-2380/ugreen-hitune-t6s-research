package j$.time.chrono;

import j$.time.LocalDate;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements k, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f33232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w[] f33233e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f33234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient LocalDate f33235b;
    public final transient String c;

    static {
        w wVar = new w(-1, LocalDate.of(1868, 1, 1), "Meiji");
        f33232d = wVar;
        f33233e = new w[]{wVar, new w(0, LocalDate.of(1912, 7, 30), "Taisho"), new w(1, LocalDate.of(1926, 12, 25), "Showa"), new w(2, LocalDate.of(1989, 1, 8), "Heisei"), new w(3, LocalDate.of(2019, 5, 1), "Reiwa")};
    }

    public final w p() {
        w[] wVarArr = f33233e;
        if (this == wVarArr[wVarArr.length - 1]) {
            return null;
        }
        return q(this.f33234a + 1);
    }

    public w(int i3, LocalDate localDate, String str) {
        this.f33234a = i3;
        this.f33235b = localDate;
        this.c = str;
    }

    public static w q(int i3) {
        int i10 = i3 + 1;
        if (i10 >= 0) {
            w[] wVarArr = f33233e;
            if (i10 < wVarArr.length) {
                return wVarArr[i10];
            }
        }
        throw new j$.time.c("Invalid era: " + i3);
    }

    public static w o(LocalDate localDate) {
        if (localDate.W(v.f33229d)) {
            throw new j$.time.c("JapaneseDate before Meiji 6 are not supported");
        }
        for (int length = f33233e.length - 1; length >= 0; length--) {
            w wVar = f33233e[length];
            if (localDate.compareTo(wVar.f33235b) >= 0) {
                return wVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.k
    public final int getValue() {
        return this.f33234a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.u k(j$.time.temporal.q qVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (qVar == aVar) {
            return t.f33227d.x(aVar);
        }
        return super.k(qVar);
    }

    public final String toString() {
        return this.c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new C((byte) 5, this);
    }
}
