package p000;

/* JADX INFO: renamed from: sa */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0680sa implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31974i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f31975j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f31976k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f31977l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0680sa(String str, ob5 ob5Var, int i) {
        this.f31974i = (byte) 0;
        this.f31975j = str;
        this.f31976k = ob5Var;
        this.f31977l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f31974i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f31977l;
        ob5 ob5Var = this.f31976k;
        String str = this.f31975j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                AbstractC0865xa.m11989a(str, ob5Var, k93Var, i15.m4828F(b2 | 1));
                break;
            case 1:
                t40.m10063f(i15.m4828F(1), b2, k93Var, ob5Var, str);
                break;
            case 2:
                xa3.m12005e(i15.m4828F(1), b2, k93Var, ob5Var, str);
                break;
            default:
                qj6.m8729c(b2, i15.m4828F(433), k93Var, ob5Var, str);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0680sa(String str, ob5 ob5Var, int i, int i2) {
        this.f31974i = (byte) 3;
        this.f31975j = str;
        this.f31976k = ob5Var;
        this.f31977l = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0680sa(String str, ob5 ob5Var, int i, int i2, byte b) {
        this.f31974i = b;
        this.f31975j = str;
        this.f31976k = ob5Var;
        this.f31977l = i2;
    }
}
