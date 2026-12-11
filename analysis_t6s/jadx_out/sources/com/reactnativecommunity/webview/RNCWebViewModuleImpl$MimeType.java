package com.reactnativecommunity.webview;

import com.luck.picture.lib.config.PictureMimeType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
enum RNCWebViewModuleImpl$MimeType {
    DEFAULT("*/*"),
    IMAGE(PictureMimeType.MIME_TYPE_PREFIX_IMAGE),
    VIDEO(PictureMimeType.MIME_TYPE_PREFIX_VIDEO);

    private final String value;

    RNCWebViewModuleImpl$MimeType(String str) {
        this.value = str;
    }
}
