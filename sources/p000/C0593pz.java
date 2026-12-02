package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: renamed from: pz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0593pz implements u93 {

    /* JADX INFO: renamed from: a */
    public static final C0593pz f28140a;
    private static final g48 descriptor;

    static {
        C0593pz c0593pz = new C0593pz();
        f28140a = c0593pz;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.ApplyPlatformImportResponse", c0593pz, 6);
        ps6Var.m8493l("importId", false);
        ps6Var.m8493l("playlistId", false);
        ps6Var.m8493l("addedTracks", false);
        ps6Var.m8493l("alreadyPresentTracks", false);
        ps6Var.m8493l("tracksCount", false);
        ps6Var.m8493l("tracksVersion", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        a74 a74VarM3837z = fy5.m3837z(ru4.f31152a);
        hl8 hl8Var = hl8.f12990a;
        v04 v04Var = v04.f36362a;
        return new a74[]{hl8Var, hl8Var, v04Var, v04Var, v04Var, a74VarM3837z};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        boolean z = true;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        Long l = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 5, ru4.f31152a, l);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new C0668rz(i, strMo2668n, strMo2668n2, iMo2673s, iMo2673s2, iMo2673s3, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        C0668rz c0668rz = (C0668rz) obj;
        c0668rz.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = c0668rz.f31328a;
        Long l = c0668rz.f31333f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, c0668rz.f31329b);
        zi1VarMo148c.mo169x(2, c0668rz.f31330c, g48Var);
        zi1VarMo148c.mo169x(3, c0668rz.f31331d, g48Var);
        zi1VarMo148c.mo169x(4, c0668rz.f31332e, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
