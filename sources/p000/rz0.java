package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rz0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f31334i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f31335j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f31336k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ u15 f31337l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f31338m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f31339n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f31340o;

    public /* synthetic */ rz0(l36 l36Var, o15 o15Var, u15 u15Var, int i, int i2, sz0 sz0Var) {
        this.f31338m = l36Var;
        this.f31339n = o15Var;
        this.f31337l = u15Var;
        this.f31335j = i;
        this.f31336k = i2;
        this.f31340o = sz0Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f31334i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f31340o;
        u15 u15Var = this.f31337l;
        Object obj3 = this.f31339n;
        Object obj4 = this.f31338m;
        switch (b) {
            case 0:
                qz0.m9037d((k36) obj, (l36) obj4, (o15) obj3, u15Var.getLayoutDirection(), this.f31335j, this.f31336k, ((sz0) obj2).f33112a);
                break;
            default:
                l36[] l36VarArr = (l36[]) obj4;
                xc1 xc1Var = (xc1) obj3;
                int[] iArr = (int[]) obj2;
                k36 k36Var = (k36) obj;
                int length = l36VarArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    l36 l36Var = l36VarArr[i];
                    int i3 = i2 + 1;
                    l36Var.getClass();
                    Object objMo31y = l36Var.mo31y();
                    zt7 zt7Var = objMo31y instanceof zt7 ? (zt7) objMo31y : null;
                    ce4 layoutDirection = u15Var.getLayoutDirection();
                    z14 z14Var = zt7Var != null ? zt7Var.f43928c : null;
                    int i4 = this.f31335j;
                    k36Var.m6007f(l36Var, z14Var != null ? z14Var.mo582h(i4, l36Var.f19043i, layoutDirection, l36Var, this.f31336k) : xc1Var.f40088b.mo5325a(l36Var.f19043i, i4, layoutDirection), iArr[i2], 0.0f);
                    i++;
                    i2 = i3;
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ rz0(l36[] l36VarArr, xc1 xc1Var, int i, int i2, u15 u15Var, int[] iArr) {
        this.f31338m = l36VarArr;
        this.f31339n = xc1Var;
        this.f31335j = i;
        this.f31336k = i2;
        this.f31337l = u15Var;
        this.f31340o = iArr;
    }
}
