package com.ugreen.db.room.base.model.datamanager;

import androidx.compose.foundation.text.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import p264v9.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fJ\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\"JJ\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b'\u0010\u0018J\u0010\u0010(\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b(\u0010\u000fJ\u001a\u0010*\u001a\u00020\u00122\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010 \"\u0004\b.\u0010/R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b1\u0010\"R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b2\u0010\"R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b3\u0010\"R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/ugreen/db/room/base/model/datamanager/DMFile;", "", "Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "file", "", "Lcom/ugreen/db/room/base/model/datamanager/RecordingsEntity;", "recordings", "Lcom/ugreen/db/room/base/model/datamanager/TranscriptionEntity;", "transcriptions", "Lcom/ugreen/db/room/base/model/datamanager/TranslationEntity;", "translations", "<init>", "(Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "getRecordingCount", "()I", "getTranscriptionCount", "getTranslationCount", "", "hasAssociatedData", "()Z", "getTotalAssociatedCount", "", "getFileId", "()Ljava/lang/String;", "getFileName", "", "getCreatedTime", "()J", "getFileSize", "getDeviceId", "component1", "()Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "component2", "()Ljava/util/List;", "component3", "component4", "copy", "(Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/ugreen/db/room/base/model/datamanager/DMFile;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;", "getFile", "setFile", "(Lcom/ugreen/db/room/base/model/datamanager/FilesEntity;)V", "Ljava/util/List;", "getRecordings", "getTranscriptions", "getTranslations", "Lv9/a;", "device", "Lv9/a;", "getDevice", "()Lv9/a;", "setDevice", "(Lv9/a;)V", "db_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DMFile {
    private a device;
    private FilesEntity file;
    private final List<RecordingsEntity> recordings;
    private final List<TranscriptionEntity> transcriptions;
    private final List<TranslationEntity> translations;

    public DMFile(FilesEntity file, List<RecordingsEntity> recordings, List<TranscriptionEntity> transcriptions, List<TranslationEntity> translations) {
        h.g(file, "file");
        h.g(recordings, "recordings");
        h.g(transcriptions, "transcriptions");
        h.g(translations, "translations");
        this.file = file;
        this.recordings = recordings;
        this.transcriptions = transcriptions;
        this.translations = translations;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DMFile copy$default(DMFile dMFile, FilesEntity filesEntity, List list, List list2, List list3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            filesEntity = dMFile.file;
        }
        if ((i3 & 2) != 0) {
            list = dMFile.recordings;
        }
        if ((i3 & 4) != 0) {
            list2 = dMFile.transcriptions;
        }
        if ((i3 & 8) != 0) {
            list3 = dMFile.translations;
        }
        return dMFile.copy(filesEntity, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FilesEntity getFile() {
        return this.file;
    }

    public final List<RecordingsEntity> component2() {
        return this.recordings;
    }

    public final List<TranscriptionEntity> component3() {
        return this.transcriptions;
    }

    public final List<TranslationEntity> component4() {
        return this.translations;
    }

    public final DMFile copy(FilesEntity file, List<RecordingsEntity> recordings, List<TranscriptionEntity> transcriptions, List<TranslationEntity> translations) {
        h.g(file, "file");
        h.g(recordings, "recordings");
        h.g(transcriptions, "transcriptions");
        h.g(translations, "translations");
        return new DMFile(file, recordings, transcriptions, translations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DMFile)) {
            return false;
        }
        DMFile dMFile = (DMFile) other;
        return h.b(this.file, dMFile.file) && h.b(this.recordings, dMFile.recordings) && h.b(this.transcriptions, dMFile.transcriptions) && h.b(this.translations, dMFile.translations);
    }

    public final long getCreatedTime() {
        return this.file.getCreatedTime();
    }

    public final a getDevice() {
        return this.device;
    }

    public final long getDeviceId() {
        return this.file.getDeviceId();
    }

    public final FilesEntity getFile() {
        return this.file;
    }

    public final String getFileId() {
        return this.file.getId();
    }

    public final String getFileName() {
        return this.file.getName();
    }

    public final long getFileSize() {
        return this.file.getFileSize();
    }

    public final int getRecordingCount() {
        return this.recordings.size();
    }

    public final List<RecordingsEntity> getRecordings() {
        return this.recordings;
    }

    public final int getTotalAssociatedCount() {
        return getTranslationCount() + getTranscriptionCount() + getRecordingCount();
    }

    public final int getTranscriptionCount() {
        return this.transcriptions.size();
    }

    public final List<TranscriptionEntity> getTranscriptions() {
        return this.transcriptions;
    }

    public final int getTranslationCount() {
        return this.translations.size();
    }

    public final List<TranslationEntity> getTranslations() {
        return this.translations;
    }

    public final boolean hasAssociatedData() {
        return (this.recordings.isEmpty() && this.transcriptions.isEmpty() && this.translations.isEmpty()) ? false : true;
    }

    public int hashCode() {
        return this.translations.hashCode() + o.e(this.transcriptions, o.e(this.recordings, this.file.hashCode() * 31, 31), 31);
    }

    public final void setDevice(a aVar) {
        this.device = aVar;
    }

    public final void setFile(FilesEntity filesEntity) {
        h.g(filesEntity, "<set-?>");
        this.file = filesEntity;
    }

    public String toString() {
        return "DMFile(file=" + this.file + ", recordings=" + this.recordings + ", transcriptions=" + this.transcriptions + ", translations=" + this.translations + ")";
    }

    public DMFile(FilesEntity filesEntity, List list, List list2, List list3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(filesEntity, (i3 & 2) != 0 ? EmptyList.INSTANCE : list, (i3 & 4) != 0 ? EmptyList.INSTANCE : list2, (i3 & 8) != 0 ? EmptyList.INSTANCE : list3);
    }
}
