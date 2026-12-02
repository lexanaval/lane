package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nm7 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f24073i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ mm7 f24074j;

    public /* synthetic */ nm7(mm7 mm7Var, byte b) {
        this.f24073i = b;
        this.f24074j = mm7Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f24073i;
        mm7 mm7Var = this.f24074j;
        switch (b) {
            case 0:
                ((x92) obj).getClass();
                return new sm7(mm7Var, (byte) 0);
            default:
                nt6 nt6Var = (nt6) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (cp4.m2003J(nt6Var, false) & 4294967295L));
                gy5 gy5Var = mm7Var.f22485j;
                if (mm7Var.f22482g.m5402g() != null) {
                    gy5Var.m4325i(gy5Var.m4324h() + fIntBitsToFloat);
                    mm7Var.m7243e();
                }
                nt6Var.m7707a();
                return dc9.f5870a;
        }
    }
}
