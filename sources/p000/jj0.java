package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jj0 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final jj0 f16290a;
    private static final g48 descriptor;

    static {
        jj0 jj0Var = new jj0();
        f16290a = jj0Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.BadgeAssetVariant", jj0Var, 11);
        ps6Var.m8493l("format", false);
        ps6Var.m8493l("mimeType", false);
        ps6Var.m8493l("bytes", false);
        ps6Var.m8493l("sha256", false);
        ps6Var.m8493l("url", false);
        ps6Var.m8493l("variantId", false);
        ps6Var.m8493l("lod", false);
        ps6Var.m8493l("platforms", false);
        ps6Var.m8493l("requiresExtensions", false);
        ps6Var.m8493l("estimatedMemoryBytes", true);
        ps6Var.m8493l("triangleCount", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = lj0.f19909l;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{hl8Var, hl8Var, ru4Var, hl8Var, hl8Var, hl8Var, hl8Var, kf4VarArr[7].getValue(), kf4VarArr[8].getValue(), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        kf4[] kf4VarArr;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr2 = lj0.f19909l;
        long jMo2657D = 0;
        Long l = null;
        Long l2 = null;
        boolean z = true;
        List list = null;
        List list2 = null;
        int i = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    kf4VarArr = kf4VarArr2;
                    z = false;
                    break;
                case 0:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    kf4VarArr = kf4VarArr2;
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i |= 8;
                    break;
                case 4:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 6);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    kf4VarArr = kf4VarArr2;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 7, (a74) kf4VarArr[7].getValue(), list);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    kf4VarArr = kf4VarArr2;
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 8, (a74) kf4VarArr[8].getValue(), list2);
                    i |= 256;
                    break;
                case 9:
                    kf4VarArr = kf4VarArr2;
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 9, ru4.f31152a, l2);
                    i |= 512;
                    break;
                case 10:
                    kf4VarArr = kf4VarArr2;
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 10, ru4.f31152a, l);
                    i |= 1024;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
            kf4VarArr2 = kf4VarArr;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new lj0(i, strMo2668n, strMo2668n2, jMo2657D, strMo2668n3, strMo2668n4, strMo2668n5, strMo2668n6, list, list2, l2, l);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        lj0 lj0Var = (lj0) obj;
        lj0Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = lj0.f19909l;
        String str = lj0Var.f19910a;
        Long l = lj0Var.f19920k;
        Long l2 = lj0Var.f19919j;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo170y(g48Var, 1, lj0Var.f19911b);
        zi1VarMo148c.mo155j(g48Var, 2, lj0Var.f19912c);
        zi1VarMo148c.mo170y(g48Var, 3, lj0Var.f19913d);
        zi1VarMo148c.mo170y(g48Var, 4, lj0Var.f19914e);
        zi1VarMo148c.mo170y(g48Var, 5, lj0Var.f19915f);
        zi1VarMo148c.mo170y(g48Var, 6, lj0Var.f19916g);
        zi1VarMo148c.mo161p(g48Var, 7, (a74) kf4VarArr[7].getValue(), lj0Var.f19917h);
        zi1VarMo148c.mo161p(g48Var, 8, (a74) kf4VarArr[8].getValue(), lj0Var.f19918i);
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 10, ru4.f31152a, l);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
