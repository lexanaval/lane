package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lv3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20419i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f20420j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f20421k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ i83 f20422l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lv3(int i, int i2, w73 w73Var) {
        this.f20421k = i;
        this.f20422l = w73Var;
        this.f20420j = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f20419i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f20421k;
        i83 i83Var = this.f20422l;
        int i = this.f20420j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                nv3.m7735b(b2, (w73) i83Var, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                x57.m11889k(i, (bh1) i83Var, (k93) obj, i15.m4828F(b2 | 1));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lv3(int i, bh1 bh1Var, int i2) {
        this.f20420j = i;
        this.f20422l = bh1Var;
        this.f20421k = i2;
    }
}
