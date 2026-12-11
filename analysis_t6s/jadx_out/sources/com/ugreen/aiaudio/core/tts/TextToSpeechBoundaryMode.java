package com.ugreen.aiaudio.core.tts;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ugreen/aiaudio/core/tts/TextToSpeechBoundaryMode;", "", "<init>", "(Ljava/lang/String;I)V", "NO_SPLIT", "SPLIT_AT_LIMIT", "EVERY_PUNCTUATION", "EVERY_SENTENCE", "ai-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TextToSpeechBoundaryMode {
    NO_SPLIT,
    SPLIT_AT_LIMIT,
    EVERY_PUNCTUATION,
    EVERY_SENTENCE;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
