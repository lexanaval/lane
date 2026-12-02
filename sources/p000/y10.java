package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y10 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41120i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f41121j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f41122k;

    public /* synthetic */ y10(byte b, w73 w73Var, boolean z) {
        this.f41120i = b;
        this.f41121j = z;
        this.f41122k = w73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41120i;
        w73 w73Var = this.f41122k;
        boolean z = this.f41121j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((r74) obj).getClass();
                if (z) {
                    w73Var.mo240b();
                }
                break;
            default:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                if (!z) {
                    z64[] z64VarArr = m38.f20786a;
                    o38Var.mo1515a(l38.f19087q, dc9Var);
                } else {
                    m38.m7093k(o38Var, 0);
                    o38Var.mo1515a(b38.f2036v, new C0191f2(null, new C0346jb(w73Var, (byte) 14)));
                }
                break;
        }
        return dc9Var;
    }
}
