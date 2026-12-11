package com.ugreen.db.room.base.dao.datamanager;

import com.ugreen.db.room.base.model.datamanager.FilesEntity;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import com.ugreen.db.room.base.model.datamanager.TranslationEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$IntRef;
import p281x9.C2185a;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1503a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r5.deleteTranslationByIdInternal(r6, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(com.ugreen.db.room.base.dao.datamanager.DMDao r5, long r6, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof com.ugreen.db.room.base.dao.datamanager.DMDao.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.ugreen.db.room.base.dao.datamanager.DMDao$deleteTranslationAndUpdateFileStatus$1 r0 = (com.ugreen.db.room.base.dao.datamanager.DMDao.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.db.room.base.dao.datamanager.DMDao$deleteTranslationAndUpdateFileStatus$1 r0 = new com.ugreen.db.room.base.dao.datamanager.DMDao$deleteTranslationAndUpdateFileStatus$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r8)
            goto L5c
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            long r6 = r0.J$0
            java.lang.Object r5 = r0.L$0
            com.ugreen.db.room.base.dao.datamanager.DMDao r5 = (com.ugreen.db.room.base.dao.datamanager.DMDao) r5
            kotlin.f.b(r8)
            goto L4c
        L3c:
            kotlin.f.b(r8)
            r0.L$0 = r5
            r0.J$0 = r6
            r0.label = r4
            java.lang.Object r8 = r5.getTranslationByIdInternal(r6, r0)
            if (r8 != r1) goto L4c
            goto L5b
        L4c:
            com.ugreen.db.room.base.model.datamanager.TranslationEntity r8 = (com.ugreen.db.room.base.model.datamanager.TranslationEntity) r8
            if (r8 == 0) goto L5c
            r8 = 0
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r5 = r5.deleteTranslationByIdInternal(r6, r0)
            if (r5 != r1) goto L5c
        L5b:
            return r1
        L5c:
            kotlin.m r5 = kotlin.m.f33901a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.datamanager.AbstractC1503a.a(com.ugreen.db.room.base.dao.datamanager.DMDao, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object b(r rVar, FilesEntity filesEntity, Continuation continuation) {
        FilesDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof FilesDao.AnonymousClass1) {
            anonymousClass1 = (FilesDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new FilesDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new FilesDao.AnonymousClass1(continuation);
        }
        Object byStrId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(byStrId);
            String id2 = filesEntity.getId();
            anonymousClass1.label = 1;
            byStrId = rVar.getByStrId(id2, anonymousClass1);
            if (byStrId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byStrId);
        }
        return Boolean.valueOf(byStrId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object c(E e10, RecordingsEntity recordingsEntity, Continuation continuation) {
        RecordingsDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof RecordingsDao.AnonymousClass1) {
            anonymousClass1 = (RecordingsDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new RecordingsDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new RecordingsDao.AnonymousClass1(continuation);
        }
        Object byId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(byId);
            long id2 = recordingsEntity.getId();
            anonymousClass1.label = 1;
            byId = e10.getById(id2, anonymousClass1);
            if (byId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byId);
        }
        return Boolean.valueOf(byId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object d(O o3, SummaryDetailEntity summaryDetailEntity, Continuation continuation) {
        SummaryDetailDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof SummaryDetailDao.AnonymousClass1) {
            anonymousClass1 = (SummaryDetailDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new SummaryDetailDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new SummaryDetailDao.AnonymousClass1(continuation);
        }
        Object byId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(byId);
            long id2 = summaryDetailEntity.getId();
            anonymousClass1.label = 1;
            byId = o3.getById(id2, anonymousClass1);
            if (byId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byId);
        }
        return Boolean.valueOf(byId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object e(V v3, TranscriptionEntity transcriptionEntity, Continuation continuation) {
        TranscriptionDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof TranscriptionDao.AnonymousClass1) {
            anonymousClass1 = (TranscriptionDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new TranscriptionDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new TranscriptionDao.AnonymousClass1(continuation);
        }
        Object byId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(byId);
            long id2 = transcriptionEntity.getId();
            anonymousClass1.label = 1;
            byId = v3.getById(id2, anonymousClass1);
            if (byId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byId);
        }
        return Boolean.valueOf(byId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object f(a0 a0Var, TranslationEntity translationEntity, Continuation continuation) {
        TranslationDao.AnonymousClass1 anonymousClass1;
        if (continuation instanceof TranslationDao.AnonymousClass1) {
            anonymousClass1 = (TranslationDao.AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new TranslationDao.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new TranslationDao.AnonymousClass1(continuation);
        }
        Object byId = anonymousClass1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            kotlin.f.b(byId);
            long id2 = translationEntity.getId();
            anonymousClass1.label = 1;
            byId = a0Var.getById(id2, anonymousClass1);
            if (byId == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(byId);
        }
        return Boolean.valueOf(byId != null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object g(TranscriptionDao transcriptionDao, TranscriptionEntity transcriptionEntity, Continuation continuation) {
        TranscriptionDao.C15011 c15011;
        if (continuation instanceof TranscriptionDao.C15011) {
            c15011 = (TranscriptionDao.C15011) continuation;
            int i3 = c15011.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15011.label = i3 - Integer.MIN_VALUE;
            } else {
                c15011 = new TranscriptionDao.C15011(continuation);
            }
        } else {
            c15011 = new TranscriptionDao.C15011(continuation);
        }
        Object obj = c15011.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15011.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            String fileId = transcriptionEntity.getFileId();
            c15011.L$0 = transcriptionDao;
            c15011.L$1 = transcriptionEntity;
            c15011.label = 1;
            if (transcriptionDao.deleteByFileId(fileId, c15011) != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        transcriptionEntity = (TranscriptionEntity) c15011.L$1;
        transcriptionDao = (TranscriptionDao) c15011.L$0;
        kotlin.f.b(obj);
        c15011.L$0 = null;
        c15011.L$1 = null;
        c15011.label = 2;
        Object objInsert = transcriptionDao.insert(transcriptionEntity, c15011);
        return objInsert == coroutineSingletons ? coroutineSingletons : objInsert;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r5.insert(r6, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object h(com.ugreen.db.room.base.dao.datamanager.TranslationDao r5, com.ugreen.db.room.base.model.datamanager.TranslationEntity r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.ugreen.db.room.base.dao.datamanager.TranslationDao.C15021
            if (r0 == 0) goto L13
            r0 = r7
            com.ugreen.db.room.base.dao.datamanager.TranslationDao$insertAndRemoveByFileId$1 r0 = (com.ugreen.db.room.base.dao.datamanager.TranslationDao.C15021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.db.room.base.dao.datamanager.TranslationDao$insertAndRemoveByFileId$1 r0 = new com.ugreen.db.room.base.dao.datamanager.TranslationDao$insertAndRemoveByFileId$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.f.b(r7)
            goto L61
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.Object r5 = r0.L$1
            r6 = r5
            com.ugreen.db.room.base.model.datamanager.TranslationEntity r6 = (com.ugreen.db.room.base.model.datamanager.TranslationEntity) r6
            java.lang.Object r5 = r0.L$0
            com.ugreen.db.room.base.dao.datamanager.TranslationDao r5 = (com.ugreen.db.room.base.dao.datamanager.TranslationDao) r5
            kotlin.f.b(r7)
            goto L53
        L3f:
            kotlin.f.b(r7)
            java.lang.String r7 = r6.getFileId()
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.deleteByFileId(r7, r0)
            if (r7 != r1) goto L53
            goto L60
        L53:
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r5 = r5.insert(r6, r0)
            if (r5 != r1) goto L61
        L60:
            return r1
        L61:
            kotlin.m r5 = kotlin.m.f33901a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.datamanager.AbstractC1503a.h(com.ugreen.db.room.base.dao.datamanager.TranslationDao, com.ugreen.db.room.base.model.datamanager.TranslationEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object i(RecordingsDao recordingsDao, RecordingsEntity recordingsEntity, Continuation continuation) {
        RecordingsDao.C14991 c14991;
        if (continuation instanceof RecordingsDao.C14991) {
            c14991 = (RecordingsDao.C14991) continuation;
            int i3 = c14991.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c14991.label = i3 - Integer.MIN_VALUE;
            } else {
                c14991 = new RecordingsDao.C14991(continuation);
            }
        } else {
            c14991 = new RecordingsDao.C14991(continuation);
        }
        Object objInsert = c14991.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c14991.label;
        if (i10 == 0) {
            kotlin.f.b(objInsert);
            c14991.L$0 = recordingsDao;
            c14991.label = 1;
            objInsert = recordingsDao.insert(recordingsEntity, c14991);
            if (objInsert != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objInsert);
            return objInsert;
        }
        recordingsDao = (RecordingsDao) c14991.L$0;
        kotlin.f.b(objInsert);
        long jLongValue = ((Number) objInsert).longValue();
        if (jLongValue <= 0) {
            return null;
        }
        c14991.L$0 = null;
        c14991.label = 2;
        Object byId = recordingsDao.getById(jLongValue, c14991);
        return byId == coroutineSingletons ? coroutineSingletons : byId;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r10 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object j(com.ugreen.db.room.base.dao.datamanager.DMDao r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof com.ugreen.db.room.base.dao.datamanager.DMDao.C14931
            if (r0 == 0) goto L13
            r0 = r10
            com.ugreen.db.room.base.dao.datamanager.DMDao$insertRNTranslation$1 r0 = (com.ugreen.db.room.base.dao.datamanager.DMDao.C14931) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.db.room.base.dao.datamanager.DMDao$insertRNTranslation$1 r0 = new com.ugreen.db.room.base.dao.datamanager.DMDao$insertRNTranslation$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            kotlin.f.b(r10)
            goto L5a
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            java.lang.Object r6 = r0.L$0
            com.ugreen.db.room.base.dao.datamanager.DMDao r6 = (com.ugreen.db.room.base.dao.datamanager.DMDao) r6
            kotlin.f.b(r10)
            goto L49
        L3b:
            kotlin.f.b(r10)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r10 = r6.internalInsertRNTranslation(r7, r8, r9, r0)
            if (r10 != r1) goto L49
            goto L59
        L49:
            java.lang.Number r10 = (java.lang.Number) r10
            long r7 = r10.longValue()
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r10 = r6.getTranslationByIdInternal(r7, r0)
            if (r10 != r1) goto L5a
        L59:
            return r1
        L5a:
            com.ugreen.db.room.base.model.datamanager.TranslationEntity r10 = (com.ugreen.db.room.base.model.datamanager.TranslationEntity) r10
            if (r10 == 0) goto L63
            java.lang.String r6 = r10.getUuid()
            return r6
        L63:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.datamanager.AbstractC1503a.j(com.ugreen.db.room.base.dao.datamanager.DMDao, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static Object k(DMDao dMDao, String str, String str2, String str3, Continuation continuation) {
        DMDao.C14941 c14941;
        String str4;
        String str5;
        String str6;
        DMDao dMDao2 = dMDao;
        if (continuation instanceof DMDao.C14941) {
            c14941 = (DMDao.C14941) continuation;
            int i3 = c14941.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c14941.label = i3 - Integer.MIN_VALUE;
            } else {
                c14941 = new DMDao.C14941(continuation);
            }
        } else {
            c14941 = new DMDao.C14941(continuation);
        }
        Object obj = c14941.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c14941.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            RecordingsEntity recordingEntityByUUID = dMDao.getRecordingEntityByUUID(str);
            if (recordingEntityByUUID == null) {
                throw new IllegalStateException(D0.c.k("录音记录不存在: ", str));
            }
            String fileId = recordingEntityByUUID.getFileId();
            c14941.L$0 = dMDao2;
            c14941.L$1 = str2;
            c14941.L$2 = str3;
            c14941.L$3 = fileId;
            c14941.label = 1;
            Object transcriptionByFileId = dMDao2.getTranscriptionByFileId(fileId, c14941);
            if (transcriptionByFileId != coroutineSingletons) {
                str4 = fileId;
                str5 = str2;
                obj = transcriptionByFileId;
                str6 = str3;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        String str7 = (String) c14941.L$3;
        String str8 = (String) c14941.L$2;
        String str9 = (String) c14941.L$1;
        DMDao dMDao3 = (DMDao) c14941.L$0;
        kotlin.f.b(obj);
        str4 = str7;
        str6 = str8;
        str5 = str9;
        dMDao2 = dMDao3;
        TranscriptionEntity transcriptionEntity = (TranscriptionEntity) obj;
        if (transcriptionEntity == null) {
            throw new IllegalStateException(D0.c.k("转写记录不存在: fileId=", str4));
        }
        TranslationEntity translationEntity = new TranslationEntity(0L, str4, null, transcriptionEntity.getId(), str5, null, str6, C2185a.c, 0L, 0L, 805, null);
        c14941.L$0 = null;
        c14941.L$1 = null;
        c14941.L$2 = null;
        c14941.L$3 = null;
        c14941.label = 2;
        Object objInsertTranslationInternal = dMDao2.insertTranslationInternal(translationEntity, c14941);
        return objInsertTranslationInternal == coroutineSingletons ? coroutineSingletons : objInsertTranslationInternal;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static Object l(DMDao dMDao, p281x9.w wVar, String str, int i3, int i10, Continuation continuation) {
        DMDao.C14951 c14951;
        Object objQueryRNAudioRecordListInternal;
        p281x9.w wVar2;
        String str2;
        int i11;
        int i12;
        List list;
        int iIntValue;
        int i13;
        int i14 = i3;
        if (continuation instanceof DMDao.C14951) {
            c14951 = (DMDao.C14951) continuation;
            int i15 = c14951.label;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c14951.label = i15 - Integer.MIN_VALUE;
            } else {
                c14951 = new DMDao.C14951(continuation);
            }
        } else {
            c14951 = new DMDao.C14951(continuation);
        }
        DMDao.C14951 c14952 = c14951;
        Object obj = c14952.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i16 = c14952.label;
        p281x9.n nVar = p281x9.n.f38448b;
        if (i16 == 0) {
            kotlin.f.b(obj);
            int i17 = (i14 - 1) * i10;
            c14952.L$0 = dMDao;
            c14952.L$1 = wVar;
            c14952.L$2 = str;
            c14952.I$0 = i14;
            c14952.I$1 = i10;
            c14952.label = 1;
            List listH = kotlin.reflect.full.a.H(nVar);
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(listH));
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((p281x9.n) it.next()).f38449a));
            }
            objQueryRNAudioRecordListInternal = dMDao.queryRNAudioRecordListInternal(wVar, str, i10, i17, arrayList, c14952);
            if (objQueryRNAudioRecordListInternal != coroutineSingletons) {
                wVar2 = wVar;
                str2 = str;
                i11 = i10;
            }
            return coroutineSingletons;
        }
        if (i16 == 1) {
            int i18 = c14952.I$1;
            i14 = c14952.I$0;
            str2 = (String) c14952.L$2;
            wVar2 = (p281x9.w) c14952.L$1;
            DMDao dMDao2 = (DMDao) c14952.L$0;
            kotlin.f.b(obj);
            objQueryRNAudioRecordListInternal = obj;
            i11 = i18;
            dMDao = dMDao2;
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i12 = c14952.I$1;
            i14 = c14952.I$0;
            list = (List) c14952.L$0;
            kotlin.f.b(obj);
        }
        iIntValue = ((Number) obj).intValue();
        if (i12 > 0) {
            i13 = ((iIntValue + i12) - 1) / i12;
        } else {
            i13 = 0;
        }
        return new C1522u(list, iIntValue, i14, i13);
        List list2 = (List) objQueryRNAudioRecordListInternal;
        c14952.L$0 = list2;
        c14952.L$1 = null;
        c14952.L$2 = null;
        c14952.I$0 = i14;
        c14952.I$1 = i11;
        c14952.label = 2;
        List listH2 = kotlin.reflect.full.a.H(nVar);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(listH2));
        Iterator it2 = listH2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((p281x9.n) it2.next()).f38449a));
        }
        Object objQueryRNAudioRecordCount = dMDao.queryRNAudioRecordCount(wVar2, str2, arrayList2, c14952);
        if (objQueryRNAudioRecordCount != coroutineSingletons) {
            int i19 = i11;
            obj = objQueryRNAudioRecordCount;
            i12 = i19;
            list = list2;
            iIntValue = ((Number) obj).intValue();
            if (i12 > 0) {
                i13 = ((iIntValue + i12) - 1) / i12;
            } else {
                i13 = 0;
            }
            return new C1522u(list, iIntValue, i14, i13);
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object m(FilesDao filesDao, String str, String str2, Continuation continuation) {
        FilesDao.C14981 c14981;
        if (continuation instanceof FilesDao.C14981) {
            c14981 = (FilesDao.C14981) continuation;
            int i3 = c14981.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c14981.label = i3 - Integer.MIN_VALUE;
            } else {
                c14981 = new FilesDao.C14981(continuation);
            }
        } else {
            c14981 = new FilesDao.C14981(continuation);
        }
        Object obj = c14981.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c14981.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            c14981.L$0 = filesDao;
            c14981.L$1 = str;
            c14981.label = 1;
            if (filesDao.updateFileNameInternal(str, str2, c14981) != coroutineSingletons) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return obj;
        }
        str = (String) c14981.L$1;
        filesDao = (FilesDao) c14981.L$0;
        kotlin.f.b(obj);
        c14981.L$0 = null;
        c14981.L$1 = null;
        c14981.label = 2;
        Object byStrId = filesDao.getByStrId(str, c14981);
        return byStrId == coroutineSingletons ? coroutineSingletons : byStrId;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x0125  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static Object n(DMDao dMDao, String str, String str2, String str3, Continuation continuation) {
        DMDao.C14961 c14961;
        RecordingsEntity recordingEntityByUUID;
        int i3;
        Ref$IntRef ref$IntRef;
        String str4;
        FilesEntity fileById;
        int i10;
        Object objUpdateFileInternal;
        String str5;
        RecordingsEntity recordingsEntity;
        Ref$IntRef ref$IntRef2;
        TranscriptionEntity transcriptionByRecordId;
        int i11;
        Object objUpdateTranscriptionInternal;
        int i12;
        Ref$IntRef ref$IntRef3;
        Ref$IntRef ref$IntRef4;
        DMDao dMDao2 = dMDao;
        if (continuation instanceof DMDao.C14961) {
            c14961 = (DMDao.C14961) continuation;
            int i13 = c14961.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c14961.label = i13 - Integer.MIN_VALUE;
            } else {
                c14961 = new DMDao.C14961(continuation);
            }
        } else {
            c14961 = new DMDao.C14961(continuation);
        }
        Object obj = c14961.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = c14961.label;
        if (i14 != 0) {
            if (i14 == 1) {
                int i15 = c14961.I$0;
                ref$IntRef = (Ref$IntRef) c14961.L$4;
                Ref$IntRef ref$IntRef5 = (Ref$IntRef) c14961.L$3;
                RecordingsEntity recordingsEntity2 = (RecordingsEntity) c14961.L$2;
                str5 = (String) c14961.L$1;
                DMDao dMDao3 = (DMDao) c14961.L$0;
                kotlin.f.b(obj);
                i10 = i15;
                dMDao2 = dMDao3;
                recordingsEntity = recordingsEntity2;
                ref$IntRef2 = ref$IntRef5;
                objUpdateFileInternal = obj;
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = c14961.I$0;
                ref$IntRef4 = (Ref$IntRef) c14961.L$1;
                ref$IntRef3 = (Ref$IntRef) c14961.L$0;
                kotlin.f.b(obj);
            }
            ref$IntRef4.element = ((Number) obj).intValue() + i12;
            ref$IntRef = ref$IntRef3;
            i3 = ref$IntRef.element;
            return new Integer(i3);
        }
        kotlin.f.b(obj);
        recordingEntityByUUID = dMDao.getRecordingEntityByUUID(str);
        if (recordingEntityByUUID != null) {
            ref$IntRef = new Ref$IntRef();
            RecordingsEntity recordingsEntity3 = str2.length() > 0 ? recordingEntityByUUID : null;
            if (recordingsEntity3 == null || (fileById = dMDao2.getFileById(recordingsEntity3.getFileId())) == null) {
                str4 = str3;
                if (str4.length() <= 0) {
                    recordingEntityByUUID = null;
                }
                if (recordingEntityByUUID != null && (transcriptionByRecordId = dMDao2.getTranscriptionByRecordId(recordingEntityByUUID.getId())) != null) {
                    i11 = ref$IntRef.element;
                    TranscriptionEntity transcriptionEntityCopy$default = TranscriptionEntity.copy$default(transcriptionByRecordId, 0L, null, 0L, null, null, null, str4, null, null, null, 0, null, null, null, System.currentTimeMillis(), 0L, false, 0L, 245695, null);
                    c14961.L$0 = ref$IntRef;
                    c14961.L$1 = ref$IntRef;
                    c14961.L$2 = null;
                    c14961.L$3 = null;
                    c14961.L$4 = null;
                    c14961.I$0 = i11;
                    c14961.label = 2;
                    objUpdateTranscriptionInternal = dMDao2.updateTranscriptionInternal(transcriptionEntityCopy$default, c14961);
                    if (objUpdateTranscriptionInternal != coroutineSingletons) {
                        obj = objUpdateTranscriptionInternal;
                        i12 = i11;
                        ref$IntRef3 = ref$IntRef;
                        ref$IntRef4 = ref$IntRef3;
                        ref$IntRef4.element = ((Number) obj).intValue() + i12;
                        ref$IntRef = ref$IntRef3;
                    }
                }
                i3 = ref$IntRef.element;
            } else {
                i10 = ref$IntRef.element;
                FilesEntity filesEntityCopy = fileById.copy((2045 & 1) != 0 ? fileById.id : null, (2045 & 2) != 0 ? fileById.name : str2, (2045 & 4) != 0 ? fileById.type : null, (2045 & 8) != 0 ? fileById.subType : null, (2045 & 16) != 0 ? fileById.filePath : null, (2045 & 32) != 0 ? fileById.fileSize : 0L, (2045 & 64) != 0 ? fileById.deviceId : 0L, (2045 & 128) != 0 ? fileById.originId : null, (2045 & 256) != 0 ? fileById.createdTime : 0L, (2045 & 512) != 0 ? fileById.status : null, (2045 & 1024) != 0 ? fileById.extra : null);
                c14961.L$0 = dMDao2;
                c14961.L$1 = str3;
                c14961.L$2 = recordingEntityByUUID;
                c14961.L$3 = ref$IntRef;
                c14961.L$4 = ref$IntRef;
                c14961.I$0 = i10;
                c14961.label = 1;
                objUpdateFileInternal = dMDao2.updateFileInternal(filesEntityCopy, c14961);
                if (objUpdateFileInternal != coroutineSingletons) {
                    str5 = str3;
                    recordingsEntity = recordingEntityByUUID;
                    ref$IntRef2 = ref$IntRef;
                }
            }
            return coroutineSingletons;
        }
        i3 = 0;
        return new Integer(i3);
        ref$IntRef.element = ((Number) objUpdateFileInternal).intValue() + i10;
        ref$IntRef = ref$IntRef2;
        str4 = str5;
        recordingEntityByUUID = recordingsEntity;
        if (str4.length() <= 0) {
            recordingEntityByUUID = null;
        }
        if (recordingEntityByUUID != null) {
            i11 = ref$IntRef.element;
            TranscriptionEntity transcriptionEntityCopy$default2 = TranscriptionEntity.copy$default(transcriptionByRecordId, 0L, null, 0L, null, null, null, str4, null, null, null, 0, null, null, null, System.currentTimeMillis(), 0L, false, 0L, 245695, null);
            c14961.L$0 = ref$IntRef;
            c14961.L$1 = ref$IntRef;
            c14961.L$2 = null;
            c14961.L$3 = null;
            c14961.L$4 = null;
            c14961.I$0 = i11;
            c14961.label = 2;
            objUpdateTranscriptionInternal = dMDao2.updateTranscriptionInternal(transcriptionEntityCopy$default2, c14961);
            if (objUpdateTranscriptionInternal != coroutineSingletons) {
                obj = objUpdateTranscriptionInternal;
                i12 = i11;
                ref$IntRef3 = ref$IntRef;
                ref$IntRef4 = ref$IntRef3;
                ref$IntRef4.element = ((Number) obj).intValue() + i12;
                ref$IntRef = ref$IntRef3;
            }
            return coroutineSingletons;
        }
        i3 = ref$IntRef.element;
        return new Integer(i3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
    
        if (r11 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object o(com.ugreen.db.room.base.dao.datamanager.DMDao r7, com.ugreen.db.room.base.model.datamanager.RecordingsEntity r8, com.ugreen.db.room.base.model.datamanager.TranscriptionEntity r9, com.ugreen.db.room.base.model.datamanager.FilesEntity r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof com.ugreen.db.room.base.dao.datamanager.DMDao.C14971
            if (r0 == 0) goto L13
            r0 = r11
            com.ugreen.db.room.base.dao.datamanager.DMDao$updateRecordingWithTranscription$1 r0 = (com.ugreen.db.room.base.dao.datamanager.DMDao.C14971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.db.room.base.dao.datamanager.DMDao$updateRecordingWithTranscription$1 r0 = new com.ugreen.db.room.base.dao.datamanager.DMDao$updateRecordingWithTranscription$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L55
            if (r2 == r5) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.f.b(r11)
            goto L98
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            java.lang.Object r7 = r0.L$1
            com.ugreen.db.room.base.model.datamanager.FilesEntity r7 = (com.ugreen.db.room.base.model.datamanager.FilesEntity) r7
            java.lang.Object r8 = r0.L$0
            com.ugreen.db.room.base.dao.datamanager.DMDao r8 = (com.ugreen.db.room.base.dao.datamanager.DMDao) r8
            kotlin.f.b(r11)
            goto L7a
        L43:
            java.lang.Object r7 = r0.L$2
            r10 = r7
            com.ugreen.db.room.base.model.datamanager.FilesEntity r10 = (com.ugreen.db.room.base.model.datamanager.FilesEntity) r10
            java.lang.Object r7 = r0.L$1
            r9 = r7
            com.ugreen.db.room.base.model.datamanager.TranscriptionEntity r9 = (com.ugreen.db.room.base.model.datamanager.TranscriptionEntity) r9
            java.lang.Object r7 = r0.L$0
            com.ugreen.db.room.base.dao.datamanager.DMDao r7 = (com.ugreen.db.room.base.dao.datamanager.DMDao) r7
            kotlin.f.b(r11)
            goto L67
        L55:
            kotlin.f.b(r11)
            r0.L$0 = r7
            r0.L$1 = r9
            r0.L$2 = r10
            r0.label = r5
            java.lang.Object r8 = r7.updateRecordingInternal(r8, r0)
            if (r8 != r1) goto L67
            goto L97
        L67:
            if (r9 == 0) goto L87
            r0.L$0 = r7
            r0.L$1 = r10
            r0.L$2 = r6
            r0.label = r4
            java.lang.Object r11 = r7.updateTranscriptionInternal(r9, r0)
            if (r11 != r1) goto L78
            goto L97
        L78:
            r8 = r7
            r7 = r10
        L7a:
            java.lang.Number r11 = (java.lang.Number) r11
            int r9 = r11.intValue()
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            r10 = r7
            r7 = r8
        L87:
            if (r10 == 0) goto La3
            r0.L$0 = r6
            r0.L$1 = r6
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r11 = r7.updateFileInternal(r10, r0)
            if (r11 != r1) goto L98
        L97:
            return r1
        L98:
            java.lang.Number r11 = (java.lang.Number) r11
            int r7 = r11.intValue()
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r7)
        La3:
            kotlin.m r7 = kotlin.m.f33901a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.db.room.base.dao.datamanager.AbstractC1503a.o(com.ugreen.db.room.base.dao.datamanager.DMDao, com.ugreen.db.room.base.model.datamanager.RecordingsEntity, com.ugreen.db.room.base.model.datamanager.TranscriptionEntity, com.ugreen.db.room.base.model.datamanager.FilesEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static Object p(SummaryDetailDao summaryDetailDao, SummaryDetailEntity summaryDetailEntity, Continuation continuation) {
        SummaryDetailDao.C15001 c15001;
        SummaryDetailDao summaryDetailDao2;
        long j;
        SummaryDetailEntity summaryDetailEntity2;
        SummaryDetailEntity summaryDetailEntity3;
        if (continuation instanceof SummaryDetailDao.C15001) {
            c15001 = (SummaryDetailDao.C15001) continuation;
            int i3 = c15001.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c15001.label = i3 - Integer.MIN_VALUE;
            } else {
                c15001 = new SummaryDetailDao.C15001(continuation);
            }
        } else {
            c15001 = new SummaryDetailDao.C15001(continuation);
        }
        SummaryDetailDao.C15001 c15002 = c15001;
        Object obj = c15002.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = c15002.label;
        if (i10 != 0) {
            if (i10 == 1) {
                long j2 = c15002.J$0;
                SummaryDetailEntity summaryDetailEntity4 = (SummaryDetailEntity) c15002.L$1;
                summaryDetailDao2 = (SummaryDetailDao) c15002.L$0;
                kotlin.f.b(obj);
                j = j2;
                summaryDetailEntity2 = summaryDetailEntity4;
            } else {
                if (i10 == 2) {
                    kotlin.f.b(obj);
                    return obj;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                summaryDetailEntity3 = (SummaryDetailEntity) c15002.L$0;
                kotlin.f.b(obj);
            }
            return new Long(summaryDetailEntity3.getId());
        }
        kotlin.f.b(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long transcriptionId = summaryDetailEntity.getTranscriptionId();
        String summaryTemplateId = summaryDetailEntity.getSummaryTemplateId();
        String targetLanguage = summaryDetailEntity.getTargetLanguage();
        int aiType = summaryDetailEntity.getAiType();
        c15002.L$0 = summaryDetailDao;
        c15002.L$1 = summaryDetailEntity;
        c15002.J$0 = jCurrentTimeMillis;
        c15002.label = 1;
        Object bySummaryKey = summaryDetailDao.getBySummaryKey(transcriptionId, summaryTemplateId, targetLanguage, aiType, c15002);
        if (bySummaryKey != coroutineSingletons) {
            summaryDetailDao2 = summaryDetailDao;
            j = jCurrentTimeMillis;
            summaryDetailEntity2 = summaryDetailEntity;
            obj = bySummaryKey;
        }
        return coroutineSingletons;
        SummaryDetailEntity summaryDetailEntity5 = (SummaryDetailEntity) obj;
        if (summaryDetailEntity5 == null) {
            SummaryDetailEntity summaryDetailEntityCopy$default = SummaryDetailEntity.copy$default(summaryDetailEntity2, 0L, null, 0L, null, null, 0, null, null, null, 0, 0L, j, 2047, null);
            c15002.L$0 = null;
            c15002.L$1 = null;
            c15002.label = 2;
            Object objInsert = summaryDetailDao2.insert(summaryDetailEntityCopy$default, c15002);
            if (objInsert != coroutineSingletons) {
                return objInsert;
            }
        } else {
            SummaryDetailEntity summaryDetailEntityCopy$default2 = SummaryDetailEntity.copy$default(summaryDetailEntity2, summaryDetailEntity5.getId(), summaryDetailEntity5.getUuid(), 0L, null, null, 0, null, null, null, 0, summaryDetailEntity5.getCreateTime(), j, 1020, null);
            c15002.L$0 = summaryDetailEntity5;
            c15002.L$1 = null;
            c15002.label = 3;
            if (summaryDetailDao2.update(summaryDetailEntityCopy$default2, c15002) != coroutineSingletons) {
                summaryDetailEntity3 = summaryDetailEntity5;
                return new Long(summaryDetailEntity3.getId());
            }
        }
        return coroutineSingletons;
    }
}
