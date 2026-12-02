package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zg1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43334i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f43335j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f43336k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f43337l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f43338m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f43339n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f43340o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f43341p;

    public /* synthetic */ zg1(ob5 ob5Var, InterfaceC0927yz interfaceC0927yz, b00 b00Var, lx0 lx0Var, fv7 fv7Var, bh1 bh1Var, int i) {
        this.f43334i = (byte) 1;
        this.f43337l = ob5Var;
        this.f43338m = interfaceC0927yz;
        this.f43339n = b00Var;
        this.f43340o = lx0Var;
        this.f43341p = fv7Var;
        this.f43335j = bh1Var;
        this.f43336k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f43334i;
        Object obj3 = this.f43338m;
        Object obj4 = this.f43337l;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f43336k;
        Object obj5 = this.f43341p;
        Object obj6 = this.f43340o;
        Object obj7 = this.f43339n;
        Object obj8 = this.f43335j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i) | 1;
                ((bh1) obj8).m1166i(this.f43337l, this.f43338m, (ib8) obj7, (Float) obj6, (nq5) obj5, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                hz0.m4760R((ob5) obj4, (InterfaceC0927yz) obj3, (b00) obj7, (lx0) obj6, (fv7) obj5, (bh1) obj8, (k93) obj, i15.m4828F(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                fy4.m3727M((l86) obj8, (String) obj4, (e19) obj3, (w73) obj7, (w73) obj6, (md6) obj5, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                c18.m1423e((String) obj8, (y73) obj4, (w73) obj3, (w73) obj7, (ob5) obj6, (w73) obj5, (k93) obj, i15.m4828F(i | 1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ zg1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i, byte b) {
        this.f43334i = b;
        this.f43335j = obj;
        this.f43337l = obj2;
        this.f43338m = obj3;
        this.f43339n = obj4;
        this.f43340o = obj5;
        this.f43341p = obj6;
        this.f43336k = i;
    }
}
