package com.jieli.jl_rcsp.util;

import com.jieli.jl_rcsp.model.device.health.HealthData;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class HealthDataUtil {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ParseResult<T> {
        void onResult(T t3);
    }

    public static void parseAirPressure(HealthData healthData, ParseResult<Integer> parseResult, ParseResult<Integer> parseResult2, ParseResult<Integer> parseResult3) {
        if (healthData.version == 0 && healthData.type == 1) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            int i3 = 0;
            if ((b10 & 1) == 1) {
                if (parseResult != null) {
                    parseResult.onResult(Integer.valueOf(CHexConver.bytesToInt(bArr[0], bArr[1])));
                }
                i3 = 2;
            }
            if ((healthData.subMask & 2) == 2) {
                if (parseResult2 != null) {
                    parseResult2.onResult(Integer.valueOf(CHexConver.bytesToInt(bArr[i3], bArr[i3 + 1])));
                }
                i3 += 2;
            }
            if ((healthData.subMask & 4) != 4 || parseResult3 == null) {
                return;
            }
            parseResult3.onResult(Integer.valueOf(CHexConver.bytesToInt(bArr[i3], bArr[i3 + 1])));
        }
    }

    public static void parseAltitude(HealthData healthData, ParseResult<Double> parseResult, ParseResult<Double> parseResult2, ParseResult<Double> parseResult3) {
        if (healthData.version == 0 && healthData.type == 2) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            int i3 = 0;
            if ((b10 & 1) == 1) {
                if (parseResult != null) {
                    parseResult.onResult(Double.valueOf(Double.parseDouble(CHexConver.bytesToInt(bArr[0], bArr[1]) + "." + CHexConver.bytesToInt(bArr[2], bArr[3]))));
                }
                i3 = 4;
            }
            if ((healthData.subMask & 2) == 2) {
                if (parseResult2 != null) {
                    parseResult2.onResult(Double.valueOf(Double.parseDouble(CHexConver.bytesToInt(bArr[i3], bArr[i3 + 1]) + "." + CHexConver.bytesToInt(bArr[i3 + 2], bArr[i3 + 3]))));
                }
                i3 += 4;
            }
            if ((healthData.subMask & 4) != 4 || parseResult3 == null) {
                return;
            }
            parseResult3.onResult(Double.valueOf(Double.parseDouble(CHexConver.bytesToInt(bArr[i3], bArr[i3 + 1]) + "." + CHexConver.bytesToInt(bArr[i3 + 2], bArr[i3 + 3]))));
        }
    }

    public static void parseBloodOxygen(HealthData healthData, ParseResult<Integer> parseResult) {
        if (healthData.version == 0 && healthData.type == 5) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            if ((b10 & 1) != 1 || parseResult == null) {
                return;
            }
            parseResult.onResult(Integer.valueOf(bArr[0] & 255));
        }
    }

    public static void parseHeartRate(HealthData healthData, ParseResult<Integer> parseResult, ParseResult<Integer> parseResult2, ParseResult<Integer> parseResult3) {
        if (healthData.version == 0 && healthData.type == 0) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            int i3 = 1;
            if ((b10 & 1) != 1) {
                i3 = 0;
            } else if (parseResult != null) {
                parseResult.onResult(Integer.valueOf(healthData.data[0] & 255));
            }
            if ((healthData.subMask & 2) == 2) {
                if (parseResult2 != null) {
                    parseResult2.onResult(Integer.valueOf(healthData.data[i3] & 255));
                }
                i3++;
            }
            if ((healthData.subMask & 4) != 4 || parseResult3 == null) {
                return;
            }
            parseResult3.onResult(Integer.valueOf(healthData.data[i3] & 255));
        }
    }

    public static void parseMaxOxygenUptake(HealthData healthData, ParseResult<Integer> parseResult) {
        if (healthData.version == 0 && healthData.type == 7) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            if ((b10 & 1) != 1 || parseResult == null) {
                return;
            }
            parseResult.onResult(Integer.valueOf(bArr[0] & 255));
        }
    }

    public static void parsePressure(HealthData healthData, ParseResult<Integer> parseResult) {
        if (healthData.version == 0 && healthData.type == 4) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            if ((b10 & 1) != 1 || parseResult == null) {
                return;
            }
            parseResult.onResult(Integer.valueOf(bArr[0] & 255));
        }
    }

    public static void parseSportRecoveryTime(HealthData healthData, ParseResult<Float> parseResult) {
        if (healthData.version == 0 && healthData.type == 8) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            if ((b10 & 1) == 1) {
                int i3 = bArr[0] & 255;
                float f10 = ((i3 * 15.0f) / 60.0f) + (i3 >> 2);
                if (parseResult != null) {
                    parseResult.onResult(Float.valueOf(f10));
                }
            }
        }
    }

    public static void parseStep(HealthData healthData, ParseResult<Integer> parseResult, ParseResult<Integer> parseResult2) {
        if (healthData.version == 0 && healthData.type == 3) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            int i3 = 0;
            if ((b10 & 1) == 1) {
                if (parseResult != null) {
                    parseResult.onResult(Integer.valueOf(CHexConver.bytesToInt(bArr, 0, 4)));
                }
                i3 = 4;
            }
            if ((healthData.subMask & 2) != 2 || parseResult2 == null) {
                return;
            }
            parseResult2.onResult(Integer.valueOf(CHexConver.bytesToInt(bArr, i3, 4)));
        }
    }

    public static void parseTrainingLoad(HealthData healthData, ParseResult<Integer> parseResult) {
        if (healthData.version == 0 && healthData.type == 6) {
            byte b10 = healthData.subMask;
            if ((b10 & 255) == 255) {
                return;
            }
            byte[] bArr = healthData.data;
            if ((b10 & 1) != 1 || parseResult == null) {
                return;
            }
            parseResult.onResult(Integer.valueOf(bArr[0] & 255));
        }
    }
}
