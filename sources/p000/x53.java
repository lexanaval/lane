package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x53 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ u73 f39752a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ae6 f39753b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ l86 f39754c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ hh6 f39755d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ zo1 f39756e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ j39 f39757f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ ef5 f39758g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ef5 f39759h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ r39 f39760i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f39761j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f39762k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f39763l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f39764m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ List f39765n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f39766o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f39767p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f39768q;

    public x53(u73 u73Var, ae6 ae6Var, l86 l86Var, hh6 hh6Var, zo1 zo1Var, j39 j39Var, ef5 ef5Var, ef5 ef5Var2, r39 r39Var, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, ef5 ef5Var6, List list, ef5 ef5Var7, ef5 ef5Var8, ef5 ef5Var9) {
        this.f39752a = u73Var;
        this.f39753b = ae6Var;
        this.f39754c = l86Var;
        this.f39755d = hh6Var;
        this.f39756e = zo1Var;
        this.f39757f = j39Var;
        this.f39758g = ef5Var;
        this.f39759h = ef5Var2;
        this.f39760i = r39Var;
        this.f39761j = ef5Var3;
        this.f39762k = ef5Var4;
        this.f39763l = ef5Var5;
        this.f39764m = ef5Var6;
        this.f39765n = list;
        this.f39766o = ef5Var7;
        this.f39767p = ef5Var8;
        this.f39768q = ef5Var9;
    }

    /* JADX INFO: renamed from: a */
    public final void m11876a() {
        int iOrdinal;
        u73 u73Var = this.f39752a;
        u73Var.m10647w();
        vf6 vf6Var = u73Var.f35239k;
        mg8 mg8Var = vf6Var.f36998e;
        if (!vf6Var.m11016c() || (iOrdinal = ((xf6) mg8Var.getValue()).f40242a.ordinal()) == 0) {
            this.f39753b.m265a();
            return;
        }
        if (iOrdinal == 1) {
            vf6Var.m11017d();
        } else if (iOrdinal == 2) {
            mg8Var.m7181m(null, xf6.m12125a((xf6) mg8Var.getValue(), bf6.f2586j, false, false, null, null, 126));
        } else {
            fr2.m3615n();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11877b() {
        gh6 gh6Var;
        j39 j39Var;
        l86 l86Var = this.f39754c;
        sa6 sa6Var = (sa6) l86Var.f19399y.f32186i.getValue();
        hh6 hh6Var = this.f39755d;
        hh6Var.getClass();
        sa6Var.getClass();
        List list = sa6Var.f32007a;
        j39 j39VarM9709c = sa6Var.m9709c();
        if (j39VarM9709c != null) {
            gh6 gh6Var2 = new gh6(j39VarM9709c.f15651a, j39VarM9709c.f15652b);
            if (sa6Var.m9708b()) {
                j39 j39Var2 = (j39) list.get(sa6Var.f32008b + 1);
                gh6Var = new gh6(j39Var2.f15651a, j39Var2.f15652b);
            } else {
                gh6Var = (!sa6Var.m9710d() || (j39Var = (j39) xb1.m12060k0(list)) == null) ? null : new gh6(j39Var.f15651a, j39Var.f15652b);
            }
            if (!z14.m12812k(gh6Var, gh6Var2)) {
                hh6Var.f12813b = new fh6(gh6Var2, gh6Var, 1);
            }
        }
        l86Var.m6656r0(l86Var.m6665w() + 1);
        l86Var.m6626c(ra6.f30225j);
    }

    /* JADX INFO: renamed from: c */
    public final void m11878c() {
        u73 u73Var = this.f39752a;
        u73Var.m10647w();
        vf6 vf6Var = u73Var.f35239k;
        if (vf6Var.m11014a()) {
            mg8 mg8Var = vf6Var.f36998e;
            xf6 xf6VarM12125a = (xf6) mg8Var.getValue();
            int iOrdinal = xf6VarM12125a.f40242a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    xf6VarM12125a = xf6.m12125a(xf6VarM12125a, bf6.f2587k, false, false, null, null, 126);
                } else {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return;
                    }
                    xf6VarM12125a = xf6.m12125a(xf6VarM12125a, bf6.f2586j, false, false, null, null, 126);
                }
            }
            mg8Var.m7181m(null, xf6VarM12125a);
        }
    }
}
