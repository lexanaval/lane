package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tp0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final tp0 f34474a;
    private static final g48 descriptor;

    static {
        tp0 tp0Var = new tp0();
        f34474a = tp0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeInstance", tp0Var, 12);
        ps6Var.m8493l("instanceId", false);
        ps6Var.m8493l("dropId", false);
        ps6Var.m8493l("serial", false);
        ps6Var.m8493l("supplyAtPublish", false);
        ps6Var.m8493l("earnedByLaneId", false);
        ps6Var.m8493l("mintedAt", false);
        ps6Var.m8493l("ownerLaneId", false);
        ps6Var.m8493l("ownerAcquiredAt", false);
        ps6Var.m8493l("awardReceiptId", false);
        ps6Var.m8493l("asset", false);
        ps6Var.m8493l("ownershipRevision", false);
        ps6Var.m8493l("state", false);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        v04 v04Var = v04.f36362a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, v04Var, v04Var, hl8Var, ru4Var, hl8Var, ru4Var, hl8Var, gj0.f11201a, ru4Var, hl8Var};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        Object obj = null;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        boolean z = true;
        ij0 ij0Var = null;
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
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 8);
                    i |= 256;
                    break;
                case 9:
                    ij0Var = (ij0) yi1VarMo2661c.mo2672r(g48Var, 9, gj0.f11201a, ij0Var);
                    i |= 512;
                    break;
                case 10:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 10);
                    i |= 1024;
                    continue;
                case 11:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 11);
                    i |= 2048;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new vp0(i, strMo2668n, strMo2668n2, iMo2673s, iMo2673s2, strMo2668n3, jMo2657D, strMo2668n4, jMo2657D2, strMo2668n5, ij0Var, jMo2657D3, strMo2668n6);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        vp0 vp0Var = (vp0) obj;
        vp0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        zi1VarMo148c.mo170y(g48Var, 0, vp0Var.f37393a);
        zi1VarMo148c.mo170y(g48Var, 1, vp0Var.f37394b);
        zi1VarMo148c.mo169x(2, vp0Var.f37395c, g48Var);
        zi1VarMo148c.mo169x(3, vp0Var.f37396d, g48Var);
        zi1VarMo148c.mo170y(g48Var, 4, vp0Var.f37397e);
        zi1VarMo148c.mo155j(g48Var, 5, vp0Var.f37398f);
        zi1VarMo148c.mo170y(g48Var, 6, vp0Var.f37399g);
        zi1VarMo148c.mo155j(g48Var, 7, vp0Var.f37400h);
        zi1VarMo148c.mo170y(g48Var, 8, vp0Var.f37401i);
        zi1VarMo148c.mo161p(g48Var, 9, gj0.f11201a, vp0Var.f37402j);
        zi1VarMo148c.mo155j(g48Var, 10, vp0Var.f37403k);
        zi1VarMo148c.mo170y(g48Var, 11, vp0Var.f37404l);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
