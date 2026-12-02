package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b73 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2211i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0585pr f2212j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ zo1 f2213k;

    public b73(C0585pr c0585pr, zo1 zo1Var) {
        this.f2212j = c0585pr;
        this.f2213k = zo1Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f2211i;
        zo1 zo1Var = this.f2213k;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ox5 ox5Var = (ox5) obj;
                e65.m2776G(zo1Var, null, null, new a73(((Boolean) ox5Var.f26457j).booleanValue(), this.f2212j, ((Number) ox5Var.f26456i).floatValue(), null), 3);
                return dc9Var;
            default:
                nq5 nq5Var = (nq5) obj;
                long j = nq5Var.f24231a;
                C0585pr c0585pr = this.f2212j;
                if ((((nq5) c0585pr.m8478e()).f24231a & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & j) == 9205357640488583168L || Float.intBitsToFloat((int) (((nq5) c0585pr.m8478e()).f24231a & 4294967295L)) == Float.intBitsToFloat((int) (4294967295L & j))) {
                    Object objM8480g = c0585pr.m8480g(nn1Var, nq5Var);
                    return objM8480g == ap1.f1423i ? objM8480g : dc9Var;
                }
                e65.m2776G(zo1Var, null, null, new C0121d5(c0585pr, j, null, (byte) 8), 3);
                return dc9Var;
        }
    }

    public b73(zo1 zo1Var, C0585pr c0585pr) {
        this.f2213k = zo1Var;
        this.f2212j = c0585pr;
    }
}
