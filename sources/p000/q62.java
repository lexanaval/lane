package p000;

import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q62 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final q62 f28423a;
    private static final g48 descriptor;

    static {
        q62 q62Var = new q62();
        f28423a = q62Var;
        ps6 ps6Var = new ps6("com.skiy.lane.diagnostics.DiagnosticEvent", q62Var, 21);
        ps6Var.m8493l("id", true);
        ps6Var.m8493l("occurredAt", true);
        ps6Var.m8493l("category", false);
        ps6Var.m8493l("stage", false);
        ps6Var.m8493l("outcome", false);
        ps6Var.m8493l("attemptId", true);
        ps6Var.m8493l("requestId", true);
        ps6Var.m8493l("trackId", true);
        ps6Var.m8493l("host", true);
        ps6Var.m8493l("route", true);
        ps6Var.m8493l("httpStatus", true);
        ps6Var.m8493l("errorCode", true);
        ps6Var.m8493l("nativeCode", true);
        ps6Var.m8493l("durationMs", true);
        ps6Var.m8493l("dnsMs", true);
        ps6Var.m8493l("connectMs", true);
        ps6Var.m8493l("tlsMs", true);
        ps6Var.m8493l("firstByteMs", true);
        ps6Var.m8493l("receivedBytes", true);
        ps6Var.m8493l("totalBytes", true);
        ps6Var.m8493l("tls", true);
        descriptor = ps6Var;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        v04 v04Var = v04.f36362a;
        return new a74[]{hl8Var, ru4Var, v04Var, v04Var, v04Var, fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(hl8Var), fy5.m3837z(v04Var), fy5.m3837z(v04Var), fy5.m3837z(v04Var), fy5.m3837z(v04Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(ru4Var), fy5.m3837z(z62.f42961a)};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        int i;
        String str;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        long jMo2657D = 0;
        Integer num = null;
        Integer num2 = null;
        String str2 = null;
        Integer num3 = null;
        Long l = null;
        b72 b72Var = null;
        int i2 = 0;
        Integer num4 = null;
        Long l2 = null;
        Long l3 = null;
        Long l4 = null;
        Long l5 = null;
        Long l6 = null;
        Long l7 = null;
        boolean z = true;
        String strMo2668n = null;
        int iMo2673s = 0;
        int iMo2673s2 = 0;
        int iMo2673s3 = 0;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    str2 = str2;
                    num = num;
                    break;
                case 0:
                    str = str2;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i2 |= 1;
                    str2 = str;
                    num2 = num2;
                    num = num;
                    break;
                case 1:
                    num = num;
                    num2 = num2;
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 1);
                    i2 |= 2;
                    num2 = num2;
                    num = num;
                    break;
                case 2:
                    num = num;
                    num2 = num2;
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 2);
                    i2 |= 4;
                    num2 = num2;
                    num = num;
                    break;
                case 3:
                    num = num;
                    num2 = num2;
                    iMo2673s2 = yi1VarMo2661c.mo2673s(g48Var, 3);
                    i2 |= 8;
                    num2 = num2;
                    num = num;
                    break;
                case 4:
                    num = num;
                    num2 = num2;
                    iMo2673s3 = yi1VarMo2661c.mo2673s(g48Var, 4);
                    i2 |= 16;
                    num2 = num2;
                    num = num;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    str = str2;
                    str3 = (String) yi1VarMo2661c.mo2678x(g48Var, 5, hl8.f12990a, str3);
                    i2 |= 32;
                    str2 = str;
                    num2 = num2;
                    num = num;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    str = str2;
                    str4 = (String) yi1VarMo2661c.mo2678x(g48Var, 6, hl8.f12990a, str4);
                    i2 |= 64;
                    str2 = str;
                    num2 = num2;
                    num = num;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    str = str2;
                    str5 = (String) yi1VarMo2661c.mo2678x(g48Var, 7, hl8.f12990a, str5);
                    i2 |= 128;
                    str2 = str;
                    num2 = num2;
                    num = num;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    num = num;
                    num2 = num2;
                    str2 = (String) yi1VarMo2661c.mo2678x(g48Var, 8, hl8.f12990a, str2);
                    i2 |= 256;
                    num2 = num2;
                    num = num;
                    break;
                case 9:
                    num2 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 9, v04.f36362a, num2);
                    i2 |= 512;
                    str2 = str2;
                    num = num;
                    break;
                case 10:
                    num2 = num2;
                    str2 = str2;
                    num = (Integer) yi1VarMo2661c.mo2678x(g48Var, 10, v04.f36362a, num);
                    i2 |= 1024;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 11:
                    num2 = num2;
                    str2 = str2;
                    num3 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 11, v04.f36362a, num3);
                    i2 |= 2048;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 12:
                    num2 = num2;
                    str2 = str2;
                    num4 = (Integer) yi1VarMo2661c.mo2678x(g48Var, 12, v04.f36362a, num4);
                    i2 |= 4096;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 13:
                    num2 = num2;
                    str2 = str2;
                    l2 = (Long) yi1VarMo2661c.mo2678x(g48Var, 13, ru4.f31152a, l2);
                    i2 |= 8192;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 14:
                    num2 = num2;
                    str2 = str2;
                    l3 = (Long) yi1VarMo2661c.mo2678x(g48Var, 14, ru4.f31152a, l3);
                    i2 |= 16384;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 15:
                    l4 = (Long) yi1VarMo2661c.mo2678x(g48Var, 15, ru4.f31152a, l4);
                    i = 32768;
                    i2 |= i;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 16:
                    l5 = (Long) yi1VarMo2661c.mo2678x(g48Var, 16, ru4.f31152a, l5);
                    i = 65536;
                    i2 |= i;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 17:
                    l6 = (Long) yi1VarMo2661c.mo2678x(g48Var, 17, ru4.f31152a, l6);
                    i = 131072;
                    i2 |= i;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 18:
                    l7 = (Long) yi1VarMo2661c.mo2678x(g48Var, 18, ru4.f31152a, l7);
                    i = 262144;
                    i2 |= i;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 19:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 19, ru4.f31152a, l);
                    i = 524288;
                    i2 |= i;
                    str2 = str2;
                    num2 = num2;
                    break;
                case 20:
                    b72Var = (b72) yi1VarMo2661c.mo2678x(g48Var, 20, z62.f42961a, b72Var);
                    i = 1048576;
                    i2 |= i;
                    str2 = str2;
                    num2 = num2;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        Integer num5 = num;
        String str6 = str2;
        String str7 = str3;
        yi1VarMo2661c.mo2660a(g48Var);
        String str8 = str5;
        Long l8 = l5;
        Long l9 = l6;
        return new s62(i2, strMo2668n, jMo2657D, iMo2673s, iMo2673s2, iMo2673s3, str7, str4, str8, str6, num2, num5, num3, num4, l2, l3, l4, l8, l9, l7, l, b72Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        s62 s62Var = (s62) obj;
        s62Var.getClass();
        b72 b72Var = s62Var.f31680u;
        Long l = s62Var.f31679t;
        Long l2 = s62Var.f31678s;
        Long l3 = s62Var.f31677r;
        Long l4 = s62Var.f31676q;
        Long l5 = s62Var.f31675p;
        long j = s62Var.f31661b;
        String str = s62Var.f31660a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str, f95.m3330B().toString())) {
            zi1VarMo148c.mo170y(g48Var, 0, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != c04.f3512a.mo6876m().m12c()) {
            zi1VarMo148c.mo155j(g48Var, 1, j);
        }
        int i = s62Var.f31662c;
        Long l6 = s62Var.f31674o;
        Long l7 = s62Var.f31673n;
        Integer num = s62Var.f31672m;
        Integer num2 = s62Var.f31671l;
        Integer num3 = s62Var.f31670k;
        Integer num4 = s62Var.f31669j;
        String str2 = s62Var.f31668i;
        String str3 = s62Var.f31667h;
        String str4 = s62Var.f31666g;
        String str5 = s62Var.f31665f;
        zi1VarMo148c.mo169x(2, i, g48Var);
        zi1VarMo148c.mo169x(3, s62Var.f31663d, g48Var);
        zi1VarMo148c.mo169x(4, s62Var.f31664e, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || str5 != null) {
            zi1VarMo148c.mo134B(g48Var, 5, hl8.f12990a, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str4 != null) {
            zi1VarMo148c.mo134B(g48Var, 6, hl8.f12990a, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str3 != null) {
            zi1VarMo148c.mo134B(g48Var, 7, hl8.f12990a, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || str2 != null) {
            zi1VarMo148c.mo134B(g48Var, 8, hl8.f12990a, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num4 != null) {
            zi1VarMo148c.mo134B(g48Var, 9, v04.f36362a, num4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num3 != null) {
            zi1VarMo148c.mo134B(g48Var, 10, v04.f36362a, num3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num2 != null) {
            zi1VarMo148c.mo134B(g48Var, 11, v04.f36362a, num2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || num != null) {
            zi1VarMo148c.mo134B(g48Var, 12, v04.f36362a, num);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l7 != null) {
            zi1VarMo148c.mo134B(g48Var, 13, ru4.f31152a, l7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l6 != null) {
            zi1VarMo148c.mo134B(g48Var, 14, ru4.f31152a, l6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l5 != null) {
            zi1VarMo148c.mo134B(g48Var, 15, ru4.f31152a, l5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l4 != null) {
            zi1VarMo148c.mo134B(g48Var, 16, ru4.f31152a, l4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l3 != null) {
            zi1VarMo148c.mo134B(g48Var, 17, ru4.f31152a, l3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l2 != null) {
            zi1VarMo148c.mo134B(g48Var, 18, ru4.f31152a, l2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 19, ru4.f31152a, l);
        }
        if (zi1VarMo148c.mo151f(g48Var) || b72Var != null) {
            zi1VarMo148c.mo134B(g48Var, 20, z62.f42961a, b72Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
