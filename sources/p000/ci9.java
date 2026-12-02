package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ci9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4374i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ di9 f4375j;

    public /* synthetic */ ci9(di9 di9Var, byte b) {
        this.f4374i = b;
        this.f4375j = di9Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f4374i;
        dc9 dc9Var = dc9.f5870a;
        di9 di9Var = this.f4375j;
        switch (b) {
            case 0:
                di9Var.f6225d = true;
                di9Var.f6227f.mo240b();
                return dc9Var;
            default:
                md2 md2Var = (md2) obj;
                rd3 rd3Var = di9Var.f6223b;
                float f = di9Var.f6232k;
                float f2 = di9Var.f6233l;
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, f, f2);
                    rd3Var.mo2409a(md2Var);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
        }
    }
}
