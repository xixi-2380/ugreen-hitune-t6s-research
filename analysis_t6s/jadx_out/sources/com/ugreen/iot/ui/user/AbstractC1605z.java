package com.ugreen.iot.ui.user;

import java.util.List;
import kotlin.text.Regex;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1605z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f29060a = kotlin.collections.t.b0("gmail.com", "outlook.com", "yahoo.com", "icloud.com", "hotmail.com", "aol.com", "live.com", "proton.me", "gmx.com", "mail.com");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Regex f29061b = new Regex("^[A-Za-z0-9._%+-]+$");
    public static final Regex c = new Regex("^[A-Za-z0-9.-]*$");
}
