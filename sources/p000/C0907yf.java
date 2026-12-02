package p000;

/* JADX INFO: renamed from: yf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0907yf implements qu6 {

    /* JADX INFO: renamed from: i */
    public final mx0 f41782i;

    public C0907yf(mx0 mx0Var) {
        this.f41782i = mx0Var;
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        long jM9992d = (((long) t04Var.m9992d()) << 32) | (((long) t04Var.m9990b()) & 4294967295L);
        mx0 mx0Var = this.f41782i;
        long jMo5889a = mx0Var.mo5889a(0L, jM9992d, ce4Var);
        long jMo5889a2 = mx0Var.mo5889a(0L, j2, ce4Var);
        return p04.m8248d(p04.m8248d(p04.m8248d(t04Var.m9991c(), jMo5889a), (((long) (-((int) (jMo5889a2 >> 32)))) << 32) | (((long) (-((int) (jMo5889a2 & 4294967295L)))) & 4294967295L)), ((long) 0) << 32);
    }
}
