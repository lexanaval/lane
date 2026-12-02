package p000;

/* JADX INFO: renamed from: qd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0608qd implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28631i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f28632j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f28633k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f28634l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f28635m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f28636n;

    public /* synthetic */ C0608qd(w73 w73Var, w73 w73Var2, boolean z, ob5 ob5Var, int i) {
        this.f28631i = (byte) 1;
        this.f28632j = w73Var;
        this.f28635m = w73Var2;
        this.f28633k = z;
        this.f28636n = ob5Var;
        this.f28634l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28631i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f28634l;
        Object obj3 = this.f28636n;
        Object obj4 = this.f28632j;
        Object obj5 = this.f28635m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                AbstractC0498ne.m7471a((String) obj5, this.f28633k, (w73) obj4, (bh1) obj3, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                yj0.m12654a((w73) obj4, (w73) obj5, this.f28633k, (ob5) obj3, (k93) obj, iM4828F2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(i | 1);
                kg3.m6285h((String) obj5, (y73) obj4, this.f28633k, (if4) obj3, (k93) obj, iM4828F3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iM4828F4 = i15.m4828F(i | 1);
                ar4.m554e((nb3) obj5, (w73) obj4, this.f28633k, (w73) obj3, (k93) obj, iM4828F4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iM4828F5 = i15.m4828F(i | 1);
                bz4.m1387a((se7) obj5, (j39) obj4, this.f28633k, (ob5) obj3, (k93) obj, iM4828F5);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                int iM4828F6 = i15.m4828F(i | 1);
                bz4.m1388b((fx6) obj5, (ob5) obj3, this.f28633k, (w73) obj4, (k93) obj, iM4828F6);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                int iM4828F7 = i15.m4828F(i | 1);
                vz6.m11215c((String) obj5, (w73) obj4, this.f28633k, (ob5) obj3, (k93) obj, iM4828F7);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).intValue();
                int iM4828F8 = i15.m4828F(i | 1);
                s29.m9559c((String) obj5, this.f28633k, (y73) obj3, (w73) obj4, (k93) obj, iM4828F8);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F9 = i15.m4828F(i | 1);
                m15.m7052m((op9) obj5, this.f28633k, (w73) obj4, (w73) obj3, (k93) obj, iM4828F9);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0608qd(byte b, int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f28631i = b;
        this.f28635m = obj;
        this.f28632j = obj2;
        this.f28633k = z;
        this.f28636n = obj3;
        this.f28634l = i;
    }

    public /* synthetic */ C0608qd(fx6 fx6Var, ob5 ob5Var, boolean z, w73 w73Var, int i) {
        this.f28631i = (byte) 5;
        this.f28635m = fx6Var;
        this.f28636n = ob5Var;
        this.f28633k = z;
        this.f28632j = w73Var;
        this.f28634l = i;
    }

    public /* synthetic */ C0608qd(Object obj, boolean z, w73 w73Var, i83 i83Var, int i, byte b) {
        this.f28631i = b;
        this.f28635m = obj;
        this.f28633k = z;
        this.f28632j = w73Var;
        this.f28636n = i83Var;
        this.f28634l = i;
    }

    public /* synthetic */ C0608qd(String str, boolean z, y73 y73Var, w73 w73Var, int i) {
        this.f28631i = (byte) 7;
        this.f28635m = str;
        this.f28633k = z;
        this.f28636n = y73Var;
        this.f28632j = w73Var;
        this.f28634l = i;
    }
}
