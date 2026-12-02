package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j69 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final j69 f15787a;
    private static final g48 descriptor;

    static {
        j69 j69Var = new j69();
        f15787a = j69Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.model.TrackStats", j69Var, 5);
        ps6Var.m8493l("likesCount", false);
        ps6Var.m8493l("commentsCount", false);
        ps6Var.m8493l("artistDetails", true);
        ps6Var.m8493l("hasLyrics", true);
        ps6Var.m8493l("lyricsStatus", true);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        kf4[] kf4VarArr = l69.f19227f;
        ru4 ru4Var = ru4.f31152a;
        return new a74[]{ru4Var, ru4Var, kf4VarArr[2].getValue(), ny0.f24549a, hl8.f12990a};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = l69.f19227f;
        int i = 0;
        boolean zMo2679y = false;
        long jMo2657D = 0;
        long jMo2657D2 = 0;
        List list = null;
        String strMo2668n = null;
        boolean z = true;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                jMo2657D = yi1VarMo2661c.mo2657D(g48Var, 0);
                i |= 1;
            } else if (iMo3317j == 1) {
                jMo2657D2 = yi1VarMo2661c.mo2657D(g48Var, 1);
                i |= 2;
            } else if (iMo3317j == 2) {
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
                i |= 4;
            } else if (iMo3317j == 3) {
                zMo2679y = yi1VarMo2661c.mo2679y(g48Var, 3);
                i |= 8;
            } else {
                if (iMo3317j != 4) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                strMo2668n = yi1VarMo2661c.mo2668n(g48Var, 4);
                i |= 16;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new l69(i, jMo2657D, jMo2657D2, list, zMo2679y, strMo2668n);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        l69 l69Var = (l69) obj;
        l69Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = l69.f19227f;
        long j = l69Var.f19228a;
        String str = l69Var.f19232e;
        List list = l69Var.f19230c;
        boolean z = l69Var.f19231d;
        zi1VarMo148c.mo155j(g48Var, 0, j);
        zi1VarMo148c.mo155j(g48Var, 1, l69Var.f19229b);
        if (zi1VarMo148c.mo151f(g48Var) || !z14.m12812k(list, wn2.f38991i)) {
            zi1VarMo148c.mo161p(g48Var, 2, (a74) kf4VarArr[2].getValue(), list);
        }
        if (zi1VarMo148c.mo151f(g48Var) || z) {
            zi1VarMo148c.mo159n(g48Var, 3, z);
        }
        if (zi1VarMo148c.mo151f(g48Var)) {
            zi1VarMo148c.mo170y(g48Var, 4, str);
        } else {
            if (!z14.m12812k(str, z ? "available" : "unknown")) {
                zi1VarMo148c.mo170y(g48Var, 4, str);
            }
        }
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
