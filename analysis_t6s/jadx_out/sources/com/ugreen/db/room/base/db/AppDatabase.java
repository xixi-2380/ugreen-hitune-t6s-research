package com.ugreen.db.room.base.db;

import android.app.Application;
import androidx.room.RoomDatabase;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/ugreen/db/room/base/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Companion", "com/ugreen/db/room/base/db/e", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AppDatabase extends RoomDatabase {
    private static final R0.a MIGRATION_DATA_MANAGER_2_3;
    private static final R0.a MIGRATION_DATA_MANAGER_3_4;
    private static final R0.a MIGRATION_DATA_MANAGER_4_5;
    private static final R0.a MIGRATION_DATA_MANAGER_5_6;
    private static final R0.a MIGRATION_DATA_MANAGER_6_7;
    private static final String SCOPE_LOG_TAG = "AppDatabaseScope";
    private static Application app;
    private static volatile boolean debugDestructiveMigrationEnabled;
    public static final e Companion = new e();
    private static final ConcurrentHashMap<AppDatabase$Companion$DatabaseType, a> databaseCaches = new ConcurrentHashMap<>();
    private static volatile String userId = "default";
    private static volatile String env = "";
    private static final b MIGRATION_DATA_MANAGER_1_2 = new b(1, 2);
    private static final d MIGRATION_LANGUAGE_PACK_1_2 = new d(1, 2);

    static {
        int i3 = 3;
        MIGRATION_DATA_MANAGER_2_3 = new c(2, i3, 0);
        int i10 = 4;
        MIGRATION_DATA_MANAGER_3_4 = new c(i3, i10, 1);
        int i11 = 5;
        MIGRATION_DATA_MANAGER_4_5 = new c(i10, i11, 2);
        int i12 = 6;
        MIGRATION_DATA_MANAGER_5_6 = new c(i11, i12, 3);
        MIGRATION_DATA_MANAGER_6_7 = new c(i12, 7, 4);
    }
}
