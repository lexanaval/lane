package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ua4 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final ua4 f35339a;
    private static final g48 descriptor;

    static {
        ua4 ua4Var = new ua4();
        f35339a = ua4Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.LaneAlbumItem", ua4Var, 10);
        ps6Var.m8493l("name", true);
        ps6Var.m8493l("id", true);
        final String[] strArr = {"_id"};
        q54 q54Var = new q54() { // from class: ta4
            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return q54.class;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof q54) && Arrays.equals(strArr, ((q54) obj).names());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return 397397176 ^ Arrays.hashCode(strArr);
            }

            @Override // p000.q54
            public final /* synthetic */ String[] names() {
                return strArr;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                return ml1.m7224l("@kotlinx.serialization.json.JsonNames(names=", Arrays.toString(strArr), ")");
            }
        };
        int i = ps6Var.f27779d;
        List[] listArr = ps6Var.f27781f;
        List arrayList = listArr[i];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            listArr[ps6Var.f27779d] = arrayList;
        }
        arrayList.add(q54Var);
        ps6Var.m8493l("platform", true);
        ps6Var.m8493l("type", true);
        ps6Var.m8493l("coverUrl", true);
        ps6Var.m8493l("year", true);
        ps6Var.m8493l("artists", true);
        ps6Var.m8493l("artistsDisplayedName", true);
        ps6Var.m8493l("tracks", true);
        ps6Var.m8493l("lastUpdated", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = wa4.f38436k;
        hl8 hl8Var = hl8.f12990a;
        return new a74[]{hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, hl8Var, kf4VarArr[6].getValue(), hl8Var, fy5.m3837z((a74) kf4VarArr[8].getValue()), ru4.f31152a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = wa4.f38436k;
        Object obj = null;
        List list = null;
        String strMo2668n = null;
        String strMo2668n2 = null;
        String strMo2668n3 = null;
        String strMo2668n4 = null;
        String strMo2668n5 = null;
        String strMo2668n6 = null;
        String strMo2668n7 = null;
        long jMo2657D = 0;
        int i = 0;
        boolean z = true;
        List list2 = null;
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
                    strMo2668n5 = yi1VarMo2661c.mo2668n(g48Var, 4);
                    i |= 16;
                    break;
                case pv6.STRING_FIELD_NUMBER /* 5 */:
                    strMo2668n6 = yi1VarMo2661c.mo2668n(g48Var, 5);
                    i |= 32;
                    break;
                case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                    list2 = (List) yi1VarMo2661c.mo2672r(g48Var, 6, (a74) kf4VarArr[6].getValue(), list2);
                    i |= 64;
                    break;
                case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                    strMo2668n7 = yi1VarMo2661c.mo2668n(g48Var, 7);
                    i |= 128;
                    break;
                case pv6.BYTES_FIELD_NUMBER /* 8 */:
                    list = (List) yi1VarMo2661c.mo2678x(g48Var, 8, (a74) kf4VarArr[8].getValue(), list);
                    i |= 256;
                    break;
                case 9:
                    jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 9);
                    i |= 512;
                    break;
                default:
                    bf2.m1137g(iMo3317j);
                    return obj;
            }
            obj = null;
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new wa4(i, strMo2668n, strMo2668n2, strMo2668n3, strMo2668n4, strMo2668n5, strMo2668n6, list2, strMo2668n7, list, jMo2657D);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        wa4 wa4Var = (wa4) obj;
        wa4Var.getClass();
        long j = wa4Var.f38446j;
        List list = wa4Var.f38445i;
        String str = wa4Var.f38444h;
        List list2 = wa4Var.f38443g;
        String str2 = wa4Var.f38442f;
        String str3 = wa4Var.f38441e;
        String str4 = wa4Var.f38440d;
        String str5 = wa4Var.f38439c;
        String str6 = wa4Var.f38438b;
        String str7 = wa4Var.f38437a;
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = wa4.f38436k;
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str7, "")) {
            zi1VarMo148c.mo170y(g48Var, 0, str7);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str6, "")) {
            zi1VarMo148c.mo170y(g48Var, 1, str6);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str5, "")) {
            zi1VarMo148c.mo170y(g48Var, 2, str5);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str4, "")) {
            zi1VarMo148c.mo170y(g48Var, 3, str4);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str3, "")) {
            zi1VarMo148c.mo170y(g48Var, 4, str3);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str2, "")) {
            zi1VarMo148c.mo170y(g48Var, 5, str2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list2, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 6, (a74) kf4VarArr[6].getValue(), list2);
        }
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(str, "")) {
            zi1VarMo148c.mo170y(g48Var, 7, str);
        }
        if (zi1VarMo148c.mo151f(g48Var) || list != null) {
            zi1VarMo148c.mo134B(g48Var, 8, (a74) kf4VarArr[8].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || j != 0) {
            zi1VarMo148c.mo155j(g48Var, 9, j);
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
