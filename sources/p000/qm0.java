package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qm0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28974i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f28975j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f28976k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f28977l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f28978m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f28979n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ i83 f28980o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ i83 f28981p;

    public /* synthetic */ qm0(db3 db3Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, boolean z, String str, boolean z2, int i) {
        this.f28974i = (byte) 1;
        this.f28979n = db3Var;
        this.f28980o = w73Var;
        this.f28981p = w73Var2;
        this.f28975j = ob5Var;
        this.f28976k = z;
        this.f28977l = str;
        this.f28978m = z2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28974i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f28975j;
        i83 i83Var = this.f28981p;
        i83 i83Var2 = this.f28980o;
        Object obj4 = this.f28979n;
        Object obj5 = this.f28977l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                gn0.m4173i((String) obj5, this.f28976k, this.f28978m, (y73) obj4, (y73) i83Var2, (y73) i83Var, (ob5) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                mb3.m7134a((db3) obj4, (w73) i83Var2, (w73) i83Var, (ob5) obj3, this.f28976k, (String) obj5, this.f28978m, (k93) obj, i15.m4828F(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                yy4.m12754g((uw6) obj5, this.f28976k, this.f28978m, (w73) obj4, (w73) i83Var2, (bh1) i83Var, (jf5) obj3, (k93) obj, i15.m4828F(1));
                break;
            default:
                jf5 jf5Var = (jf5) obj5;
                db3 db3Var = (db3) obj4;
                w73 w73Var = (w73) i83Var2;
                w73 w73Var2 = (w73) i83Var;
                lz6 lz6Var = (lz6) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    tp2 tp2VarM8099d = op2.m8099d(x11.m11780Q(350, 0, null, 6), 2);
                    k99 k99VarM11780Q = x11.m11780Q(450, 0, null, 6);
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (objM6051Q == c0769up) {
                        objM6051Q = new mu6((byte) 21);
                        k93Var.m6083l0(objM6051Q);
                    }
                    tp2 tp2VarM10355a = tp2VarM8099d.m10355a(op2.m8103h(k99VarM11780Q, (y73) objM6051Q));
                    ks2 ks2VarM8100e = op2.m8100e(x11.m11780Q(250, 0, null, 6), 2);
                    k99 k99VarM11780Q2 = x11.m11780Q(350, 0, null, 6);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new mu6((byte) 22);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    hz0.m4749I(jf5Var, ob8.m7960d(lb5.f19503i, 1.0f), tp2VarM10355a, ks2VarM8100e.m6384a(op2.m8105j(k99VarM11780Q2, (y73) objM6051Q2)), null, e72.m2831y(1595340713, new ny6(db3Var, w73Var, w73Var2, lz6Var, this.f28976k, this.f28978m), k93Var), k93Var, 200112, 16);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ qm0(jf5 jf5Var, db3 db3Var, w73 w73Var, w73 w73Var2, lz6 lz6Var, boolean z, boolean z2) {
        this.f28974i = (byte) 3;
        this.f28977l = jf5Var;
        this.f28979n = db3Var;
        this.f28980o = w73Var;
        this.f28981p = w73Var2;
        this.f28975j = lz6Var;
        this.f28976k = z;
        this.f28978m = z2;
    }

    public /* synthetic */ qm0(Object obj, boolean z, boolean z2, i83 i83Var, i83 i83Var2, i83 i83Var3, Object obj2, int i, byte b) {
        this.f28974i = b;
        this.f28977l = obj;
        this.f28976k = z;
        this.f28978m = z2;
        this.f28979n = i83Var;
        this.f28980o = i83Var2;
        this.f28981p = i83Var3;
        this.f28975j = obj2;
    }
}
