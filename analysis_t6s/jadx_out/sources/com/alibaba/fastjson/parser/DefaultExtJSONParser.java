package com.alibaba.fastjson.parser;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DefaultExtJSONParser extends DefaultJSONParser {
    public DefaultExtJSONParser(String str) {
        this(str, ParserConfig.getGlobalInstance());
    }

    public DefaultExtJSONParser(String str, ParserConfig parserConfig) {
        super(str, parserConfig);
    }

    public DefaultExtJSONParser(String str, ParserConfig parserConfig, int i3) {
        super(str, parserConfig, i3);
    }

    public DefaultExtJSONParser(char[] cArr, int i3, ParserConfig parserConfig, int i10) {
        super(cArr, i3, parserConfig, i10);
    }
}
