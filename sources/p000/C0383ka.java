package p000;

/* JADX INFO: renamed from: ka */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0383ka extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f17519m;

    /* JADX INFO: renamed from: n */
    public byte f17520n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f17521o;

    /* JADX INFO: renamed from: p */
    public Object f17522p;

    /* JADX INFO: renamed from: q */
    public Object f17523q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0383ka(Object obj, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f17519m = b;
        this.f17523q = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f17519m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                C0383ka c0383ka = new C0383ka((m83) this.f17523q, (nn1) obj3, (byte) 0);
                c0383ka.f17521o = (b36) obj;
                c0383ka.f17522p = (v02) obj2;
                return c0383ka.mo7w(dc9Var);
            case 1:
                C0383ka c0383ka2 = new C0383ka(3, (nn1) obj3);
                c0383ka2.f17521o = (b36) obj;
                c0383ka2.f17522p = (v02) obj2;
                return c0383ka2.mo7w(dc9Var);
            case 2:
                C0383ka c0383ka3 = new C0383ka((km3) this.f17523q, (nn1) obj3, (byte) 2);
                c0383ka3.f17521o = (b36) obj;
                c0383ka3.f17522p = obj2;
                return c0383ka3.mo7w(dc9Var);
            case 3:
                C0383ka c0383ka4 = new C0383ka((na1) this.f17523q, (nn1) obj3, (byte) 3);
                c0383ka4.f17521o = (w38) obj;
                c0383ka4.f17522p = (ho3) obj2;
                return c0383ka4.mo7w(dc9Var);
            case 4:
                C0383ka c0383ka5 = new C0383ka((it7) this.f17523q, (nn1) obj3, (byte) 4);
                c0383ka5.f17521o = (t07) obj;
                c0383ka5.f17522p = (hd9) obj2;
                return c0383ka5.mo7w(dc9Var);
            default:
                C0383ka c0383ka6 = new C0383ka((p83) this.f17523q, (nn1) obj3, (byte) 5);
                c0383ka6.f17521o = (b36) obj;
                return c0383ka6.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        xj1 xj1Var;
        Object oq7Var;
        String str;
        C0383ka c0383ka;
        n99 n99Var;
        byte b = this.f17519m;
        Object oq7Var2 = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                b36 b36Var = (b36) this.f17521o;
                v02 v02Var = (v02) this.f17522p;
                byte b2 = this.f17520n;
                if (b2 == 0) {
                    yy4.m12769w(obj);
                    m83 m83Var = (m83) this.f17523q;
                    this.f17521o = b36Var;
                    this.f17522p = null;
                    this.f17520n = (byte) 1;
                    obj = m83Var.mo5o(v02Var, this);
                    if (obj != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        yy4.m12769w(obj);
                        return oq7Var2;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                v02 v02Var2 = (v02) obj;
                if (v02Var2 == null) {
                    return oq7Var2;
                }
                this.f17521o = null;
                this.f17522p = null;
                this.f17520n = (byte) 2;
                if (b36Var.mo847d(this, v02Var2) != ap1Var) {
                    return oq7Var2;
                }
                return ap1Var;
            case 1:
                b36 b36Var2 = (b36) this.f17521o;
                v02 v02Var3 = (v02) this.f17522p;
                byte b3 = this.f17520n;
                try {
                    try {
                        if (b3 == 0) {
                            yy4.m12769w(obj);
                            nm3 nm3VarM10857H = v02Var3.m10857H();
                            xj1 attributes = nm3VarM10857H.getAttributes();
                            i90 i90Var = qa2.f28556a;
                            attributes.getClass();
                            i90Var.getClass();
                            if (attributes.m12203c().containsKey(i90Var)) {
                                qt4 qt4Var = (qt4) qa2.f28558c.getValue();
                                qt4Var.getClass();
                                if (!qt4Var.mo7285e()) {
                                    return oq7Var2;
                                }
                                qt4Var.mo7288h("Skipping body saving for " + nm3VarM10857H.m7668d().getUrl());
                                return oq7Var2;
                            }
                            qt4 qt4Var2 = (qt4) qa2.f28558c.getValue();
                            qt4Var2.getClass();
                            if (qt4Var2.mo7285e()) {
                                qt4Var2.mo7288h("Saving body for " + nm3VarM10857H.m7668d().getUrl());
                            }
                            this.f17521o = b36Var2;
                            this.f17522p = v02Var3;
                            this.f17523q = attributes;
                            this.f17520n = (byte) 1;
                            obj = qu4.m8968x(nm3VarM10857H, this);
                            if (obj != ap1Var) {
                                xj1Var = attributes;
                            }
                            return ap1Var;
                        }
                        if (b3 != 1) {
                            if (b3 == 2) {
                                yy4.m12769w(obj);
                                return oq7Var2;
                            }
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xj1Var = (xj1) this.f17523q;
                        yy4.m12769w(obj);
                        ld0.m6762o(v02Var3.m10858b());
                        oq7Var = oq7Var2;
                    } catch (Throwable th) {
                        oq7Var = new oq7(th);
                    }
                    v02 v02VarM7669e = ((nm3) obj).m7669e();
                    Throwable thM9410a = rq7.m9410a(oq7Var);
                    if (thM9410a != null) {
                        ((qt4) qa2.f28558c.getValue()).mo7286f("Failed to cancel response body", thM9410a);
                    }
                    xj1Var.m12205e(qa2.f28557b, oq7Var2);
                    this.f17521o = null;
                    this.f17522p = null;
                    this.f17523q = null;
                    this.f17520n = (byte) 2;
                    if (b36Var2.mo847d(this, v02VarM7669e) != ap1Var) {
                        return oq7Var2;
                    }
                    return ap1Var;
                } catch (Throwable th2) {
                    try {
                        ld0.m6762o(v02Var3.m10858b());
                        break;
                    } catch (Throwable th3) {
                        oq7Var2 = new oq7(th3);
                    }
                    Throwable thM9410a2 = rq7.m9410a(oq7Var2);
                    if (thM9410a2 == null) {
                        throw th2;
                    }
                    ((qt4) qa2.f28558c.getValue()).mo7286f("Failed to cancel response body", thM9410a2);
                    throw th2;
                }
            case 2:
                b36 b36Var3 = (b36) this.f17521o;
                Object obj2 = this.f17522p;
                byte b4 = this.f17520n;
                if (b4 == 0) {
                    yy4.m12769w(obj);
                    if (!(obj2 instanceof nm3)) {
                        StringBuilder sb = new StringBuilder("Error: HttpClientCall expected, but found ");
                        sb.append(obj2);
                        p91 p91VarM3566a = fk7.m3566a(obj2.getClass());
                        sb.append('(');
                        sb.append(p91VarM3566a);
                        sb.append(").");
                        throw new IllegalStateException(sb.toString().toString());
                    }
                    bo3 bo3Var = ((km3) this.f17523q).f18270o;
                    v02 v02VarM7669e2 = ((nm3) obj2).m7669e();
                    this.f17521o = b36Var3;
                    this.f17522p = obj2;
                    this.f17520n = (byte) 1;
                    obj = bo3Var.m93a(oq7Var2, v02VarM7669e2, this);
                    if (obj != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        yy4.m12769w(obj);
                        return oq7Var2;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                v02 v02Var4 = (v02) obj;
                nm3 nm3Var = (nm3) obj2;
                nm3Var.getClass();
                v02Var4.getClass();
                nm3Var.f24059k = v02Var4;
                this.f17521o = null;
                this.f17522p = null;
                this.f17520n = (byte) 2;
                if (b36Var3.mo847d(this, obj2) != ap1Var) {
                    return oq7Var2;
                }
                return ap1Var;
            case 3:
                w38 w38Var = (w38) this.f17521o;
                ho3 ho3Var = (ho3) this.f17522p;
                byte b5 = this.f17520n;
                if (b5 == 0) {
                    yy4.m12769w(obj);
                    this.f17521o = w38Var;
                    this.f17522p = ho3Var;
                    this.f17520n = (byte) 1;
                    obj = w38Var.f38085i.mo11610a(ho3Var, this);
                    if (obj != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                nm3 nm3Var2 = (nm3) obj;
                if (!fo3.f9703a.contains(nm3Var2.m7668d().getMethod())) {
                    return nm3Var2;
                }
                km3 km3Var = ((na1) this.f17523q).f23472a;
                this.f17521o = null;
                this.f17522p = null;
                this.f17520n = (byte) 2;
                Object objM3595a = fo3.m3595a(w38Var, ho3Var, nm3Var2, km3Var, this);
                if (objM3595a != ap1Var) {
                    return objM3595a;
                }
                return ap1Var;
            case 4:
                it7 it7Var = (it7) this.f17523q;
                t17 t17Var = it7Var.f15193d;
                id0 id0Var = it7Var.f15191b;
                t07 t07Var = (t07) this.f17521o;
                hd9 hd9Var = (hd9) this.f17522p;
                byte b6 = this.f17520n;
                if (b6 == 0) {
                    yy4.m12769w(obj);
                    if (!z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var) || ((h17) t17Var.f33237j.f32186i.getValue()).f12050a.isEmpty()) {
                        return oq7Var2;
                    }
                    ig9 ig9Var = it7Var.f15192c;
                    this.f17521o = t07Var;
                    this.f17522p = hd9Var;
                    this.f17520n = (byte) 1;
                    obj = ig9Var.m5082f(this);
                    if (obj != ap1Var) {
                    }
                    return ap1Var;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        yy4.m12769w(obj);
                        return oq7Var2;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0561p3 c0561p3 = (C0561p3) obj;
                if (c0561p3 == null || (str = c0561p3.f26708c) == null || !z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var)) {
                    return oq7Var2;
                }
                this.f17521o = null;
                this.f17522p = null;
                this.f17520n = (byte) 2;
                if (t17Var.m10007f(str, hd9Var, this) != ap1Var) {
                    return oq7Var2;
                }
                return ap1Var;
            default:
                b36 b36Var4 = (b36) this.f17521o;
                byte b7 = this.f17520n;
                if (b7 == 0) {
                    yy4.m12769w(obj);
                    oo3 oo3Var = (oo3) b36Var4.mo845b();
                    n99 n99Var2 = oo3Var.f25991a;
                    Object obj3 = oo3Var.f25992b;
                    if (!(obj3 instanceof n31)) {
                        return oq7Var2;
                    }
                    p83 p83Var = (p83) this.f17523q;
                    l79 l79Var = new l79();
                    v02 v02VarM7669e3 = ((nm3) b36Var4.f2007i).m7669e();
                    this.f17521o = b36Var4;
                    this.f17522p = n99Var2;
                    this.f17520n = (byte) 1;
                    c0383ka = this;
                    obj = p83Var.mo359p(l79Var, v02VarM7669e3, obj3, n99Var2, c0383ka);
                    if (obj != ap1Var) {
                        n99Var = n99Var2;
                    }
                    return ap1Var;
                }
                if (b7 != 1) {
                    if (b7 == 2) {
                        yy4.m12769w(obj);
                        return oq7Var2;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n99Var = (n99) this.f17522p;
                yy4.m12769w(obj);
                c0383ka = this;
                if (obj == null) {
                    return oq7Var2;
                }
                if (!(obj instanceof lo5) && !n99Var.f23463a.m8339e(obj)) {
                    throw new IllegalStateException("transformResponseBody returned " + obj + " but expected value of type " + n99Var);
                }
                oo3 oo3Var2 = new oo3(n99Var, obj);
                c0383ka.f17521o = null;
                c0383ka.f17522p = null;
                c0383ka.f17520n = (byte) 2;
                if (b36Var4.mo847d(c0383ka, oo3Var2) != ap1Var) {
                    return oq7Var2;
                }
                return ap1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0383ka(int i, nn1 nn1Var) {
        super(i, nn1Var);
        this.f17519m = (byte) 1;
    }
}
