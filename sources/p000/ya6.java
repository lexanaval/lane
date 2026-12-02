package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ya6 {

    /* JADX INFO: renamed from: a */
    public static final cv0 f41612a;

    /* JADX INFO: renamed from: b */
    public static final d44 f41613b;

    static {
        cv0.f5129e.getClass();
        cv0 cv0Var = cv0.f5130f;
        bv0 bv0Var = cv0Var.f5134d;
        bv0 bv0Var2 = bv0.f3285k;
        if (bv0Var != bv0Var2) {
            cv0Var = new cv0(cv0Var.f5131a, cv0Var.f5132b, cv0Var.f5133c, bv0Var2);
        }
        f41612a = cv0Var;
        f41613b = e44.f7100d;
    }

    /* JADX INFO: renamed from: a */
    public static final String m12561a(String str, String str2) {
        String strMo7799a;
        String str3 = null;
        if (str == null || nl8.m7654p0(str) || str2 == null || nl8.m7654p0(str2)) {
            return null;
        }
        if (str.length() <= 16384) {
            try {
                List listM7664z0 = nl8.m7664z0(str, new char[]{'.'});
                if (listM7664z0.size() == 3) {
                    if (!listM7664z0.isEmpty()) {
                        Iterator it = listM7664z0.iterator();
                        while (it.hasNext()) {
                            if (nl8.m7654p0((String) it.next())) {
                            }
                        }
                    }
                    b54 b54VarM2765e = f41613b.m2765e(ul8.m10752P(cv0.m2151a(f41612a, (CharSequence) listM7664z0.get(1), 0, 6), 0, 3));
                    u54 u54Var = b54VarM2765e instanceof u54 ? (u54) b54VarM2765e : null;
                    b54 b54Var = u54Var != null ? (b54) u54Var.get("laneId") : null;
                    y54 y54Var = b54Var instanceof y54 ? (y54) b54Var : null;
                    if (y54Var != null) {
                        if (!y54Var.mo7800c()) {
                            y54Var = null;
                        }
                        if (y54Var != null && (strMo7799a = y54Var.mo7799a()) != null && !nl8.m7654p0(strMo7799a)) {
                            str3 = strMo7799a;
                        }
                    }
                    return str3 != null ? "account:".concat(AbstractC0454m7.m7106a("playback:".concat(str3))) : str2;
                }
            } catch (Exception unused) {
            }
        }
        return str2;
    }
}
