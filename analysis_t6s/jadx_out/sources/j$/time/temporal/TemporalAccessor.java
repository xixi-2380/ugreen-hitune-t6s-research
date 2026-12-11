package j$.time.temporal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface TemporalAccessor {
    boolean i(q qVar);

    long j(q qVar);

    default u k(q qVar) {
        if (!(qVar instanceof a)) {
            Objects.requireNonNull(qVar, "field");
            return qVar.z(this);
        }
        if (i(qVar)) {
            return ((a) qVar).f33369b;
        }
        throw new t(j$.time.d.a("Unsupported field: ", qVar));
    }

    default int h(q qVar) {
        u uVarK = k(qVar);
        if (!uVarK.d()) {
            throw new t("Invalid field " + qVar + " for get() method, use getLong() instead");
        }
        long j = j(qVar);
        if (uVarK.e(j)) {
            return (int) j;
        }
        throw new j$.time.c("Invalid value for " + qVar + " (valid values " + uVarK + "): " + j);
    }

    default Object d(j$.time.f fVar) {
        if (fVar == r.f33386a || fVar == r.f33387b || fVar == r.c) {
            return null;
        }
        return fVar.k(this);
    }
}
