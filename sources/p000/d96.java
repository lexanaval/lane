package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d96 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final d96 f5738a;
    private static final g48 descriptor;

    static {
        d96 d96Var = new d96();
        f5738a = d96Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PlaybackQueueContinuation.Playlist", d96Var, 8);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("nextPage", false);
        ps6Var.m8493l("totalPages", false);
        ps6Var.m8493l("shufflePages", true);
        ps6Var.m8493l("searchQuery", true);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("pageSize", true);
        ps6Var.m8493l("sort", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = f96.f9013i;
        hl8 hl8Var = hl8.f12990a;
        v04 v04Var = v04.f36362a;
        return new a74[]{hl8Var, v04Var, v04Var, ny0.f24549a, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), v04Var, kf4VarArr[7].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = f96.f9013i;
        Object obj = null;
        boolean z = true;
        es6 es6Var = null;
        String strMo2668n = null;
        String str = null;
        String str2 = null;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        boolean zMo2679y = false;
        int iMo2673s3 = 0;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str2);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    es6Var = (es6) yi1VarMo2661c.mo2672r(g48Var, 7, (a74) kf4VarArr[7].getValue(), es6Var);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new f96(i, strMo2668n, iMo2673s, iMo2673s2, zMo2679y, str, str2, iMo2673s3, es6Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        f96 f96Var = (f96) obj;
        f96Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = f96.f9013i;
        String str = f96Var.f9014a;
        es6 es6Var = f96Var.f9021h;
        int i = f96Var.f9020g;
        String str2 = f96Var.f9019f;
        String str3 = f96Var.f9018e;
        boolean z = f96Var.f9017d;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo169x(1, f96Var.f9015b, g48Var);
        zi1VarMo148c.mo169x(2, f96Var.f9016c, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 3, z);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i != 20) {
            zi1VarMo148c.mo169x(6, i, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || es6Var != es6.f8336k) {
            zi1VarMo148c.mo161p(g48Var, 7, (a74) kf4VarArr[7].getValue(), es6Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
