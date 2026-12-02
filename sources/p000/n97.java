package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n97 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public byte f23455m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ qw3 f23456n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ m77 f23457o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f23458p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f23459q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f23460r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n97(qw3 qw3Var, m77 m77Var, boolean z, long j, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f23456n = qw3Var;
        this.f23457o = m77Var;
        this.f23458p = z;
        this.f23459q = j;
        this.f23460r = j2;
    }

    /* JADX INFO: renamed from: y */
    public static final r97 m7451y(r97 r97Var) {
        return r97.m9215a(r97Var, null, false, null, false, null, 23);
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((n97) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new n97(this.f23456n, this.f23457o, this.f23458p, this.f23459q, this.f23460r, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[Catch: all -> 0x01a5, TryCatch #1 {all -> 0x01a5, blocks: (B:6:0x0017, B:10:0x0022, B:16:0x0040, B:28:0x0094, B:30:0x0098, B:32:0x00a5, B:34:0x00ae, B:37:0x00b4, B:39:0x00ba, B:41:0x00c4, B:44:0x00ca, B:46:0x00e5, B:48:0x00ee, B:50:0x00f2, B:52:0x00fc, B:56:0x0109, B:58:0x010f, B:62:0x011a, B:65:0x0124, B:13:0x002b), top: B:103:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        r97 r97Var;
        m77 m77Var;
        qw3 qw3Var;
        Object objM5099z;
        Long lValueOf;
        ap1 ap1Var;
        mg8 mg8Var;
        Object value;
        r97 r97Var2;
        byte b = this.f23455m;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f23458p;
        m77 m77Var2 = this.f23457o;
        qw3 qw3Var2 = this.f23456n;
        ap1 ap1Var2 = ap1.f1423i;
        try {
            if (b != 0) {
                if (b == 1) {
                    yy4.m12769w(obj);
                    objM5099z = obj;
                } else {
                    if (b != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                dc9Var = dc9Var;
                m77Var = m77Var2;
                qw3Var = qw3Var2;
                if (this.f23456n.m8981j(this.f23459q, m77Var.f20972a, this.f23460r)) {
                    return dc9Var;
                }
                mg8Var = qw3Var.f29441b;
                value = mg8Var.getValue();
                if (value instanceof r97) {
                    r97Var2 = (r97) value;
                } else {
                    r97Var2 = null;
                }
                if (r97Var2 != null) {
                    return dc9Var;
                }
                r97 r97VarM7451y = m7451y(r97Var2);
                qw3Var.f29462w = r97VarM7451y;
                mg8Var.m7181m(null, r97VarM7451y);
                return dc9Var;
            }
            yy4.m12769w(obj);
            C0056bf c0056bf = (C0056bf) qw3Var2.f29458s;
            String str = m77Var2.f20972a;
            this.f23455m = (byte) 1;
            objM5099z = ((ig9) c0056bf.f41330j).m5099z(str, z, this);
            if (objM5099z == ap1Var2) {
                return ap1Var2;
            }
            qq7 qq7Var = (qq7) objM5099z;
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            if (!this.f23456n.m8981j(this.f23459q, m77Var2.f20972a, this.f23460r)) {
                if (this.f23456n.m8981j(this.f23459q, m77Var2.f20972a, this.f23460r)) {
                    mg8 mg8Var2 = qw3Var2.f29441b;
                    Object value2 = mg8Var2.getValue();
                    r97 r97Var3 = value2 instanceof r97 ? (r97) value2 : null;
                    if (r97Var3 != null) {
                        r97 r97VarM7451y2 = m7451y(r97Var3);
                        qw3Var2.f29462w = r97VarM7451y2;
                        mg8Var2.m7181m(null, r97VarM7451y2);
                        return dc9Var;
                    }
                }
                return dc9Var;
            }
            if (!(qq7Var instanceof nq7)) {
                if (qq7Var instanceof pq7) {
                    mg8 mg8Var3 = qw3Var2.f29441b;
                    Object value3 = mg8Var3.getValue();
                    r97 r97Var4 = value3 instanceof r97 ? (r97) value3 : null;
                    if (r97Var4 == null) {
                        m77Var = m77Var2;
                        qw3Var = qw3Var2;
                        ap1Var = ap1Var2;
                    } else {
                        m77 m77Var3 = r97Var4.f30182a;
                        Long l = m77Var3.f20978g;
                        if (l != null) {
                            long jLongValue = l.longValue() + (z ? 1L : -1L);
                            if (jLongValue < 0) {
                                jLongValue = 0;
                            }
                            lValueOf = Long.valueOf(jLongValue);
                        } else {
                            lValueOf = null;
                        }
                        qw3Var = qw3Var2;
                        m77Var = m77Var2;
                        ap1Var = ap1Var2;
                        try {
                            r97 r97VarM9215a = r97.m9215a(r97Var4, m77.m7114a(m77Var3, null, null, null, null, null, lValueOf, null, z, false, null, 31679), false, null, false, null, 2);
                            qw3Var.f29462w = r97VarM9215a;
                            mg8Var3.m7180l(r97VarM9215a);
                        } catch (Throwable th) {
                            th = th;
                            r97Var = null;
                        }
                    }
                    t17 t17Var = (t17) qw3Var.f29457r;
                    String str2 = m77Var.f20972a;
                    this.f23455m = (byte) 2;
                    Object objM10003b = t17Var.m10003b(str2, true, this);
                    ap1 ap1Var3 = ap1Var;
                    if (objM10003b == ap1Var3) {
                        return ap1Var3;
                    }
                } else {
                    r97Var = null;
                    m77Var = m77Var2;
                    qw3Var = qw3Var2;
                    try {
                        throw new sf1();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (this.f23456n.m8981j(this.f23459q, m77Var.f20972a, this.f23460r)) {
                    mg8 mg8Var4 = qw3Var.f29441b;
                    Object value4 = mg8Var4.getValue();
                    r97 r97Var5 = value4 instanceof r97 ? (r97) value4 : r97Var;
                    if (r97Var5 != null) {
                        r97 r97VarM7451y3 = m7451y(r97Var5);
                        qw3Var.f29462w = r97VarM7451y3;
                        mg8Var4.m7181m(r97Var, r97VarM7451y3);
                    }
                }
                throw th;
            }
            if (z14.m12812k(((nq7) qq7Var).f24238a, sk5.f32500i)) {
                qw3Var2.m8979h();
            } else {
                InterfaceC0518ny interfaceC0518ny = ((nq7) qq7Var).f24238a;
                pk5 pk5Var = interfaceC0518ny instanceof pk5 ? (pk5) interfaceC0518ny : null;
                if (pk5Var == null || pk5Var.f27406i != 401) {
                    mg8 mg8Var5 = qw3Var2.f29441b;
                    Object value5 = mg8Var5.getValue();
                    r97 r97Var6 = value5 instanceof r97 ? (r97) value5 : null;
                    if (r97Var6 != null) {
                        r97 r97VarM9215a2 = r97.m9215a(r97Var6, null, false, null, false, (uk5) ((nq7) qq7Var).f24238a, 7);
                        qw3Var2.f29462w = r97VarM9215a2;
                        mg8Var5.m7181m(null, r97VarM9215a2);
                    }
                } else {
                    qw3Var2.m8979h();
                }
            }
            dc9Var = dc9Var;
            m77Var = m77Var2;
            qw3Var = qw3Var2;
            if (this.f23456n.m8981j(this.f23459q, m77Var.f20972a, this.f23460r)) {
                return dc9Var;
            }
            mg8Var = qw3Var.f29441b;
            value = mg8Var.getValue();
            if (value instanceof r97) {
                r97Var2 = (r97) value;
            } else {
                r97Var2 = null;
            }
            if (r97Var2 != null) {
                return dc9Var;
            }
            r97 r97VarM7451y4 = m7451y(r97Var2);
            qw3Var.f29462w = r97VarM7451y4;
            mg8Var.m7181m(null, r97VarM7451y4);
            return dc9Var;
        } catch (Throwable th3) {
            th = th3;
            r97Var = null;
            m77Var = m77Var2;
            qw3Var = qw3Var2;
        }
    }
}
