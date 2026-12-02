package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vp2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final vp2 f37412a;
    private static final g48 descriptor;

    static {
        vp2 vp2Var = new vp2();
        f37412a = vp2Var;
        ps6 ps6Var = new ps6("entity_open", vp2Var, 8);
        ps6Var.m8493l("eventId", false);
        ps6Var.m8493l("sessionId", false);
        ps6Var.m8493l("occurredAt", false);
        ps6Var.m8493l("kind", false);
        ps6Var.m8493l("entityId", false);
        ps6Var.m8493l("context", false);
        ps6Var.m8493l("trackingToken", true);
        ps6Var.m8493l("searchToken", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = xp2.f40718i;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, ru4.f31152a, kf4VarArr[3].getValue(), hl8Var, C0489n5.f23247a, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = xp2.f40718i;
        long jMo2657D = 0;
        String str = null;
        boolean z = true;
        C0563p5 c0563p5 = null;
        String str2 = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        EnumC0527o6 enumC0527o6 = null;
        String strMo2668n3 = null;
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
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    enumC0527o6 = (EnumC0527o6) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), enumC0527o6);
                    i |= 8;
                    break;
                case 4:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    c0563p5 = (C0563p5) yi1VarMo2661c.mo2672r(g48Var, 5, C0489n5.f23247a, c0563p5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str2);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 7, hl8.f12990a, str);
                    i |= 128;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new xp2(i, strMo2668n, strMo2668n2, jMo2657D, enumC0527o6, strMo2668n3, c0563p5, str2, str);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        xp2 xp2Var = (xp2) obj;
        xp2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = xp2.f40718i;
        String str = xp2Var.f40719a;
        String str2 = xp2Var.f40726h;
        String str3 = xp2Var.f40725g;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, xp2Var.f40720b);
        zi1VarMo148c.mo155j(g48Var, 2, xp2Var.f40721c);
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), xp2Var.f40722d);
        zi1VarMo148c.mo170y(g48Var, 4, xp2Var.f40723e);
        zi1VarMo148c.mo161p(g48Var, 5, C0489n5.f23247a, xp2Var.f40724f);
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hl8.f12990a, str2);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
