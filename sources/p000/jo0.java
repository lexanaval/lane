package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jo0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final jo0 f16505a;
    private static final g48 descriptor;

    static {
        jo0 jo0Var = new jo0();
        f16505a = jo0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeDrop", jo0Var, 15);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("revision", false);
        ps6Var.m8493l("status", false);
        ps6Var.m8493l("definition", false);
        ps6Var.m8493l("mintedCount", false);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("updatedAt", false);
        ps6Var.m8493l("publishedAt", true);
        ps6Var.m8493l("closedAt", true);
        ps6Var.m8493l("closeReason", true);
        ps6Var.m8493l("ruleHash", true);
        ps6Var.m8493l("issuanceEnabled", true);
        ps6Var.m8493l("marketEnabled", true);
        ps6Var.m8493l("deletedAt", true);
        ps6Var.m8493l("deleteReason", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        a74 a74VarM3837z = fy5.m3837z(ru4Var);
        a74 a74VarM3837z2 = fy5.m3837z(ru4Var);
        a74 a74VarM3837z3 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z4 = fy5.m3837z(hl8Var);
        a74 a74VarM3837z5 = fy5.m3837z(ru4Var);
        a74 a74VarM3837z6 = fy5.m3837z(hl8Var);
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, ru4Var, hl8Var, po0.f27565a, v04.f36362a, ru4Var, ru4Var, a74VarM3837z, a74VarM3837z2, a74VarM3837z3, a74VarM3837z4, ny0Var, ny0Var, a74VarM3837z5, a74VarM3837z6};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        Long l = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Long l2 = null;
        Long l3 = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        ro0 ro0Var = null;
        int iMo2673s = 0;
        boolean z = true;
        boolean zMo2679y = false;
        boolean zMo2679y2 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    jMo2657D = jMo2657D;
                    z = false;
                    jMo2657D = jMo2657D;
                    break;
                case 0:
                    jMo2657D = jMo2657D;
                    i |= 1;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    jMo2657D = jMo2657D;
                    break;
                case 1:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    strMo2668n = strMo2668n;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    strMo2668n = strMo2668n;
                    break;
                case 3:
                    ro0Var = (ro0) yi1VarMo2661c.mo2672r(g48Var, 3, po0.f27565a, ro0Var);
                    i |= 8;
                    strMo2668n = strMo2668n;
                    jMo2657D = jMo2657D;
                    break;
                case 4:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 4);
                    i |= 16;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i |= 64;
                    strMo2668n = strMo2668n;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 7, ru4.f31152a, l2);
                    i |= 128;
                    strMo2668n = strMo2668n;
                    jMo2657D = jMo2657D;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    l3 = (Long) yi1VarMo2661c.mo2678x(g48Var, 8, ru4.f31152a, l3);
                    i |= 256;
                    strMo2668n = strMo2668n;
                    jMo2657D = jMo2657D;
                    break;
                case 9:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 9, hl8.f12990a, str2);
                    i |= 512;
                    strMo2668n = strMo2668n;
                    jMo2657D = jMo2657D;
                    break;
                case 10:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 10, hl8.f12990a, str);
                    i |= 1024;
                    strMo2668n = strMo2668n;
                    jMo2657D = jMo2657D;
                    break;
                case 11:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 11);
                    i |= 2048;
                    strMo2668n = strMo2668n;
                    break;
                case 12:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 12);
                    i |= 4096;
                    strMo2668n = strMo2668n;
                    break;
                case 13:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 13, ru4.f31152a, l);
                    i |= 8192;
                    strMo2668n = strMo2668n;
                    jMo2657D = jMo2657D;
                    break;
                case 14:
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 14, hl8.f12990a, str3);
                    i |= 16384;
                    strMo2668n = strMo2668n;
                    jMo2657D = jMo2657D;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new lo0(i, strMo2668n, jMo2657D, strMo2668n2, ro0Var, iMo2673s, jMo2657D2, jMo2657D3, l2, l3, str2, str, zMo2679y, zMo2679y2, l, str3);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        lo0 lo0Var = (lo0) obj;
        lo0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = lo0Var.f20106a;
        String str2 = lo0Var.f20120o;
        Long l = lo0Var.f20119n;
        boolean z = lo0Var.f20118m;
        boolean z2 = lo0Var.f20117l;
        String str3 = lo0Var.f20116k;
        String str4 = lo0Var.f20115j;
        Long l2 = lo0Var.f20114i;
        Long l3 = lo0Var.f20113h;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo155j(g48Var, 1, lo0Var.f20107b);
        zi1VarMo148c.mo170y(g48Var, 2, lo0Var.f20108c);
        zi1VarMo148c.mo161p(g48Var, 3, po0.f27565a, lo0Var.f20109d);
        zi1VarMo148c.mo169x(4, lo0Var.f20110e, g48Var);
        zi1VarMo148c.mo155j(g48Var, 5, lo0Var.f20111f);
        zi1VarMo148c.mo155j(g48Var, 6, lo0Var.f20112g);
        if (zi1VarMo148c.mo151f(g48Var) || l3 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, ru4.f31152a, l3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, hl8.f12990a, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 10, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 11, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 12, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 13, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 14, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
