package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class db6 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f5817a;

    static {
        a25.m51e(cb6.f4037k);
        a25.m51e(0L);
        f5817a = new xk7("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m2290a(uk5 uk5Var) {
        uk5Var.getClass();
        if (uk5Var.equals(qk5.f28926i)) {
            return true;
        }
        if (!(uk5Var instanceof pk5)) {
            return false;
        }
        int i = ((pk5) uk5Var).f27406i;
        return i == 408 || i == 425 || i == 429 || (500 <= i && i < 600);
    }

    /* JADX INFO: renamed from: b */
    public static final Long m2291b(v02 v02Var) {
        String string;
        String strMo5733e = v02Var.mo671a().mo5733e("Retry-After");
        if (strMo5733e != null && (string = nl8.m7639L0(strMo5733e).toString()) != null) {
            Long lM10763a0 = ul8.m10763a0(10, string);
            if (lM10763a0 != null) {
                if (lM10763a0.longValue() < 0) {
                    lM10763a0 = null;
                }
                if (lM10763a0 != null) {
                    long jLongValue = lM10763a0.longValue();
                    if (jLongValue > 9223372036854775L) {
                        jLongValue = 9223372036854775L;
                    }
                    return Long.valueOf(jLongValue * 1000);
                }
            }
            try {
                long j = az1.m708a(string).f5706q;
                String strMo5733e2 = v02Var.mo671a().mo5733e("Date");
                long j2 = j - (strMo5733e2 != null ? az1.m708a(strMo5733e2) : ay1.m703a(null)).f5706q;
                return Long.valueOf(j2 >= 0 ? j2 : 0L);
            } catch (IllegalArgumentException | IllegalStateException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m2292c(String str) {
        int iIntValue;
        Integer numM10762Z = ul8.m10762Z(str);
        if (numM10762Z == null || (iIntValue = numM10762Z.intValue()) < 0 || iIntValue >= 26 || !z14.m12812k(String.valueOf(iIntValue), str)) {
            return null;
        }
        return numM10762Z;
    }
}
