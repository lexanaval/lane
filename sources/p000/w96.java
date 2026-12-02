package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w96 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final w96 f38405a;
    private static final g48 descriptor;

    static {
        w96 w96Var = new w96();
        f38405a = w96Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PlaybackSession", w96Var, 15);
        ps6Var.m8493l("queueId", false);
        ps6Var.m8493l("items", false);
        ps6Var.m8493l("queueOrder", false);
        ps6Var.m8493l("currentIndex", false);
        ps6Var.m8493l("positionMs", true);
        ps6Var.m8493l("durationMs", true);
        ps6Var.m8493l("shuffleEnabled", true);
        ps6Var.m8493l("repeatMode", true);
        ps6Var.m8493l("ended", true);
        ps6Var.m8493l("originalSource", true);
        ps6Var.m8493l("waveRequest", true);
        ps6Var.m8493l("waveExhausted", true);
        ps6Var.m8493l("batches", true);
        ps6Var.m8493l("personalWave", true);
        ps6Var.m8493l("continuation", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = y96.f41551p;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, kf4VarArr[1].getValue(), kf4VarArr[2].getValue(), v04.f36362a, ru4Var, ru4Var, ny0Var, hl8Var, ny0Var, fy5.m3837z((a74) kf4VarArr[9].getValue()), fy5.m3837z(ib6.f14198a), ny0Var, kf4VarArr[12].getValue(), fy5.m3837z(p26.f26688a), fy5.m3837z((a74) kf4VarArr[14].getValue())};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        kf4[] kf4VarArr;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr2 = y96.f41551p;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        g96 g96Var = null;
        r26 r26Var = null;
        List list = null;
        boolean z = true;
        s96 s96Var = null;
        kb6 kb6Var = null;
        int i = 0;
        String strMo2668n = null;
        List list2 = null;
        List list3 = null;
        int iMo2673s = 0;
        boolean zMo2679y = false;
        String strMo2668n2 = null;
        boolean zMo2679y2 = false;
        boolean zMo2679y3 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 0:
                    kf4VarArr = kf4VarArr2;
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i |= 1;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 1:
                    kf4VarArr = kf4VarArr2;
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list2);
                    i |= 2;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 2:
                    kf4VarArr = kf4VarArr2;
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list3);
                    i |= 4;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 3:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 3);
                    i |= 8;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 4:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 4);
                    i |= 16;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 5);
                    i |= 32;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 6);
                    i |= 64;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 8);
                    i |= 256;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 9:
                    kf4VarArr = kf4VarArr2;
                    s96Var = (s96) yi1VarMo2661c.mo2678x(g48Var, 9, (a74) kf4VarArr[9].getValue(), s96Var);
                    i |= 512;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 10:
                    kf4VarArr = kf4VarArr2;
                    kb6Var = (kb6) yi1VarMo2661c.mo2678x(g48Var, 10, ib6.f14198a, kb6Var);
                    i |= 1024;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 11:
                    zMo2679y3 = yi1VarMo2661c.mo2679y(g48Var, 11);
                    i |= 2048;
                    kf4VarArr2 = kf4VarArr2;
                    break;
                case 12:
                    kf4VarArr = kf4VarArr2;
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 12, (a74) kf4VarArr[12].getValue(), list);
                    i |= 4096;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 13:
                    kf4VarArr = kf4VarArr2;
                    r26Var = (r26) yi1VarMo2661c.mo2678x(g48Var, 13, p26.f26688a, r26Var);
                    i |= 8192;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                case 14:
                    kf4VarArr = kf4VarArr2;
                    g96Var = (g96) yi1VarMo2661c.mo2678x(g48Var, 14, (a74) kf4VarArr[14].getValue(), g96Var);
                    i |= 16384;
                    kf4VarArr2 = kf4VarArr;
                    z = z;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new y96(i, strMo2668n, list2, list3, iMo2673s, jMo2657D, jMo2657D2, zMo2679y, strMo2668n2, zMo2679y2, s96Var, kb6Var, zMo2679y3, list, r26Var, g96Var);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x010a  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        List list;
        y96 y96Var = (y96) obj;
        y96Var.getClass();
        g96 g96Var = y96Var.f41566o;
        r26 r26Var = y96Var.f41565n;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = y96.f41551p;
        String str = y96Var.f41552a;
        List list2 = y96Var.f41564m;
        boolean z = y96Var.f41563l;
        kb6 kb6Var = y96Var.f41562k;
        s96 s96Var = y96Var.f41561j;
        boolean z2 = y96Var.f41560i;
        String str2 = y96Var.f41559h;
        boolean z3 = y96Var.f41558g;
        long j = y96Var.f41557f;
        long j2 = y96Var.f41556e;
        zi1VarMo148c.mo170y(g48Var, 0, str);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), y96Var.f41553b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), y96Var.f41554c);
        zi1VarMo148c.mo169x(3, y96Var.f41555d, g48Var);
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 4, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 5, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z3) {
            zi1VarMo148c.mo159n(g48Var, 6, z3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "Off")) {
            zi1VarMo148c.mo170y(g48Var, 7, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 8, z2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || s96Var != null) {
            zi1VarMo148c.mo134B(g48Var, 9, (a74) kf4VarArr[9].getValue(), s96Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || kb6Var != null) {
            zi1VarMo148c.mo134B(g48Var, 10, ib6.f14198a, kb6Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 11, z);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            list = list2;
            if (!z14.m12812k(list, wn2.f38991i)) {
            }
            if (zi1VarMo148c.mo151f(g48Var) || r26Var != null) {
                zi1VarMo148c.mo134B(g48Var, 13, p26.f26688a, r26Var);
            }
            if (zi1VarMo148c.mo151f(g48Var) || g96Var != null) {
                zi1VarMo148c.mo134B(g48Var, 14, (a74) kf4VarArr[14].getValue(), g96Var);
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        list = list2;
        zi1VarMo148c.mo161p(g48Var, 12, (a74) kf4VarArr[12].getValue(), list);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo134B(g48Var, 13, p26.f26688a, r26Var);
        } else {
            zi1VarMo148c.mo134B(g48Var, 13, p26.f26688a, r26Var);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo134B(g48Var, 14, (a74) kf4VarArr[14].getValue(), g96Var);
        } else {
            zi1VarMo148c.mo134B(g48Var, 14, (a74) kf4VarArr[14].getValue(), g96Var);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
