package p000;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s48 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final s48 f31580a = new s48();

    /* JADX INFO: renamed from: b */
    public static final i48 f31581b;

    static {
        g48[] g48VarArr = new g48[0];
        if (nl8.m7654p0("ServerEvent")) {
            fr2.m3618q("Blank serial names are prohibited");
        } else {
            q91 q91Var = new q91("ServerEvent");
            f31581b = new i48("ServerEvent", wl8.f38939d, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        String strMo7799a = null;
        s44 s44Var = rz1Var instanceof s44 ? (s44) rz1Var : null;
        if (s44Var == null) {
            px7.m8574k("Server events require JSON");
            return null;
        }
        u54 u54VarM1591g = c54.m1591g(s44Var.mo9582l());
        b54 b54Var = (b54) u54VarM1591g.get("type");
        if (b54Var != null) {
            y54 y54VarM1592h = c54.m1592h(b54Var);
            if (!(y54VarM1592h instanceof r54)) {
                strMo7799a = y54VarM1592h.mo7799a();
            }
        }
        if (strMo7799a != null) {
            switch (strMo7799a.hashCode()) {
                case -1677768835:
                    if (strMo7799a.equals("FRIEND_ONLINE_STATUS")) {
                        e44 e44VarMo9581d = s44Var.mo9581d();
                        e44VarMo9581d.getClass();
                        return (r48) e44VarMo9581d.m2761a(z33.Companion.serializer(), u54VarM1591g);
                    }
                    break;
                case -1458274296:
                    if (strMo7799a.equals("PREMIUM_GIFT_RECEIVED")) {
                        e44 e44VarMo9581d2 = s44Var.mo9581d();
                        e44VarMo9581d2.getClass();
                        return (r48) e44VarMo9581d2.m2761a(iz6.Companion.serializer(), u54VarM1591g);
                    }
                    break;
                case -449995446:
                    if (strMo7799a.equals("NEW_NOTIFICATION")) {
                        e44 e44VarMo9581d3 = s44Var.mo9581d();
                        e44VarMo9581d3.getClass();
                        return (r48) e44VarMo9581d3.m2761a(ll5.Companion.serializer(), u54VarM1591g);
                    }
                    break;
                case 332375952:
                    if (strMo7799a.equals("FRIEND_ACTIVITY")) {
                        e44 e44VarMo9581d4 = s44Var.mo9581d();
                        e44VarMo9581d4.getClass();
                        return (r48) e44VarMo9581d4.m2761a(w33.Companion.serializer(), u54VarM1591g);
                    }
                    break;
                case 1218905824:
                    if (strMo7799a.equals("BADGE_AWARDED")) {
                        e44 e44VarMo9581d5 = s44Var.mo9581d();
                        e44VarMo9581d5.getClass();
                        return (r48) e44VarMo9581d5.m2761a(qk0.Companion.serializer(), u54VarM1591g);
                    }
                    break;
                case 1237665159:
                    if (strMo7799a.equals("IMPORT_PROGRESS")) {
                        e44 e44VarMo9581d6 = s44Var.mo9581d();
                        e44VarMo9581d6.getClass();
                        return (r48) e44VarMo9581d6.m2761a(yu3.Companion.serializer(), u54VarM1591g);
                    }
                    break;
                case 1364333993:
                    if (strMo7799a.equals("PREMIUM_ACTIVATED")) {
                        e44 e44VarMo9581d7 = s44Var.mo9581d();
                        e44VarMo9581d7.getClass();
                        return (r48) e44VarMo9581d7.m2761a(gw6.Companion.serializer(), u54VarM1591g);
                    }
                    break;
                case 1881131390:
                    if (strMo7799a.equals("PROXY_REQUEST")) {
                        e44 e44VarMo9581d8 = s44Var.mo9581d();
                        e44VarMo9581d8.getClass();
                        return (r48) e44VarMo9581d8.m2761a(mb7.Companion.serializer(), u54VarM1591g);
                    }
                    break;
            }
        }
        return new ic9(u54VarM1591g, strMo7799a);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ox5 ox5Var;
        Map mapSingletonMap;
        r48 r48Var = (r48) obj;
        r48Var.getClass();
        h54 h54Var = eo2Var instanceof h54 ? (h54) eo2Var : null;
        if (h54Var == null) {
            px7.m8574k("Server events require JSON");
            return;
        }
        if (r48Var instanceof ll5) {
            e44 e44VarMo149d = h54Var.mo149d();
            e44VarMo149d.getClass();
            ox5Var = new ox5("NEW_NOTIFICATION", e44VarMo149d.m2763c(ll5.Companion.serializer(), r48Var));
        } else if (r48Var instanceof gw6) {
            e44 e44VarMo149d2 = h54Var.mo149d();
            e44VarMo149d2.getClass();
            ox5Var = new ox5("PREMIUM_ACTIVATED", e44VarMo149d2.m2763c(gw6.Companion.serializer(), r48Var));
        } else if (r48Var instanceof iz6) {
            e44 e44VarMo149d3 = h54Var.mo149d();
            e44VarMo149d3.getClass();
            ox5Var = new ox5("PREMIUM_GIFT_RECEIVED", e44VarMo149d3.m2763c(iz6.Companion.serializer(), r48Var));
        } else if (r48Var instanceof mb7) {
            e44 e44VarMo149d4 = h54Var.mo149d();
            e44VarMo149d4.getClass();
            ox5Var = new ox5("PROXY_REQUEST", e44VarMo149d4.m2763c(mb7.Companion.serializer(), r48Var));
        } else if (r48Var instanceof w33) {
            e44 e44VarMo149d5 = h54Var.mo149d();
            e44VarMo149d5.getClass();
            ox5Var = new ox5("FRIEND_ACTIVITY", e44VarMo149d5.m2763c(w33.Companion.serializer(), r48Var));
        } else if (r48Var instanceof z33) {
            e44 e44VarMo149d6 = h54Var.mo149d();
            e44VarMo149d6.getClass();
            ox5Var = new ox5("FRIEND_ONLINE_STATUS", e44VarMo149d6.m2763c(z33.Companion.serializer(), r48Var));
        } else if (r48Var instanceof yu3) {
            e44 e44VarMo149d7 = h54Var.mo149d();
            e44VarMo149d7.getClass();
            ox5Var = new ox5("IMPORT_PROGRESS", e44VarMo149d7.m2763c(yu3.Companion.serializer(), r48Var));
        } else {
            if (!(r48Var instanceof qk0)) {
                if (r48Var instanceof ic9) {
                    h54Var.mo136D(((ic9) r48Var).f14295b);
                    return;
                } else {
                    fr2.m3615n();
                    return;
                }
            }
            e44 e44VarMo149d8 = h54Var.mo149d();
            e44VarMo149d8.getClass();
            ox5Var = new ox5("BADGE_AWARDED", e44VarMo149d8.m2763c(qk0.Companion.serializer(), r48Var));
        }
        String str = (String) ox5Var.f26456i;
        u54 u54VarM1591g = c54.m1591g((b54) ox5Var.f26457j);
        y54 y54VarM1587c = c54.m1587c(str);
        if (u54VarM1591g.isEmpty()) {
            mapSingletonMap = Collections.singletonMap("type", y54VarM1587c);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(u54VarM1591g);
            linkedHashMap.put("type", y54VarM1587c);
            mapSingletonMap = linkedHashMap;
        }
        h54Var.mo136D(new u54(mapSingletonMap));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f31581b;
    }
}
