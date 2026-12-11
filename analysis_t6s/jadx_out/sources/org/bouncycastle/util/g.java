package org.bouncycastle.util;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        return System.getProperty("line.separator");
    }
}
