package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jx6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16972i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f16973j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f16974k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f16975l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f16976m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f16977n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Serializable f16978o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Serializable f16979p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f16980q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f16981r;

    public /* synthetic */ jx6(String str, w73 w73Var, boolean z, String str2, String str3, boolean z2, w73 w73Var2, bh1 bh1Var, int i) {
        this.f16977n = str;
        this.f16973j = w73Var;
        this.f16974k = z;
        this.f16978o = str2;
        this.f16979p = str3;
        this.f16975l = z2;
        this.f16980q = w73Var2;
        this.f16981r = bh1Var;
        this.f16976m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f16972i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f16981r;
        Object obj4 = this.f16980q;
        Serializable serializable = this.f16979p;
        Serializable serializable2 = this.f16978o;
        Object obj5 = this.f16977n;
        switch (b) {
            case 0:
                rx6 rx6Var = (rx6) obj5;
                w83 w83Var = (x83) serializable2;
                w83 w83Var2 = (x83) serializable;
                ef5 ef5Var = (ef5) obj4;
                ef5 ef5Var2 = (ef5) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    boolean z = ((Boolean) ef5Var.getValue()).booleanValue() && this.f16974k && !((Boolean) ef5Var2.getValue()).booleanValue();
                    boolean zBooleanValue = ((Boolean) ef5Var2.getValue()).booleanValue();
                    Object objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new pp6(ef5Var2, (byte) 10);
                        k93Var.m6083l0(objM6051Q);
                    }
                    int i = rx6.f31284d;
                    qx6.m9019d(rx6Var, this.f16973j, (w73) objM6051Q, null, z, this.f16976m, (y73) w83Var, (w73) w83Var2, this.f16975l, zBooleanValue, null, k93Var, 384);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                rn8.m9364e((String) obj5, this.f16973j, this.f16974k, (String) serializable2, (String) serializable, this.f16975l, (w73) obj4, (bh1) obj3, (k93) obj, i15.m4828F(this.f16976m | 1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ jx6(boolean z, rx6 rx6Var, w73 w73Var, int i, x83 x83Var, x83 x83Var2, boolean z2, ef5 ef5Var, ef5 ef5Var2) {
        this.f16974k = z;
        this.f16977n = rx6Var;
        this.f16973j = w73Var;
        this.f16976m = i;
        this.f16978o = x83Var;
        this.f16979p = x83Var2;
        this.f16975l = z2;
        this.f16980q = ef5Var;
        this.f16981r = ef5Var2;
    }
}
