package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gk6 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final gk6 f11336a;
    private static final g48 descriptor;

    static {
        gk6 gk6Var = new gk6();
        f11336a = gk6Var;
        ps6 ps6Var = new ps6("PLAYLIST_INVITATION", gk6Var, 8);
        ps6Var.m8493l("id", false);
        ps6Var.m8493l("timestamp", false);
        ps6Var.m8493l("read", false);
        ps6Var.m8493l("actorInfo", false);
        ps6Var.m8493l("playlistId", false);
        ps6Var.m8493l("playlistName", false);
        ps6Var.m8493l("playlistCoverUrl", false);
        ps6Var.m8493l("invitationId", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, ru4.f31152a, ny0.f24549a, C0344j9.f15909a, hl8Var, hl8Var, hl8Var, hl8Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        C0419l9 c0419l9 = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    c0419l9 = (C0419l9) yi1VarMo2661c.mo2672r(g48Var, 3, C0344j9.f15909a, c0419l9);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ik6(i, strMo2668n, jMo2657D, zMo2679y, c0419l9, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ik6 ik6Var = (ik6) obj;
        ik6Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, ik6Var.f14703b);
        zi1VarMo148c.mo155j(g48Var, 1, ik6Var.f14704c);
        zi1VarMo148c.mo159n(g48Var, 2, ik6Var.f14705d);
        zi1VarMo148c.mo161p(g48Var, 3, C0344j9.f15909a, ik6Var.f14706e);
        zi1VarMo148c.mo170y(g48Var, 4, ik6Var.f14707f);
        zi1VarMo148c.mo170y(g48Var, 5, ik6Var.f14708g);
        zi1VarMo148c.mo170y(g48Var, 6, ik6Var.f14709h);
        zi1VarMo148c.mo170y(g48Var, 7, ik6Var.f14710i);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
