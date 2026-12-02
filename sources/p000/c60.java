package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c60 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3747i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f3748j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ mt7 f3749k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f3750l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f3751m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c60(ob5 ob5Var, mt7 mt7Var, int i, int i2, byte b) {
        this.f3747i = b;
        this.f3748j = ob5Var;
        this.f3749k = mt7Var;
        this.f3750l = i;
        this.f3751m = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f3747i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f3751m;
        byte b3 = this.f3750l;
        mt7 mt7Var = this.f3749k;
        ob5 ob5Var = this.f3748j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i = b3 | 1;
        switch (b) {
            case 0:
                i60.m4880d(ob5Var, mt7Var, k93Var, i15.m4828F(i), b2);
                break;
            case 1:
                lh3.m6819d(ob5Var, mt7Var, k93Var, i15.m4828F(i), b2);
                break;
            default:
                o87.m7827b(ob5Var, mt7Var, k93Var, i15.m4828F(i), b2);
                break;
        }
        return dc9Var;
    }
}
