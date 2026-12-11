package com.aliyun.alink.linksdk.channel.core.b;

import java.util.Random;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static String a() {
        try {
            return UUID.randomUUID().toString();
        } catch (Exception e10) {
            e10.printStackTrace();
            return String.valueOf(new Random().nextInt());
        }
    }

    public static String b() {
        return String.valueOf(a().hashCode());
    }
}
