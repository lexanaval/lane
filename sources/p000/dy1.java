package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dy1 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final dy1 f6889a = new dy1();

    /* JADX INFO: renamed from: b */
    public static final r37 f6890b = sd5.m9742o("kotlinx.datetime.DatePeriod/ISO");

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        cy1 cy1Var = (cy1) obj;
        cy1Var.getClass();
        eo2Var.mo138F(cy1Var.toString());
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f6890b;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: f */
    public final cy1 mo22c(rz1 rz1Var) {
        ky1 ky1Var = ly1.Companion;
        String strMo2674t = rz1Var.mo2674t();
        ky1Var.getClass();
        ly1 ly1VarM6419a = ky1.m6419a(strMo2674t);
        if (ly1VarM6419a instanceof cy1) {
            return (cy1) ly1VarM6419a;
        }
        throw new m48(ly1VarM6419a + " is not a date-based period");
    }
}
