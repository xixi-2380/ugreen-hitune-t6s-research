package com.ugreen.rnmodule.ear.controller;

import kotlin.text.Regex;

/* JADX INFO: renamed from: com.ugreen.rnmodule.ear.controller.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1688b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f29519a = new Regex("(?i)(authorization\\s*[:=]\\s*)[^\\r\\n,}]+");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Regex f29520b = new Regex("(?i)([?&](?:auth_key|access_token|refresh_token|token|authorization|signature|sign|secret)=)[^&\\s\\\"']+");
    public static final Regex c = new Regex("(?i)([\\\"']?(?:auth_key|access_token|refresh_token|token|authorization|signature|sign|secret|userId|uid|deviceUniqueCode|deviceId|devId|macAddress|mac|recordId|recordTransferId|fileId|audioUrl|filePath|storageKey|objectKey)[\\\"']?\\s*[:=]\\s*)(?:\\\"(?:\\\\.|[^\\\"\\\\])*\\\"|'(?:\\\\.|[^'\\\\])*'|[^,\\s}\\]]+)");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Regex f29521d = new Regex("(?is)([\\\"']?(?:text|recognizedText|translatedText|transcribeResultList|summaryText|summaryContent|content|postData)[\\\"']?\\s*[:=]\\s*)(?:\\\"(?:\\\\.|[^\\\"\\\\])*\\\"|'(?:\\\\.|[^'\\\\])*')");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Regex f29522e = new Regex("(?i)(?<![0-9a-f])(?:[0-9a-f]{2}:){5}[0-9a-f]{2}(?![0-9a-f])");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Regex f29523f = new Regex("(?i)(?<![0-9a-f])[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}(?![0-9a-f])");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Regex f29524g = new Regex("(?i)(?:/data/(?:user/\\d+|data)/|/storage/(?:emulated/\\d+/)?|/sdcard/)[^\\s\\\"']+");
}
