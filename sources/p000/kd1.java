package p000;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kd1 {

    /* JADX INFO: renamed from: k */
    public static final String f17621k;

    /* JADX INFO: renamed from: l */
    public static final String f17622l;

    /* JADX INFO: renamed from: m */
    public static final String f17623m;

    /* JADX INFO: renamed from: n */
    public static final String f17624n;

    /* JADX INFO: renamed from: o */
    public static final String f17625o;

    /* JADX INFO: renamed from: p */
    public static final String f17626p;

    /* JADX INFO: renamed from: q */
    public static final String f17627q;

    /* JADX INFO: renamed from: r */
    public static final String f17628r;

    /* JADX INFO: renamed from: s */
    public static final String f17629s;

    /* JADX INFO: renamed from: t */
    public static final String f17630t;

    /* JADX INFO: renamed from: a */
    public final w58 f17631a;

    /* JADX INFO: renamed from: b */
    public final int f17632b;

    /* JADX INFO: renamed from: c */
    public final int f17633c;

    /* JADX INFO: renamed from: d */
    public final int f17634d;

    /* JADX INFO: renamed from: e */
    public final Uri f17635e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f17636f;

    /* JADX INFO: renamed from: g */
    public final Bundle f17637g;

    /* JADX INFO: renamed from: h */
    public final hs3 f17638h;

    /* JADX INFO: renamed from: i */
    public final boolean f17639i;

    /* JADX INFO: renamed from: j */
    public final Object f17640j;

    static {
        String str = fh9.f9454a;
        f17621k = "0";
        f17622l = "1";
        f17623m = "2";
        f17624n = "3";
        f17625o = "4";
        f17626p = "5";
        f17627q = "6";
        f17628r = "7";
        f17629s = "8";
        f17630t = "9";
    }

    public kd1(w58 w58Var, int i, int i2, int i3, Uri uri, CharSequence charSequence, Bundle bundle, boolean z, hs3 hs3Var, Object obj) {
        this.f17631a = w58Var;
        this.f17632b = i;
        this.f17633c = i2;
        this.f17634d = i3;
        this.f17635e = uri;
        this.f17636f = charSequence;
        this.f17637g = new Bundle(bundle);
        this.f17639i = z;
        this.f17638h = hs3Var;
        this.f17640j = obj;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6173b(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((kd1) list.get(i2)).f17638h.m4702b(0) == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static kd1 m6174c(w58 w58Var) {
        String str = w58Var.f38262b;
        Bundle bundle = w58Var.f38263c;
        if (!str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int i = Integer.parseInt(str.substring(40));
            Object objM6178j = m6178j(bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER", i == 40010 ? 5 : 0, 10);
            jd1 jd1Var = new jd1(0);
            jd1Var.m5609c(new w58(i), objM6178j);
            return jd1Var.m5607a();
        }
        int i2 = Integer.parseInt(str.substring(39));
        Object objM6178j2 = m6178j(bundle, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER", m6179k(i2), 10);
        jd1 jd1Var2 = new jd1(0);
        du4.m2554n("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", jd1Var2.f16063b == null);
        jd1Var2.f16064c = i2;
        jd1Var2.f16071j = m6181n(m6179k(i2), objM6178j2);
        return jd1Var2.m5607a();
    }

    /* JADX INFO: renamed from: f */
    public static fl7 m6175f(List list, x58 x58Var, xb6 xb6Var) {
        int i;
        is3 is3Var = new is3();
        for (int i2 = 0; i2 < list.size(); i2++) {
            kd1 kd1Var = (kd1) list.get(i2);
            w58 w58Var = kd1Var.f17631a;
            if ((w58Var == null || !x58Var.f39776a.contains(w58Var)) && ((i = kd1Var.f17632b) == -1 || !xb6Var.m12077a(i))) {
                if (kd1Var.f17639i) {
                    kd1Var = new kd1(kd1Var.f17631a, kd1Var.f17632b, kd1Var.f17633c, kd1Var.f17634d, kd1Var.f17635e, kd1Var.f17636f, new Bundle(kd1Var.f17637g), false, kd1Var.f17638h, kd1Var.f17640j);
                }
                is3Var.m5259a(kd1Var);
            } else {
                is3Var.m5259a(kd1Var);
            }
        }
        return is3Var.m5261c();
    }

    /* JADX INFO: renamed from: h */
    public static kd1 m6176h(int i, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f17621k);
        w58 w58VarM11395a = bundle2 == null ? null : w58.m11395a(bundle2);
        int i2 = bundle.getInt(f17622l, -1);
        int i3 = bundle.getInt(f17623m, 0);
        CharSequence charSequence = bundle.getCharSequence(f17624n, "");
        Bundle bundleM3526a = fh9.m3526a(bundle.getBundle(f17625o));
        boolean z = i < 3 || bundle.getBoolean(f17626p, true);
        Uri uri = (Uri) bundle.getParcelable(f17627q);
        int i4 = bundle.getInt(f17628r, 0);
        int[] intArray = bundle.getIntArray(f17629s);
        jd1 jd1Var = new jd1(i4, i3);
        String str = f17630t;
        if (w58VarM11395a != null) {
            jd1Var.m5609c(w58VarM11395a, m6178j(bundle, str, w58VarM11395a.f38261a == 40010 ? 5 : 0, i));
        }
        if (i2 != -1) {
            Object objM6178j = m6178j(bundle, str, m6179k(i2), i);
            du4.m2554n("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", jd1Var.f16063b == null);
            jd1Var.f16064c = i2;
            jd1Var.f16071j = m6181n(m6179k(i2), objM6178j);
        }
        if (uri != null && (Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"))) {
            du4.m2554n("Only content or resource Uris are supported for CommandButton", Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"));
            jd1Var.f16066e = uri;
        }
        jd1Var.f16067f = charSequence;
        if (bundleM3526a == null) {
            bundleM3526a = Bundle.EMPTY;
        }
        jd1Var.f16068g = new Bundle(bundleM3526a);
        jd1Var.f16069h = z;
        if (intArray == null) {
            intArray = new int[]{6};
        }
        du4.m2555o(intArray.length != 0);
        hs3 hs3Var = hs3.f13274k;
        jd1Var.f16070i = intArray.length == 0 ? hs3.f13274k : new hs3(Arrays.copyOf(intArray, intArray.length));
        return jd1Var.m5607a();
    }

    /* JADX INFO: renamed from: i */
    public static fl7 m6177i(List list, boolean z, boolean z2, int i) {
        int iM4702b;
        if (list.isEmpty()) {
            js3 js3Var = ms3.f22705j;
            return fl7.f9570m;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            kd1 kd1Var = (kd1) list.get(i4);
            boolean z3 = kd1Var.f17639i;
            hs3 hs3Var = kd1Var.f17638h;
            if (z3 && kd1Var.m6182a()) {
                for (int i5 = 0; i5 < hs3Var.f13276j && (iM4702b = hs3Var.m4702b(i5)) != 6; i5++) {
                    if (z && i2 == -1 && iM4702b == 2) {
                        i2 = i4;
                        break;
                    }
                    if (z2 && i3 == -1 && iM4702b == 3) {
                        i3 = i4;
                        break;
                    }
                }
            }
        }
        js3 js3Var2 = ms3.f22705j;
        is3 is3Var = new is3();
        if (i2 != -1) {
            is3Var.m5259a(((kd1) list.get(i2)).m6183d(2, i));
        }
        if (i3 != -1) {
            is3Var.m5259a(((kd1) list.get(i3)).m6183d(3, i));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            kd1 kd1Var2 = (kd1) list.get(i6);
            if (kd1Var2.f17639i && kd1Var2.m6182a() && i6 != i2 && i6 != i3 && kd1Var2.f17638h.m4701a(6)) {
                is3Var.m5259a(kd1Var2.m6183d(6, i));
            }
        }
        return is3Var.m5261c();
    }

    /* JADX INFO: renamed from: j */
    public static Object m6178j(Bundle bundle, String str, int i, int i2) {
        if (!bundle.containsKey(str)) {
            return null;
        }
        switch (i) {
            case 1:
                return Long.valueOf(bundle.getLong(str));
            case 2:
                return Integer.valueOf(bundle.getInt(str));
            case 3:
                return Boolean.valueOf(bundle.getBoolean(str));
            case 4:
                return Float.valueOf(bundle.getFloat(str));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Bundle bundle2 = bundle.getBundle(str);
                bundle2.getClass();
                return ee7.m2887a(bundle2);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Bundle bundle3 = bundle.getBundle(str);
                bundle3.getClass();
                return s45.m9583a(i2, bundle3);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Bundle bundle4 = bundle.getBundle(str);
                bundle4.getClass();
                return w45.m11336a(i2, bundle4);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                Bundle bundle5 = bundle.getBundle(str);
                bundle5.getClass();
                return i69.m4889b(bundle5);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m6179k(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 5) {
            return 1;
        }
        if (i == 10) {
            return 2;
        }
        if (i == 19) {
            return 7;
        }
        if (i == 24) {
            return 4;
        }
        if (i == 29) {
            return 8;
        }
        if (i == 31) {
            return 6;
        }
        switch (i) {
            case 13:
                return 4;
            case 14:
                return 3;
            case 15:
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m6180l(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    /* JADX INFO: renamed from: n */
    public static Object m6181n(int i, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                du4.m2554n("Parameter has incorrect type.", obj instanceof Long);
                return obj;
            case 2:
                du4.m2554n("Parameter has incorrect type.", obj instanceof Integer);
                return obj;
            case 3:
                du4.m2554n("Parameter has incorrect type.", obj instanceof Boolean);
                return obj;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                du4.m2554n("Parameter has incorrect type.", obj instanceof Float);
                return obj;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                du4.m2554n("Parameter has incorrect type.", obj instanceof ee7);
                return obj;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                du4.m2554n("Parameter has incorrect type.", obj instanceof s45);
                return obj;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                du4.m2554n("Parameter has incorrect type.", obj instanceof w45);
                return obj;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                du4.m2554n("Parameter has incorrect type.", obj instanceof i69);
                return obj;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6182a() {
        Object obj = this.f17640j;
        w58 w58Var = this.f17631a;
        if (w58Var != null) {
            int i = w58Var.f38261a;
            if (i != 0) {
                return i == 40010 && obj != null;
            }
            return true;
        }
        int i2 = this.f17632b;
        if (i2 != 19) {
            if (i2 != 24) {
                if (i2 != 29 && i2 != 31) {
                    switch (i2) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                        case 10:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        return obj != null;
    }

    /* JADX INFO: renamed from: d */
    public final kd1 m6183d(int i, int i2) {
        String str;
        w58 w58Var = this.f17631a;
        if (w58Var != null && w58Var.f38261a == 0) {
            return m6184e(new hs3(new int[]{i}));
        }
        Bundle bundle = Bundle.EMPTY;
        if (this.f17640j != null) {
            bundle = new Bundle();
            m6187o("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", i2, bundle);
        }
        if (w58Var != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + w58Var.f38261a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.f17632b;
        }
        return new kd1(new w58(str, bundle), -1, this.f17633c, this.f17634d, this.f17635e, this.f17636f, this.f17637g, this.f17639i, new hs3(new int[]{i}), null);
    }

    /* JADX INFO: renamed from: e */
    public final kd1 m6184e(hs3 hs3Var) {
        if (this.f17638h.equals(hs3Var)) {
            return this;
        }
        return new kd1(this.f17631a, this.f17632b, this.f17633c, this.f17634d, this.f17635e, this.f17636f, new Bundle(this.f17637g), this.f17639i, hs3Var, this.f17640j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd1)) {
            return false;
        }
        kd1 kd1Var = (kd1) obj;
        return Objects.equals(this.f17631a, kd1Var.f17631a) && this.f17632b == kd1Var.f17632b && this.f17633c == kd1Var.f17633c && this.f17634d == kd1Var.f17634d && Objects.equals(this.f17635e, kd1Var.f17635e) && TextUtils.equals(this.f17636f, kd1Var.f17636f) && this.f17639i == kd1Var.f17639i && this.f17638h.equals(kd1Var.f17638h) && Objects.equals(this.f17640j, kd1Var.f17640j);
    }

    /* JADX INFO: renamed from: g */
    public final void m6185g(bc6 bc6Var) {
        if (this.f17639i) {
            Object obj = this.f17640j;
            int i = this.f17632b;
            if (i == 19) {
                if (obj != null) {
                    bc6Var.mo1070h0((w45) obj);
                    return;
                }
                return;
            }
            if (i == 24) {
                if (obj != null) {
                    bc6Var.mo1036M(((Float) obj).floatValue());
                    return;
                } else if (bc6Var.mo1096v() == 0.0f) {
                    bc6Var.mo1052W();
                    return;
                } else {
                    bc6Var.mo1017C0();
                    return;
                }
            }
            if (i == 29) {
                if (obj != null) {
                    bc6Var.mo1024G((i69) obj);
                    return;
                }
                return;
            }
            if (i == 31) {
                if (obj != null) {
                    bc6Var.mo1087q0((s45) obj);
                    return;
                }
                return;
            }
            switch (i) {
                case 1:
                    if (obj == null) {
                        bc6Var.mo1044Q(!bc6Var.mo1071i());
                    } else {
                        bc6Var.mo1044Q(((Boolean) obj).booleanValue());
                    }
                    break;
                case 2:
                    bc6Var.mo1092t();
                    break;
                case 3:
                    bc6Var.stop();
                    break;
                case 4:
                    bc6Var.mo1098w();
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    if (obj != null) {
                        bc6Var.mo1032K(((Long) obj).longValue());
                    }
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    bc6Var.mo1094u();
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    bc6Var.mo1038N();
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    bc6Var.mo1055Z();
                    break;
                case 9:
                    bc6Var.mo1033K0();
                    break;
                case 10:
                    if (obj != null) {
                        bc6Var.mo1046R(((Integer) obj).intValue());
                    }
                    break;
                case 11:
                    bc6Var.mo1037M0();
                    break;
                case 12:
                    bc6Var.mo1035L0();
                    break;
                case 13:
                    if (obj != null) {
                        bc6Var.mo1040O(((Float) obj).floatValue());
                    }
                    break;
                case 14:
                    if (obj == null) {
                        bc6Var.mo1076l(!bc6Var.mo1023F0());
                    } else {
                        bc6Var.mo1076l(((Boolean) obj).booleanValue());
                    }
                    break;
                case 15:
                    if (obj != null) {
                        bc6Var.mo1081n0(((Integer) obj).intValue());
                    }
                    break;
            }
        }
    }

    public final int hashCode() {
        return Objects.hash(this.f17631a, Integer.valueOf(this.f17632b), Integer.valueOf(this.f17633c), Integer.valueOf(this.f17634d), this.f17636f, Boolean.valueOf(this.f17639i), this.f17635e, this.f17638h, this.f17640j);
    }

    /* JADX INFO: renamed from: m */
    public final Bundle m6186m(int i) {
        Bundle bundle = new Bundle();
        w58 w58Var = this.f17631a;
        if (w58Var != null) {
            bundle.putBundle(f17621k, w58Var.m11396b());
        }
        int i2 = this.f17632b;
        if (i2 != -1) {
            bundle.putInt(f17622l, i2);
        }
        int i3 = this.f17633c;
        if (i3 != 0) {
            bundle.putInt(f17628r, i3);
        }
        int i4 = this.f17634d;
        if (i4 != 0) {
            bundle.putInt(f17623m, i4);
        }
        CharSequence charSequence = this.f17636f;
        if (charSequence != "") {
            bundle.putCharSequence(f17624n, charSequence);
        }
        Bundle bundle2 = this.f17637g;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f17625o, bundle2);
        }
        Uri uri = this.f17635e;
        if (uri != null) {
            bundle.putParcelable(f17627q, uri);
        }
        boolean z = this.f17639i;
        if (!z) {
            bundle.putBoolean(f17626p, z);
        }
        hs3 hs3Var = this.f17638h;
        if (hs3Var.f13276j != 1 || hs3Var.m4702b(0) != 6) {
            bundle.putIntArray(f17629s, Arrays.copyOfRange(hs3Var.f13275i, 0, hs3Var.f13276j));
        }
        if (this.f17640j != null) {
            m6187o(f17630t, i, bundle);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: o */
    public final void m6187o(String str, int i, Bundle bundle) {
        int iM6179k;
        w58 w58Var = this.f17631a;
        if (w58Var != null) {
            iM6179k = w58Var.f38261a == 40010 ? 5 : 0;
        } else {
            iM6179k = m6179k(this.f17632b);
        }
        Object obj = this.f17640j;
        switch (iM6179k) {
            case 1:
                bundle.putLong(str, ((Long) obj).longValue());
                break;
            case 2:
                bundle.putInt(str, ((Integer) obj).intValue());
                break;
            case 3:
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                break;
            case 4:
                bundle.putFloat(str, ((Float) obj).floatValue());
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                bundle.putBundle(str, ((ee7) obj).mo296c());
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                bundle.putBundle(str, ((s45) obj).m9584b(i, false));
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                bundle.putBundle(str, ((w45) obj).m11337b(i));
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                bundle.putBundle(str, ((i69) obj).m4891c());
                break;
        }
    }
}
