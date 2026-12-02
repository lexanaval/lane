package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wg4 extends nb5 implements ke4 {

    /* JADX INFO: renamed from: z */
    public static final ug4 f38661z = new ug4();

    /* JADX INFO: renamed from: w */
    public xg4 f38662w;

    /* JADX INFO: renamed from: x */
    public rg2 f38663x;

    /* JADX INFO: renamed from: y */
    public bv5 f38664y;

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s = o15Var.mo30s(j);
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 12));
    }

    /* JADX INFO: renamed from: n1 */
    public final boolean m11494n1(sg4 sg4Var, int i) {
        if (i != 5 && i != 6) {
            if (i == 3 || i == 4) {
                if (this.f38664y != bv5.f3294i) {
                }
            } else if (i != 1 && i != 2) {
                fr2.m3619r("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (m11495o1(i)) {
            }
        } else if (this.f38664y != bv5.f3295j) {
            if (m11495o1(i) ? sg4Var.f32240a > 0 : sg4Var.f32241b < this.f38662w.mo5707a() - 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o1 */
    public final boolean m11495o1(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        if (i == 6) {
            return true;
        }
        if (i == 3) {
            int iOrdinal = C0823w5.m11355R(this).f33822H.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 1) {
                return true;
            }
            fr2.m3615n();
            return false;
        }
        if (i != 4) {
            fr2.m3619r("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int iOrdinal2 = C0823w5.m11355R(this).f33822H.ordinal();
        if (iOrdinal2 == 0) {
            return true;
        }
        if (iOrdinal2 == 1) {
            return false;
        }
        fr2.m3615n();
        return false;
    }
}
