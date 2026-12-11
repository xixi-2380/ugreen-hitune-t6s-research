package androidx.sqlite.db.framework;

import Q3.l;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.List;
import java.util.Locale;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements T0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f13667b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] c = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f13668a;

    public b(SQLiteDatabase sQLiteDatabase) {
        this.f13668a = sQLiteDatabase;
    }

    @Override // T0.a
    public final boolean A(int i3) {
        return this.f13668a.needUpgrade(i3);
    }

    @Override // T0.a
    public final T0.e I(String str) {
        SQLiteStatement sQLiteStatementCompileStatement = this.f13668a.compileStatement(str);
        kotlin.jvm.internal.h.f(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new i(sQLiteStatementCompileStatement);
    }

    @Override // T0.a
    public final void K(boolean z10) {
        SQLiteDatabase sQLiteDatabase = this.f13668a;
        kotlin.jvm.internal.h.g(sQLiteDatabase, "sQLiteDatabase");
        sQLiteDatabase.setForeignKeyConstraintsEnabled(z10);
    }

    @Override // T0.a
    public final long M() {
        return this.f13668a.getMaximumSize();
    }

    @Override // T0.a
    public final int N(String table, int i3, ContentValues values, String str, Object[] objArr) {
        kotlin.jvm.internal.h.g(table, "table");
        kotlin.jvm.internal.h.g(values, "values");
        if (values.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(f13667b[i3]);
        sb2.append(table);
        sb2.append(" SET ");
        int i10 = 0;
        for (String str2 : values.keySet()) {
            sb2.append(i10 > 0 ? "," : "");
            sb2.append(str2);
            objArr2[i10] = values.get(str2);
            sb2.append("=?");
            i10++;
        }
        if (objArr != null) {
            for (int i11 = size; i11 < length; i11++) {
                objArr2[i11] = objArr[i11 - size];
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        T0.e eVarI = I(string);
        l.h(eVarI, objArr2);
        return ((i) eVarI).f13684b.executeUpdateDelete();
    }

    @Override // T0.a
    public final Cursor P(T0.d dVar, CancellationSignal cancellationSignal) {
        String sql = dVar.B();
        a aVar = new a(dVar, 0);
        kotlin.jvm.internal.h.g(sql, "sql");
        Cursor cursorRawQueryWithFactory = this.f13668a.rawQueryWithFactory(aVar, sql, c, null, cancellationSignal);
        kotlin.jvm.internal.h.f(cursorRawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return cursorRawQueryWithFactory;
    }

    @Override // T0.a
    public final boolean R() {
        return this.f13668a.yieldIfContendedSafely();
    }

    @Override // T0.a
    public final Cursor S(String query) {
        kotlin.jvm.internal.h.g(query, "query");
        return i(new A3.a(query, 26));
    }

    @Override // T0.a
    public final long T(String table, int i3, ContentValues values) {
        kotlin.jvm.internal.h.g(table, "table");
        kotlin.jvm.internal.h.g(values, "values");
        return this.f13668a.insertWithOnConflict(table, null, values, i3);
    }

    @Override // T0.a
    public final boolean X() {
        return this.f13668a.inTransaction();
    }

    @Override // T0.a
    public final boolean Y() {
        SQLiteDatabase sQLiteDatabase = this.f13668a;
        kotlin.jvm.internal.h.g(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    @Override // T0.a
    public final void Z(int i3) {
        this.f13668a.setMaxSqlCacheSize(i3);
    }

    @Override // T0.a
    public final void a0(long j) {
        this.f13668a.setPageSize(j);
    }

    @Override // T0.a
    public final int b(String table, String str, Object[] objArr) {
        kotlin.jvm.internal.h.g(table, "table");
        StringBuilder sb2 = new StringBuilder("DELETE FROM ");
        sb2.append(table);
        if (str != null && str.length() != 0) {
            sb2.append(" WHERE ");
            sb2.append(str);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "StringBuilder().apply(builderAction).toString()");
        T0.e eVarI = I(string);
        l.h(eVarI, objArr);
        return ((i) eVarI).f13684b.executeUpdateDelete();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f13668a.close();
    }

    @Override // T0.a
    public final void f() {
        this.f13668a.beginTransaction();
    }

    @Override // T0.a
    public final List g() {
        return this.f13668a.getAttachedDbs();
    }

    @Override // T0.a
    public final String getPath() {
        return this.f13668a.getPath();
    }

    @Override // T0.a
    public final int getVersion() {
        return this.f13668a.getVersion();
    }

    @Override // T0.a
    public final void h(String sql) {
        kotlin.jvm.internal.h.g(sql, "sql");
        this.f13668a.execSQL(sql);
    }

    @Override // T0.a
    public final Cursor i(final T0.d dVar) {
        Cursor cursorRawQueryWithFactory = this.f13668a.rawQueryWithFactory(new a(new p() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase$query$cursorFactory$1
            {
                super(4);
            }

            @Override // p051dc.p
            public final SQLiteCursor invoke(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                T0.d dVar2 = dVar;
                kotlin.jvm.internal.h.d(sQLiteQuery);
                dVar2.p0(new h(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, 1), dVar.B(), c, null);
        kotlin.jvm.internal.h.f(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // T0.a
    public final boolean isOpen() {
        return this.f13668a.isOpen();
    }

    @Override // T0.a
    public final boolean isReadOnly() {
        return this.f13668a.isReadOnly();
    }

    @Override // T0.a
    public final boolean j() {
        return this.f13668a.isDatabaseIntegrityOk();
    }

    @Override // T0.a
    public final long o() {
        return this.f13668a.getPageSize();
    }

    @Override // T0.a
    public final void q() {
        this.f13668a.setTransactionSuccessful();
    }

    @Override // T0.a
    public final void s(String sql, Object[] bindArgs) {
        kotlin.jvm.internal.h.g(sql, "sql");
        kotlin.jvm.internal.h.g(bindArgs, "bindArgs");
        this.f13668a.execSQL(sql, bindArgs);
    }

    @Override // T0.a
    public final void setLocale(Locale locale) {
        kotlin.jvm.internal.h.g(locale, "locale");
        this.f13668a.setLocale(locale);
    }

    @Override // T0.a
    public final void setVersion(int i3) {
        this.f13668a.setVersion(i3);
    }

    @Override // T0.a
    public final void t() {
        this.f13668a.beginTransactionNonExclusive();
    }

    @Override // T0.a
    public final long u(long j) {
        SQLiteDatabase sQLiteDatabase = this.f13668a;
        sQLiteDatabase.setMaximumSize(j);
        return sQLiteDatabase.getMaximumSize();
    }

    @Override // T0.a
    public final boolean y() {
        return this.f13668a.isDbLockedByCurrentThread();
    }

    @Override // T0.a
    public final void z() {
        this.f13668a.endTransaction();
    }
}
