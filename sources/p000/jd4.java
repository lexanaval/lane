package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd4 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f16072a = new xk7("%(\\d+)[$]s");

    /* JADX INFO: renamed from: b */
    public static final ky5 f16073b = i15.m4847q(null);

    /* JADX INFO: renamed from: a */
    public static final String m5640a(mc4 mc4Var, String str, Object[] objArr) {
        String str2;
        if (z14.m12812k(str, "ru")) {
            str2 = mc4Var.f21993j;
        } else {
            str2 = z14.m12812k(str, "uk") ? mc4Var.f21994k : mc4Var.f21992i;
        }
        if (objArr.length == 0) {
            return str2;
        }
        return f16072a.m12223e(str2, new mi3(objArr, (byte) 17));
    }

    /* JADX INFO: renamed from: b */
    public static final String m5641b(mc4 mc4Var, Object... objArr) {
        mc4Var.getClass();
        String language = (String) f16073b.getValue();
        if (language == null) {
            language = i46.f13744a.m7926y().m1318a().f1636a.getLanguage();
        }
        return m5640a(mc4Var, language, objArr);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX INFO: renamed from: c */
    public static final String m5642c(long j, mc4 mc4Var, mc4 mc4Var2, mc4 mc4Var3, Object... objArr) {
        mc4Var.getClass();
        mc4Var2.getClass();
        mc4Var3.getClass();
        String language = (String) f16073b.getValue();
        if (language == null) {
            language = i46.f13744a.m7926y().m1318a().f1636a.getLanguage();
        }
        if (z14.m12812k(language, "ru") || z14.m12812k(language, "uk")) {
            long j2 = j % 100;
            if (11 > j2 || j2 >= 15) {
                long j3 = j % 10;
                if (j3 != 1) {
                    if (2 > j3 || j3 >= 5) {
                        mc4Var = mc4Var3;
                    } else {
                        mc4Var = mc4Var2;
                    }
                }
            } else {
                mc4Var = mc4Var3;
            }
        } else if (j != 1) {
            mc4Var = mc4Var3;
        }
        return m5640a(mc4Var, language, objArr);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m5643d(mc4 mc4Var, String str) {
        return z14.m12812k(str, mc4Var.f21992i) || z14.m12812k(str, mc4Var.f21993j) || z14.m12812k(str, mc4Var.f21994k);
    }

    /* JADX INFO: renamed from: e */
    public static final String m5644e(long j) {
        return j + " " + m5645f(j);
    }

    /* JADX INFO: renamed from: f */
    public static final String m5645f(long j) {
        return m5642c(j, mc4.f21772ld, mc4.f21726id, mc4.f21741jd, new Object[0]);
    }
}
