package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import com.quick.qt.analytics.autotrack.r;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.TimeZone;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Duration;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.joda.time.LocalTime;
import org.joda.time.Period;
import org.joda.time.format.AbstractC2162a;
import org.joda.time.format.C2163b;
import org.joda.time.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class JodaCodec implements ObjectSerializer, ContextObjectSerializer, ObjectDeserializer {
    private static final String defaultPatttern = "yyyy-MM-dd HH:mm:ss";
    private static final String formatter_iso8601_pattern_23 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
    private static final String formatter_iso8601_pattern_29 = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
    public static final JodaCodec instance = new JodaCodec();
    private static final C2163b defaultFormatter = AbstractC2162a.a("yyyy-MM-dd HH:mm:ss");
    private static final C2163b defaultFormatter_23 = AbstractC2162a.a(r.f23799b);
    private static final C2163b formatter_dt19_tw = AbstractC2162a.a("yyyy/MM/dd HH:mm:ss");
    private static final C2163b formatter_dt19_cn = AbstractC2162a.a("yyyy年M月d日 HH:mm:ss");
    private static final C2163b formatter_dt19_cn_1 = AbstractC2162a.a("yyyy年M月d日 H时m分s秒");
    private static final C2163b formatter_dt19_kr = AbstractC2162a.a("yyyy년M월d일 HH:mm:ss");
    private static final C2163b formatter_dt19_us = AbstractC2162a.a("MM/dd/yyyy HH:mm:ss");
    private static final C2163b formatter_dt19_eur = AbstractC2162a.a("dd/MM/yyyy HH:mm:ss");
    private static final C2163b formatter_dt19_de = AbstractC2162a.a("dd.MM.yyyy HH:mm:ss");
    private static final C2163b formatter_dt19_in = AbstractC2162a.a("dd-MM-yyyy HH:mm:ss");
    private static final C2163b formatter_d8 = AbstractC2162a.a("yyyyMMdd");
    private static final C2163b formatter_d10_tw = AbstractC2162a.a("yyyy/MM/dd");
    private static final C2163b formatter_d10_cn = AbstractC2162a.a("yyyy年M月d日");
    private static final C2163b formatter_d10_kr = AbstractC2162a.a("yyyy년M월d일");
    private static final C2163b formatter_d10_us = AbstractC2162a.a("MM/dd/yyyy");
    private static final C2163b formatter_d10_eur = AbstractC2162a.a("dd/MM/yyyy");
    private static final C2163b formatter_d10_de = AbstractC2162a.a("dd.MM.yyyy");
    private static final C2163b formatter_d10_in = AbstractC2162a.a("dd-MM-yyyy");
    private static final C2163b ISO_FIXED_FORMAT = AbstractC2162a.a("yyyy-MM-dd HH:mm:ss").k(DateTimeZone.getDefault());
    private static final String formatter_iso8601_pattern = "yyyy-MM-dd'T'HH:mm:ss";
    private static final C2163b formatter_iso8601 = AbstractC2162a.a(formatter_iso8601_pattern);

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, null, 0);
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
    public LocalDateTime parseDateTime(String str, C2163b c2163b) {
        C2163b c2163b2;
        if (c2163b == null) {
            if (str.length() == 19) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                char cCharAt3 = str.charAt(10);
                char cCharAt4 = str.charAt(13);
                char cCharAt5 = str.charAt(16);
                if (cCharAt4 != ':' || cCharAt5 != ':') {
                    c2163b2 = c2163b;
                } else if (cCharAt == '-' && cCharAt2 == '-') {
                    if (cCharAt3 == 'T') {
                        c2163b2 = formatter_iso8601;
                    } else if (cCharAt3 == ' ') {
                        c2163b2 = defaultFormatter;
                    } else {
                        c2163b2 = c2163b;
                    }
                } else if (cCharAt == '/' && cCharAt2 == '/') {
                    c2163b2 = formatter_dt19_tw;
                } else {
                    char cCharAt6 = str.charAt(0);
                    char cCharAt7 = str.charAt(1);
                    char cCharAt8 = str.charAt(2);
                    char cCharAt9 = str.charAt(3);
                    char cCharAt10 = str.charAt(5);
                    if (cCharAt8 == '/' && cCharAt10 == '/') {
                        int i3 = (cCharAt - '0') + ((cCharAt9 - '0') * 10);
                        if ((cCharAt7 - '0') + ((cCharAt6 - '0') * 10) > 12) {
                            c2163b2 = formatter_dt19_eur;
                        } else if (i3 > 12) {
                            c2163b2 = formatter_dt19_us;
                        } else {
                            String country = Locale.getDefault().getCountry();
                            if (country.equals("US")) {
                                c2163b2 = formatter_dt19_us;
                            } else if (country.equals("BR") || country.equals("AU")) {
                                c2163b2 = formatter_dt19_eur;
                            } else {
                                c2163b2 = c2163b;
                            }
                        }
                    } else if (cCharAt8 == '.' && cCharAt10 == '.') {
                        c2163b2 = formatter_dt19_de;
                    } else if (cCharAt8 == '-' && cCharAt10 == '-') {
                        c2163b2 = formatter_dt19_in;
                    } else {
                        c2163b2 = c2163b;
                    }
                }
            } else if (str.length() == 23) {
                char cCharAt11 = str.charAt(4);
                char cCharAt12 = str.charAt(7);
                char cCharAt13 = str.charAt(10);
                char cCharAt14 = str.charAt(13);
                char cCharAt15 = str.charAt(16);
                char cCharAt16 = str.charAt(19);
                if (cCharAt14 == ':' && cCharAt15 == ':' && cCharAt11 == '-' && cCharAt12 == '-' && cCharAt13 == ' ' && cCharAt16 == '.') {
                    c2163b2 = defaultFormatter_23;
                } else {
                    c2163b2 = c2163b;
                }
            } else {
                c2163b2 = c2163b;
            }
            if (str.length() >= 17) {
                char cCharAt17 = str.charAt(4);
                if (cCharAt17 == 24180) {
                    c2163b2 = str.charAt(str.length() - 1) == 31186 ? formatter_dt19_cn_1 : formatter_dt19_cn;
                } else if (cCharAt17 == 45380) {
                    c2163b2 = formatter_dt19_kr;
                }
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt18 = str.charAt(i10);
                if (cCharAt18 >= '0' && cCharAt18 <= '9') {
                }
            }
            if (str.length() > 8 && str.length() < 19) {
                return new LocalDateTime(Long.parseLong(str), DateTimeZone.forTimeZone(JSON.defaultTimeZone));
            }
        } else {
            c2163b2 = c2163b;
        }
        return c2163b2 == null ? LocalDateTime.parse(str) : LocalDateTime.parse(str, c2163b2);
    }

    public LocalDate parseLocalDate(String str, String str2, C2163b c2163b) {
        C2163b c2163b2;
        C2163b c2163b3;
        if (c2163b == null) {
            if (str.length() == 8) {
                c2163b = formatter_d8;
            }
            if (str.length() == 10) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                if (cCharAt == '/' && cCharAt2 == '/') {
                    c2163b = formatter_d10_tw;
                }
                char cCharAt3 = str.charAt(0);
                char cCharAt4 = str.charAt(1);
                char cCharAt5 = str.charAt(2);
                char cCharAt6 = str.charAt(3);
                char cCharAt7 = str.charAt(5);
                if (cCharAt5 == '/' && cCharAt7 == '/') {
                    int i3 = (cCharAt - '0') + ((cCharAt6 - '0') * 10);
                    if ((cCharAt4 - '0') + ((cCharAt3 - '0') * 10) > 12) {
                        c2163b3 = formatter_d10_eur;
                    } else if (i3 > 12) {
                        c2163b3 = formatter_d10_us;
                    } else {
                        String country = Locale.getDefault().getCountry();
                        if (country.equals("US")) {
                            c2163b3 = formatter_d10_us;
                        } else if (country.equals("BR") || country.equals("AU")) {
                            c2163b3 = formatter_d10_eur;
                        }
                    }
                    c2163b = c2163b3;
                } else if (cCharAt5 == '.' && cCharAt7 == '.') {
                    c2163b = formatter_d10_de;
                } else if (cCharAt5 == '-' && cCharAt7 == '-') {
                    c2163b = formatter_d10_in;
                }
            }
            if (str.length() >= 9) {
                char cCharAt8 = str.charAt(4);
                if (cCharAt8 == 24180) {
                    c2163b2 = formatter_d10_cn;
                } else if (cCharAt8 == 45380) {
                    c2163b2 = formatter_d10_kr;
                }
                c2163b = c2163b2;
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt9 = str.charAt(i10);
                if (cCharAt9 >= '0' && cCharAt9 <= '9') {
                }
            }
            if (str.length() > 8 && str.length() < 19) {
                return new LocalDateTime(Long.parseLong(str), DateTimeZone.forTimeZone(JSON.defaultTimeZone)).toLocalDate();
            }
        }
        return c2163b == null ? LocalDate.parse(str) : LocalDate.parse(str, c2163b);
    }

    public DateTime parseZonedDateTime(String str, C2163b c2163b) {
        if (c2163b == null) {
            if (str.length() == 19) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                char cCharAt3 = str.charAt(10);
                char cCharAt4 = str.charAt(13);
                char cCharAt5 = str.charAt(16);
                if (cCharAt4 == ':' && cCharAt5 == ':') {
                    if (cCharAt == '-' && cCharAt2 == '-') {
                        if (cCharAt3 == 'T') {
                            c2163b = formatter_iso8601;
                        } else if (cCharAt3 == ' ') {
                            c2163b = defaultFormatter;
                        }
                    } else if (cCharAt == '/' && cCharAt2 == '/') {
                        c2163b = formatter_dt19_tw;
                    } else {
                        char cCharAt6 = str.charAt(0);
                        char cCharAt7 = str.charAt(1);
                        char cCharAt8 = str.charAt(2);
                        char cCharAt9 = str.charAt(3);
                        char cCharAt10 = str.charAt(5);
                        if (cCharAt8 == '/' && cCharAt10 == '/') {
                            int i3 = (cCharAt - '0') + ((cCharAt9 - '0') * 10);
                            if ((cCharAt7 - '0') + ((cCharAt6 - '0') * 10) > 12) {
                                c2163b = formatter_dt19_eur;
                            } else if (i3 > 12) {
                                c2163b = formatter_dt19_us;
                            } else {
                                String country = Locale.getDefault().getCountry();
                                if (country.equals("US")) {
                                    c2163b = formatter_dt19_us;
                                } else if (country.equals("BR") || country.equals("AU")) {
                                    c2163b = formatter_dt19_eur;
                                }
                            }
                        } else if (cCharAt8 == '.' && cCharAt10 == '.') {
                            c2163b = formatter_dt19_de;
                        } else if (cCharAt8 == '-' && cCharAt10 == '-') {
                            c2163b = formatter_dt19_in;
                        }
                    }
                }
            }
            if (str.length() >= 17) {
                char cCharAt11 = str.charAt(4);
                if (cCharAt11 == 24180) {
                    c2163b = str.charAt(str.length() - 1) == 31186 ? formatter_dt19_cn_1 : formatter_dt19_cn;
                } else if (cCharAt11 == 45380) {
                    c2163b = formatter_dt19_kr;
                }
            }
        }
        return c2163b == null ? DateTime.parse(str) : DateTime.parse(str, c2163b);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i3) throws IOException {
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj == null) {
            serializeWriter.writeNull();
            return;
        }
        if (type == null) {
            type = obj.getClass();
        }
        if (type != LocalDateTime.class) {
            serializeWriter.writeString(obj.toString());
            return;
        }
        SerializerFeature serializerFeature = SerializerFeature.UseISO8601DateFormat;
        int mask = serializerFeature.getMask();
        LocalDateTime localDateTime = (LocalDateTime) obj;
        String dateFormatPattern = jSONSerializer.getDateFormatPattern();
        if (dateFormatPattern == null) {
            if ((i3 & mask) != 0 || jSONSerializer.isEnabled(serializerFeature)) {
                dateFormatPattern = formatter_iso8601_pattern;
            } else if (jSONSerializer.isEnabled(SerializerFeature.WriteDateUseDateFormat)) {
                dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
            } else {
                dateFormatPattern = localDateTime.getMillisOfSecond() == 0 ? formatter_iso8601_pattern_23 : formatter_iso8601_pattern_29;
            }
        }
        if (dateFormatPattern != null) {
            write(serializeWriter, localDateTime, dateFormatPattern);
        } else {
            serializeWriter.writeLong(localDateTime.toDateTime(DateTimeZone.forTimeZone(JSON.defaultTimeZone)).toInstant().getMillis());
        }
    }

    /* JADX WARN: Type inference failed for: r11v4, types: [T, org.joda.time.LocalDateTime] */
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, String str, int i3) {
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() == 8) {
            jSONLexer.nextToken();
            return null;
        }
        if (jSONLexer.token() == 4) {
            String strStringVal = jSONLexer.stringVal();
            jSONLexer.nextToken();
            C2163b c2163bA = str != null ? "yyyy-MM-dd HH:mm:ss".equals(str) ? defaultFormatter : AbstractC2162a.a(str) : null;
            if ("".equals(strStringVal)) {
                return null;
            }
            if (type == LocalDateTime.class) {
                return (strStringVal.length() == 10 || strStringVal.length() == 8) ? (T) parseLocalDate(strStringVal, str, c2163bA).toLocalDateTime(LocalTime.MIDNIGHT) : (T) parseDateTime(strStringVal, c2163bA);
            }
            if (type == LocalDate.class) {
                return strStringVal.length() == 23 ? (T) LocalDateTime.parse(strStringVal).toLocalDate() : (T) parseLocalDate(strStringVal, str, c2163bA);
            }
            if (type == LocalTime.class) {
                return strStringVal.length() == 23 ? (T) LocalDateTime.parse(strStringVal).toLocalTime() : (T) LocalTime.parse(strStringVal);
            }
            if (type == DateTime.class) {
                if (c2163bA == defaultFormatter) {
                    c2163bA = ISO_FIXED_FORMAT;
                }
                return (T) parseZonedDateTime(strStringVal, c2163bA);
            }
            if (type == DateTimeZone.class) {
                return (T) DateTimeZone.forID(strStringVal);
            }
            if (type == Period.class) {
                return (T) Period.parse(strStringVal);
            }
            if (type == Duration.class) {
                return (T) Duration.parse(strStringVal);
            }
            if (type == Instant.class) {
                for (int i10 = 0; i10 < strStringVal.length(); i10++) {
                    char cCharAt = strStringVal.charAt(i10);
                    if (cCharAt < '0' || cCharAt > '9') {
                        return (T) Instant.parse(strStringVal);
                    }
                }
                if (strStringVal.length() > 8 && strStringVal.length() < 19) {
                    return (T) new Instant(Long.parseLong(strStringVal));
                }
                return (T) Instant.parse(strStringVal);
            }
            if (type == C2163b.class) {
                return (T) AbstractC2162a.a(strStringVal);
            }
        } else {
            if (jSONLexer.token() == 2) {
                long jLongValue = jSONLexer.longValue();
                jSONLexer.nextToken();
                TimeZone timeZone = JSON.defaultTimeZone;
                if (timeZone == null) {
                    timeZone = TimeZone.getDefault();
                }
                if (type == DateTime.class) {
                    return (T) new DateTime(jLongValue, DateTimeZone.forTimeZone(timeZone));
                }
                ?? r11 = (T) new LocalDateTime(jLongValue, DateTimeZone.forTimeZone(timeZone));
                if (type == LocalDateTime.class) {
                    return r11;
                }
                if (type == LocalDate.class) {
                    return (T) r11.toLocalDate();
                }
                if (type == LocalTime.class) {
                    return (T) r11.toLocalTime();
                }
                if (type == Instant.class) {
                    return (T) new Instant(jLongValue);
                }
                throw new UnsupportedOperationException();
            }
            if (jSONLexer.token() != 12) {
                throw new UnsupportedOperationException();
            }
            JSONObject object = defaultJSONParser.parseObject();
            if (type == Instant.class) {
                Object obj2 = object.get("epochSecond");
                if (obj2 instanceof Number) {
                    return (T) Instant.ofEpochSecond(TypeUtils.longExtractValue((Number) obj2));
                }
                Object obj3 = object.get("millis");
                if (obj3 instanceof Number) {
                    return (T) Instant.ofEpochMilli(TypeUtils.longExtractValue((Number) obj3));
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson.serializer.ContextObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, BeanContext beanContext) throws IOException {
        write(jSONSerializer.out, (i) obj, beanContext.getFormat());
    }

    private void write(SerializeWriter serializeWriter, i iVar, String str) {
        C2163b c2163bA;
        if (str.equals(formatter_iso8601_pattern)) {
            c2163bA = formatter_iso8601;
        } else {
            c2163bA = AbstractC2162a.a(str);
        }
        serializeWriter.writeString(c2163bA.d(iVar));
    }
}
