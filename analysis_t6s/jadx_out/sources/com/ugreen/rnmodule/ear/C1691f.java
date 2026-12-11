package com.ugreen.rnmodule.ear;

import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.NativeDownloadTaskData;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1691f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29590a;

    public /* synthetic */ C1691f(int i3) {
        this.f29590a = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f29590a) {
            case 0:
                return UGRNAIAssistantModule.C16461.invokeSuspend$lambda$0((kotlin.m) obj);
            case 1:
                return UGRNAIAssistantModule.C16471.invokeSuspend$lambda$0((kotlin.m) obj);
            case 2:
                return UGRNAIAssistantModule.C16491.invokeSuspend$lambda$0((kotlin.m) obj);
            case 3:
                return UGRNAIAssistantModule.C16501.invokeSuspend$lambda$0((kotlin.m) obj);
            case 4:
                return UGRNAIAssistantModule.C16531.invokeSuspend$lambda$0((kotlin.m) obj);
            case 5:
                return UGRNAIAssistantModule.C16572.invokeSuspend$lambda$0((kotlin.m) obj);
            case 6:
                return UGRNAIAssistantModule.C16572.invokeSuspend$lambda$3((kotlin.m) obj);
            case 7:
                return UGRNAIAssistantModule.C16572.invokeSuspend$lambda$2$lambda$1((kotlin.m) obj);
            case 8:
                return UGRNAIAssistantModule$startRecording$2$2$2.invokeSuspend$lambda$0((kotlin.m) obj);
            case 9:
                return UGRNAIAssistantModule.C16591.invokeSuspend$lambda$0((kotlin.m) obj);
            case 10:
                return UGRNAiBridge.AnonymousClass1.invokeSuspend$lambda$1((kotlin.m) obj);
            case 11:
                return EarMappersKt.toWritableMap((NativeDownloadTaskData) obj);
            case 12:
                return UGRNDownloadModule.AnonymousClass2.invokeSuspend$lambda$3$lambda$2((NativeDownloadTaskData) obj);
            case 13:
                return UGRNLogModule.AnonymousClass1.invokeSuspend$lambda$1(((Integer) obj).intValue());
            case 14:
                return UGRNLogModule.AnonymousClass1.invokeSuspend$lambda$2((kotlin.m) obj);
            case 15:
                return EarMappersKt.toDownloadDataWritableArray((List) obj);
            case 16:
                return UGRNWhiteNoiseModule.AnonymousClass1.invokeSuspend$lambda$3$lambda$2((List) obj);
            case 17:
                return EarMappersKt.toWhiteNoiseWritableArray((List) obj);
            case 18:
                return UGRNWhiteNoiseModule.C16831.invokeSuspend$lambda$3$lambda$2((List) obj);
            case 19:
                return UGRNWhiteNoiseModule.AnonymousClass2.invokeSuspend$lambda$2$lambda$1((String) obj);
            case 20:
                return UGRNWhiteNoiseModule.AnonymousClass2.invokeSuspend$lambda$4$lambda$3((String) obj);
            case 21:
                return UGRNWhiteNoiseModule.AnonymousClass3.invokeSuspend$lambda$2$lambda$1((String) obj);
            case 22:
                return UGRNWhiteNoiseModule.AnonymousClass3.invokeSuspend$lambda$4$lambda$3((String) obj);
            case 23:
                return UGRNAIAssistantModule.cancelTranslate$lambda$9((kotlin.m) obj);
            case 24:
                return UGRNAIAssistantModule.startSummary$lambda$10((kotlin.m) obj);
            case 25:
                return UGRNAIAssistantModule.startSummary$lambda$12((kotlin.m) obj);
            case 26:
                return UGRNAIAssistantModule.cancelSummary$lambda$13((kotlin.m) obj);
            case 27:
                return UGRNAIAssistantModule.startAuthentication$lambda$2((kotlin.m) obj);
            case 28:
                return UGRNAIAssistantModule.playWithText$lambda$15((kotlin.m) obj);
            default:
                return UGRNAIAssistantModule.init$lambda$1$lambda$0((kotlin.m) obj);
        }
    }
}
