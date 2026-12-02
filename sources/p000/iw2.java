package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iw2 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final iw2 f15298a = new iw2();

    /* JADX INFO: renamed from: b */
    public static final r37 f15299b = sd5.m9742o("kotlinx.datetime.FixedOffsetTimeZone");

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) throws Exception {
        cz8 cz8Var = dz8.Companion;
        String strMo2674t = rz1Var.mo2674t();
        cz8Var.getClass();
        dz8 dz8VarM2182a = cz8.m2182a(strMo2674t);
        if (dz8VarM2182a instanceof hw2) {
            return (hw2) dz8VarM2182a;
        }
        throw new m48("Timezone identifier '" + dz8VarM2182a + "' does not correspond to a fixed-offset timezone");
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        hw2 hw2Var = (hw2) obj;
        hw2Var.getClass();
        String id = hw2Var.f6956a.getId();
        id.getClass();
        eo2Var.mo138F(id);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f15299b;
    }
}
