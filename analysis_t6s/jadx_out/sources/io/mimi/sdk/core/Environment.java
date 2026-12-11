package io.mimi.sdk.core;

import kotlin.Metadata;
import okhttp3.HttpUrl;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'STAGING' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@p080g.a
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lio/mimi/sdk/core/Environment;", "", "apiResolutionUrl", "Lokhttp3/HttpUrl;", "(Ljava/lang/String;ILokhttp3/HttpUrl;)V", "getApiResolutionUrl$libcore_release", "()Lokhttp3/HttpUrl;", "STAGING", "PRODUCTION", "libcore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Environment {
    private static final /* synthetic */ Environment[] $VALUES;
    public static final Environment PRODUCTION;
    public static final Environment STAGING;
    private final HttpUrl apiResolutionUrl;

    private static final /* synthetic */ Environment[] $values() {
        return new Environment[]{STAGING, PRODUCTION};
    }

    static {
        HttpUrl.Companion companion = HttpUrl.INSTANCE;
        STAGING = new Environment("STAGING", 0, companion.get("https://api-eu-staging.mimi.io/app/v2/"));
        PRODUCTION = new Environment("PRODUCTION", 1, companion.get("https://api-eu.mimi.io/app/v2/"));
        $VALUES = $values();
    }

    private Environment(String str, int i3, HttpUrl httpUrl) {
        super(str, i3);
        this.apiResolutionUrl = httpUrl;
    }

    public static Environment valueOf(String str) {
        return (Environment) Enum.valueOf(Environment.class, str);
    }

    public static Environment[] values() {
        return (Environment[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: getApiResolutionUrl$libcore_release, reason: from getter */
    public final HttpUrl getApiResolutionUrl() {
        return this.apiResolutionUrl;
    }
}
