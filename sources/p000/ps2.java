package p000;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ps2 {

    /* JADX INFO: renamed from: a */
    public static volatile ps2 f27769a;

    /* JADX INFO: renamed from: b */
    public static final ps2 f27770b;

    static {
        ps2 ps2Var = new ps2();
        Map map = Collections.EMPTY_MAP;
        f27770b = ps2Var;
    }

    /* JADX INFO: renamed from: a */
    public static ps2 m8489a() {
        ps2 ps2Var;
        xa7 xa7Var = xa7.f40023c;
        ps2 ps2Var2 = f27769a;
        if (ps2Var2 != null) {
            return ps2Var2;
        }
        synchronized (ps2.class) {
            ps2Var = f27769a;
            if (ps2Var == null) {
                Class cls = os2.f26170a;
                ps2 ps2Var3 = null;
                if (cls != null) {
                    try {
                        ps2Var3 = (ps2) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                ps2Var = ps2Var3 != null ? ps2Var3 : f27770b;
                f27769a = ps2Var;
            }
        }
        return ps2Var;
    }
}
