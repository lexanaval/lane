package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v58 {

    /* JADX INFO: renamed from: a */
    public static final xk7 f36629a = new xk7("/v1/shares/[^/]+");

    /* JADX INFO: renamed from: b */
    public static final i90 f36630b;

    /* JADX INFO: renamed from: c */
    public static final i90 f36631c;

    /* JADX INFO: renamed from: d */
    public static final i90 f36632d;

    static {
        r99 r99VarM3568c;
        r99 r99VarM3568c2;
        p91 p91VarM3566a = fk7.m3566a(de0.class);
        r99 r99VarM3568c3 = null;
        try {
            r99VarM3568c = fk7.m3568c(de0.class);
        } catch (Throwable unused) {
            r99VarM3568c = null;
        }
        f36630b = new i90("LaneAuthorizationSnapshot", new n99(p91VarM3566a, r99VarM3568c));
        p91 p91VarM3566a2 = fk7.m3566a(ho3.class);
        try {
            r99VarM3568c2 = fk7.m3568c(ho3.class);
        } catch (Throwable unused2) {
            r99VarM3568c2 = null;
        }
        f36631c = new i90("LaneUnrenderedRequest", new n99(p91VarM3566a2, r99VarM3568c2));
        p91 p91VarM3566a3 = fk7.m3566a(Boolean.class);
        try {
            r99VarM3568c3 = fk7.m3568c(Boolean.TYPE);
        } catch (Throwable unused3) {
        }
        f36632d = new i90("LaneAuthorizationRetried", new n99(p91VarM3566a3, r99VarM3568c3));
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m10957a(String str) {
        if (!m10958b(str)) {
            int iM7656r0 = nl8.m7656r0(6, str, "/auth/");
            String strM7640M0 = nl8.m7640M0(iM7656r0 == -1 ? "" : str.substring(6 + iM7656r0, str.length()), '/');
            if (strM7640M0.length() <= 0 || nl8.m7642d0(strM7640M0, '/')) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m10958b(String str) {
        str.getClass();
        String strM7640M0 = nl8.m7640M0(str, '/');
        return z14.m12812k(strM7640M0, "/auth/refresh") || z14.m12812k(strM7640M0, "/auth/refresh/recover");
    }
}
