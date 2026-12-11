package com.ugreen.db.room.base.dao.datamanager;

import androidx.room.RoomDatabase;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.List;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1511i extends androidx.room.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27939a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1511i(RoomDatabase roomDatabase, int i3) {
        super(roomDatabase);
        this.f27939a = i3;
    }

    @Override // androidx.room.j
    public final void bind(T0.e eVar, Object obj) {
        String str;
        String str2;
        String str3;
        switch (this.f27939a) {
            case 0:
                RecordingsEntity recordingsEntity = (RecordingsEntity) obj;
                eVar.L(1, recordingsEntity.getId());
                eVar.H(2, recordingsEntity.getUuid());
                eVar.H(3, recordingsEntity.getFileId());
                if (recordingsEntity.getProviderFileId() == null) {
                    eVar.W(4);
                } else {
                    eVar.L(4, recordingsEntity.getProviderFileId().longValue());
                }
                if (recordingsEntity.getAiType() == null) {
                    eVar.W(5);
                } else {
                    eVar.L(5, recordingsEntity.getAiType().intValue());
                }
                p281x9.w type = recordingsEntity.getType();
                String str4 = null;
                Integer numValueOf = type != null ? Integer.valueOf(type.f38456a) : null;
                if (numValueOf == null) {
                    eVar.W(6);
                } else {
                    eVar.L(6, numValueOf.intValue());
                }
                if (recordingsEntity.getNameIndex() == null) {
                    eVar.W(7);
                } else {
                    eVar.L(7, recordingsEntity.getNameIndex().intValue());
                }
                eVar.L(8, recordingsEntity.getStartTime());
                eVar.L(9, recordingsEntity.getDuration());
                if (recordingsEntity.getExtra() != null) {
                    p281x9.b dataExtra = recordingsEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra, "dataExtra");
                    str4 = dataExtra.f38432a;
                }
                if (str4 == null) {
                    eVar.W(10);
                } else {
                    eVar.H(10, str4);
                }
                eVar.L(11, recordingsEntity.getId());
                break;
            case 1:
                TranscriptionEntity transcriptionEntity = (TranscriptionEntity) obj;
                eVar.L(1, transcriptionEntity.getId());
                eVar.H(2, transcriptionEntity.getFileId());
                eVar.L(3, transcriptionEntity.getRecordingId());
                eVar.H(4, transcriptionEntity.getUuid());
                if (transcriptionEntity.getText() == null) {
                    eVar.W(5);
                } else {
                    eVar.H(5, transcriptionEntity.getText());
                }
                if (transcriptionEntity.getTextList() == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, transcriptionEntity.getTextList());
                }
                if (transcriptionEntity.getSummary() == null) {
                    eVar.W(7);
                } else {
                    eVar.H(7, transcriptionEntity.getSummary());
                }
                if (transcriptionEntity.getMindMap() == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, transcriptionEntity.getMindMap());
                }
                if (transcriptionEntity.getModelCode() == null) {
                    eVar.W(9);
                } else {
                    eVar.H(9, transcriptionEntity.getModelCode());
                }
                if (transcriptionEntity.getModelName() == null) {
                    eVar.W(10);
                } else {
                    eVar.H(10, transcriptionEntity.getModelName());
                }
                eVar.L(11, transcriptionEntity.getUseKeyPointContentSummary());
                if (transcriptionEntity.getInputLanguage() == null) {
                    eVar.W(12);
                } else {
                    eVar.H(12, transcriptionEntity.getInputLanguage());
                }
                if (transcriptionEntity.getOutputLanguage() == null) {
                    eVar.W(13);
                } else {
                    eVar.H(13, transcriptionEntity.getOutputLanguage());
                }
                if (transcriptionEntity.getExtra() == null) {
                    str = null;
                } else {
                    p281x9.b dataExtra2 = transcriptionEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra2, "dataExtra");
                    str = dataExtra2.f38432a;
                }
                if (str == null) {
                    eVar.W(14);
                } else {
                    eVar.H(14, str);
                }
                eVar.L(15, transcriptionEntity.getUpdateTime());
                eVar.L(16, transcriptionEntity.getSummary_updateTime());
                eVar.L(17, transcriptionEntity.getCurIsShowSpk() ? 1L : 0L);
                eVar.L(18, transcriptionEntity.getCreateTime());
                eVar.L(19, transcriptionEntity.getId());
                break;
            case 2:
                FilesEntity filesEntity = (FilesEntity) obj;
                eVar.H(1, filesEntity.getId());
                eVar.H(2, filesEntity.getName());
                String str5 = null;
                Integer num = filesEntity.getType() != null ? 1 : null;
                if (num == null) {
                    eVar.W(3);
                } else {
                    eVar.L(3, num.intValue());
                }
                p281x9.A subType = filesEntity.getSubType();
                Integer numValueOf2 = subType != null ? Integer.valueOf(subType.getValue()) : null;
                if (numValueOf2 == null) {
                    eVar.W(4);
                } else {
                    eVar.L(4, numValueOf2.intValue());
                }
                if (filesEntity.getFilePath() == null) {
                    eVar.W(5);
                } else {
                    eVar.H(5, filesEntity.getFilePath());
                }
                eVar.L(6, filesEntity.getFileSize());
                eVar.L(7, filesEntity.getDeviceId());
                if (filesEntity.getOriginId() == null) {
                    eVar.W(8);
                } else {
                    eVar.L(8, filesEntity.getOriginId().longValue());
                }
                eVar.L(9, filesEntity.getCreatedTime());
                p281x9.o status = filesEntity.getStatus();
                Integer numValueOf3 = status != null ? Integer.valueOf(status.f38449a) : null;
                if (numValueOf3 == null) {
                    eVar.W(10);
                } else {
                    eVar.L(10, numValueOf3.intValue());
                }
                if (filesEntity.getExtra() != null) {
                    p281x9.b dataExtra3 = filesEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra3, "dataExtra");
                    str5 = dataExtra3.f38432a;
                }
                if (str5 == null) {
                    eVar.W(11);
                } else {
                    eVar.H(11, str5);
                }
                eVar.H(12, filesEntity.getId());
                break;
            case 3:
                eVar.H(1, ((FilesEntity) obj).getId());
                break;
            case 4:
                FilesEntity filesEntity2 = (FilesEntity) obj;
                eVar.H(1, filesEntity2.getId());
                eVar.H(2, filesEntity2.getName());
                String str6 = null;
                Integer num2 = filesEntity2.getType() != null ? 1 : null;
                if (num2 == null) {
                    eVar.W(3);
                } else {
                    eVar.L(3, num2.intValue());
                }
                p281x9.A subType2 = filesEntity2.getSubType();
                Integer numValueOf4 = subType2 != null ? Integer.valueOf(subType2.getValue()) : null;
                if (numValueOf4 == null) {
                    eVar.W(4);
                } else {
                    eVar.L(4, numValueOf4.intValue());
                }
                if (filesEntity2.getFilePath() == null) {
                    eVar.W(5);
                } else {
                    eVar.H(5, filesEntity2.getFilePath());
                }
                eVar.L(6, filesEntity2.getFileSize());
                eVar.L(7, filesEntity2.getDeviceId());
                if (filesEntity2.getOriginId() == null) {
                    eVar.W(8);
                } else {
                    eVar.L(8, filesEntity2.getOriginId().longValue());
                }
                eVar.L(9, filesEntity2.getCreatedTime());
                p281x9.o status2 = filesEntity2.getStatus();
                Integer numValueOf5 = status2 != null ? Integer.valueOf(status2.f38449a) : null;
                if (numValueOf5 == null) {
                    eVar.W(10);
                } else {
                    eVar.L(10, numValueOf5.intValue());
                }
                if (filesEntity2.getExtra() != null) {
                    p281x9.b dataExtra4 = filesEntity2.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra4, "dataExtra");
                    str6 = dataExtra4.f38432a;
                }
                if (str6 == null) {
                    eVar.W(11);
                } else {
                    eVar.H(11, str6);
                }
                eVar.H(12, filesEntity2.getId());
                break;
            case 5:
                eVar.L(1, ((RecordingsEntity) obj).getId());
                break;
            case 6:
                RecordingsEntity recordingsEntity2 = (RecordingsEntity) obj;
                eVar.L(1, recordingsEntity2.getId());
                eVar.H(2, recordingsEntity2.getUuid());
                eVar.H(3, recordingsEntity2.getFileId());
                if (recordingsEntity2.getProviderFileId() == null) {
                    eVar.W(4);
                } else {
                    eVar.L(4, recordingsEntity2.getProviderFileId().longValue());
                }
                if (recordingsEntity2.getAiType() == null) {
                    eVar.W(5);
                } else {
                    eVar.L(5, recordingsEntity2.getAiType().intValue());
                }
                p281x9.w type2 = recordingsEntity2.getType();
                String str7 = null;
                Integer numValueOf6 = type2 != null ? Integer.valueOf(type2.f38456a) : null;
                if (numValueOf6 == null) {
                    eVar.W(6);
                } else {
                    eVar.L(6, numValueOf6.intValue());
                }
                if (recordingsEntity2.getNameIndex() == null) {
                    eVar.W(7);
                } else {
                    eVar.L(7, recordingsEntity2.getNameIndex().intValue());
                }
                eVar.L(8, recordingsEntity2.getStartTime());
                eVar.L(9, recordingsEntity2.getDuration());
                if (recordingsEntity2.getExtra() != null) {
                    p281x9.b dataExtra5 = recordingsEntity2.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra5, "dataExtra");
                    str7 = dataExtra5.f38432a;
                }
                if (str7 == null) {
                    eVar.W(10);
                } else {
                    eVar.H(10, str7);
                }
                eVar.L(11, recordingsEntity2.getId());
                break;
            case 7:
                eVar.L(1, ((SummaryDetailEntity) obj).getId());
                break;
            case 8:
                SummaryDetailEntity summaryDetailEntity = (SummaryDetailEntity) obj;
                eVar.L(1, summaryDetailEntity.getId());
                eVar.H(2, summaryDetailEntity.getUuid());
                eVar.L(3, summaryDetailEntity.getTranscriptionId());
                eVar.H(4, summaryDetailEntity.getSummaryTemplateId());
                eVar.H(5, summaryDetailEntity.getTargetLanguage());
                eVar.L(6, summaryDetailEntity.getAiType());
                eVar.H(7, summaryDetailEntity.getTaskId());
                if (summaryDetailEntity.getSummary() == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, summaryDetailEntity.getSummary());
                }
                if (summaryDetailEntity.getTitle() == null) {
                    eVar.W(9);
                } else {
                    eVar.H(9, summaryDetailEntity.getTitle());
                }
                eVar.L(10, summaryDetailEntity.getStatus());
                eVar.L(11, summaryDetailEntity.getCreateTime());
                eVar.L(12, summaryDetailEntity.getUpdateTime());
                eVar.L(13, summaryDetailEntity.getId());
                break;
            case 9:
                eVar.L(1, ((TranscriptionEntity) obj).getId());
                break;
            case 10:
                TranscriptionEntity transcriptionEntity2 = (TranscriptionEntity) obj;
                eVar.L(1, transcriptionEntity2.getId());
                eVar.H(2, transcriptionEntity2.getFileId());
                eVar.L(3, transcriptionEntity2.getRecordingId());
                eVar.H(4, transcriptionEntity2.getUuid());
                if (transcriptionEntity2.getText() == null) {
                    eVar.W(5);
                } else {
                    eVar.H(5, transcriptionEntity2.getText());
                }
                if (transcriptionEntity2.getTextList() == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, transcriptionEntity2.getTextList());
                }
                if (transcriptionEntity2.getSummary() == null) {
                    eVar.W(7);
                } else {
                    eVar.H(7, transcriptionEntity2.getSummary());
                }
                if (transcriptionEntity2.getMindMap() == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, transcriptionEntity2.getMindMap());
                }
                if (transcriptionEntity2.getModelCode() == null) {
                    eVar.W(9);
                } else {
                    eVar.H(9, transcriptionEntity2.getModelCode());
                }
                if (transcriptionEntity2.getModelName() == null) {
                    eVar.W(10);
                } else {
                    eVar.H(10, transcriptionEntity2.getModelName());
                }
                eVar.L(11, transcriptionEntity2.getUseKeyPointContentSummary());
                if (transcriptionEntity2.getInputLanguage() == null) {
                    eVar.W(12);
                } else {
                    eVar.H(12, transcriptionEntity2.getInputLanguage());
                }
                if (transcriptionEntity2.getOutputLanguage() == null) {
                    eVar.W(13);
                } else {
                    eVar.H(13, transcriptionEntity2.getOutputLanguage());
                }
                if (transcriptionEntity2.getExtra() == null) {
                    str2 = null;
                } else {
                    p281x9.b dataExtra6 = transcriptionEntity2.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra6, "dataExtra");
                    str2 = dataExtra6.f38432a;
                }
                if (str2 == null) {
                    eVar.W(14);
                } else {
                    eVar.H(14, str2);
                }
                eVar.L(15, transcriptionEntity2.getUpdateTime());
                eVar.L(16, transcriptionEntity2.getSummary_updateTime());
                eVar.L(17, transcriptionEntity2.getCurIsShowSpk() ? 1L : 0L);
                eVar.L(18, transcriptionEntity2.getCreateTime());
                eVar.L(19, transcriptionEntity2.getId());
                break;
            case 11:
                eVar.L(1, ((TranslationEntity) obj).getId());
                break;
            case 12:
                TranslationEntity translationEntity = (TranslationEntity) obj;
                eVar.L(1, translationEntity.getId());
                eVar.H(2, translationEntity.getFileId());
                eVar.H(3, translationEntity.getUuid());
                eVar.L(4, translationEntity.getTranscriptionId());
                eVar.H(5, translationEntity.getLanguage());
                if (translationEntity.getText() == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, translationEntity.getText());
                }
                if (translationEntity.getTextList() == null) {
                    eVar.W(7);
                } else {
                    eVar.H(7, translationEntity.getTextList());
                }
                if (translationEntity.getExtra() == null) {
                    str3 = null;
                } else {
                    p281x9.b dataExtra7 = translationEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra7, "dataExtra");
                    str3 = dataExtra7.f38432a;
                }
                if (str3 == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, str3);
                }
                eVar.L(9, translationEntity.getCreateTime());
                eVar.L(10, translationEntity.getUpdateTime());
                eVar.L(11, translationEntity.getId());
                break;
            case 13:
                eVar.L(1, ((p264v9.a) obj).f37953a);
                break;
            case 14:
                p264v9.a aVar = (p264v9.a) obj;
                eVar.L(1, aVar.f37953a);
                eVar.H(2, aVar.f37954b);
                eVar.H(3, aVar.c);
                eVar.H(4, aVar.f37955d);
                String str8 = aVar.f37956e;
                if (str8 == null) {
                    eVar.W(5);
                } else {
                    eVar.H(5, str8);
                }
                String str9 = aVar.f37957f;
                if (str9 == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, str9);
                }
                String str10 = aVar.f37958g;
                if (str10 == null) {
                    eVar.W(7);
                } else {
                    eVar.H(7, str10);
                }
                p281x9.e eVar2 = aVar.f37959h;
                Integer numValueOf7 = eVar2 != null ? Integer.valueOf(eVar2.f38435a) : null;
                if (numValueOf7 == null) {
                    eVar.W(8);
                } else {
                    eVar.L(8, numValueOf7.intValue());
                }
                p281x9.j jVar = aVar.f37960i;
                Integer numValueOf8 = jVar != null ? Integer.valueOf(jVar.f38440a) : null;
                if (numValueOf8 == null) {
                    eVar.W(9);
                } else {
                    eVar.L(9, numValueOf8.intValue());
                }
                p281x9.b bVar = aVar.j;
                String str11 = bVar != null ? bVar.f38432a : null;
                if (str11 == null) {
                    eVar.W(10);
                } else {
                    eVar.H(10, str11);
                }
                eVar.L(11, aVar.f37953a);
                break;
            case 15:
                eVar.L(1, ((w9.a) obj).f38204a);
                break;
            case 16:
                w9.a aVar2 = (w9.a) obj;
                eVar.L(1, aVar2.f38204a);
                eVar.L(2, aVar2.f38205b);
                eVar.L(3, aVar2.c);
                eVar.V(aVar2.f38206d, 4);
                eVar.V(aVar2.f38207e, 5);
                eVar.L(6, aVar2.f38204a);
                break;
            case 17:
                eVar.L(1, ((w9.b) obj).f38208a);
                break;
            case 18:
                w9.b bVar2 = (w9.b) obj;
                eVar.L(1, bVar2.f38208a);
                eVar.H(2, bVar2.f38209b);
                eVar.H(3, bVar2.c);
                eVar.H(4, bVar2.f38210d.f38461a);
                eVar.H(5, bVar2.f38211e);
                String str12 = bVar2.f38212f;
                if (str12 == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, str12);
                }
                eVar.L(7, bVar2.f38213g);
                String str13 = bVar2.f38214h;
                if (str13 == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, str13);
                }
                String str14 = bVar2.f38215i;
                if (str14 == null) {
                    eVar.W(9);
                } else {
                    eVar.H(9, str14);
                }
                eVar.L(10, bVar2.j);
                eVar.L(11, bVar2.k);
                eVar.L(12, bVar2.f38216l);
                p281x9.l lVar = bVar2.f38217m;
                Integer numValueOf9 = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
                if (numValueOf9 == null) {
                    eVar.W(13);
                } else {
                    eVar.L(13, numValueOf9.intValue());
                }
                List list = bVar2.f38218n;
                String strI0 = list != null ? kotlin.collections.s.I0(list, "|||", null, null, null, 62) : null;
                if (strI0 == null) {
                    eVar.W(14);
                } else {
                    eVar.H(14, strI0);
                }
                eVar.V(bVar2.f38219o, 15);
                eVar.V(bVar2.f38220p, 16);
                eVar.L(17, bVar2.f38208a);
                break;
            case 19:
                eVar.L(1, ((w9.c) obj).f38221a);
                break;
            case 20:
                w9.c cVar = (w9.c) obj;
                eVar.L(1, cVar.f38221a);
                eVar.H(2, cVar.f38222b);
                eVar.H(3, cVar.c);
                eVar.L(4, cVar.f38223d);
                p281x9.l lVar2 = cVar.f38224e;
                Integer numValueOf10 = lVar2 != null ? Integer.valueOf(lVar2.f38445a) : null;
                if (numValueOf10 == null) {
                    eVar.W(5);
                } else {
                    eVar.L(5, numValueOf10.intValue());
                }
                eVar.L(6, cVar.f38225f);
                eVar.L(7, cVar.f38226g ? 1L : 0L);
                eVar.V(cVar.f38227h, 8);
                eVar.V(cVar.f38228i, 9);
                eVar.L(10, cVar.f38221a);
                break;
            case 21:
                eVar.L(1, ((p293y9.b) obj).f39370a);
                break;
            default:
                p293y9.b bVar3 = (p293y9.b) obj;
                eVar.L(1, bVar3.f39370a);
                eVar.H(2, bVar3.f39371b);
                eVar.H(3, bVar3.c);
                eVar.H(4, bVar3.f39372d);
                eVar.L(5, bVar3.f39373e);
                eVar.L(6, bVar3.f39374f);
                eVar.L(7, bVar3.f39375g);
                eVar.H(8, bVar3.f39376h);
                eVar.L(9, bVar3.f39377i);
                eVar.L(10, bVar3.j);
                eVar.H(11, R5.a.t(bVar3.k));
                eVar.H(12, R5.a.u(bVar3.f39378l));
                String str15 = bVar3.f39379m;
                if (str15 == null) {
                    eVar.W(13);
                } else {
                    eVar.H(13, str15);
                }
                eVar.L(14, bVar3.f39380n);
                eVar.L(15, bVar3.f39381o);
                eVar.L(16, bVar3.f39370a);
                break;
        }
    }

    @Override // androidx.room.C
    public final String createQuery() {
        switch (this.f27939a) {
            case 0:
                return "UPDATE OR ABORT `recordings` SET `id` = ?,`uuid` = ?,`file_id` = ?,`provider_file_id` = ?,`ai_type` = ?,`type` = ?,`name_index` = ?,`start_time` = ?,`duration` = ?,`extra` = ? WHERE `id` = ?";
            case 1:
                return "UPDATE OR ABORT `transcription` SET `id` = ?,`file_id` = ?,`recording_id` = ?,`uuid` = ?,`text` = ?,`text_list` = ?,`summary` = ?,`mind_map` = ?,`model_code` = ?,`model_name` = ?,`use_key_point_content_summary` = ?,`input_language` = ?,`output_language` = ?,`extra` = ?,`updateTime` = ?,`summary_updateTime` = ?,`cur_is_show_spk` = ?,`create_time` = ? WHERE `id` = ?";
            case 2:
                return "UPDATE OR ABORT `files` SET `id` = ?,`name` = ?,`type` = ?,`sub_type` = ?,`file_path` = ?,`file_size` = ?,`device_id` = ?,`origin_id` = ?,`created_time` = ?,`status` = ?,`extra` = ? WHERE `id` = ?";
            case 3:
                return "DELETE FROM `files` WHERE `id` = ?";
            case 4:
                return "UPDATE OR ABORT `files` SET `id` = ?,`name` = ?,`type` = ?,`sub_type` = ?,`file_path` = ?,`file_size` = ?,`device_id` = ?,`origin_id` = ?,`created_time` = ?,`status` = ?,`extra` = ? WHERE `id` = ?";
            case 5:
                return "DELETE FROM `recordings` WHERE `id` = ?";
            case 6:
                return "UPDATE OR ABORT `recordings` SET `id` = ?,`uuid` = ?,`file_id` = ?,`provider_file_id` = ?,`ai_type` = ?,`type` = ?,`name_index` = ?,`start_time` = ?,`duration` = ?,`extra` = ? WHERE `id` = ?";
            case 7:
                return "DELETE FROM `summary_detail` WHERE `id` = ?";
            case 8:
                return "UPDATE OR ABORT `summary_detail` SET `id` = ?,`uuid` = ?,`transcription_id` = ?,`summary_template_id` = ?,`target_language` = ?,`ai_type` = ?,`task_id` = ?,`summary` = ?,`title` = ?,`status` = ?,`create_time` = ?,`update_time` = ? WHERE `id` = ?";
            case 9:
                return "DELETE FROM `transcription` WHERE `id` = ?";
            case 10:
                return "UPDATE OR ABORT `transcription` SET `id` = ?,`file_id` = ?,`recording_id` = ?,`uuid` = ?,`text` = ?,`text_list` = ?,`summary` = ?,`mind_map` = ?,`model_code` = ?,`model_name` = ?,`use_key_point_content_summary` = ?,`input_language` = ?,`output_language` = ?,`extra` = ?,`updateTime` = ?,`summary_updateTime` = ?,`cur_is_show_spk` = ?,`create_time` = ? WHERE `id` = ?";
            case 11:
                return "DELETE FROM `translation` WHERE `id` = ?";
            case 12:
                return "UPDATE OR ABORT `translation` SET `id` = ?,`file_id` = ?,`uuid` = ?,`transcription_id` = ?,`language` = ?,`text` = ?,`text_list` = ?,`extra` = ?,`create_time` = ?,`update_time` = ? WHERE `id` = ?";
            case 13:
                return "DELETE FROM `devices` WHERE `id` = ?";
            case 14:
                return "UPDATE OR ABORT `devices` SET `id` = ?,`uuid` = ?,`userId` = ?,`name` = ?,`mac` = ?,`productSerialNo` = ?,`deviceUniqueCode` = ?,`status` = ?,`type` = ?,`extra` = ? WHERE `id` = ?";
            case 15:
                return "DELETE FROM `ug_language_resource_ref` WHERE `id` = ?";
            case 16:
                return "UPDATE OR ABORT `ug_language_resource_ref` SET `id` = ?,`language_pack_id` = ?,`language_software_id` = ?,`create_time` = ?,`update_time` = ? WHERE `id` = ?";
            case 17:
                return "DELETE FROM `ug_language_software` WHERE `id` = ?";
            case 18:
                return "UPDATE OR ABORT `ug_language_software` SET `id` = ?,`software_serial_no` = ?,`resource_url` = ?,`resource_type` = ?,`resource_language` = ?,`resource_path` = ?,`resource_size` = ?,`e_tag` = ?,`resource_md5` = ?,`version_code` = ?,`reference_count` = ?,`downloaded_size` = ?,`state` = ?,`resource_files` = ?,`create_time` = ?,`update_time` = ? WHERE `id` = ?";
            case 19:
                return "DELETE FROM `ug_language_software_packs` WHERE `id` = ?";
            case 20:
                return "UPDATE OR ABORT `ug_language_software_packs` SET `id` = ?,`software_package_serial_no` = ?,`name` = ?,`total_size` = ?,`state` = ?,`progress` = ?,`is_update` = ?,`create_time` = ?,`update_time` = ? WHERE `id` = ?";
            case 21:
                return "DELETE FROM `ug_white_noise` WHERE `id` = ?";
            default:
                return "UPDATE OR ABORT `ug_white_noise` SET `id` = ?,`serialNo` = ?,`name` = ?,`remark` = ?,`status` = ?,`sort` = ?,`type` = ?,`audioFile` = ?,`isRecommend` = ?,`recommendSort` = ?,`languagesJson` = ?,`imagesJson` = ?,`audioPath` = ?,`createTime` = ?,`updateTime` = ? WHERE `id` = ?";
        }
    }
}
