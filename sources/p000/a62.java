package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a62 implements InterfaceC0626qv {

    /* JADX INFO: renamed from: a */
    public final bm3 f231a;

    /* JADX INFO: renamed from: b */
    public final f84 f232b;

    static {
        xk7 xk7Var = bm3.f2933c;
    }

    public a62(bm3 bm3Var, f84 f84Var) {
        this.f231a = bm3Var;
        this.f232b = f84Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // p000.InterfaceC0626qv
    /* JADX INFO: renamed from: a */
    public final Object mo132a(C0663ru c0663ru, pn1 pn1Var) {
        z52 z52Var;
        u62 u62Var;
        long jM10982b;
        c82 c82Var;
        C0663ru c0663ru2 = c0663ru;
        if (pn1Var instanceof z52) {
            z52Var = (z52) pn1Var;
            int i = z52Var.f42925r;
            if ((i & Integer.MIN_VALUE) != 0) {
                z52Var.f42925r = i - Integer.MIN_VALUE;
            } else {
                z52Var = new z52(this, pn1Var);
            }
        } else {
            z52Var = new z52(this, pn1Var);
        }
        Object obj = z52Var.f42923p;
        int i2 = z52Var.f42925r;
        if (i2 == 0) {
            yy4.m12769w(obj);
            c82 c82Var2 = (c82) this.f232b.mo240b();
            h62 h62VarM1606e = c82Var2.m1606e();
            u62Var = h62VarM1606e.f12235a;
            boolean zM4387a = h62VarM1606e.m4387a();
            bm3 bm3Var = this.f231a;
            ap1 ap1Var = ap1.f1423i;
            if (!zM4387a || u62Var == null) {
                z52Var.f42919l = null;
                z52Var.f42920m = null;
                z52Var.f42921n = null;
                z52Var.f42925r = 1;
                Object objMo132a = bm3Var.mo132a(c0663ru2, z52Var);
                if (objMo132a != ap1Var) {
                    return objMo132a;
                }
            } else {
                jM10982b = vb5.m10982b();
                z52Var.f42919l = c0663ru2;
                z52Var.f42920m = c82Var2;
                z52Var.f42921n = u62Var;
                z52Var.f42922o = jM10982b;
                z52Var.f42925r = 2;
                Object objM1221b = bm3Var.m1221b(c0663ru2, z52Var);
                if (objM1221b != ap1Var) {
                    obj = objM1221b;
                    c82Var = c82Var2;
                }
            }
            return ap1Var;
        }
        if (i2 == 1) {
            yy4.m12769w(obj);
            return obj;
        }
        if (i2 != 2) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j = z52Var.f42922o;
        u62 u62Var2 = z52Var.f42921n;
        c82 c82Var3 = z52Var.f42920m;
        C0663ru c0663ru3 = z52Var.f42919l;
        yy4.m12769w(obj);
        u62Var = u62Var2;
        c0663ru2 = c0663ru3;
        c82Var = c82Var3;
        jM10982b = j;
        C0664rv c0664rv = (C0664rv) obj;
        int i3 = c0664rv.f31172a.equals(C0738tv.f34704a) ? 2 : 3;
        String str = qp4.m8844c(c0663ru2.f31136a).f36919i;
        long jM9258d = re2.m9258d(yy8.m12773a(jM10982b));
        c82Var.m1614n(new s62(0L, 3, 26, i3, (String) null, (String) null, (String) null, str, new Integer(6), c0664rv.f31175d, c0664rv.f31174c, new Integer(c0664rv.f31173b.f32911i), new Long(jM9258d), (Long) null, (Long) null, (Long) null, (Long) null, c0664rv.f31176e, c0664rv.f31177f, (b72) null, 1294563), u62Var);
        return c0664rv.f31172a;
    }
}
