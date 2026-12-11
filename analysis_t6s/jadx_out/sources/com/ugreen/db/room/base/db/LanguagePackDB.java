package com.ugreen.db.room.base.db;

import androidx.room.RoomDatabase;
import com.ugreen.db.room.base.dao.languagepack.LanguageResourceRefDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwareDao;
import com.ugreen.db.room.base.dao.languagepack.LanguageSoftwarePackDao;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/ugreen/db/room/base/db/LanguagePackDB;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "languageSoftwarePackDao", "Lcom/ugreen/db/room/base/dao/languagepack/LanguageSoftwarePackDao;", "languageSoftwareDao", "Lcom/ugreen/db/room/base/dao/languagepack/LanguageSoftwareDao;", "languageResourceRefDao", "Lcom/ugreen/db/room/base/dao/languagepack/LanguageResourceRefDao;", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class LanguagePackDB extends RoomDatabase {
    public abstract LanguageResourceRefDao languageResourceRefDao();

    public abstract LanguageSoftwareDao languageSoftwareDao();

    public abstract LanguageSoftwarePackDao languageSoftwarePackDao();
}
