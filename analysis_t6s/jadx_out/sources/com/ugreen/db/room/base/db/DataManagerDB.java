package com.ugreen.db.room.base.db;

import com.ugreen.db.room.base.dao.datamanager.DMDao;
import com.ugreen.db.room.base.dao.datamanager.FilesDao;
import com.ugreen.db.room.base.dao.datamanager.RecordingsDao;
import com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao;
import com.ugreen.db.room.base.dao.datamanager.TranscriptionDao;
import com.ugreen.db.room.base.dao.datamanager.TranslationDao;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010"}, d2 = {"Lcom/ugreen/db/room/base/db/DataManagerDB;", "Lcom/ugreen/db/room/base/db/AppDatabase;", "<init>", "()V", "filesDao", "Lcom/ugreen/db/room/base/dao/datamanager/FilesDao;", "transcriptionDao", "Lcom/ugreen/db/room/base/dao/datamanager/TranscriptionDao;", "recordingsDao", "Lcom/ugreen/db/room/base/dao/datamanager/RecordingsDao;", "translationDao", "Lcom/ugreen/db/room/base/dao/datamanager/TranslationDao;", "summaryDetailDao", "Lcom/ugreen/db/room/base/dao/datamanager/SummaryDetailDao;", "dmDao", "Lcom/ugreen/db/room/base/dao/datamanager/DMDao;", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DataManagerDB extends AppDatabase {
    public abstract DMDao dmDao();

    public abstract FilesDao filesDao();

    public abstract RecordingsDao recordingsDao();

    public abstract SummaryDetailDao summaryDetailDao();

    public abstract TranscriptionDao transcriptionDao();

    public abstract TranslationDao translationDao();
}
