package t9;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ugreen.iot.ui.SplashActivity;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37746a;

    public a(SplashActivity splashActivity) {
        super(splashActivity, "DCStorage.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getReadableDatabase() {
        String str = this.f37746a;
        if (str == null) {
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            h.d(readableDatabase);
            return readableDatabase;
        }
        h.d(str);
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, null, 1);
        h.d(sQLiteDatabaseOpenDatabase);
        return sQLiteDatabaseOpenDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        String str = this.f37746a;
        if (str == null) {
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            h.d(writableDatabase);
            return writableDatabase;
        }
        h.d(str);
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, null, 0);
        h.d(sQLiteDatabaseOpenDatabase);
        return sQLiteDatabaseOpenDatabase;
    }

    public a(SplashActivity splashActivity, String str) {
        this(splashActivity);
        this.f37746a = str;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i10) {
    }
}
