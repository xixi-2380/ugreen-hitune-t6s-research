package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends h implements T0.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SQLiteStatement f13684b;

    public i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f13684b = sQLiteStatement;
    }

    @Override // T0.e
    public final long E() {
        return this.f13684b.executeInsert();
    }

    @Override // T0.e
    public final long G() {
        return this.f13684b.simpleQueryForLong();
    }

    @Override // T0.e
    public final void execute() {
        this.f13684b.execute();
    }

    @Override // T0.e
    public final int k() {
        return this.f13684b.executeUpdateDelete();
    }

    @Override // T0.e
    public final String x() {
        return this.f13684b.simpleQueryForString();
    }
}
