package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h53 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12191i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xc6 f12192j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ vc6 f12193k;

    public /* synthetic */ h53(xc6 xc6Var, vc6 vc6Var, byte b) {
        this.f12191i = b;
        this.f12192j = xc6Var;
        this.f12193k = vc6Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12191i;
        dc9 dc9Var = dc9.f5870a;
        vc6 vc6Var = this.f12193k;
        xc6 xc6Var = this.f12192j;
        ar7 ar7Var = (ar7) obj;
        ar7Var.getClass();
        switch (b) {
            case 0:
                ar7Var.m562c(xc6Var.m12088a(vc6Var));
                break;
            case 1:
                ar7Var.m562c(xc6Var.m12088a(vc6Var));
                break;
            case 2:
                ar7Var.m562c(xc6Var.m12088a(vc6Var));
                break;
            default:
                ar7Var.m562c(xc6Var.m12088a(vc6Var));
                float f = vc6Var.f36859f;
                ar7Var.m559B(Float.intBitsToFloat((int) (ar7Var.f1570z >> 32)) * ov6.m8174b(vc6Var.f36860g, f, ((Number) xc6Var.f40111a.m8478e()).floatValue(), f));
                break;
        }
        return dc9Var;
    }
}
