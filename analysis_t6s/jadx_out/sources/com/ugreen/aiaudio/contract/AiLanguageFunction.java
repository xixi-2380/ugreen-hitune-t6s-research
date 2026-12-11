package com.ugreen.aiaudio.contract;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/ugreen/aiaudio/contract/AiLanguageFunction;", "", "", "legacyValue", "<init>", "(Ljava/lang/String;II)V", "I", "getLegacyValue", "()I", "Companion", "com/ugreen/aiaudio/contract/z", "TRANSCRIPTION", "TRANSLATION", "SUMMARY", "ai-contract"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AiLanguageFunction {
    TRANSCRIPTION(1),
    TRANSLATION(2),
    SUMMARY(3);

    private final int legacyValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    public static final C1479z Companion = new C1479z();

    AiLanguageFunction(int i3) {
        this.legacyValue = i3;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getLegacyValue() {
        return this.legacyValue;
    }
}
