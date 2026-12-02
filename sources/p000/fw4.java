package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fw4 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10150i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ gb2 f10151j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ xi5 f10152k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0715t8 f10153l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ uz4 f10154m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ m83 f10155n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f10156o;

    public /* synthetic */ fw4(gb2 gb2Var, xi5 xi5Var, C0715t8 c0715t8, uz4 uz4Var, m83 m83Var, ef5 ef5Var) {
        this.f10151j = gb2Var;
        this.f10152k = xi5Var;
        this.f10153l = c0715t8;
        this.f10154m = uz4Var;
        this.f10155n = m83Var;
        this.f10156o = ef5Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        Object nw4Var;
        ef5 ef5Var;
        byte b = this.f10150i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        gb2 gb2Var = this.f10151j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                ((bi5) obj2).getClass();
                uz4 uz4Var = this.f10154m;
                boolean zM6074h = k93Var.m6074h(uz4Var);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6074h || objM6051Q == c0769up) {
                    d54 d54Var = new d54(2, uz4Var, uz4.class, "playListeningHistoryQueue", "playListeningHistoryQueue(Ljava/util/List;I)V", 0, (byte) 16);
                    k93Var.m6083l0(d54Var);
                    objM6051Q = d54Var;
                }
                w83 w83Var = (x83) objM6051Q;
                xi5 xi5Var = this.f10152k;
                boolean zM6074h2 = k93Var.m6074h(xi5Var);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new vw4(xi5Var, (byte) 19);
                    k93Var.m6083l0(objM6051Q2);
                }
                w73 w73Var = (w73) objM6051Q2;
                m83 m83Var = (m83) w83Var;
                float f = gb2Var.f10801i;
                C0715t8 c0715t8 = this.f10153l;
                boolean zM6074h3 = k93Var.m6074h(c0715t8) | k93Var.m6074h(xi5Var);
                Object objM6051Q3 = k93Var.m6051Q();
                ef5 ef5Var2 = this.f10156o;
                if (zM6074h3 || objM6051Q3 == c0769up) {
                    objM6051Q3 = new pw4(xi5Var, c0715t8, ef5Var2, (byte) 5);
                    k93Var.m6083l0(objM6051Q3);
                }
                y73 y73Var = (y73) objM6051Q3;
                boolean zM6074h4 = k93Var.m6074h(c0715t8) | k93Var.m6074h(xi5Var);
                Object objM6051Q4 = k93Var.m6051Q();
                if (zM6074h4 || objM6051Q4 == c0769up) {
                    objM6051Q4 = new pw4(xi5Var, c0715t8, ef5Var2, (byte) 6);
                    k93Var.m6083l0(objM6051Q4);
                }
                rq4.m9383a(w73Var, m83Var, f, null, null, this.f10155n, y73Var, (y73) objM6051Q4, k93Var, 0);
                break;
            default:
                bi5 bi5Var = (bi5) obj2;
                k93 k93Var2 = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                bi5Var.getClass();
                C0013ac c0013ac = (C0013ac) i15.m4827E(bi5Var, fk7.m3566a(C0013ac.class));
                String str = c0013ac.f485a;
                rh7 rh7VarM3782v0 = fy4.m3782v0(EnumC0527o6.f24868l, str, c0013ac.f486b, c0013ac.f487c);
                float f2 = gb2Var.f10801i;
                xi5 xi5Var2 = this.f10152k;
                boolean zM6074h5 = k93Var2.m6074h(xi5Var2);
                Object objM6051Q5 = k93Var2.m6051Q();
                if (zM6074h5 || objM6051Q5 == c0769up) {
                    objM6051Q5 = new jw4(xi5Var2, (byte) 10);
                    k93Var2.m6083l0(objM6051Q5);
                }
                w73 w73Var2 = (w73) objM6051Q5;
                C0715t8 c0715t9 = this.f10153l;
                boolean zM6074h6 = k93Var2.m6074h(c0715t9) | k93Var2.m6074h(xi5Var2) | k93Var2.m6070f(str);
                Object objM6051Q6 = k93Var2.m6051Q();
                ef5 ef5Var3 = this.f10156o;
                if (zM6074h6 || objM6051Q6 == c0769up) {
                    ef5Var = ef5Var3;
                    nw4Var = new nw4(str, xi5Var2, c0715t9, ef5Var, (byte) 0);
                    k93Var2.m6083l0(nw4Var);
                } else {
                    nw4Var = objM6051Q6;
                    ef5Var = ef5Var3;
                }
                y73 y73Var2 = (y73) nw4Var;
                boolean zM6074h7 = k93Var2.m6074h(c0715t9) | k93Var2.m6074h(xi5Var2) | k93Var2.m6070f(str);
                Object objM6051Q7 = k93Var2.m6051Q();
                if (zM6074h7 || objM6051Q7 == c0769up) {
                    nw4 nw4Var2 = new nw4(str, xi5Var2, c0715t9, ef5Var, (byte) 1);
                    k93Var2.m6083l0(nw4Var2);
                    objM6051Q7 = nw4Var2;
                }
                y73 y73Var3 = (y73) objM6051Q7;
                uz4 uz4Var2 = this.f10154m;
                boolean zM6074h8 = k93Var2.m6074h(uz4Var2) | k93Var2.m6074h(rh7VarM3782v0);
                Object objM6051Q8 = k93Var2.m6051Q();
                if (zM6074h8 || objM6051Q8 == c0769up) {
                    objM6051Q8 = new ow4(uz4Var2, rh7VarM3782v0, (byte) 0);
                    k93Var2.m6083l0(objM6051Q8);
                }
                AbstractC0498ne.m7479i(str, f2, w73Var2, y73Var2, y73Var3, (n83) objM6051Q8, null, null, null, null, null, null, this.f10155n, k93Var2, 0);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ fw4(uz4 uz4Var, xi5 xi5Var, gb2 gb2Var, m83 m83Var, C0715t8 c0715t8, ef5 ef5Var) {
        this.f10154m = uz4Var;
        this.f10152k = xi5Var;
        this.f10151j = gb2Var;
        this.f10155n = m83Var;
        this.f10153l = c0715t8;
        this.f10156o = ef5Var;
    }
}
