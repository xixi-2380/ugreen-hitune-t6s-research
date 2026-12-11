package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f13673g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f13675b;
    public final Y6.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U0.a f13677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13678f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String str, final c cVar, final Y6.a callback) {
        String string;
        super(context, str, null, callback.f6286a, new DatabaseErrorHandler() { // from class: androidx.sqlite.db.framework.d
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase dbObj) {
                Y6.a callback2 = callback;
                kotlin.jvm.internal.h.g(callback2, "$callback");
                int i3 = f.f13673g;
                kotlin.jvm.internal.h.f(dbObj, "dbObj");
                b bVarB = p078fc.b.B(cVar, dbObj);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVarB + ".path");
                SQLiteDatabase sQLiteDatabase = bVarB.f13668a;
                if (!sQLiteDatabase.isOpen()) {
                    String path = sQLiteDatabase.getPath();
                    if (path != null) {
                        Y6.a.e(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        bVarB.close();
                    } catch (IOException unused2) {
                    }
                    if (attachedDbs != null) {
                        return;
                    }
                } finally {
                    if (attachedDbs != null) {
                        Iterator<T> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            kotlin.jvm.internal.h.f(obj, "p.second");
                            Y6.a.e((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase.getPath();
                        if (path2 != null) {
                            Y6.a.e(path2);
                        }
                    }
                }
            }
        });
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(callback, "callback");
        this.f13674a = context;
        this.f13675b = cVar;
        this.c = callback;
        if (str == null) {
            string = UUID.randomUUID().toString();
            kotlin.jvm.internal.h.f(string, "randomUUID().toString()");
        } else {
            string = str;
        }
        this.f13677e = new U0.a(string, context.getCacheDir(), false);
    }

    public final T0.a a(boolean z10) {
        U0.a aVar = this.f13677e;
        try {
            aVar.a((this.f13678f || getDatabaseName() == null) ? false : true);
            this.f13676d = false;
            SQLiteDatabase sQLiteDatabaseD = d(z10);
            if (!this.f13676d) {
                return p078fc.b.B(this.f13675b, sQLiteDatabaseD);
            }
            close();
            return a(z10);
        } finally {
            aVar.b();
        }
    }

    public final SQLiteDatabase c(boolean z10) {
        if (z10) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            kotlin.jvm.internal.h.f(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        kotlin.jvm.internal.h.f(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        U0.a aVar = this.f13677e;
        try {
            aVar.a(aVar.f5067a);
            super.close();
            this.f13675b.f13669a = null;
            this.f13678f = false;
        } finally {
            aVar.b();
        }
    }

    public final SQLiteDatabase d(boolean z10) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z11 = this.f13678f;
        Context context = this.f13674a;
        if (databaseName != null && !z11 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return c(z10);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return c(z10);
            } catch (Throwable th) {
                super.close();
                if (!(th instanceof FrameworkSQLiteOpenHelper$OpenHelper$CallbackException)) {
                    if (th instanceof SQLiteException) {
                        throw th;
                    }
                    throw th;
                }
                FrameworkSQLiteOpenHelper$OpenHelper$CallbackException frameworkSQLiteOpenHelper$OpenHelper$CallbackException = th;
                Throwable cause = frameworkSQLiteOpenHelper$OpenHelper$CallbackException.getCause();
                int i3 = e.f13672a[frameworkSQLiteOpenHelper$OpenHelper$CallbackException.getCallbackName().ordinal()];
                if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4 || !(cause instanceof SQLiteException)) {
                    throw cause;
                }
                context.deleteDatabase(databaseName);
                try {
                    return c(z10);
                } catch (FrameworkSQLiteOpenHelper$OpenHelper$CallbackException e10) {
                    throw e10.getCause();
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase db2) {
        kotlin.jvm.internal.h.g(db2, "db");
        boolean z10 = this.f13676d;
        Y6.a aVar = this.c;
        if (!z10 && aVar.f6286a != db2.getVersion()) {
            db2.setMaxSqlCacheSize(1);
        }
        try {
            p078fc.b.B(this.f13675b, db2);
            aVar.getClass();
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CONFIGURE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sqLiteDatabase) {
        kotlin.jvm.internal.h.g(sqLiteDatabase, "sqLiteDatabase");
        try {
            this.c.g(p078fc.b.B(this.f13675b, sqLiteDatabase));
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_CREATE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase db2, int i3, int i10) {
        kotlin.jvm.internal.h.g(db2, "db");
        this.f13676d = true;
        try {
            this.c.i(p078fc.b.B(this.f13675b, db2), i3, i10);
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_DOWNGRADE, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase db2) {
        kotlin.jvm.internal.h.g(db2, "db");
        if (!this.f13676d) {
            try {
                this.c.h(p078fc.b.B(this.f13675b, db2));
            } catch (Throwable th) {
                throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_OPEN, th);
            }
        }
        this.f13678f = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sqLiteDatabase, int i3, int i10) {
        kotlin.jvm.internal.h.g(sqLiteDatabase, "sqLiteDatabase");
        this.f13676d = true;
        try {
            this.c.i(p078fc.b.B(this.f13675b, sqLiteDatabase), i3, i10);
        } catch (Throwable th) {
            throw new FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName.ON_UPGRADE, th);
        }
    }
}
