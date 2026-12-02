package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b93 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final b93 f2312a;
    private static final g48 descriptor;

    static {
        b93 b93Var = new b93();
        f2312a = b93Var;
        ps6 ps6Var = new ps6("io.ktor.util.date.GMTDate", b93Var, 9);
        ps6Var.m8493l("seconds", false);
        ps6Var.m8493l("minutes", false);
        ps6Var.m8493l("hours", false);
        ps6Var.m8493l("dayOfWeek", false);
        ps6Var.m8493l("dayOfMonth", false);
        ps6Var.m8493l("dayOfYear", false);
        ps6Var.m8493l("month", false);
        ps6Var.m8493l("year", false);
        ps6Var.m8493l("timestamp", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = d93.f5697r;
        v04 v04Var = v04.f36362a;
        return new a74[]{v04Var, v04Var, v04Var, kf4VarArr[3].getValue(), v04Var, v04Var, kf4VarArr[6].getValue(), v04Var, ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = d93.f5697r;
        Object obj = null;
        int i = 0;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        int iMo2673s4 = 0;
        int iMo2673s5 = 0;
        int iMo2673s6 = 0;
        yl9 yl9Var = null;
        long jMo2657D = 0;
        boolean z = true;
        xb5 xb5Var = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 0);
                    i |= 1;
                    break;
                case 1:
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 1);
                    i |= 2;
                    break;
                case 2:
                    iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i |= 4;
                    break;
                case 3:
                    yl9Var = (yl9) yi1VarMo2661c.mo2672r(g48Var, 3, (a74) kf4VarArr[3].getValue(), yl9Var);
                    i |= 8;
                    break;
                case 4:
                    iMo2673s4 = yi1VarMo2661c.mo2673s(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    iMo2673s5 = yi1VarMo2661c.mo2673s(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    xb5Var = (xb5) yi1VarMo2661c.mo2672r(g48Var, 6, (a74) kf4VarArr[6].getValue(), xb5Var);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    iMo2673s6 = yi1VarMo2661c.mo2673s(g48Var, 7);
                    i |= 128;
                    continue;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 8);
                    i |= 256;
                    continue;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new d93(i, iMo2673s, iMo2673s2, iMo2673s3, yl9Var, iMo2673s4, iMo2673s5, xb5Var, iMo2673s6, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        d93 d93Var = (d93) obj;
        d93Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = d93.f5697r;
        zi1VarMo148c.mo169x(0, d93Var.f5698i, g48Var);
        zi1VarMo148c.mo169x(1, d93Var.f5699j, g48Var);
        zi1VarMo148c.mo169x(2, d93Var.f5700k, g48Var);
        zi1VarMo148c.mo161p(g48Var, 3, (a74) kf4VarArr[3].getValue(), d93Var.f5701l);
        zi1VarMo148c.mo169x(4, d93Var.f5702m, g48Var);
        zi1VarMo148c.mo169x(5, d93Var.f5703n, g48Var);
        zi1VarMo148c.mo161p(g48Var, 6, (a74) kf4VarArr[6].getValue(), d93Var.f5704o);
        zi1VarMo148c.mo169x(7, d93Var.f5705p, g48Var);
        zi1VarMo148c.mo155j(g48Var, 8, d93Var.f5706q);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
