package p000;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fh9 {

    /* JADX INFO: renamed from: a */
    public static final String f9454a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f9455b;

    /* JADX INFO: renamed from: c */
    public static HashMap f9456c;

    /* JADX INFO: renamed from: d */
    public static final String[] f9457d;

    /* JADX INFO: renamed from: e */
    public static final String[] f9458e;

    static {
        String str = Build.DEVICE;
        String str2 = Build.MANUFACTURER;
        f9454a = str + ", " + Build.MODEL + ", " + str2 + ", " + Build.VERSION.SDK_INT;
        f9455b = new byte[0];
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f9457d = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f9458e = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m3526a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ClassLoader classLoader = fh9.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (RuntimeException e) {
            C0863x8.m11927B("Util", "Ignoring invalid bundle", e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    /* JADX INFO: renamed from: b */
    public static boolean m3527b(bc6 bc6Var) {
        boolean z = false;
        if (bc6Var == null) {
            return false;
        }
        int iMo1056a0 = bc6Var.mo1056a0();
        if (iMo1056a0 != 1 || !bc6Var.mo1079m0(2)) {
            if (iMo1056a0 == 4 && bc6Var.mo1079m0(4)) {
                bc6Var.mo1098w();
            }
            if (bc6Var.mo1079m0(1)) {
                return z;
            }
            bc6Var.mo1072i0();
            return true;
        }
        bc6Var.mo1092t();
        z = true;
        if (bc6Var.mo1079m0(1)) {
            return z;
        }
        bc6Var.mo1072i0();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static long m3528c(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    /* JADX INFO: renamed from: d */
    public static String m3529d(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM2652g0 = dz0.m2652g0(str);
        int i = 0;
        String str2 = strM2652g0.split("-", 2)[0];
        HashMap map = f9456c;
        if (map == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f9457d;
            HashMap map2 = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        map2.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                map2.put(strArr[i2], strArr[i2 + 1]);
            }
            f9456c = map2;
            map = map2;
        }
        String str4 = (String) map.get(str2);
        if (str4 != null) {
            strM2652g0 = str4.concat(strM2652g0.substring(str2.length()));
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return strM2652g0;
        }
        while (true) {
            String[] strArr2 = f9458e;
            if (i >= strArr2.length) {
                return strM2652g0;
            }
            if (strM2652g0.startsWith(strArr2[i])) {
                return strArr2[i + 1] + strM2652g0.substring(strArr2[i].length());
            }
            i += 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX INFO: renamed from: e */
    public static int m3530e(long j, long j2) {
        long j3;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j) + 57;
        if (iNumberOfLeadingZeros > 65) {
            j3 = j * 100;
        } else {
            long j4 = ((j ^ 100) >>> 63) + Long.MAX_VALUE;
            if (iNumberOfLeadingZeros < 64) {
                j3 = j4;
            } else {
                long j5 = j * 100;
                if (j == 0 || j5 / j == 100) {
                    j3 = j5;
                } else {
                    j3 = j4;
                }
            }
        }
        long j6 = (j3 == Long.MAX_VALUE || j3 == Long.MIN_VALUE) ? j / (j2 / 100) : j3 / j2;
        if (j6 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j6 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j6;
    }

    /* JADX INFO: renamed from: f */
    public static void m3531f(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (looper.getThread().isAlive()) {
            if (looper == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m3532g(Service service, int i, Notification notification) {
        if (Build.VERSION.SDK_INT < 29) {
            service.startForeground(i, notification);
            return;
        }
        try {
            service.startForeground(i, notification, 2);
        } catch (RuntimeException e) {
            C0863x8.m11926A("Util", "The service must be declared with a foregroundServiceType that includes mediaPlayback");
            throw e;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3533h(bc6 bc6Var, boolean z) {
        return bc6Var == null || !bc6Var.mo1071i() || bc6Var.mo1056a0() == 1 || bc6Var.mo1056a0() == 4 || !(!z || bc6Var.mo1095u0() == 0 || bc6Var.mo1095u0() == 4);
    }

    /* JADX INFO: renamed from: i */
    public static r68 m3534i(up4 up4Var, z70 z70Var) {
        r68 r68Var = new r68();
        e79 e79Var = new e79(r68Var, up4Var, (byte) 1);
        y82 y82Var = y82.f41511i;
        r68Var.mo2098a(e79Var, y82Var);
        up4Var.mo2098a(new RunnableC0065bo(up4Var, r68Var, z70Var, (byte) 10), y82Var);
        return r68Var;
    }

    /* JADX INFO: renamed from: j */
    public static long m3535j(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
    }
}
