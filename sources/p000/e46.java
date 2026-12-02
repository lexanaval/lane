package p000;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e46 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final e46 f7114a = new e46();

    /* JADX INFO: renamed from: b */
    public static final i48 f7115b;

    static {
        g48[] g48VarArr = new g48[0];
        if (nl8.m7654p0("PlatformImportSource")) {
            fr2.m3618q("Blank serial names are prohibited");
        } else {
            q91 q91Var = new q91("PlatformImportSource");
            f7115b = new i48("PlatformImportSource", wl8.f38939d, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m2767f(u54 u54Var, String str) {
        Object obj = u54Var.get(str);
        y54 y54Var = obj instanceof y54 ? (y54) obj : null;
        if (y54Var != null) {
            oy3 oy3Var = c54.f3730a;
            String strMo7799a = y54Var instanceof r54 ? null : y54Var.mo7799a();
            if (strMo7799a != null) {
                return strMo7799a;
            }
        }
        px7.m8574k("Invalid import source");
        return null;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        s44 s44Var = rz1Var instanceof s44 ? (s44) rz1Var : null;
        if (s44Var == null) {
            px7.m8574k("Import sources require JSON");
            return null;
        }
        u54 u54VarM1591g = c54.m1591g(s44Var.mo9582l());
        Set setKeySet = u54VarM1591g.f35127i.keySet();
        if (z14.m12812k(setKeySet, r00.m9108q0(new String[]{"type", "playlistId"}))) {
            if (!m2767f(u54VarM1591g, "type").equals("playlist")) {
                px7.m8574k("Invalid import source");
                return null;
            }
            c46 c46Var = d46.Companion;
            String strM2767f = m2767f(u54VarM1591g, "playlistId");
            c46Var.getClass();
            return new d46(28, "playlist", strM2767f, null, null, null);
        }
        if (z14.m12812k(setKeySet, r00.m9108q0(new String[]{"type", "spotifyBearerToken", "spotifyClientToken"}))) {
            if (!m2767f(u54VarM1591g, "type").equals("likes")) {
                px7.m8574k("Invalid import source");
                return null;
            }
            c46 c46Var2 = d46.Companion;
            String strM2767f2 = m2767f(u54VarM1591g, "spotifyBearerToken");
            String strM2767f3 = m2767f(u54VarM1591g, "spotifyClientToken");
            c46Var2.getClass();
            return new d46(18, "likes", null, strM2767f2, strM2767f3, null);
        }
        if (!z14.m12812k(setKeySet, r00.m9108q0(new String[]{"type", "soundcloudProfileUrl"}))) {
            px7.m8574k("Invalid import source");
            return null;
        }
        if (!m2767f(u54VarM1591g, "type").equals("likes")) {
            px7.m8574k("Invalid import source");
            return null;
        }
        c46 c46Var3 = d46.Companion;
        String strM2767f4 = m2767f(u54VarM1591g, "soundcloudProfileUrl");
        c46Var3.getClass();
        return new d46(14, "likes", null, null, null, strM2767f4);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        d46 d46Var = (d46) obj;
        d46Var.getClass();
        h54 h54Var = eo2Var instanceof h54 ? (h54) eo2Var : null;
        if (h54Var == null) {
            px7.m8574k("Import sources require JSON");
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        y54 y54VarM1587c = c54.m1587c(d46Var.f5503a);
        y54VarM1587c.getClass();
        String str = d46Var.f5504b;
        if (str != null) {
            y54 y54VarM1587c2 = c54.m1587c(str);
            y54VarM1587c2.getClass();
        }
        String str2 = d46Var.f5505c;
        if (str2 != null) {
            y54 y54VarM1587c3 = c54.m1587c(str2);
            y54VarM1587c3.getClass();
        }
        String str3 = d46Var.f5506d;
        if (str3 != null) {
            y54 y54VarM1587c4 = c54.m1587c(str3);
            y54VarM1587c4.getClass();
        }
        String str4 = d46Var.f5507e;
        if (str4 != null) {
            y54 y54VarM1587c5 = c54.m1587c(str4);
            y54VarM1587c5.getClass();
        }
        h54Var.mo136D(new u54(linkedHashMap));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f7115b;
    }
}
