package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    public static MapSerializer instance = new MapSerializer();
    private static final int NON_STRINGKEY_AS_STRING = SerializerFeature.of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i3, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014f A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0153 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x015b A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x017a A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0183  */
    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[PHI: r0
  0x0021: PHI (r0v51 java.util.Map<java.lang.String, java.lang.Object>) = 
  (r0v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r0v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r0v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r0v1 java.util.Map<java.lang.String, java.lang.Object>)
 binds: [B:16:0x002f, B:18:0x0033, B:223:0x0021, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x0189 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0191 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x01ad A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01b7 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01bf A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x01db A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ea A[Catch: all -> 0x020b, TryCatch #2 {all -> 0x020b, blocks: (B:148:0x01e3, B:151:0x01ea, B:153:0x01ee, B:156:0x01f5, B:196:0x029c, B:198:0x02a0, B:205:0x02b4, B:160:0x0210), top: B:228:0x01e3 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x01ee A[Catch: all -> 0x020b, TryCatch #2 {all -> 0x020b, blocks: (B:148:0x01e3, B:151:0x01ea, B:153:0x01ee, B:156:0x01f5, B:196:0x029c, B:198:0x02a0, B:205:0x02b4, B:160:0x0210), top: B:228:0x01e3 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:164:0x0223 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x023b A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0240 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x024b A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0254 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x025f A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0267 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x027d A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0287 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x028d A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x029c A[Catch: all -> 0x020b, TRY_ENTER, TryCatch #2 {all -> 0x020b, blocks: (B:148:0x01e3, B:151:0x01ea, B:153:0x01ee, B:156:0x01f5, B:196:0x029c, B:198:0x02a0, B:205:0x02b4, B:160:0x0210), top: B:228:0x01e3 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:207:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:228:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e7 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x011b A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x011f A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009b, B:47:0x00a1, B:49:0x00b3, B:52:0x00bb, B:55:0x00c0, B:57:0x00ca, B:59:0x00ce, B:62:0x00dd, B:65:0x00e7, B:67:0x00eb, B:70:0x00f3, B:73:0x00f8, B:75:0x0102, B:77:0x0106, B:80:0x0111, B:83:0x011b, B:85:0x011f, B:88:0x0127, B:91:0x012c, B:93:0x0136, B:95:0x013a, B:98:0x0145, B:101:0x014f, B:103:0x0153, B:106:0x015b, B:109:0x0160, B:111:0x016a, B:113:0x016e, B:116:0x017a, B:119:0x0185, B:121:0x0189, B:124:0x0191, B:127:0x0196, B:129:0x01a0, B:131:0x01a4, B:132:0x01ad, B:133:0x01b3, B:135:0x01b7, B:138:0x01bf, B:141:0x01c4, B:143:0x01ce, B:145:0x01d2, B:146:0x01db, B:164:0x0223, B:168:0x0235, B:170:0x023b, B:172:0x0240, B:173:0x0243, B:175:0x024b, B:176:0x024e, B:189:0x027d, B:191:0x0287, B:193:0x028d, B:194:0x0292, B:200:0x02a4, B:202:0x02af, B:178:0x0254, B:179:0x0257, B:181:0x025f, B:186:0x0273, B:187:0x0276, B:183:0x0267, B:185:0x026b, B:162:0x021c, B:39:0x0078), top: B:226:0x0051 }] */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3, boolean z10) throws Throwable {
        Map<String, Object> treeMap;
        boolean z11;
        List<PropertyPreFilter> list;
        List<PropertyFilter> list2;
        List<PropertyFilter> list3;
        List<NameFilter> list4;
        List<NameFilter> list5;
        Class<?> cls;
        String str;
        int i10;
        Class<?> cls2;
        ObjectSerializer objectSerializer;
        ObjectSerializer objectSerializer2;
        Type type2;
        this = this;
        JSONSerializer jSONSerializer2 = jSONSerializer;
        obj = obj;
        SerializeWriter serializeWriter = jSONSerializer2.out;
        if (obj == null) {
            serializeWriter.writeNull();
            return;
        }
        Map<String, Object> innerMap = (Map) obj;
        int i11 = SerializerFeature.MapSortField.mask;
        if ((serializeWriter.features & i11) == 0 && (i3 & i11) == 0) {
            treeMap = innerMap;
        } else {
            if (innerMap instanceof JSONObject) {
                innerMap = ((JSONObject) innerMap).getInnerMap();
            }
            if ((innerMap instanceof SortedMap) || (innerMap instanceof LinkedHashMap)) {
                treeMap = innerMap;
            } else {
                try {
                    treeMap = new TreeMap(innerMap);
                } catch (Exception unused) {
                    treeMap = innerMap;
                }
            }
        }
        if (jSONSerializer.containsReference(obj)) {
            jSONSerializer.writeReference(obj);
            return;
        }
        SerialContext serialContext = jSONSerializer2.context;
        jSONSerializer2.setContext(serialContext, obj, obj2, 0);
        if (!z10) {
            try {
                serializeWriter.write(LinkKitErrorCode.ERROR_STATE_LINKKIT_DEINITING);
            } catch (Throwable th) {
                th = th;
                jSONSerializer2.context = serialContext;
                throw th;
            }
        }
        jSONSerializer2.incrementIndent();
        if (serializeWriter.isEnabled(SerializerFeature.WriteClassName)) {
            String str2 = jSONSerializer2.config.typeKey;
            Class<?> cls3 = treeMap.getClass();
            if ((cls3 == JSONObject.class || cls3 == HashMap.class || cls3 == LinkedHashMap.class) && treeMap.containsKey(str2)) {
                z11 = true;
            } else {
                serializeWriter.writeFieldName(str2);
                serializeWriter.writeString(obj.getClass().getName());
                z11 = false;
            }
        } else {
            z11 = true;
        }
        Class<?> cls4 = null;
        ObjectSerializer objectWriter = null;
        for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            List<PropertyPreFilter> list6 = jSONSerializer2.propertyPreFilters;
            if (list6 == null || list6.size() <= 0) {
                list = this.propertyPreFilters;
                if (list != null || list.size() <= 0) {
                    list2 = jSONSerializer2.propertyFilters;
                    if (list2 != null || list2.size() <= 0) {
                        list3 = this.propertyFilters;
                        if (list3 != null && list3.size() > 0) {
                            if (key != null || (key instanceof String)) {
                                if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    cls = cls4;
                                    this = this;
                                    obj = obj;
                                    cls4 = cls;
                                }
                            } else if ((key.getClass().isPrimitive() || (key instanceof Number)) && !this.apply(jSONSerializer2, obj, JSON.toJSONString(key), value)) {
                                cls = cls4;
                                this = this;
                                obj = obj;
                                cls4 = cls;
                            }
                        }
                        list4 = jSONSerializer2.nameFilters;
                        if (list4 != null && list4.size() > 0) {
                            if (key != null || (key instanceof String)) {
                                key = this.processKey(jSONSerializer2, obj, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = this.processKey(jSONSerializer2, obj, JSON.toJSONString(key), value);
                            }
                        }
                        list5 = this.nameFilters;
                        if (list5 != null && list5.size() > 0) {
                            if (key != null || (key instanceof String)) {
                                key = this.processKey(jSONSerializer2, obj, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = this.processKey(jSONSerializer2, obj, JSON.toJSONString(key), value);
                            }
                        }
                        if (key != null) {
                            try {
                                if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (!(key instanceof Map) || (key instanceof Collection)) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        String str3 = key;
                                        str = str3;
                                        cls = cls4;
                                        value = this.processValue(jSONSerializer2, null, obj, JSON.toJSONString(str3), value, i3);
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                jSONSerializer2 = jSONSerializer;
                                jSONSerializer2.context = serialContext;
                                throw th;
                            }
                        } else {
                            cls = cls4;
                            str = key;
                            jSONSerializer2 = jSONSerializer;
                            value = processValue(jSONSerializer2, null, obj, str, value, i3);
                            i10 = i3;
                        }
                        if (value == null || SerializerFeature.isEnabled(serializeWriter.features, i10, SerializerFeature.WriteMapNullValue)) {
                            if (str instanceof String) {
                                String str4 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str4, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if ((!serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING) || SerializerFeature.isEnabled(i10, SerializerFeature.WriteNonStringKeyAsString)) && !(str instanceof Enum)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write((Object) str);
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName) || !(objectSerializer instanceof JavaBeanSerializer)) {
                                    objectSerializer2 = objectSerializer;
                                    try {
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        jSONSerializer2 = jSONSerializer;
                                        jSONSerializer2.context = serialContext;
                                        throw th;
                                    }
                                } else {
                                    if (type instanceof ParameterizedType) {
                                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                        if (actualTypeArguments.length == 2) {
                                            type2 = actualTypeArguments[1];
                                        } else {
                                            type2 = null;
                                        }
                                    } else {
                                        type2 = null;
                                    }
                                    ((JavaBeanSerializer) objectSerializer).writeNoneASM(jSONSerializer2, value, str, type2, i10);
                                    jSONSerializer2 = jSONSerializer;
                                    objectSerializer2 = objectSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        } else {
                            this = this;
                            obj = obj;
                            cls4 = cls;
                        }
                    } else {
                        if (key == null || (key instanceof String)) {
                            if (this.apply(jSONSerializer2, obj, key, value)) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!this.apply(jSONSerializer2, obj, key, value)) {
                                        }
                                    } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer2.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                if (key != null) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (key instanceof Map) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        cls = cls4;
                                        str = key;
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                                if (value == null) {
                                }
                                if (str instanceof String) {
                                    String str5 = str;
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer2.println();
                                    }
                                    serializeWriter.writeFieldName(str5, true);
                                } else {
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (value == null) {
                                    serializeWriter.writeNull();
                                } else {
                                    cls2 = value.getClass();
                                    if (cls2 != cls) {
                                        objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                        cls = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } else {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                    objectWriter = objectSerializer2;
                                }
                                cls4 = cls;
                                z11 = false;
                            }
                        } else if ((!key.getClass().isPrimitive() && !(key instanceof Number)) || this.apply(jSONSerializer2, obj, JSON.toJSONString(key), value)) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer2.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            if (key != null) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else if (key instanceof String) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else {
                                if (key instanceof Map) {
                                    cls = cls4;
                                    str = key;
                                } else {
                                    cls = cls4;
                                    str = key;
                                }
                                jSONSerializer2 = jSONSerializer;
                                i10 = i3;
                            }
                            if (value == null) {
                            }
                            if (str instanceof String) {
                                String str6 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str6, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                } else {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        }
                        cls = cls4;
                        this = this;
                        obj = obj;
                        cls4 = cls;
                    }
                } else {
                    if (key == null || (key instanceof String)) {
                        if (this.applyName(jSONSerializer2, obj, key)) {
                            list2 = jSONSerializer2.propertyFilters;
                            if (list2 != null) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!this.apply(jSONSerializer2, obj, key, value)) {
                                        }
                                    } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer2.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                if (key != null) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (key instanceof Map) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        cls = cls4;
                                        str = key;
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                                if (value == null) {
                                }
                                if (str instanceof String) {
                                    String str7 = str;
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer2.println();
                                    }
                                    serializeWriter.writeFieldName(str7, true);
                                } else {
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (value == null) {
                                    serializeWriter.writeNull();
                                } else {
                                    cls2 = value.getClass();
                                    if (cls2 != cls) {
                                        objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                        cls = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } else {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                    objectWriter = objectSerializer2;
                                }
                                cls4 = cls;
                                z11 = false;
                            } else {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!this.apply(jSONSerializer2, obj, key, value)) {
                                        }
                                    } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer2.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                if (key != null) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (key instanceof Map) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        cls = cls4;
                                        str = key;
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                                if (value == null) {
                                }
                                if (str instanceof String) {
                                    String str8 = str;
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer2.println();
                                    }
                                    serializeWriter.writeFieldName(str8, true);
                                } else {
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (value == null) {
                                    serializeWriter.writeNull();
                                } else {
                                    cls2 = value.getClass();
                                    if (cls2 != cls) {
                                        objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                        cls = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } else {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                    objectWriter = objectSerializer2;
                                }
                                cls4 = cls;
                                z11 = false;
                            }
                        }
                    } else if ((!key.getClass().isPrimitive() && !(key instanceof Number)) || this.applyName(jSONSerializer2, obj, JSON.toJSONString(key))) {
                        list2 = jSONSerializer2.propertyFilters;
                        if (list2 != null) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer2.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            if (key != null) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else if (key instanceof String) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else {
                                if (key instanceof Map) {
                                    cls = cls4;
                                    str = key;
                                } else {
                                    cls = cls4;
                                    str = key;
                                }
                                jSONSerializer2 = jSONSerializer;
                                i10 = i3;
                            }
                            if (value == null) {
                            }
                            if (str instanceof String) {
                                String str9 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str9, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                } else {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        } else {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer2.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            if (key != null) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else if (key instanceof String) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else {
                                if (key instanceof Map) {
                                    cls = cls4;
                                    str = key;
                                } else {
                                    cls = cls4;
                                    str = key;
                                }
                                jSONSerializer2 = jSONSerializer;
                                i10 = i3;
                            }
                            if (value == null) {
                            }
                            if (str instanceof String) {
                                String str10 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str10, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                } else {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        }
                    }
                    cls = cls4;
                    this = this;
                    obj = obj;
                    cls4 = cls;
                }
            } else {
                if (key == null || (key instanceof String)) {
                    if (this.applyName(jSONSerializer2, obj, key)) {
                        list = this.propertyPreFilters;
                        if (list != null) {
                            list2 = jSONSerializer2.propertyFilters;
                            if (list2 != null) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!this.apply(jSONSerializer2, obj, key, value)) {
                                        }
                                    } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer2.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                if (key != null) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (key instanceof Map) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        cls = cls4;
                                        str = key;
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                                if (value == null) {
                                }
                                if (str instanceof String) {
                                    String str11 = str;
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer2.println();
                                    }
                                    serializeWriter.writeFieldName(str11, true);
                                } else {
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (value == null) {
                                    serializeWriter.writeNull();
                                } else {
                                    cls2 = value.getClass();
                                    if (cls2 != cls) {
                                        objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                        cls = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } else {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                    objectWriter = objectSerializer2;
                                }
                                cls4 = cls;
                                z11 = false;
                            } else {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!this.apply(jSONSerializer2, obj, key, value)) {
                                        }
                                    } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer2.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                if (key != null) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (key instanceof Map) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        cls = cls4;
                                        str = key;
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                                if (value == null) {
                                }
                                if (str instanceof String) {
                                    String str12 = str;
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer2.println();
                                    }
                                    serializeWriter.writeFieldName(str12, true);
                                } else {
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (value == null) {
                                    serializeWriter.writeNull();
                                } else {
                                    cls2 = value.getClass();
                                    if (cls2 != cls) {
                                        objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                        cls = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } else {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                    objectWriter = objectSerializer2;
                                }
                                cls4 = cls;
                                z11 = false;
                            }
                        } else {
                            list2 = jSONSerializer2.propertyFilters;
                            if (list2 != null) {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!this.apply(jSONSerializer2, obj, key, value)) {
                                        }
                                    } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer2.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                if (key != null) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (key instanceof Map) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        cls = cls4;
                                        str = key;
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                                if (value == null) {
                                }
                                if (str instanceof String) {
                                    String str13 = str;
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer2.println();
                                    }
                                    serializeWriter.writeFieldName(str13, true);
                                } else {
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (value == null) {
                                    serializeWriter.writeNull();
                                } else {
                                    cls2 = value.getClass();
                                    if (cls2 != cls) {
                                        objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                        cls = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } else {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                    objectWriter = objectSerializer2;
                                }
                                cls4 = cls;
                                z11 = false;
                            } else {
                                list3 = this.propertyFilters;
                                if (list3 != null) {
                                    if (key != null) {
                                        if (!this.apply(jSONSerializer2, obj, key, value)) {
                                        }
                                    } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                }
                                list4 = jSONSerializer2.nameFilters;
                                if (list4 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                list5 = this.nameFilters;
                                if (list5 != null) {
                                    if (key != null) {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    } else {
                                        key = this.processKey(jSONSerializer2, obj, key, value);
                                    }
                                }
                                if (key != null) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else if (key instanceof String) {
                                    cls = cls4;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                    i10 = i3;
                                } else {
                                    if (key instanceof Map) {
                                        cls = cls4;
                                        str = key;
                                    } else {
                                        cls = cls4;
                                        str = key;
                                    }
                                    jSONSerializer2 = jSONSerializer;
                                    i10 = i3;
                                }
                                if (value == null) {
                                }
                                if (str instanceof String) {
                                    String str14 = str;
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer2.println();
                                    }
                                    serializeWriter.writeFieldName(str14, true);
                                } else {
                                    if (!z11) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer2.write(JSON.toJSONString(str));
                                    }
                                    serializeWriter.write(58);
                                }
                                if (value == null) {
                                    serializeWriter.writeNull();
                                } else {
                                    cls2 = value.getClass();
                                    if (cls2 != cls) {
                                        objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                        cls = cls2;
                                    }
                                    objectSerializer = objectWriter;
                                    if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    } else {
                                        objectSerializer2 = objectSerializer;
                                        objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                    objectWriter = objectSerializer2;
                                }
                                cls4 = cls;
                                z11 = false;
                            }
                        }
                    }
                } else if ((!key.getClass().isPrimitive() && !(key instanceof Number)) || this.applyName(jSONSerializer2, obj, JSON.toJSONString(key))) {
                    list = this.propertyPreFilters;
                    if (list != null) {
                        list2 = jSONSerializer2.propertyFilters;
                        if (list2 != null) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer2.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            if (key != null) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else if (key instanceof String) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else {
                                if (key instanceof Map) {
                                    cls = cls4;
                                    str = key;
                                } else {
                                    cls = cls4;
                                    str = key;
                                }
                                jSONSerializer2 = jSONSerializer;
                                i10 = i3;
                            }
                            if (value == null) {
                            }
                            if (str instanceof String) {
                                String str15 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str15, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                } else {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        } else {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer2.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            if (key != null) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else if (key instanceof String) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else {
                                if (key instanceof Map) {
                                    cls = cls4;
                                    str = key;
                                } else {
                                    cls = cls4;
                                    str = key;
                                }
                                jSONSerializer2 = jSONSerializer;
                                i10 = i3;
                            }
                            if (value == null) {
                            }
                            if (str instanceof String) {
                                String str16 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str16, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                } else {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        }
                    } else {
                        list2 = jSONSerializer2.propertyFilters;
                        if (list2 != null) {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer2.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            if (key != null) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else if (key instanceof String) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else {
                                if (key instanceof Map) {
                                    cls = cls4;
                                    str = key;
                                } else {
                                    cls = cls4;
                                    str = key;
                                }
                                jSONSerializer2 = jSONSerializer;
                                i10 = i3;
                            }
                            if (value == null) {
                            }
                            if (str instanceof String) {
                                String str17 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str17, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                } else {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        } else {
                            list3 = this.propertyFilters;
                            if (list3 != null) {
                                if (key != null) {
                                    if (!this.apply(jSONSerializer2, obj, key, value)) {
                                    }
                                } else if (!this.apply(jSONSerializer2, obj, key, value)) {
                                }
                            }
                            list4 = jSONSerializer2.nameFilters;
                            if (list4 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            list5 = this.nameFilters;
                            if (list5 != null) {
                                if (key != null) {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                } else {
                                    key = this.processKey(jSONSerializer2, obj, key, value);
                                }
                            }
                            if (key != null) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else if (key instanceof String) {
                                cls = cls4;
                                str = key;
                                jSONSerializer2 = jSONSerializer;
                                value = processValue(jSONSerializer2, null, obj, str, value, i3);
                                i10 = i3;
                            } else {
                                if (key instanceof Map) {
                                    cls = cls4;
                                    str = key;
                                } else {
                                    cls = cls4;
                                    str = key;
                                }
                                jSONSerializer2 = jSONSerializer;
                                i10 = i3;
                            }
                            if (value == null) {
                            }
                            if (str instanceof String) {
                                String str18 = str;
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                    jSONSerializer2.println();
                                }
                                serializeWriter.writeFieldName(str18, true);
                            } else {
                                if (!z11) {
                                    serializeWriter.write(44);
                                }
                                if (serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING)) {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                } else {
                                    jSONSerializer2.write(JSON.toJSONString(str));
                                }
                                serializeWriter.write(58);
                            }
                            if (value == null) {
                                serializeWriter.writeNull();
                            } else {
                                cls2 = value.getClass();
                                if (cls2 != cls) {
                                    objectWriter = jSONSerializer2.getObjectWriter(cls2);
                                    cls = cls2;
                                }
                                objectSerializer = objectWriter;
                                if (SerializerFeature.isEnabled(i10, SerializerFeature.WriteClassName)) {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                } else {
                                    objectSerializer2 = objectSerializer;
                                    objectSerializer2.write(jSONSerializer, value, str, null, i3);
                                    jSONSerializer2 = jSONSerializer;
                                }
                                objectWriter = objectSerializer2;
                            }
                            cls4 = cls;
                            z11 = false;
                        }
                    }
                }
                cls = cls4;
                this = this;
                obj = obj;
                cls4 = cls;
            }
        }
        jSONSerializer2.context = serialContext;
        jSONSerializer2.decrementIdent();
        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat) && treeMap.size() > 0) {
            jSONSerializer2.println();
        }
        if (z10) {
            return;
        }
        serializeWriter.write(125);
    }
}
