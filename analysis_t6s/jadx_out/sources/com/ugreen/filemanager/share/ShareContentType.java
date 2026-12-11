package com.ugreen.filemanager.share;

import com.luck.picture.lib.config.SelectMimeType;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/ugreen/filemanager/share/ShareContentType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "TEXT", "IMAGE", "AUDIO", "VIDEO", "FILE", "unisdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ShareContentType {
    TEXT(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE),
    IMAGE(SelectMimeType.SYSTEM_IMAGE),
    AUDIO(SelectMimeType.SYSTEM_AUDIO),
    VIDEO(SelectMimeType.SYSTEM_VIDEO),
    FILE("*/*");

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final String type;

    ShareContentType(String str) {
        this.type = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
