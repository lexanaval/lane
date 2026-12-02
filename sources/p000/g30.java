package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g30 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10413i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f10414j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f10415k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f10416l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g30(w73 w73Var, String str, int i, int i2) {
        this.f10413i = (byte) 1;
        this.f10414j = w73Var;
        this.f10415k = str;
        this.f10416l = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10413i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f10416l;
        w73 w73Var = this.f10414j;
        String str = this.f10415k;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                p30.m8306g(i15.m4828F(1), b2, w73Var, k93Var, str);
                break;
            case 1:
                x57.m11880b(i15.m4828F(1), b2, w73Var, k93Var, str);
                break;
            default:
                rn8.m9363d(i15.m4828F(1), b2, w73Var, k93Var, str);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g30(String str, w73 w73Var, int i, int i2, byte b) {
        this.f10413i = b;
        this.f10415k = str;
        this.f10414j = w73Var;
        this.f10416l = i2;
    }
}
