package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v22 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36441m = 0;

    /* JADX INFO: renamed from: n */
    public byte f36442n;

    /* JADX INFO: renamed from: o */
    public Object f36443o;

    /* JADX INFO: renamed from: p */
    public Object f36444p;

    /* JADX INFO: renamed from: q */
    public Object f36445q;

    /* JADX INFO: renamed from: r */
    public /* synthetic */ Object f36446r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f36447s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f36448t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v22(zg5 zg5Var, fa0 fa0Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f36447s = zg5Var;
        this.f36448t = fa0Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f36441m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f36448t;
        switch (b) {
            case 0:
                v22 v22Var = new v22((km3) obj4, (nn1) obj3);
                v22Var.f36446r = (b36) obj;
                v22Var.f36447s = (oo3) obj2;
                return v22Var.mo7w(dc9Var);
            default:
                v22 v22Var2 = new v22((zg5) this.f36447s, (fa0) obj4, (nn1) obj3);
                v22Var2.f36445q = (String) obj;
                v22Var2.f36446r = (y73) obj2;
                return v22Var2.mo7w(dc9Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x019b  */
    /* JADX WARN: Code duplicated, block: B:60:0x020a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0354  */
    /* JADX WARN: Code duplicated, block: B:98:0x035e  */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x035e, please report this as an issue */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        n99 n99Var;
        Object objM7545d0;
        n99 n99Var2;
        b36 b36Var;
        n99 n99Var3;
        Object objM7559l0;
        Object objM7545d1;
        n99 n99Var4;
        b36 b36Var2;
        Object objMo847d;
        Object objMo847d2;
        Object objMo847d3;
        zg5 zg5Var;
        byte b = this.f36441m;
        Object obj2 = this.f36448t;
        ap1 ap1Var = ap1.f1423i;
        oo3 oo3Var = null;
        switch (b) {
            case 0:
                b36 b36Var3 = (b36) this.f36446r;
                oo3 oo3Var2 = (oo3) this.f36447s;
                byte b2 = this.f36442n;
                dc9 dc9Var = dc9.f5870a;
                switch (b2) {
                    case 0:
                        yy4.m12769w(obj);
                        n99Var = oo3Var2.f25991a;
                        Object obj3 = oo3Var2.f25992b;
                        if (obj3 instanceof n31) {
                            Object obj4 = b36Var3.f2007i;
                            v02 v02VarM7669e = ((nm3) obj4).m7669e();
                            p91 p91Var = n99Var.f23463a;
                            if (p91Var.equals(fk7.m3566a(dc9.class))) {
                                ld0.m6762o((n31) obj3);
                                oo3 oo3Var3 = new oo3(n99Var, dc9Var);
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36442n = (byte) 1;
                                Object objMo847d4 = b36Var3.mo847d(this, oo3Var3);
                                if (objMo847d4 == ap1Var) {
                                    return ap1Var;
                                }
                                obj = objMo847d4;
                                n99Var3 = n99Var;
                                oo3Var = (oo3) obj;
                                n99Var = n99Var3;
                            } else if (p91Var.equals(fk7.m3566a(Integer.TYPE))) {
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36445q = b36Var3;
                                this.f36444p = n99Var;
                                this.f36442n = (byte) 2;
                                objM7545d1 = ni0.m7545d0((n31) obj3, this);
                                if (objM7545d1 == ap1Var) {
                                    return ap1Var;
                                }
                                n99Var4 = n99Var;
                                b36Var2 = b36Var3;
                                af8 af8Var = (af8) objM7545d1;
                                af8Var.getClass();
                                oo3 oo3Var4 = new oo3(n99Var4, new Integer(Integer.parseInt(sd5.m9720F(af8Var))));
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36445q = null;
                                this.f36444p = null;
                                this.f36442n = (byte) 3;
                                objMo847d = b36Var2.mo847d(this, oo3Var4);
                                if (objMo847d != ap1Var) {
                                    return ap1Var;
                                }
                                n99 n99Var5 = n99Var;
                                obj = objMo847d;
                                n99Var3 = n99Var5;
                                oo3Var = (oo3) obj;
                                n99Var = n99Var3;
                            } else if (p91Var.equals(fk7.m3566a(af8.class)) || p91Var.equals(fk7.m3566a(af8.class))) {
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36445q = b36Var3;
                                this.f36444p = n99Var;
                                this.f36442n = (byte) 4;
                                objM7545d0 = ni0.m7545d0((n31) obj3, this);
                                if (objM7545d0 == ap1Var) {
                                    return ap1Var;
                                }
                                n99Var2 = n99Var;
                                b36Var = b36Var3;
                                oo3 oo3Var5 = new oo3(n99Var2, objM7545d0);
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36445q = null;
                                this.f36444p = null;
                                this.f36442n = (byte) 5;
                                objMo847d2 = b36Var.mo847d(this, oo3Var5);
                                if (objMo847d2 != ap1Var) {
                                    return ap1Var;
                                }
                                n99 n99Var6 = n99Var;
                                obj = objMo847d2;
                                n99Var3 = n99Var6;
                                oo3Var = (oo3) obj;
                                n99Var = n99Var3;
                            } else if (p91Var.equals(fk7.m3566a(byte[].class))) {
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36442n = (byte) 6;
                                objM7559l0 = ni0.m7559l0((n31) obj3, this);
                                if (objM7559l0 == ap1Var) {
                                    return ap1Var;
                                }
                                byte[] bArr = (byte[]) objM7559l0;
                                i15.m4837g(l14.m6461i(((nm3) b36Var3.f2007i).m7669e()), bArr.length, ((nm3) b36Var3.f2007i).m7668d().getMethod());
                                oo3 oo3Var6 = new oo3(n99Var, bArr);
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36445q = null;
                                this.f36442n = (byte) 7;
                                objMo847d3 = b36Var3.mo847d(this, oo3Var6);
                                if (objMo847d3 != ap1Var) {
                                    return ap1Var;
                                }
                                n99 n99Var7 = n99Var;
                                obj = objMo847d3;
                                n99Var3 = n99Var7;
                                oo3Var = (oo3) obj;
                                n99Var = n99Var3;
                            } else if (p91Var.equals(fk7.m3566a(n31.class))) {
                                r34 r34Var = new r34(b04.m737A(v02VarM7669e.mo672f()));
                                gl9 gl9VarM3811U = fy5.m3811U(b36Var3, ((km3) obj2).f18266k, new C0594q(obj3, v02VarM7669e, null, (byte) 28), 2);
                                ((xf8) gl9VarM3811U.f11459j).mo878S(new s11(r34Var, (byte) 12));
                                zl5.m13032k((n31) obj3, gl9VarM3811U);
                                oo3 oo3Var7 = new oo3(n99Var, (g31) gl9VarM3811U.f11458i);
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36445q = null;
                                this.f36444p = null;
                                this.f36442n = (byte) 8;
                                Object objMo847d5 = b36Var3.mo847d(this, oo3Var7);
                                if (objMo847d5 == ap1Var) {
                                    return ap1Var;
                                }
                                obj = objMo847d5;
                                n99Var3 = n99Var;
                                oo3Var = (oo3) obj;
                                n99Var = n99Var3;
                            } else if (p91Var.equals(fk7.m3566a(fp3.class))) {
                                ld0.m6762o((n31) obj3);
                                oo3 oo3Var8 = new oo3(n99Var, v02VarM7669e.m10861e());
                                this.f36446r = b36Var3;
                                this.f36447s = null;
                                this.f36443o = n99Var;
                                this.f36442n = (byte) 9;
                                Object objMo847d6 = b36Var3.mo847d(this, oo3Var8);
                                if (objMo847d6 == ap1Var) {
                                    return ap1Var;
                                }
                                obj = objMo847d6;
                                n99Var3 = n99Var;
                                oo3Var = (oo3) obj;
                                n99Var = n99Var3;
                            } else if (p91Var.equals(fk7.m3566a(q41.class))) {
                                nm3 nm3Var = (nm3) obj4;
                                String strMo5733e = nm3Var.m7669e().mo671a().mo5733e("Content-Type");
                                if (strMo5733e != null) {
                                    an1 an1Var = an1.f1089n;
                                    an1 an1VarM5786I = jo7.m5786I(strMo5733e);
                                    if (an1VarM5786I.m420a1(ym1.f42057a)) {
                                        String strMo5733e2 = nm3Var.m7669e().mo671a().mo5733e("Content-Length");
                                        oo3 oo3Var9 = new oo3(n99Var, new q41(b36Var3.mo672f(), (n31) obj3, strMo5733e, strMo5733e2 != null ? new Long(Long.parseLong(strMo5733e2)) : null));
                                        this.f36446r = b36Var3;
                                        this.f36447s = null;
                                        this.f36443o = n99Var;
                                        this.f36445q = null;
                                        this.f36444p = null;
                                        this.f36442n = (byte) 10;
                                        Object objMo847d7 = b36Var3.mo847d(this, oo3Var9);
                                        if (objMo847d7 == ap1Var) {
                                            return ap1Var;
                                        }
                                        obj = objMo847d7;
                                        n99Var3 = n99Var;
                                        oo3Var = (oo3) obj;
                                        n99Var = n99Var3;
                                    } else {
                                        b85.m938g(an1VarM5786I, "Expected multipart/form-data, got ");
                                    }
                                } else {
                                    fr2.m3619r("No content type provided for multipart");
                                }
                                return null;
                            }
                            if (oo3Var != null) {
                                w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                            }
                        }
                        return dc9Var;
                    case 1:
                        n99Var3 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case 2:
                        n99 n99Var8 = (n99) this.f36444p;
                        b36 b36Var4 = (b36) this.f36445q;
                        n99 n99Var9 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        objM7545d1 = obj;
                        n99Var = n99Var9;
                        b36Var2 = b36Var4;
                        n99Var4 = n99Var8;
                        af8 af8Var2 = (af8) objM7545d1;
                        af8Var2.getClass();
                        oo3 oo3Var10 = new oo3(n99Var4, new Integer(Integer.parseInt(sd5.m9720F(af8Var2))));
                        this.f36446r = b36Var3;
                        this.f36447s = null;
                        this.f36443o = n99Var;
                        this.f36445q = null;
                        this.f36444p = null;
                        this.f36442n = (byte) 3;
                        objMo847d = b36Var2.mo847d(this, oo3Var10);
                        if (objMo847d != ap1Var) {
                            return ap1Var;
                        }
                        n99 n99Var10 = n99Var;
                        obj = objMo847d;
                        n99Var3 = n99Var10;
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case 3:
                        n99Var3 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case 4:
                        n99 n99Var11 = (n99) this.f36444p;
                        b36 b36Var5 = (b36) this.f36445q;
                        n99 n99Var12 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        objM7545d0 = obj;
                        n99Var = n99Var12;
                        b36Var = b36Var5;
                        n99Var2 = n99Var11;
                        oo3 oo3Var11 = new oo3(n99Var2, objM7545d0);
                        this.f36446r = b36Var3;
                        this.f36447s = null;
                        this.f36443o = n99Var;
                        this.f36445q = null;
                        this.f36444p = null;
                        this.f36442n = (byte) 5;
                        objMo847d2 = b36Var.mo847d(this, oo3Var11);
                        if (objMo847d2 != ap1Var) {
                            return ap1Var;
                        }
                        n99 n99Var13 = n99Var;
                        obj = objMo847d2;
                        n99Var3 = n99Var13;
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        n99Var3 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        n99 n99Var14 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        objM7559l0 = obj;
                        n99Var = n99Var14;
                        byte[] bArr2 = (byte[]) objM7559l0;
                        i15.m4837g(l14.m6461i(((nm3) b36Var3.f2007i).m7669e()), bArr2.length, ((nm3) b36Var3.f2007i).m7668d().getMethod());
                        oo3 oo3Var12 = new oo3(n99Var, bArr2);
                        this.f36446r = b36Var3;
                        this.f36447s = null;
                        this.f36443o = n99Var;
                        this.f36445q = null;
                        this.f36442n = (byte) 7;
                        objMo847d3 = b36Var3.mo847d(this, oo3Var12);
                        if (objMo847d3 != ap1Var) {
                            return ap1Var;
                        }
                        n99 n99Var15 = n99Var;
                        obj = objMo847d3;
                        n99Var3 = n99Var15;
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        n99Var3 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        n99Var3 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case 9:
                        n99Var3 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    case 10:
                        n99Var3 = (n99) this.f36443o;
                        yy4.m12769w(obj);
                        oo3Var = (oo3) obj;
                        n99Var = n99Var3;
                        if (oo3Var != null) {
                            w22.f37986a.mo7288h("Transformed with default transformers response body for " + ((nm3) b36Var3.f2007i).m7668d().getUrl() + " to " + n99Var.f23463a);
                        }
                        return dc9Var;
                    default:
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            default:
                String str = (String) this.f36445q;
                y73 y73Var = (y73) this.f36446r;
                byte b3 = this.f36442n;
                if (b3 == 0) {
                    yy4.m12769w(obj);
                    zg5 zg5Var2 = (zg5) this.f36447s;
                    this.f36445q = null;
                    this.f36446r = y73Var;
                    this.f36443o = zg5Var2;
                    this.f36444p = str;
                    this.f36442n = (byte) 1;
                    Enum enumM3360a = ((fa0) obj2).m3360a(this);
                    if (enumM3360a != ap1Var) {
                        zg5Var = zg5Var2;
                        obj = enumM3360a;
                    }
                    return ap1Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.f36444p;
                zg5Var = (zg5) this.f36443o;
                yy4.m12769w(obj);
                this.f36445q = null;
                this.f36446r = null;
                this.f36443o = null;
                this.f36444p = null;
                this.f36442n = (byte) 2;
                Object objM12947e = zg5Var.m12947e(str, (cb6) obj, y73Var, this);
                if (objM12947e != ap1Var) {
                    return objM12947e;
                }
                return ap1Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v22(km3 km3Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f36448t = km3Var;
    }
}
