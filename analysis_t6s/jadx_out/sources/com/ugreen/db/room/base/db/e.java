package com.ugreen.db.room.base.db;

import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.room.RoomDatabase;
import androidx.room.s;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Result;
import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final void a(e eVar, Context context, AppDatabase$Companion$DatabaseType appDatabase$Companion$DatabaseType, String str) {
        Object objM708constructorimpl;
        eVar.getClass();
        if (AppDatabase.debugDestructiveMigrationEnabled && appDatabase$Companion$DatabaseType == AppDatabase$Companion$DatabaseType.DATA_MANAGER) {
            File databasePath = context.getDatabasePath(str);
            if (databasePath.exists()) {
                try {
                    boolean z10 = true;
                    SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(databasePath.getPath(), null, 1);
                    try {
                        Cursor cursorRawQuery = sQLiteDatabaseOpenDatabase.rawQuery("PRAGMA table_info(`recordings`)", null);
                        try {
                            int columnIndex = cursorRawQuery.getColumnIndex("name");
                            do {
                                if (columnIndex < 0 || !cursorRawQuery.moveToNext()) {
                                    z10 = false;
                                    break;
                                }
                            } while (!kotlin.jvm.internal.h.b(cursorRawQuery.getString(columnIndex), "vendor_file_id"));
                            cursorRawQuery.close();
                            sQLiteDatabaseOpenDatabase.close();
                            objM708constructorimpl = Result.m708constructorimpl(Boolean.valueOf(z10));
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                R5.a.k(cursorRawQuery, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            R5.a.k(sQLiteDatabaseOpenDatabase, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th5));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m714isFailureimpl(objM708constructorimpl)) {
                    objM708constructorimpl = bool;
                }
                if (((Boolean) objM708constructorimpl).booleanValue()) {
                    boolean zDeleteDatabase = context.deleteDatabase(str);
                    Log.w("AppDatabaseCompat", "database_compatibility_reset,debug=true,databaseType=" + appDatabase$Companion$DatabaseType.name() + ",reason=unreleased_column_rename,allDataCleared=" + zDeleteDatabase);
                }
            }
        }
    }

    public static DataManagerDB b(Context context, String env, String userId) {
        String str;
        RoomDatabase roomDatabase;
        String str2;
        String strH;
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(env, "env");
        kotlin.jvm.internal.h.g(userId, "userId");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(env);
        String strP = d1.p("_", userId, sb2);
        String strJ = j(env, userId);
        String strJ2 = j(AppDatabase.env, AppDatabase.userId);
        if (AppDatabase.debugDestructiveMigrationEnabled) {
            boolean z10 = !kotlin.jvm.internal.h.b(strJ, strJ2);
            AppDatabase.Companion.getClass();
            String strI = i();
            StringBuilder sbO = androidx.media3.common.d.o("data_manager_request requestedScope=", strJ, ",configuredScope=", strJ2, ",scopeMismatch=");
            sbO.append(z10);
            sbO.append(",caller=");
            sbO.append(strI);
            Log.d("AppDatabaseScope", sbO.toString());
        }
        AppDatabase$Companion$DatabaseType appDatabase$Companion$DatabaseType = AppDatabase$Companion$DatabaseType.DATA_MANAGER;
        String strM = o.m(strP, "_data_manager.db");
        R0.a[] aVarArr = {AppDatabase.MIGRATION_DATA_MANAGER_1_2, AppDatabase.MIGRATION_DATA_MANAGER_2_3, AppDatabase.MIGRATION_DATA_MANAGER_3_4, AppDatabase.MIGRATION_DATA_MANAGER_4_5, AppDatabase.MIGRATION_DATA_MANAGER_5_6, AppDatabase.MIGRATION_DATA_MANAGER_6_7};
        synchronized (AppDatabase.databaseCaches) {
            try {
                Object obj = AppDatabase.databaseCaches.get(appDatabase$Companion$DatabaseType);
                a aVar = obj instanceof a ? (a) obj : null;
                boolean z11 = aVar != null && aVar.f28153b.isOpen();
                if (aVar != null && kotlin.jvm.internal.h.b(aVar.f28152a, strP) && z11) {
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName = appDatabase$Companion$DatabaseType.name();
                        e eVar = AppDatabase.Companion;
                        RoomDatabase roomDatabase2 = aVar.f28153b;
                        eVar.getClass();
                        Log.d("AppDatabaseScope", "cache_hit databaseType=" + strName + ",requestedKey=" + strP + ",instanceId=" + h(roomDatabase2) + ",caller=" + i());
                    }
                    roomDatabase = aVar.f28153b;
                } else {
                    if (aVar == null) {
                        str = "no_cache";
                    } else if (kotlin.jvm.internal.h.b(aVar.f28152a, strP)) {
                        str = !z11 ? "instance_closed" : "unknown";
                    } else {
                        str = "key_changed";
                    }
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName2 = appDatabase$Companion$DatabaseType.name();
                        if (aVar == null || (str2 = aVar.f28152a) == null) {
                            str2 = "none";
                        }
                        if (aVar != null) {
                            RoomDatabase roomDatabase3 = aVar.f28153b;
                            AppDatabase.Companion.getClass();
                            strH = h(roomDatabase3);
                        } else {
                            strH = "none";
                        }
                        AppDatabase.Companion.getClass();
                        Log.d("AppDatabaseScope", "cache_miss databaseType=" + strName2 + ",requestedKey=" + strP + ",reason=" + str + ",cachedKey=" + str2 + ",cachedOpen=" + z11 + ",cachedInstanceId=" + strH + ",caller=" + i());
                    }
                    a(AppDatabase.Companion, context, appDatabase$Companion$DatabaseType, strM);
                    Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                    s sVarB = androidx.room.g.b(applicationContext, DataManagerDB.class, strM);
                    sVarB.f13635d.add(f.f28155a);
                    sVarB.f13635d.add(new h(appDatabase$Companion$DatabaseType.name()));
                    sVarB.a((R0.a[]) Arrays.copyOf(aVarArr, 6));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        sVarB.k = false;
                        sVarB.f13641l = true;
                    }
                    boolean zExists = context.getDatabasePath(strM).exists();
                    RoomDatabase roomDatabaseB = sVarB.b();
                    AppDatabase.databaseCaches.put(appDatabase$Companion$DatabaseType, new a(strP, roomDatabaseB));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        Log.d("AppDatabaseScope", "instance_created databaseType=" + appDatabase$Companion$DatabaseType.name() + ",key=" + strP + ",instanceId=" + h(roomDatabaseB) + ",existedBeforeOpen=" + zExists);
                    }
                    roomDatabase = roomDatabaseB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (DataManagerDB) roomDatabase;
    }

    public static DataManagerDB c(e eVar, String str, String str2, int i3) {
        Application application = AppDatabase.app;
        if (application == null) {
            kotlin.jvm.internal.h.n("app");
            throw null;
        }
        Context applicationContext = application.getApplicationContext();
        if ((i3 & 2) != 0) {
            str = AppDatabase.env;
        }
        if ((i3 & 4) != 0) {
            eVar.getClass();
            str2 = AppDatabase.userId;
        }
        eVar.getClass();
        return b(applicationContext, str, str2);
    }

    public static DeviceManagerDB d(Context context, String env) {
        String str;
        RoomDatabase roomDatabase;
        String str2;
        String strH;
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(env, "env");
        AppDatabase$Companion$DatabaseType appDatabase$Companion$DatabaseType = AppDatabase$Companion$DatabaseType.DEVICE_MANAGER;
        String strConcat = env.concat("_device_manager.db");
        R0.a[] aVarArr = new R0.a[0];
        synchronized (AppDatabase.databaseCaches) {
            try {
                Object obj = AppDatabase.databaseCaches.get(appDatabase$Companion$DatabaseType);
                a aVar = obj instanceof a ? (a) obj : null;
                boolean z10 = aVar != null && aVar.f28153b.isOpen();
                if (aVar != null && kotlin.jvm.internal.h.b(aVar.f28152a, env) && z10) {
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName = appDatabase$Companion$DatabaseType.name();
                        e eVar = AppDatabase.Companion;
                        RoomDatabase roomDatabase2 = aVar.f28153b;
                        eVar.getClass();
                        Log.d("AppDatabaseScope", "cache_hit databaseType=" + strName + ",requestedKey=" + env + ",instanceId=" + h(roomDatabase2) + ",caller=" + i());
                    }
                    roomDatabase = aVar.f28153b;
                } else {
                    if (aVar == null) {
                        str = "no_cache";
                    } else if (kotlin.jvm.internal.h.b(aVar.f28152a, env)) {
                        str = !z10 ? "instance_closed" : "unknown";
                    } else {
                        str = "key_changed";
                    }
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName2 = appDatabase$Companion$DatabaseType.name();
                        if (aVar == null || (str2 = aVar.f28152a) == null) {
                            str2 = "none";
                        }
                        if (aVar != null) {
                            RoomDatabase roomDatabase3 = aVar.f28153b;
                            AppDatabase.Companion.getClass();
                            strH = h(roomDatabase3);
                        } else {
                            strH = "none";
                        }
                        AppDatabase.Companion.getClass();
                        Log.d("AppDatabaseScope", "cache_miss databaseType=" + strName2 + ",requestedKey=" + env + ",reason=" + str + ",cachedKey=" + str2 + ",cachedOpen=" + z10 + ",cachedInstanceId=" + strH + ",caller=" + i());
                    }
                    a(AppDatabase.Companion, context, appDatabase$Companion$DatabaseType, strConcat);
                    Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                    s sVarB = androidx.room.g.b(applicationContext, DeviceManagerDB.class, strConcat);
                    sVarB.f13635d.add(f.f28155a);
                    sVarB.f13635d.add(new h(appDatabase$Companion$DatabaseType.name()));
                    sVarB.a((R0.a[]) Arrays.copyOf(aVarArr, 0));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        sVarB.k = false;
                        sVarB.f13641l = true;
                    }
                    boolean zExists = context.getDatabasePath(strConcat).exists();
                    RoomDatabase roomDatabaseB = sVarB.b();
                    AppDatabase.databaseCaches.put(appDatabase$Companion$DatabaseType, new a(env, roomDatabaseB));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        Log.d("AppDatabaseScope", "instance_created databaseType=" + appDatabase$Companion$DatabaseType.name() + ",key=" + env + ",instanceId=" + h(roomDatabaseB) + ",existedBeforeOpen=" + zExists);
                    }
                    roomDatabase = roomDatabaseB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (DeviceManagerDB) roomDatabase;
    }

    public static /* synthetic */ DeviceManagerDB e(e eVar, String str, int i3) {
        Application application = AppDatabase.app;
        if (application == null) {
            kotlin.jvm.internal.h.n("app");
            throw null;
        }
        Context applicationContext = application.getApplicationContext();
        if ((i3 & 2) != 0) {
            str = AppDatabase.env;
        }
        eVar.getClass();
        return d(applicationContext, str);
    }

    public static LanguagePackDB f(e eVar) {
        String str;
        RoomDatabase roomDatabase;
        String str2;
        String strH;
        Application application = AppDatabase.app;
        if (application == null) {
            kotlin.jvm.internal.h.n("app");
            throw null;
        }
        Context context = application.getApplicationContext();
        eVar.getClass();
        kotlin.jvm.internal.h.g(context, "context");
        AppDatabase$Companion$DatabaseType appDatabase$Companion$DatabaseType = AppDatabase$Companion$DatabaseType.LanguagePack;
        R0.a[] aVarArr = {AppDatabase.MIGRATION_LANGUAGE_PACK_1_2};
        synchronized (AppDatabase.databaseCaches) {
            try {
                Object obj = AppDatabase.databaseCaches.get(appDatabase$Companion$DatabaseType);
                a aVar = obj instanceof a ? (a) obj : null;
                boolean z10 = aVar != null && aVar.f28153b.isOpen();
                if (aVar != null && kotlin.jvm.internal.h.b(aVar.f28152a, "language_pack") && z10) {
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName = appDatabase$Companion$DatabaseType.name();
                        e eVar2 = AppDatabase.Companion;
                        RoomDatabase roomDatabase2 = aVar.f28153b;
                        eVar2.getClass();
                        Log.d("AppDatabaseScope", "cache_hit databaseType=" + strName + ",requestedKey=language_pack,instanceId=" + h(roomDatabase2) + ",caller=" + i());
                    }
                    roomDatabase = aVar.f28153b;
                } else {
                    if (aVar == null) {
                        str = "no_cache";
                    } else if (kotlin.jvm.internal.h.b(aVar.f28152a, "language_pack")) {
                        str = !z10 ? "instance_closed" : "unknown";
                    } else {
                        str = "key_changed";
                    }
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName2 = appDatabase$Companion$DatabaseType.name();
                        if (aVar == null || (str2 = aVar.f28152a) == null) {
                            str2 = "none";
                        }
                        if (aVar != null) {
                            RoomDatabase roomDatabase3 = aVar.f28153b;
                            AppDatabase.Companion.getClass();
                            strH = h(roomDatabase3);
                        } else {
                            strH = "none";
                        }
                        AppDatabase.Companion.getClass();
                        Log.d("AppDatabaseScope", "cache_miss databaseType=" + strName2 + ",requestedKey=language_pack,reason=" + str + ",cachedKey=" + str2 + ",cachedOpen=" + z10 + ",cachedInstanceId=" + strH + ",caller=" + i());
                    }
                    a(AppDatabase.Companion, context, appDatabase$Companion$DatabaseType, "language_pack.db");
                    Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                    s sVarB = androidx.room.g.b(applicationContext, LanguagePackDB.class, "language_pack.db");
                    sVarB.f13635d.add(f.f28155a);
                    sVarB.f13635d.add(new h(appDatabase$Companion$DatabaseType.name()));
                    sVarB.a((R0.a[]) Arrays.copyOf(aVarArr, 1));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        sVarB.k = false;
                        sVarB.f13641l = true;
                    }
                    boolean zExists = context.getDatabasePath("language_pack.db").exists();
                    RoomDatabase roomDatabaseB = sVarB.b();
                    AppDatabase.databaseCaches.put(appDatabase$Companion$DatabaseType, new a("language_pack", roomDatabaseB));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        Log.d("AppDatabaseScope", "instance_created databaseType=" + appDatabase$Companion$DatabaseType.name() + ",key=language_pack,instanceId=" + h(roomDatabaseB) + ",existedBeforeOpen=" + zExists);
                    }
                    roomDatabase = roomDatabaseB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (LanguagePackDB) roomDatabase;
    }

    public static WhiteNoiseDB g(Context context, String str) {
        String str2;
        RoomDatabase roomDatabase;
        String str3;
        String strH;
        kotlin.jvm.internal.h.g(context, "context");
        String string = q.l1(str == null ? "" : str).toString();
        if (q.N0(string)) {
            string = AppDatabase.env;
        }
        String upperCase = q.l1(string).toString().toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.h.f(upperCase, "toUpperCase(...)");
        AppDatabase$Companion$DatabaseType appDatabase$Companion$DatabaseType = AppDatabase$Companion$DatabaseType.WhiteNoise;
        String strConcat = upperCase.concat("_white_noise.db");
        R0.a[] aVarArr = new R0.a[0];
        synchronized (AppDatabase.databaseCaches) {
            try {
                Object obj = AppDatabase.databaseCaches.get(appDatabase$Companion$DatabaseType);
                a aVar = obj instanceof a ? (a) obj : null;
                boolean z10 = aVar != null && aVar.f28153b.isOpen();
                if (aVar != null && kotlin.jvm.internal.h.b(aVar.f28152a, upperCase) && z10) {
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName = appDatabase$Companion$DatabaseType.name();
                        e eVar = AppDatabase.Companion;
                        RoomDatabase roomDatabase2 = aVar.f28153b;
                        eVar.getClass();
                        Log.d("AppDatabaseScope", "cache_hit databaseType=" + strName + ",requestedKey=" + upperCase + ",instanceId=" + h(roomDatabase2) + ",caller=" + i());
                    }
                    roomDatabase = aVar.f28153b;
                } else {
                    if (aVar == null) {
                        str2 = "no_cache";
                    } else if (kotlin.jvm.internal.h.b(aVar.f28152a, upperCase)) {
                        str2 = !z10 ? "instance_closed" : "unknown";
                    } else {
                        str2 = "key_changed";
                    }
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        String strName2 = appDatabase$Companion$DatabaseType.name();
                        if (aVar == null || (str3 = aVar.f28152a) == null) {
                            str3 = "none";
                        }
                        if (aVar != null) {
                            RoomDatabase roomDatabase3 = aVar.f28153b;
                            AppDatabase.Companion.getClass();
                            strH = h(roomDatabase3);
                        } else {
                            strH = "none";
                        }
                        AppDatabase.Companion.getClass();
                        Log.d("AppDatabaseScope", "cache_miss databaseType=" + strName2 + ",requestedKey=" + upperCase + ",reason=" + str2 + ",cachedKey=" + str3 + ",cachedOpen=" + z10 + ",cachedInstanceId=" + strH + ",caller=" + i());
                    }
                    a(AppDatabase.Companion, context, appDatabase$Companion$DatabaseType, strConcat);
                    Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                    s sVarB = androidx.room.g.b(applicationContext, WhiteNoiseDB.class, strConcat);
                    sVarB.f13635d.add(f.f28155a);
                    sVarB.f13635d.add(new h(appDatabase$Companion$DatabaseType.name()));
                    sVarB.a((R0.a[]) Arrays.copyOf(aVarArr, 0));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        sVarB.k = false;
                        sVarB.f13641l = true;
                    }
                    boolean zExists = context.getDatabasePath(strConcat).exists();
                    RoomDatabase roomDatabaseB = sVarB.b();
                    AppDatabase.databaseCaches.put(appDatabase$Companion$DatabaseType, new a(upperCase, roomDatabaseB));
                    if (AppDatabase.debugDestructiveMigrationEnabled) {
                        Log.d("AppDatabaseScope", "instance_created databaseType=" + appDatabase$Companion$DatabaseType.name() + ",key=" + upperCase + ",instanceId=" + h(roomDatabaseB) + ",existedBeforeOpen=" + zExists);
                    }
                    roomDatabase = roomDatabaseB;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (WhiteNoiseDB) roomDatabase;
    }

    public static String h(RoomDatabase roomDatabase) {
        String hexString = Integer.toHexString(System.identityHashCode(roomDatabase));
        kotlin.jvm.internal.h.f(hexString, "toHexString(...)");
        return hexString;
    }

    public static String i() {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        kotlin.jvm.internal.h.f(stackTrace, "getStackTrace(...)");
        int length = stackTrace.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTrace[i3];
            String className = stackTraceElement.getClassName();
            kotlin.jvm.internal.h.f(className, "getClassName(...)");
            if (!x.v0(className, AppDatabase.class.getName(), false)) {
                String className2 = stackTraceElement.getClassName();
                kotlin.jvm.internal.h.f(className2, "getClassName(...)");
                if (x.v0(className2, "java.", false)) {
                    continue;
                } else {
                    String className3 = stackTraceElement.getClassName();
                    kotlin.jvm.internal.h.f(className3, "getClassName(...)");
                    if (!x.v0(className3, "kotlin.", false)) {
                        break;
                    }
                }
            }
            i3++;
        }
        if (stackTraceElement == null) {
            return "unknown";
        }
        String className4 = stackTraceElement.getClassName();
        kotlin.jvm.internal.h.f(className4, "getClassName(...)");
        String str = q.e1('.', className4, className4) + "." + stackTraceElement.getMethodName() + ":" + stackTraceElement.getLineNumber();
        return str != null ? str : "unknown";
    }

    public static String j(String str, String str2) {
        if (q.N0(str)) {
            str = "<empty>";
        }
        if (q.N0(str2)) {
            str2 = "<empty>";
        }
        return ((Object) str) + "/" + ((Object) str2);
    }

    public static void k(String str, String str2) {
        String str3;
        String str4;
        synchronized (AppDatabase.databaseCaches) {
            try {
                if (q.N0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "default";
                }
                e eVar = AppDatabase.Companion;
                String str5 = AppDatabase.env;
                eVar.getClass();
                String strJ = j(str5, AppDatabase.userId);
                String strJ2 = j(str, str2);
                String str6 = str + "_" + str2;
                a aVar = (a) AppDatabase.databaseCaches.get(AppDatabase$Companion$DatabaseType.DATA_MANAGER);
                AppDatabase.env = str;
                AppDatabase.userId = str2;
                if (AppDatabase.debugDestructiveMigrationEnabled) {
                    boolean z10 = !kotlin.jvm.internal.h.b(strJ, strJ2);
                    if (aVar == null || (str3 = aVar.f28152a) == null) {
                        str3 = "none";
                    }
                    boolean z11 = (aVar == null || (str4 = aVar.f28152a) == null) ? false : !str4.equals(str6);
                    String strH = aVar != null ? h(aVar.f28153b) : "none";
                    Log.d("AppDatabaseScope", "config_update previousScope=" + strJ + ",nextScope=" + strJ2 + ",changed=" + z10 + ",cachedDataManagerKey=" + str3 + ",cachedScopeMismatch=" + z11 + ",cachedInstanceId=" + strH + ",caller=" + i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
