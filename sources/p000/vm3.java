package p000;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vm3 {

    /* JADX INFO: renamed from: a */
    public static final i90 f37278a;

    static {
        r99 r99Var;
        p91 p91VarM3566a = fk7.m3566a(Map.class);
        try {
            d74 d74VarM3799I = fy5.m3799I(fk7.m3569d(um3.class, d74.f5629c));
            d74 d74VarM3799I2 = fy5.m3799I(fk7.m3568c(Object.class));
            gk7 gk7Var = fk7.f9542a;
            p91 p91VarM3566a2 = fk7.m3566a(Map.class);
            List listAsList = Arrays.asList(d74VarM3799I, d74VarM3799I2);
            gk7Var.getClass();
            listAsList.getClass();
            r99Var = new r99(p91VarM3566a2, listAsList, 2);
        } catch (Throwable unused) {
            r99Var = null;
        }
        f37278a = new i90("EngineCapabilities", new n99(p91VarM3566a, r99Var));
        i15.m4855y(gp3.f11596a);
    }
}
