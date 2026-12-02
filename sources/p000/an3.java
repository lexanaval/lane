package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class an3 {

    /* JADX INFO: renamed from: a */
    public static final i90 f1092a;

    static {
        r99 r99VarM3568c;
        p91 p91VarM3566a = fk7.m3566a(xj1.class);
        try {
            r99VarM3568c = fk7.m3568c(xj1.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f1092a = new i90("ApplicationPluginRegistry", new n99(p91VarM3566a, r99VarM3568c));
    }

    /* JADX INFO: renamed from: a */
    public static final Object m423a(km3 km3Var) {
        C0958zt c0958zt = zo3.f43680b;
        xj1 xj1Var = (xj1) km3Var.f18271p.m12204d(f1092a);
        Object objM12204d = xj1Var != null ? xj1Var.m12204d(zo3.f43681c) : null;
        if (objM12204d != null) {
            return objM12204d;
        }
        StringBuilder sb = new StringBuilder("Plugin ");
        sb.append(c0958zt);
        i90 i90Var = zo3.f43681c;
        sb.append(" is not installed. Consider using `install(");
        sb.append(i90Var);
        sb.append(")` in client config first.");
        throw new IllegalStateException(sb.toString());
    }
}
