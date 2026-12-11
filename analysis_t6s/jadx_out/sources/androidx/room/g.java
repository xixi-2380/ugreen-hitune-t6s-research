package androidx.room;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.Y;
import kotlinx.coroutines.Z;
import kotlinx.coroutines.flow.H0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final H0 a(RoomDatabase roomDatabase, boolean z10, String[] strArr, Callable callable) {
        return new H0(new CoroutinesRoom$Companion$createFlow$1(z10, roomDatabase, strArr, callable, null));
    }

    public static final s b(Context context, Class cls, String str) {
        kotlin.jvm.internal.h.g(context, "context");
        if (str == null || kotlin.text.q.N0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new s(context, cls, str);
    }

    public static final Object c(RoomDatabase roomDatabase, Callable callable, Continuation continuation) {
        if (roomDatabase.isOpenInternal() && roomDatabase.inTransaction()) {
            return callable.call();
        }
        D d10 = (D) continuation.getContext().get(D.c);
        return kotlinx.coroutines.D.N(d10 != null ? d10.f13590a : f(roomDatabase), new CoroutinesRoom$Companion$execute$2(callable, null), continuation);
    }

    public static final Object d(RoomDatabase roomDatabase, boolean z10, final CancellationSignal cancellationSignal, Callable callable, Continuation continuation) {
        kotlin.coroutines.h hVarF;
        if (roomDatabase.isOpenInternal() && roomDatabase.inTransaction()) {
            return callable.call();
        }
        D d10 = (D) continuation.getContext().get(D.c);
        if (d10 != null) {
            hVarF = d10.f13590a;
        } else {
            hVarF = z10 ? f(roomDatabase) : e(roomDatabase);
        }
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        final x0 x0VarA = kotlinx.coroutines.D.A(Z.f35069a, hVarF, null, new CoroutinesRoom$Companion$execute$4$job$1(callable, c2122k, null), 2);
        c2122k.t(new Function1() { // from class: androidx.room.CoroutinesRoom$Companion$execute$4$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(Throwable th) {
                CancellationSignal cancellationSignal2 = cancellationSignal;
                if (cancellationSignal2 != null) {
                    cancellationSignal2.cancel();
                }
                x0VarA.a(null);
            }
        });
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }

    public static final AbstractC2133w e(RoomDatabase roomDatabase) {
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Object y6 = backingFieldMap.get("QueryDispatcher");
        if (y6 == null) {
            y6 = new Y(roomDatabase.getQueryExecutor());
            backingFieldMap.put("QueryDispatcher", y6);
        }
        return (AbstractC2133w) y6;
    }

    public static final AbstractC2133w f(RoomDatabase roomDatabase) {
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Object y6 = backingFieldMap.get("TransactionDispatcher");
        if (y6 == null) {
            y6 = new Y(roomDatabase.getTransactionExecutor());
            backingFieldMap.put("TransactionDispatcher", y6);
        }
        return (AbstractC2133w) y6;
    }

    public static String g(String tableName, String triggerType) {
        kotlin.jvm.internal.h.g(tableName, "tableName");
        kotlin.jvm.internal.h.g(triggerType, "triggerType");
        return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
    }

    public static final Object h(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) {
        RoomDatabaseKt$withTransaction$transactionBlock$1 roomDatabaseKt$withTransaction$transactionBlock$1 = new RoomDatabaseKt$withTransaction$transactionBlock$1(roomDatabase, function1, null);
        D d10 = (D) continuation.getContext().get(D.c);
        kotlin.coroutines.d dVar = d10 != null ? d10.f13590a : null;
        if (dVar != null) {
            return kotlinx.coroutines.D.N(dVar, roomDatabaseKt$withTransaction$transactionBlock$1, continuation);
        }
        kotlin.coroutines.h context = continuation.getContext();
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        try {
            roomDatabase.getTransactionExecutor().execute(new x(context, c2122k, roomDatabase, roomDatabaseKt$withTransaction$transactionBlock$1));
        } catch (RejectedExecutionException e10) {
            c2122k.h(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }
}
