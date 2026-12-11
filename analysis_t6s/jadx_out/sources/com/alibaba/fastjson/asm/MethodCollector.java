package com.alibaba.fastjson.asm;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MethodCollector {
    protected boolean debugInfoPresent;
    private final int ignoreCount;
    private final int paramCount;
    private final StringBuilder result = new StringBuilder();
    private int currentParameter = 0;

    public MethodCollector(int i3, int i10) {
        this.ignoreCount = i3;
        this.paramCount = i10;
        this.debugInfoPresent = i10 == 0;
    }

    public String getResult() {
        return this.result.length() != 0 ? this.result.substring(1) : "";
    }

    public void visitLocalVariable(String str, int i3) {
        int i10 = this.ignoreCount;
        if (i3 < i10 || i3 >= i10 + this.paramCount) {
            return;
        }
        if (!str.equals("arg" + this.currentParameter)) {
            this.debugInfoPresent = true;
        }
        this.result.append(StringUtil.COMMA);
        this.result.append(str);
        this.currentParameter++;
    }
}
