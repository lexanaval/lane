package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vi9 extends nb5 implements kd2 {

    /* JADX INFO: renamed from: w */
    public u79 f37148w;

    /* JADX INFO: renamed from: x */
    public tp2 f37149x;

    /* JADX INFO: renamed from: y */
    public ks2 f37150y;

    /* JADX INFO: renamed from: z */
    public g88 f37151z;

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        ve4Var.m11009a();
        u79 u79Var = this.f37148w;
        ui9 ui9Var = new ui9(this, (byte) 0);
        g88 g88Var = this.f37151z;
        t79 t79VarM10657a = u79Var.m10657a(ui9Var, g88Var.m3970a() ? new bc1(g88Var.f10716e) : null, null, new ui9(this, (byte) 1));
        g88 g88Var2 = this.f37151z;
        long j = ((bc1) t79VarM10657a.getValue()).f2457a;
        ek3 ek3Var = g88Var2.f10714c;
        if (g88Var2.m3971b() && ((Boolean) ((ky5) ek3Var.f7874g).getValue()).booleanValue()) {
            j = ((bc1) ((ky5) ek3Var.f7875h).getValue()).f2457a;
        }
        long j2 = j;
        if (g88Var2.m3971b()) {
            g88Var2.f10716e = j2;
        }
        if (bc1.m1006d(j2) == 0.0f) {
            return;
        }
        a89 a89Var = this.f37149x.f34483a;
        a89 a89Var2 = this.f37150y.f18531a;
        md2.m7146Y(ve4Var, j2, 0L, 0L, 0.0f, null, null, 126);
    }
}
