package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ze1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43218i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f43219j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f43220k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ short f43221l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f43222m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ze1(b45 b45Var, String str, ob5 ob5Var, int i) {
        this.f43222m = b45Var;
        this.f43219j = str;
        this.f43220k = ob5Var;
        this.f43221l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43218i;
        dc9 dc9Var = dc9.f5870a;
        short s = this.f43221l;
        ob5 ob5Var = this.f43220k;
        String str = this.f43219j;
        Object obj3 = this.f43222m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hz0.m4755M(str, (String) obj3, ob5Var, (k93) obj, i15.m4828F(s | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                xa3.m12001a((b45) obj3, str, ob5Var, (k93) obj, i15.m4828F(s | 1));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ze1(String str, String str2, ob5 ob5Var, int i) {
        this.f43219j = str;
        this.f43222m = str2;
        this.f43220k = ob5Var;
        this.f43221l = i;
    }
}
