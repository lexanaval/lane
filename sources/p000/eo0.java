package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eo0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8054i = 2;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f8055j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f8056k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ob5 f8057l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f8058m;

    public /* synthetic */ eo0(w73 w73Var, boolean z, ob5 ob5Var, int i) {
        this.f8056k = w73Var;
        this.f8055j = z;
        this.f8057l = ob5Var;
        this.f8058m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8054i;
        int i = this.f8058m;
        ob5 ob5Var = this.f8057l;
        w73 w73Var = this.f8056k;
        boolean z = this.f8055j;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ho0.m4628a(i15.m4828F(i | 1), w73Var, (k93) obj, ob5Var, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                zu0.m13140a(i15.m4828F(i | 1), w73Var, (k93) obj, ob5Var, z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(385);
                y95.m12527e(this.f8057l, this.f8058m, this.f8055j, this.f8056k, (k93) obj, iM4828F);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ eo0(ob5 ob5Var, int i, boolean z, w73 w73Var, int i2) {
        this.f8057l = ob5Var;
        this.f8058m = i;
        this.f8055j = z;
        this.f8056k = w73Var;
    }

    public /* synthetic */ eo0(boolean z, w73 w73Var, ob5 ob5Var, int i) {
        this.f8055j = z;
        this.f8056k = w73Var;
        this.f8057l = ob5Var;
        this.f8058m = i;
    }
}
