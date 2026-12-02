package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class er1 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final er1 f8255a;
    private static final g48 descriptor;

    static {
        er1 er1Var = new er1();
        f8255a = er1Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.CreatedReplyResponse", er1Var, 10);
        ps6Var.m8493l("_id", false);
        ps6Var.m8493l("parentCommentId", false);
        ps6Var.m8493l("laneId", false);
        ps6Var.m8493l("text", false);
        ps6Var.m8493l("timestamp", false);
        ps6Var.m8493l("attachment", true);
        ps6Var.m8493l("replyToLaneId", false);
        ps6Var.m8493l("replyToUserName", false);
        ps6Var.m8493l("userAppearance", true);
        ps6Var.m8493l("premiumExpiresIn", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, ru4Var, fy5.m3837z(hl8Var), hl8Var, hl8Var, fy5.m3837z(po5.f27583a), fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        Long l = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String str = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        long jMo2657D = 0;
        int i = 0;
        boolean z = true;
        ng0 ng0Var = null;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    ng0Var = (ng0) yi1VarMo2661c.mo2678x(g48Var, 8, po5.f27583a, ng0Var);
                    i |= 256;
                    break;
                case 9:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 9, ru4.f31152a, l);
                    i |= 512;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new gr1(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, jMo2657D, str, strMo2668n5, strMo2668n6, ng0Var, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        gr1 gr1Var = (gr1) obj;
        gr1Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        String str = gr1Var.f11663a;
        Long l = gr1Var.f11672j;
        ng0 ng0Var = gr1Var.f11671i;
        String str2 = gr1Var.f11668f;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, gr1Var.f11664b);
        zi1VarMo148c.mo170y(g48Var, 2, gr1Var.f11665c);
        zi1VarMo148c.mo170y(g48Var, 3, gr1Var.f11666d);
        zi1VarMo148c.mo155j(g48Var, 4, gr1Var.f11667e);
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo170y(g48Var, 6, gr1Var.f11669g);
        zi1VarMo148c.mo170y(g48Var, 7, gr1Var.f11670h);
        if (zi1VarMo148c.mo151f(g48Var) || ng0Var != null) {
            zi1VarMo148c.mo134B(g48Var, 8, po5.f27583a, ng0Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 9, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
