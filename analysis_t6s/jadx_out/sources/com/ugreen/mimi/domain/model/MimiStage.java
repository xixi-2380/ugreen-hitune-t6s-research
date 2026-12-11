package com.ugreen.mimi.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/ugreen/mimi/domain/model/MimiStage;", "", "<init>", "(Ljava/lang/String;I)V", "INITIALIZATION", "IDENTITY", "AUTHENTICATION", "PROCESSING_SESSION", "TEST_RESULTS", "PROCESSOR", "LOGOUT", "mimi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum MimiStage {
    INITIALIZATION,
    IDENTITY,
    AUTHENTICATION,
    PROCESSING_SESSION,
    TEST_RESULTS,
    PROCESSOR,
    LOGOUT;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
