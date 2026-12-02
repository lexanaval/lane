package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pp2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ sp2 f27621j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ t79 f27622k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f27623l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f27624m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ l36 f27625n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f27626o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ kp2 f27627p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp2(sp2 sp2Var, t79 t79Var, long j, long j2, long j3, l36 l36Var, long j4, kp2 kp2Var) {
        super(1);
        this.f27621j = sp2Var;
        this.f27622k = t79Var;
        this.f27623l = j2;
        this.f27624m = j3;
        this.f27625n = l36Var;
        this.f27626o = j4;
        this.f27627p = kp2Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        k36 k36Var = (k36) obj;
        sp2 sp2Var = this.f27621j;
        g88 g88Var = sp2Var.f32672C;
        long jMo5889a = 0;
        t79 t79Var = this.f27622k;
        long j = t79Var != null ? ((p04) t79Var.getValue()).f26552a : 0L;
        g88Var.m3971b();
        g88Var.m3971b();
        long jM8248d = p04.m8248d(j, 0L);
        if (g88Var.m3971b()) {
            g88Var.f10720i = jM8248d;
        }
        InterfaceC0648rf interfaceC0648rf = sp2Var.f32676G;
        if (interfaceC0648rf != null) {
            jMo5889a = interfaceC0648rf.mo5889a(this.f27623l, this.f27624m, ce4.f4130i);
        }
        long jM8248d2 = p04.m8248d(jMo5889a, jM8248d);
        long j2 = this.f27626o;
        long j3 = (((long) (((int) (jM8248d2 >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (jM8248d2 & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
        l36 l36Var = this.f27625n;
        k36Var.m6006e(l36Var);
        l36Var.mo3183c0(p04.m8248d(j3, l36Var.f19047m), 0.0f, this.f27627p);
        return dc9.f5870a;
    }
}
