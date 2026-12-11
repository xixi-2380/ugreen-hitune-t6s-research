package androidx.room;

import androidx.core.view.C0896t;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends C {
    public abstract void bind(T0.e eVar, Object obj);

    public final void insert(Object obj) {
        T0.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            eVarAcquire.E();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long insertAndReturnId(Object obj) {
        T0.e eVarAcquire = acquire();
        try {
            bind(eVarAcquire, obj);
            return eVarAcquire.E();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<Object> entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[entities.size()];
            int i3 = 0;
            for (Object obj : entities) {
                int i10 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.t.g0();
                    throw null;
                }
                bind(eVarAcquire, obj);
                jArr[i3] = eVarAcquire.E();
                i3 = i10;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<Object> entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        Iterator<Object> it = entities.iterator();
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i3 = 0; i3 < size; i3++) {
                bind(eVarAcquire, it.next());
                lArr[i3] = Long.valueOf(eVarAcquire.E());
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Object[] entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            ListBuilder listBuilderP = kotlin.reflect.full.a.p();
            for (Object obj : entities) {
                bind(eVarAcquire, obj);
                listBuilderP.add(Long.valueOf(eVarAcquire.E()));
            }
            return listBuilderP.build();
        } finally {
            release(eVarAcquire);
        }
    }

    public final void insert(Object[] entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            for (Object obj : entities) {
                bind(eVarAcquire, obj);
                eVarAcquire.E();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        C0896t c0896tK = kotlin.jvm.internal.h.k(entities);
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i3 = 0; i3 < length; i3++) {
                bind(eVarAcquire, c0896tK.next());
                lArr[i3] = Long.valueOf(eVarAcquire.E());
            }
            release(eVarAcquire);
            return lArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<Object> entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            ListBuilder listBuilderP = kotlin.reflect.full.a.p();
            Iterator<T> it = entities.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                listBuilderP.add(Long.valueOf(eVarAcquire.E()));
            }
            return listBuilderP.build();
        } finally {
            release(eVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Object[] entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            long[] jArr = new long[entities.length];
            int length = entities.length;
            int i3 = 0;
            int i10 = 0;
            while (i3 < length) {
                int i11 = i10 + 1;
                bind(eVarAcquire, entities[i3]);
                jArr[i10] = eVarAcquire.E();
                i3++;
                i10 = i11;
            }
            release(eVarAcquire);
            return jArr;
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }

    public final void insert(Iterable<Object> entities) {
        kotlin.jvm.internal.h.g(entities, "entities");
        T0.e eVarAcquire = acquire();
        try {
            Iterator<Object> it = entities.iterator();
            while (it.hasNext()) {
                bind(eVarAcquire, it.next());
                eVarAcquire.E();
            }
            release(eVarAcquire);
        } catch (Throwable th) {
            release(eVarAcquire);
            throw th;
        }
    }
}
