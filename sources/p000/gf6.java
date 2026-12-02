package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gf6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11025i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f11026j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f11027k;

    public /* synthetic */ gf6(String str, w73 w73Var, byte b) {
        this.f11025i = b;
        this.f11026j = str;
        this.f11027k = w73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f11025i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f11027k;
        String str = this.f11026j;
        o38 o38Var = (o38) obj;
        switch (b) {
            case 0:
                o38Var.getClass();
                m38.m7087e(o38Var, str, new C0346jb(w73Var, (byte) 21));
                break;
            default:
                z64[] z64VarArr = m38.f20786a;
                n38 n38Var = l38.f19091u;
                z64 z64Var = m38.f20786a[11];
                Float fValueOf = Float.valueOf(1.0f);
                n38Var.getClass();
                o38Var.mo1515a(n38Var, fValueOf);
                if (str != null) {
                    m38.m7089g(o38Var, str);
                }
                o38Var.mo1515a(b38.f2016b, new C0191f2(null, new e97(w73Var, (byte) 2)));
                break;
        }
        return dc9Var;
    }
}
