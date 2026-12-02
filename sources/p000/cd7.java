package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cd7 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final cd7 f4112a;
    private static final g48 descriptor;

    static {
        cd7 cd7Var = new cd7();
        f4112a = cd7Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.PushRegistrationReceipt", cd7Var, 7);
        ps6Var.m8493l("registrationVersion", false);
        ps6Var.m8493l("registrationId", false);
        ps6Var.m8493l("installationId", false);
        ps6Var.m8493l("provider", false);
        ps6Var.m8493l("platform", false);
        ps6Var.m8493l("enabled", false);
        ps6Var.m8493l("revision", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{v04.f36362a, hl8Var, hl8Var, hl8Var, hl8Var, ny0.f24549a, ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        int i = 0;
        int iMo2673s = 0;
        boolean zMo2679y = false;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        long jMo2657D = 0;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    break;
                case 0:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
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
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i |= 64;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new ed7(i, iMo2673s, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, zMo2679y, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ed7 ed7Var = (ed7) obj;
        ed7Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo169x(0, ed7Var.f7551a, g48Var);
        zi1VarMo148c.mo170y(g48Var, 1, ed7Var.f7552b);
        zi1VarMo148c.mo170y(g48Var, 2, ed7Var.f7553c);
        zi1VarMo148c.mo170y(g48Var, 3, ed7Var.f7554d);
        zi1VarMo148c.mo170y(g48Var, 4, ed7Var.f7555e);
        zi1VarMo148c.mo159n(g48Var, 5, ed7Var.f7556f);
        zi1VarMo148c.mo155j(g48Var, 6, ed7Var.f7557g);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
