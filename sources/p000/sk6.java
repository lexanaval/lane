package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sk6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final sk6 f32501a;
    private static final g48 descriptor;

    static {
        sk6 sk6Var = new sk6();
        f32501a = sk6Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PlaylistInviteLinkPreview", sk6Var, 6);
        ps6Var.m8493l("invitationId", false);
        ps6Var.m8493l("playlistId", false);
        ps6Var.m8493l("playlistName", false);
        ps6Var.m8493l("playlistCoverUrl", false);
        ps6Var.m8493l("inviter", false);
        ps6Var.m8493l("expiresAt", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, pe9.f27205a, ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        re9 re9Var = null;
        long jMo2657D = 0;
        boolean z = true;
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
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    re9Var = (re9) yi1VarMo2661c.mo2672r(g48Var, 4, pe9.f27205a, re9Var);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new uk6(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, re9Var, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        uk6 uk6Var = (uk6) obj;
        uk6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, uk6Var.f35818a);
        zi1VarMo148c.mo170y(g48Var, 1, uk6Var.f35819b);
        zi1VarMo148c.mo170y(g48Var, 2, uk6Var.f35820c);
        zi1VarMo148c.mo170y(g48Var, 3, uk6Var.f35821d);
        zi1VarMo148c.mo161p(g48Var, 4, pe9.f27205a, uk6Var.f35822e);
        zi1VarMo148c.mo155j(g48Var, 5, uk6Var.f35823f);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
