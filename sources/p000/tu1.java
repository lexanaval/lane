package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tu1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public g79 f34683m;

    /* JADX INFO: renamed from: n */
    public byte f34684n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f34685o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f34686p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f34687q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ cs7 f34688r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ y73 f34689s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu1(nn1 nn1Var, y73 y73Var, cs7 cs7Var, boolean z, boolean z2) {
        super(2, nn1Var);
        this.f34686p = z;
        this.f34687q = z2;
        this.f34688r = cs7Var;
        this.f34689s = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((tu1) mo6u((nn1) obj2, (h79) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        tu1 tu1Var = new tu1(nn1Var, this.f34689s, this.f34688r, this.f34686p, this.f34687q);
        tu1Var.f34685o = obj;
        return tu1Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[DONT_INVERT, PHI: r0 r12
  0x0099: PHI (r0v11 h79) = (r0v8 h79), (r0v15 h79) binds: [B:32:0x0097, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r12v15 java.lang.Object) = (r12v13 java.lang.Object), (r12v0 java.lang.Object) binds: [B:32:0x0097, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9 A[RETURN] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        g79 g79Var;
        h79 h79Var;
        g79 g79Var2;
        h79 h79Var2;
        h79 h79Var3;
        Boolean boolMo3215b;
        Object obj2;
        byte b = this.f34684n;
        y73 y73Var = this.f34689s;
        cs7 cs7Var = this.f34688r;
        boolean z = this.f34687q;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            h79 h79Var4 = (h79) this.f34685o;
            if (!this.f34686p) {
                h79Var4.getClass();
                return y73Var.mo37c(((ge7) h79Var4).mo717d());
            }
            g79Var = z ? g79.f10685i : g79.f10686j;
            if (z) {
                g79 g79Var3 = g79Var;
                h79Var = h79Var4;
                g79Var2 = g79Var3;
                C0946zh c0946zh = new C0946zh(null, y73Var);
                this.f34685o = h79Var;
                this.f34683m = null;
                this.f34684n = (byte) 3;
                obj = h79Var.mo3214a(g79Var2, c0946zh, this);
                if (obj != ap1Var) {
                    if (z) {
                        return obj;
                    }
                    this.f34685o = obj;
                    this.f34684n = (byte) 4;
                    boolMo3215b = h79Var.mo3215b(this);
                    if (boolMo3215b != ap1Var) {
                        Object obj3 = obj;
                        obj = boolMo3215b;
                        obj2 = obj3;
                        if (!((Boolean) obj).booleanValue()) {
                            cs7Var.m2103d().m8292a();
                        }
                        return obj2;
                    }
                }
            } else {
                this.f34685o = h79Var4;
                this.f34683m = g79Var;
                this.f34684n = (byte) 1;
                Boolean boolMo3215b2 = h79Var4.mo3215b(this);
                if (boolMo3215b2 != ap1Var) {
                    h79Var2 = h79Var4;
                    obj = boolMo3215b2;
                }
            }
            return ap1Var;
        }
        if (b == 1) {
            g79Var = this.f34683m;
            h79Var2 = (h79) this.f34685o;
            yy4.m12769w(obj);
        } else {
            if (b == 2) {
                g79Var = this.f34683m;
                h79Var3 = (h79) this.f34685o;
                yy4.m12769w(obj);
                g79Var2 = g79Var;
                h79Var = h79Var3;
                C0946zh c0946zh2 = new C0946zh(null, y73Var);
                this.f34685o = h79Var;
                this.f34683m = null;
                this.f34684n = (byte) 3;
                obj = h79Var.mo3214a(g79Var2, c0946zh2, this);
                if (obj != ap1Var) {
                    if (z) {
                        return obj;
                    }
                    this.f34685o = obj;
                    this.f34684n = (byte) 4;
                    boolMo3215b = h79Var.mo3215b(this);
                    if (boolMo3215b != ap1Var) {
                        Object obj4 = obj;
                        obj = boolMo3215b;
                        obj2 = obj4;
                    }
                }
                return ap1Var;
            }
            if (b == 3) {
                h79Var = (h79) this.f34685o;
                yy4.m12769w(obj);
                if (z) {
                    return obj;
                }
                this.f34685o = obj;
                this.f34684n = (byte) 4;
                boolMo3215b = h79Var.mo3215b(this);
                if (boolMo3215b != ap1Var) {
                    Object obj5 = obj;
                    obj = boolMo3215b;
                    obj2 = obj5;
                }
                return ap1Var;
            }
            if (b != 4) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.f34685o;
            yy4.m12769w(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            cs7Var.m2103d().m8292a();
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            g79Var2 = g79Var;
            h79Var = h79Var2;
            C0946zh c0946zh3 = new C0946zh(null, y73Var);
            this.f34685o = h79Var;
            this.f34683m = null;
            this.f34684n = (byte) 3;
            obj = h79Var.mo3214a(g79Var2, c0946zh3, this);
            if (obj != ap1Var) {
                if (z) {
                    return obj;
                }
                this.f34685o = obj;
                this.f34684n = (byte) 4;
                boolMo3215b = h79Var.mo3215b(this);
                if (boolMo3215b != ap1Var) {
                    Object obj6 = obj;
                    obj = boolMo3215b;
                    obj2 = obj6;
                    if (!((Boolean) obj).booleanValue()) {
                        cs7Var.m2103d().m8292a();
                    }
                    return obj2;
                }
            }
        } else {
            p24 p24VarM2103d = cs7Var.m2103d();
            this.f34685o = h79Var2;
            this.f34683m = g79Var;
            this.f34684n = (byte) 2;
            if (p24VarM2103d.m8293b(this) != ap1Var) {
                h79Var3 = h79Var2;
                g79Var2 = g79Var;
                h79Var = h79Var3;
                C0946zh c0946zh4 = new C0946zh(null, y73Var);
                this.f34685o = h79Var;
                this.f34683m = null;
                this.f34684n = (byte) 3;
                obj = h79Var.mo3214a(g79Var2, c0946zh4, this);
                if (obj != ap1Var) {
                    if (z) {
                        return obj;
                    }
                    this.f34685o = obj;
                    this.f34684n = (byte) 4;
                    boolMo3215b = h79Var.mo3215b(this);
                    if (boolMo3215b != ap1Var) {
                        Object obj7 = obj;
                        obj = boolMo3215b;
                        obj2 = obj7;
                        if (!((Boolean) obj).booleanValue()) {
                            cs7Var.m2103d().m8292a();
                        }
                        return obj2;
                    }
                }
            }
        }
        return ap1Var;
    }
}
