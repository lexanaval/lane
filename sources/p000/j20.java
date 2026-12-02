package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j20 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15554i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f15555j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f15556k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f15557l;

    public /* synthetic */ j20(int i, jg8 jg8Var, float f, int i2) {
        this.f15555j = i;
        this.f15557l = jg8Var;
        this.f15556k = f;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15554i;
        dc9 dc9Var = dc9.f5870a;
        float f = this.f15556k;
        Object obj3 = this.f15557l;
        int i = this.f15555j;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                n20.m7411e((fb4) obj3, f, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                m15.m7040a(i, (jg8) obj3, f, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ j20(fb4 fb4Var, float f, int i) {
        this.f15557l = fb4Var;
        this.f15556k = f;
        this.f15555j = i;
    }
}
