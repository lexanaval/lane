package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sl4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final sl4 f32513a;
    private static final g48 descriptor;

    static {
        sl4 sl4Var = new sl4();
        f32513a = sl4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LibraryOverviewItem", sl4Var, 9);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("name", false);
        ps6Var.m8493l("imageUrl", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("pinnedAt", false);
        ps6Var.m8493l("addedAt", true);
        ps6Var.m8493l("authorName", true);
        ps6Var.m8493l("lastPlayedAt", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{ul4.f35840j[0].getValue(), hl8Var, hl8Var, hl8Var, hl8Var, fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(hl8Var), fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = ul4.f35840j;
        Long l = null;
        boolean z = true;
        String str = null;
        int i = 0;
        fm4 fm4Var = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        Long l2 = null;
        Long l3 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    fm4Var = (fm4) yi1VarMo2661c.mo2672r(g48Var, 0, (a74) kf4VarArr[0].getValue(), fm4Var);
                    i |= 1;
                    break;
                case 1:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 5, ru4.f31152a, l2);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    l3 = (Long) yi1VarMo2661c.mo2678x(g48Var, 6, ru4.f31152a, l3);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 7, hl8.f12990a, str);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 8, ru4.f31152a, l);
                    i |= 256;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ul4(i, fm4Var, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, l2, l3, str, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ul4 ul4Var = (ul4) obj;
        ul4Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        a74 a74Var = (a74) ul4.f35840j[0].getValue();
        fm4 fm4Var = ul4Var.f35841a;
        Long l = ul4Var.f35849i;
        String str = ul4Var.f35848h;
        Long l2 = ul4Var.f35847g;
        zi1VarMo148c.mo161p(g48Var, 0, a74Var, fm4Var);
        zi1VarMo148c.mo170y(g48Var, 1, ul4Var.f35842b);
        zi1VarMo148c.mo170y(g48Var, 2, ul4Var.f35843c);
        zi1VarMo148c.mo170y(g48Var, 3, ul4Var.f35844d);
        zi1VarMo148c.mo170y(g48Var, 4, ul4Var.f35845e);
        ru4 ru4Var = ru4.f31152a;
        zi1VarMo148c.mo134B(g48Var, 5, ru4Var, ul4Var.f35846f);
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, ru4Var, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hl8.f12990a, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 8, ru4Var, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
