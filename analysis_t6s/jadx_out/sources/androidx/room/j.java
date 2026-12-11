package androidx.room;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends C {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(RoomDatabase database) {
        super(database);
        kotlin.jvm.internal.h.g(database, "database");
    }

    public abstract void bind(T0.e eVar, Object obj);

    public final int handle(Object obj) {
        T0.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.k();
        } finally {
            release(eVarAcquire);
        }
    }

    public final int handleMultiple(Iterable<Object> entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = entities.iterator();
            int iK = 0;
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                iK += eVarAcquire.k();
            }
            release(eVarAcquire);
            return iK;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final int handleMultiple(Object[] entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            int iK = 0;
            for (Object obj : entities) {
                bind(eVarAcquire, obj);
                iK += eVarAcquire.k();
            }
            release(eVarAcquire);
            return iK;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
