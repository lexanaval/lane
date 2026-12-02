package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ia0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14121i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f14122j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f14123k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ i83 f14124l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f14125m;

    public /* synthetic */ ia0(float f, w73 w73Var, y73 y73Var, j16 j16Var, int i) {
        this.f14121i = (byte) 2;
        this.f14123k = f;
        this.f14122j = w73Var;
        this.f14124l = y73Var;
        this.f14125m = j16Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f14121i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f14125m;
        i83 i83Var = this.f14124l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                iz1.m5357d(this.f14122j, this.f14123k, (cb0) obj3, (w73) i83Var, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                o99.m7860f(this.f14122j, this.f14123k, (C0249gn) obj3, (w73) i83Var, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(1);
                g16.m3903d(this.f14123k, this.f14122j, (y73) i83Var, (j16) obj3, (k93) obj, iM4828F3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ia0(w73 w73Var, float f, Object obj, w73 w73Var2, int i, byte b) {
        this.f14121i = b;
        this.f14122j = w73Var;
        this.f14123k = f;
        this.f14125m = obj;
        this.f14124l = w73Var2;
    }
}
