package org.springframework.security.crypto.bcrypt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum BCryptPasswordEncoder$BCryptVersion {
    $2A("$2a"),
    $2Y("$2y"),
    $2B("$2b");

    private final String version;

    BCryptPasswordEncoder$BCryptVersion(String str) {
        this.version = str;
    }

    public String getVersion() {
        return this.version;
    }
}
