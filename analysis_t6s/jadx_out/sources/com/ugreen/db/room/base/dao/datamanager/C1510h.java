package com.ugreen.db.room.base.dao.datamanager;

import androidx.room.RoomDatabase;
import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.List;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1510h extends androidx.room.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27938a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1510h(RoomDatabase roomDatabase, int i3) {
        super(roomDatabase);
        this.f27938a = i3;
    }

    @Override // androidx.room.k
    public final void bind(T0.e eVar, Object obj) {
        String str;
        String str2;
        String str3;
        switch (this.f27938a) {
            case 0:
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
                    str = null;
                } else {
                    p281x9.b dataExtra = translationEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra, "dataExtra");
                    str = dataExtra.f38432a;
                }
                if (str == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, str);
                }
                eVar.L(9, translationEntity.getCreateTime());
                eVar.L(10, translationEntity.getUpdateTime());
                break;
            case 1:
                FilesEntity filesEntity = (FilesEntity) obj;
                eVar.H(1, filesEntity.getId());
                eVar.H(2, filesEntity.getName());
                String str4 = null;
                Integer num = filesEntity.getType() != null ? 1 : null;
                if (num == null) {
                    eVar.W(3);
                } else {
                    eVar.L(3, num.intValue());
                }
                p281x9.A subType = filesEntity.getSubType();
                Integer numValueOf = subType != null ? Integer.valueOf(subType.getValue()) : null;
                if (numValueOf == null) {
                    eVar.W(4);
                } else {
                    eVar.L(4, numValueOf.intValue());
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
                Integer numValueOf2 = status != null ? Integer.valueOf(status.f38449a) : null;
                if (numValueOf2 == null) {
                    eVar.W(10);
                } else {
                    eVar.L(10, numValueOf2.intValue());
                }
                if (filesEntity.getExtra() != null) {
                    p281x9.b dataExtra2 = filesEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra2, "dataExtra");
                    str4 = dataExtra2.f38432a;
                }
                if (str4 != null) {
                    eVar.H(11, str4);
                } else {
                    eVar.W(11);
                }
                break;
            case 2:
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
                String str5 = null;
                Integer numValueOf3 = type != null ? Integer.valueOf(type.f38456a) : null;
                if (numValueOf3 == null) {
                    eVar.W(6);
                } else {
                    eVar.L(6, numValueOf3.intValue());
                }
                if (recordingsEntity.getNameIndex() == null) {
                    eVar.W(7);
                } else {
                    eVar.L(7, recordingsEntity.getNameIndex().intValue());
                }
                eVar.L(8, recordingsEntity.getStartTime());
                eVar.L(9, recordingsEntity.getDuration());
                if (recordingsEntity.getExtra() != null) {
                    p281x9.b dataExtra3 = recordingsEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra3, "dataExtra");
                    str5 = dataExtra3.f38432a;
                }
                if (str5 != null) {
                    eVar.H(10, str5);
                } else {
                    eVar.W(10);
                }
                break;
            case 3:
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
                break;
            case 4:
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
                    str2 = null;
                } else {
                    p281x9.b dataExtra4 = transcriptionEntity.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra4, "dataExtra");
                    str2 = dataExtra4.f38432a;
                }
                if (str2 == null) {
                    eVar.W(14);
                } else {
                    eVar.H(14, str2);
                }
                eVar.L(15, transcriptionEntity.getUpdateTime());
                eVar.L(16, transcriptionEntity.getSummary_updateTime());
                eVar.L(17, transcriptionEntity.getCurIsShowSpk() ? 1L : 0L);
                eVar.L(18, transcriptionEntity.getCreateTime());
                break;
            case 5:
                TranslationEntity translationEntity2 = (TranslationEntity) obj;
                eVar.L(1, translationEntity2.getId());
                eVar.H(2, translationEntity2.getFileId());
                eVar.H(3, translationEntity2.getUuid());
                eVar.L(4, translationEntity2.getTranscriptionId());
                eVar.H(5, translationEntity2.getLanguage());
                if (translationEntity2.getText() == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, translationEntity2.getText());
                }
                if (translationEntity2.getTextList() == null) {
                    eVar.W(7);
                } else {
                    eVar.H(7, translationEntity2.getTextList());
                }
                if (translationEntity2.getExtra() == null) {
                    str3 = null;
                } else {
                    p281x9.b dataExtra5 = translationEntity2.getExtra();
                    kotlin.jvm.internal.h.g(dataExtra5, "dataExtra");
                    str3 = dataExtra5.f38432a;
                }
                if (str3 == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, str3);
                }
                eVar.L(9, translationEntity2.getCreateTime());
                eVar.L(10, translationEntity2.getUpdateTime());
                break;
            case 6:
                p264v9.a aVar = (p264v9.a) obj;
                eVar.L(1, aVar.f37953a);
                eVar.H(2, aVar.f37954b);
                eVar.H(3, aVar.c);
                eVar.H(4, aVar.f37955d);
                String str6 = aVar.f37956e;
                if (str6 == null) {
                    eVar.W(5);
                } else {
                    eVar.H(5, str6);
                }
                String str7 = aVar.f37957f;
                if (str7 == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, str7);
                }
                String str8 = aVar.f37958g;
                if (str8 == null) {
                    eVar.W(7);
                } else {
                    eVar.H(7, str8);
                }
                p281x9.e eVar2 = aVar.f37959h;
                Integer numValueOf4 = eVar2 != null ? Integer.valueOf(eVar2.f38435a) : null;
                if (numValueOf4 == null) {
                    eVar.W(8);
                } else {
                    eVar.L(8, numValueOf4.intValue());
                }
                p281x9.j jVar = aVar.f37960i;
                Integer numValueOf5 = jVar != null ? Integer.valueOf(jVar.f38440a) : null;
                if (numValueOf5 == null) {
                    eVar.W(9);
                } else {
                    eVar.L(9, numValueOf5.intValue());
                }
                p281x9.b bVar = aVar.j;
                String str9 = bVar != null ? bVar.f38432a : null;
                if (str9 != null) {
                    eVar.H(10, str9);
                } else {
                    eVar.W(10);
                }
                break;
            case 7:
                w9.a aVar2 = (w9.a) obj;
                eVar.L(1, aVar2.f38204a);
                eVar.L(2, aVar2.f38205b);
                eVar.L(3, aVar2.c);
                eVar.V(aVar2.f38206d, 4);
                eVar.V(aVar2.f38207e, 5);
                break;
            case 8:
                w9.b bVar2 = (w9.b) obj;
                eVar.L(1, bVar2.f38208a);
                eVar.H(2, bVar2.f38209b);
                eVar.H(3, bVar2.c);
                eVar.H(4, bVar2.f38210d.f38461a);
                eVar.H(5, bVar2.f38211e);
                String str10 = bVar2.f38212f;
                if (str10 == null) {
                    eVar.W(6);
                } else {
                    eVar.H(6, str10);
                }
                eVar.L(7, bVar2.f38213g);
                String str11 = bVar2.f38214h;
                if (str11 == null) {
                    eVar.W(8);
                } else {
                    eVar.H(8, str11);
                }
                String str12 = bVar2.f38215i;
                if (str12 == null) {
                    eVar.W(9);
                } else {
                    eVar.H(9, str12);
                }
                eVar.L(10, bVar2.j);
                eVar.L(11, bVar2.k);
                eVar.L(12, bVar2.f38216l);
                p281x9.l lVar = bVar2.f38217m;
                Integer numValueOf6 = lVar != null ? Integer.valueOf(lVar.f38445a) : null;
                if (numValueOf6 == null) {
                    eVar.W(13);
                } else {
                    eVar.L(13, numValueOf6.intValue());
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
                break;
            case 9:
                w9.c cVar = (w9.c) obj;
                eVar.L(1, cVar.f38221a);
                eVar.H(2, cVar.f38222b);
                eVar.H(3, cVar.c);
                eVar.L(4, cVar.f38223d);
                p281x9.l lVar2 = cVar.f38224e;
                Integer numValueOf7 = lVar2 != null ? Integer.valueOf(lVar2.f38445a) : null;
                if (numValueOf7 == null) {
                    eVar.W(5);
                } else {
                    eVar.L(5, numValueOf7.intValue());
                }
                eVar.L(6, cVar.f38225f);
                eVar.L(7, cVar.f38226g ? 1L : 0L);
                eVar.V(cVar.f38227h, 8);
                eVar.V(cVar.f38228i, 9);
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
                String str13 = bVar3.f39379m;
                if (str13 == null) {
                    eVar.W(13);
                } else {
                    eVar.H(13, str13);
                }
                eVar.L(14, bVar3.f39380n);
                eVar.L(15, bVar3.f39381o);
                break;
        }
    }

    @Override // androidx.room.C
    public final String createQuery() {
        switch (this.f27938a) {
            case 0:
                return "INSERT OR REPLACE INTO `translation` (`id`,`file_id`,`uuid`,`transcription_id`,`language`,`text`,`text_list`,`extra`,`create_time`,`update_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `files` (`id`,`name`,`type`,`sub_type`,`file_path`,`file_size`,`device_id`,`origin_id`,`created_time`,`status`,`extra`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `recordings` (`id`,`uuid`,`file_id`,`provider_file_id`,`ai_type`,`type`,`name_index`,`start_time`,`duration`,`extra`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            case 3:
                return "INSERT OR REPLACE INTO `summary_detail` (`id`,`uuid`,`transcription_id`,`summary_template_id`,`target_language`,`ai_type`,`task_id`,`summary`,`title`,`status`,`create_time`,`update_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `transcription` (`id`,`file_id`,`recording_id`,`uuid`,`text`,`text_list`,`summary`,`mind_map`,`model_code`,`model_name`,`use_key_point_content_summary`,`input_language`,`output_language`,`extra`,`updateTime`,`summary_updateTime`,`cur_is_show_spk`,`create_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 5:
                return "INSERT OR REPLACE INTO `translation` (`id`,`file_id`,`uuid`,`transcription_id`,`language`,`text`,`text_list`,`extra`,`create_time`,`update_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR REPLACE INTO `devices` (`id`,`uuid`,`userId`,`name`,`mac`,`productSerialNo`,`deviceUniqueCode`,`status`,`type`,`extra`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
            case 7:
                return "INSERT OR REPLACE INTO `ug_language_resource_ref` (`id`,`language_pack_id`,`language_software_id`,`create_time`,`update_time`) VALUES (nullif(?, 0),?,?,?,?)";
            case 8:
                return "INSERT OR REPLACE INTO `ug_language_software` (`id`,`software_serial_no`,`resource_url`,`resource_type`,`resource_language`,`resource_path`,`resource_size`,`e_tag`,`resource_md5`,`version_code`,`reference_count`,`downloaded_size`,`state`,`resource_files`,`create_time`,`update_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 9:
                return "INSERT OR REPLACE INTO `ug_language_software_packs` (`id`,`software_package_serial_no`,`name`,`total_size`,`state`,`progress`,`is_update`,`create_time`,`update_time`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `ug_white_noise` (`id`,`serialNo`,`name`,`remark`,`status`,`sort`,`type`,`audioFile`,`isRecommend`,`recommendSort`,`languagesJson`,`imagesJson`,`audioPath`,`createTime`,`updateTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }
}
