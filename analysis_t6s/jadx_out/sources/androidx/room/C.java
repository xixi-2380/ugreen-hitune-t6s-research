package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C {
    private final RoomDatabase database;
    private final AtomicBoolean lock;
    private final Lazy stmt$delegate;

    public C(RoomDatabase database) {
        kotlin.jvm.internal.h.g(database, "database");
        this.database = database;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = kotlin.d.b(new p051dc.a() { // from class: androidx.room.SharedSQLiteStatement$stmt$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final T0.e invoke() {
                C c = this.this$0;
                return c.database.compileStatement(c.createQuery());
            }
        });
    }

    public T0.e acquire() {
        assertNotMainThread();
        if (this.lock.compareAndSet(false, true)) {
            return (T0.e) this.stmt$delegate.getValue();
        }
        return this.database.compileStatement(createQuery());
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(T0.e statement) {
        kotlin.jvm.internal.h.g(statement, "statement");
        if (statement == ((T0.e) this.stmt$delegate.getValue())) {
            this.lock.set(false);
        }
    }
}
