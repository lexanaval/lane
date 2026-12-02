package p000;

import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p26 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final p26 f26688a;
    private static final g48 descriptor;

    static {
        p26 p26Var = new p26();
        f26688a = p26Var;
        ps6 ps6Var = new ps6("com.skiy.lane.player.PersonalWaveSession", p26Var, 18);
        ps6Var.m8493l("sourceId", false);
        ps6Var.m8493l("timezone", false);
        ps6Var.m8493l("mode", false);
        ps6Var.m8493l("requestId", false);
        ps6Var.m8493l("waveId", true);
        ps6Var.m8493l("expiresAt", true);
        ps6Var.m8493l("createdAt", false);
        ps6Var.m8493l("nextCursor", true);
        ps6Var.m8493l("exhausted", true);
        ps6Var.m8493l("items", true);
        ps6Var.m8493l("queueOrder", true);
        ps6Var.m8493l("currentIndex", true);
        ps6Var.m8493l("positionMs", true);
        ps6Var.m8493l("durationMs", true);
        ps6Var.m8493l("shuffleEnabled", true);
        ps6Var.m8493l("repeatMode", true);
        ps6Var.m8493l("ended", true);
        ps6Var.m8493l("batches", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = r26.f29804s;
        hl8 hl8Var = hl8.f12990a;
        ru4 ru4Var = ru4.f31152a;
        ny0 ny0Var = ny0.f24549a;
        return new a74[]{hl8Var, hl8Var, kf4VarArr[2].getValue(), hl8Var, fy5.m3837z(hl8Var), fy5.m3837z(ru4Var), ru4Var, hl8Var, ny0Var, kf4VarArr[9].getValue(), kf4VarArr[10].getValue(), v04.f36362a, ru4Var, ru4Var, ny0Var, hl8Var, ny0Var, kf4VarArr[17].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        int i;
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = r26.f29804s;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        long jMo2657D3 = 0;
        List list = null;
        boolean z = true;
        List list2 = null;
        List list3 = null;
        int i2 = 0;
        String strMo2668n = null;
        String strMo2668n2 = null;
        ti7 ti7Var = null;
        String strMo2668n3 = null;
        String str = null;
        Long l = null;
        String strMo2668n4 = null;
        boolean zMo2679y = false;
        int iMo2673s = 0;
        boolean zMo2679y2 = false;
        String strMo2668n5 = null;
        boolean zMo2679y3 = false;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            switch (iMo3317j) {
                case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    z = false;
                    continue;
                case 0:
                    strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    strMo2668n2 = yi1VarMo2661c.mo2668n(g48Var, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    ti7Var = (ti7) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), ti7Var);
                    i2 |= 4;
                    continue;
                case 3:
                    strMo2668n3 = yi1VarMo2661c.mo2668n(g48Var, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    str = (String) yi1VarMo2661c.mo2678x(g48Var, 4, hl8.f12990a, str);
                    i2 |= 16;
                    continue;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    l = (Long) yi1VarMo2661c.mo2678x(g48Var, 5, ru4.f31152a, l);
                    i2 |= 32;
                    continue;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 6);
                    i2 |= 64;
                    continue;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n4 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i2 |= 128;
                    continue;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 8);
                    i2 |= 256;
                    continue;
                case 9:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 9, (a74) kf4VarArr[9].getValue(), list2);
                    i2 |= 512;
                    continue;
                case 10:
                    list3 = (List) yi1VarMo2661c.mo2672r(g48Var, 10, (a74) kf4VarArr[10].getValue(), list3);
                    i2 |= 1024;
                    continue;
                case 11:
                    iMo2673s = yi1VarMo2661c.mo2673s(g48Var, 11);
                    i2 |= 2048;
                    continue;
                case 12:
                    jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    jMo2657D3 = yi1VarMo2661c.mo2657D(g48Var, 13);
                    i2 |= 8192;
                    continue;
                case 14:
                    zMo2679y2 = yi1VarMo2661c.mo2679y(g48Var, 14);
                    i2 |= 16384;
                    continue;
                case 15:
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 15);
                    i = 32768;
                    break;
                case 16:
                    zMo2679y3 = yi1VarMo2661c.mo2679y(g48Var, 16);
                    i = 65536;
                    break;
                case 17:
                    list = (List) yi1VarMo2661c.mo2672r(g48Var, 17, (a74) kf4VarArr[17].getValue(), list);
                    i = 131072;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return null;
            }
            i2 |= i;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new r26(i2, strMo2668n, strMo2668n2, ti7Var, strMo2668n3, str, l, jMo2657D, strMo2668n4, zMo2679y, list2, list3, iMo2673s, jMo2657D2, jMo2657D3, zMo2679y2, strMo2668n5, zMo2679y3, list);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0138  */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        String str;
        List list;
        r26 r26Var = (r26) obj;
        r26Var.getClass();
        List list2 = r26Var.f29822r;
        boolean z = r26Var.f29821q;
        String str2 = r26Var.f29820p;
        boolean z2 = r26Var.f29819o;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = r26.f29804s;
        String str3 = r26Var.f29805a;
        long j = r26Var.f29818n;
        long j2 = r26Var.f29817m;
        int i = r26Var.f29816l;
        List list3 = r26Var.f29815k;
        List list4 = r26Var.f29814j;
        boolean z3 = r26Var.f29813i;
        String str4 = r26Var.f29812h;
        Long l = r26Var.f29810f;
        String str5 = r26Var.f29809e;
        zi1VarMo148c.mo170y(g48Var, 0, str3);
        zi1VarMo148c.mo170y(g48Var, 1, r26Var.f29806b);
        zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), r26Var.f29807c);
        zi1VarMo148c.mo170y(g48Var, 3, r26Var.f29808d);
        if (zi1VarMo148c.mo151f(g48Var) || str5 != null) {
            zi1VarMo148c.mo134B(g48Var, 4, hl8.f12990a, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || l != null) {
            zi1VarMo148c.mo134B(g48Var, 5, ru4.f31152a, l);
        }
        zi1VarMo148c.mo155j(g48Var, 6, r26Var.f29811g);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "0")) {
            zi1VarMo148c.mo170y(g48Var, 7, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z3) {
            zi1VarMo148c.mo159n(g48Var, 8, z3);
        }
        boolean zMo151f = zi1VarMo148c.mo151f(g48Var);
        wn2 wn2Var = wn2.f38991i;
        if (zMo151f || !z14.m12812k(list4, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 9, (a74) kf4VarArr[9].getValue(), list4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list3, wn2Var)) {
            zi1VarMo148c.mo161p(g48Var, 10, (a74) kf4VarArr[10].getValue(), list3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || i != -1) {
            zi1VarMo148c.mo169x(11, i, g48Var);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j2 != 0) {
            zi1VarMo148c.mo155j(g48Var, 12, j2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 13, j);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z2) {
            zi1VarMo148c.mo159n(g48Var, 14, z2);
        }
        if (!zi1VarMo148c.mo151f(g48Var)) {
            str = str2;
            if (!z14.m12812k(str, "Off")) {
            }
            if (zi1VarMo148c.mo151f(g48Var) || z) {
                zi1VarMo148c.mo159n(g48Var, 16, z);
            }
            if (zi1VarMo148c.mo151f(g48Var)) {
                list = list2;
                if (!z14.m12812k(list, wn2Var)) {
                }
                zi1VarMo148c.mo146a(g48Var);
            }
            list = list2;
            zi1VarMo148c.mo161p(g48Var, 17, (a74) kf4VarArr[17].getValue(), list);
            zi1VarMo148c.mo146a(g48Var);
        }
        str = str2;
        zi1VarMo148c.mo170y(g48Var, 15, str);
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo159n(g48Var, 16, z);
        } else {
            zi1VarMo148c.mo159n(g48Var, 16, z);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            list = list2;
            if (!z14.m12812k(list, wn2Var)) {
            }
            zi1VarMo148c.mo146a(g48Var);
        }
        list = list2;
        zi1VarMo148c.mo161p(g48Var, 17, (a74) kf4VarArr[17].getValue(), list);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
