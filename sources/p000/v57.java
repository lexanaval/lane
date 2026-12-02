package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v57 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f36628p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v57(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.f36628p = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        xf8 xf8Var;
        xf8 xf8Var2;
        j77 j77Var;
        uk5 uk5Var;
        Object value;
        byte b = this.f36628p;
        final byte b2 = 0;
        final byte b3 = 1;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                ((n57) obj).m7414a();
                return dc9Var;
            case 1:
                ((n57) obj).m7417d();
                return dc9Var;
            case 2:
                ((n57) obj).m7414a();
                return dc9Var;
            case 3:
                i77 i77Var = ((l77) obj).f19271b;
                if (!i77Var.f14015n && i77Var.f14014m && ((xf8Var = i77Var.f14018q) == null || !xf8Var.mo892g())) {
                    j77 j77Var2 = (j77) i77Var.f14009h.getValue();
                    if (j77Var2.f15868e && j77Var2.f15869f == null && j77Var2.f15870g == null) {
                        i77Var.m4906h(i77Var.f14020s);
                    }
                }
                return dc9Var;
            case 4:
                i77 i77Var2 = ((l77) obj).f19271b;
                if (!i77Var2.f14015n && i77Var2.f14014m && (((xf8Var2 = i77Var2.f14018q) == null || !xf8Var2.mo892g()) && ((uk5Var = (j77Var = (j77) i77Var2.f14009h.getValue()).f15869f) == null || !e72.m2824r(uk5Var)))) {
                    if (j77Var.f15870g == null || j77Var.f15869f != null) {
                        i77Var2.m4905g();
                    } else {
                        i77Var2.m4906h(i77Var2.f14020s);
                    }
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((b87) obj).f2272b.m11916d();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((b87) obj).f2272b.m11922j();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((b87) obj).f2272b.m11922j();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((o77) obj).m7825a();
                return dc9Var;
            case 9:
                o77 o77Var = (o77) obj;
                x77 x77Var = o77Var.f24946b.f2272b;
                mg8 mg8Var = x77Var.f39907j;
                if (!((y77) mg8Var.getValue()).f41468j) {
                    C0561p3 c0561p3 = ((y77) mg8Var.getValue()).f41459a;
                    x77Var.m11915c();
                    mg8Var.m7181m(null, c0561p3 != null ? x77Var.m11918f(c0561p3) : new y77(null, null, null, null, null, null, ((Number) x77Var.f39904g.mo240b()).longValue(), false, 1835007));
                }
                o77Var.f24949e.mo240b();
                return dc9Var;
            case 10:
                ((o77) obj).m7825a();
                return dc9Var;
            case 11:
                ((f17) obj).m3276a();
                return dc9Var;
            case 12:
                ca7 ca7Var = (ca7) obj;
                u67 u67Var = ca7Var.f3988h;
                u67Var.f35200i = (t07) u67Var.f35193b.f32186i.getValue();
                u67Var.f35201j = false;
                u67Var.m10631b();
                qw3 qw3Var = ca7Var.f3985e;
                qw3Var.m8982k((String) qw3Var.f29460u);
                return dc9Var;
            case 13:
                ((ca7) obj).f3988h.m10637h();
                return dc9Var;
            case 14:
                u67 u67Var2 = ((ca7) obj).f3988h;
                if (((v67) u67Var2.f35198g.getValue()).f36663a.isEmpty() || u67Var2.f35205n == null) {
                    u67Var2.m10641l();
                } else {
                    u67Var2.m10637h();
                }
                return dc9Var;
            case 15:
                qw3 qw3Var2 = ((ca7) obj).f3985e;
                mg8 mg8Var2 = qw3Var2.f29441b;
                Object value2 = mg8Var2.getValue();
                r97 r97Var = value2 instanceof r97 ? (r97) value2 : null;
                if (r97Var != null) {
                    m77 m77Var = r97Var.f30182a;
                    if (!m77Var.f20981j && !nl8.m7654p0(m77Var.f20972a) && !r97Var.f30185d) {
                        qw3Var2.m8974c();
                        long j = qw3Var2.f29445f;
                        long j2 = qw3Var2.f29450k + 1;
                        qw3Var2.f29450k = j2;
                        boolean z = !m77Var.f20982k;
                        xf8 xf8Var3 = qw3Var2.f29449j;
                        if (xf8Var3 != null) {
                            xf8Var3.mo895i(null);
                        }
                        Object value3 = mg8Var2.getValue();
                        r97 r97Var2 = value3 instanceof r97 ? (r97) value3 : null;
                        if (r97Var2 != null) {
                            r97 r97VarM9215a = r97.m9215a(r97Var2, null, false, null, true, null, 7);
                            qw3Var2.f29462w = r97VarM9215a;
                            mg8Var2.m7181m(null, r97VarM9215a);
                        }
                        qw3Var2.f29449j = e65.m2776G(qw3Var2.f29440a, null, null, new n97(qw3Var2, m77Var, z, j, j2, null), 3);
                    }
                }
                return dc9Var;
            case 16:
                ((ca7) obj).f3988h.m10637h();
                return dc9Var;
            case 17:
                u67 u67Var3 = ((ca7) obj).f3988h;
                if (((v67) u67Var3.f35198g.getValue()).f36663a.isEmpty() || u67Var3.f35205n == null) {
                    u67Var3.m10641l();
                } else {
                    u67Var3.m10637h();
                }
                return dc9Var;
            case 18:
                ((ca7) obj).f3988h.m10633d();
                return dc9Var;
            case 19:
                u67 u67Var4 = ((ca7) obj).f3988h;
                p67 p67Var = ((v67) u67Var4.f35198g.getValue()).f36669g;
                if (p67Var != null) {
                    u67Var4.m10639j(p67Var.f26877a);
                }
                return dc9Var;
            case 20:
                return ((C0715t8) obj).m10101d();
            case 21:
                return ((C0715t8) obj).m10111n();
            case 22:
                return Long.valueOf(((C0715t8) obj).m10112o());
            case 23:
                return ((C0715t8) obj).m10105h();
            case 24:
                ((oi7) ((bi7) obj)).m8041t();
                return dc9Var;
            case 25:
                mi7 mi7Var = ((oi7) ((bi7) obj)).f25506b;
                mg8 mg8Var3 = mi7Var.f22282g;
                ki7 ki7Var = mi7Var.f22284i;
                if (ki7Var != null && mi7Var.m7192a(ki7Var)) {
                    ni7 ni7Var = (ni7) mg8Var3.getValue();
                    if (ni7Var.m7580b()) {
                        ci7 ci7Var = ni7Var.f23888d;
                        ai7 ai7Var = ni7Var.f23887c;
                        if (ai7Var != null) {
                            nd9 nd9VarM1747a = ci7Var.m1747a(ai7Var);
                            do {
                                value = mg8Var3.getValue();
                            } while (!mg8Var3.m7179k(value, ni7.m7579a((ni7) value, true, null, null, null, false, null, null, null, false, 253)));
                            mi7Var.f22287l = e65.m2776G(mi7Var.f22276a, null, null, new j27(mi7Var, nd9VarM1747a, ki7Var, (nn1) null, (byte) 7), 3);
                        }
                    }
                }
                return dc9Var;
            case 26:
                mi7 mi7Var2 = ((oi7) ((bi7) obj)).f25506b;
                ki7 ki7Var2 = mi7Var2.f22284i;
                if (ki7Var2 != null && mi7Var2.m7192a(ki7Var2)) {
                    mi7Var2.m7197f(ki7Var2);
                }
                return dc9Var;
            case 27:
                final zm7 zm7Var = (zm7) obj;
                zm7Var.getClass();
                zm7Var.m13062t(new w73() { // from class: ym7
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        jk4 jk4Var;
                        String str;
                        Object value4;
                        byte b4 = b3;
                        dc9 dc9Var2 = dc9.f5870a;
                        zm7 zm7Var2 = zm7Var;
                        switch (b4) {
                            case 0:
                                vm7 vm7Var = zm7Var2.f43600d;
                                mg8 mg8Var4 = vm7Var.f37306e;
                                xm7 xm7Var = (xm7) mg8Var4.getValue();
                                if (!xm7Var.f40617h && !xm7Var.f40614e && !xm7Var.f40620k && (jk4Var = xm7Var.f40610a) != null && (str = jk4Var.f16351a) != null) {
                                    if (vm7Var.f37309h == null) {
                                        vm7Var.m11087c(str);
                                    } else if (!xm7Var.f40618i) {
                                        do {
                                            value4 = mg8Var4.getValue();
                                        } while (!mg8Var4.m7179k(value4, xm7.m12240a((xm7) value4, null, null, null, null, false, false, false, false, false, false, null, null, 6143)));
                                        vm7Var.m11085a();
                                    } else {
                                        vm7Var.m11089e();
                                    }
                                }
                                break;
                            case 1:
                                zm7Var2.f43600d.m11085a();
                                break;
                            default:
                                zm7Var2.f43600d.m11089e();
                                break;
                        }
                        return dc9Var2;
                    }
                });
                return dc9Var;
            case 28:
                final zm7 zm7Var2 = (zm7) obj;
                zm7Var2.getClass();
                zm7Var2.m13062t(new w73() { // from class: ym7
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        jk4 jk4Var;
                        String str;
                        Object value4;
                        byte b4 = b2;
                        dc9 dc9Var2 = dc9.f5870a;
                        zm7 zm7Var3 = zm7Var2;
                        switch (b4) {
                            case 0:
                                vm7 vm7Var = zm7Var3.f43600d;
                                mg8 mg8Var4 = vm7Var.f37306e;
                                xm7 xm7Var = (xm7) mg8Var4.getValue();
                                if (!xm7Var.f40617h && !xm7Var.f40614e && !xm7Var.f40620k && (jk4Var = xm7Var.f40610a) != null && (str = jk4Var.f16351a) != null) {
                                    if (vm7Var.f37309h == null) {
                                        vm7Var.m11087c(str);
                                    } else if (!xm7Var.f40618i) {
                                        do {
                                            value4 = mg8Var4.getValue();
                                        } while (!mg8Var4.m7179k(value4, xm7.m12240a((xm7) value4, null, null, null, null, false, false, false, false, false, false, null, null, 6143)));
                                        vm7Var.m11085a();
                                    } else {
                                        vm7Var.m11089e();
                                    }
                                }
                                break;
                            case 1:
                                zm7Var3.f43600d.m11085a();
                                break;
                            default:
                                zm7Var3.f43600d.m11089e();
                                break;
                        }
                        return dc9Var2;
                    }
                });
                return dc9Var;
            default:
                final zm7 zm7Var3 = (zm7) obj;
                zm7Var3.getClass();
                final byte b4 = 2;
                zm7Var3.m13062t(new w73() { // from class: ym7
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        jk4 jk4Var;
                        String str;
                        Object value4;
                        byte b5 = b4;
                        dc9 dc9Var2 = dc9.f5870a;
                        zm7 zm7Var4 = zm7Var3;
                        switch (b5) {
                            case 0:
                                vm7 vm7Var = zm7Var4.f43600d;
                                mg8 mg8Var4 = vm7Var.f37306e;
                                xm7 xm7Var = (xm7) mg8Var4.getValue();
                                if (!xm7Var.f40617h && !xm7Var.f40614e && !xm7Var.f40620k && (jk4Var = xm7Var.f40610a) != null && (str = jk4Var.f16351a) != null) {
                                    if (vm7Var.f37309h == null) {
                                        vm7Var.m11087c(str);
                                    } else if (!xm7Var.f40618i) {
                                        do {
                                            value4 = mg8Var4.getValue();
                                        } while (!mg8Var4.m7179k(value4, xm7.m12240a((xm7) value4, null, null, null, null, false, false, false, false, false, false, null, null, 6143)));
                                        vm7Var.m11085a();
                                    } else {
                                        vm7Var.m11089e();
                                    }
                                }
                                break;
                            case 1:
                                zm7Var4.f43600d.m11085a();
                                break;
                            default:
                                zm7Var4.f43600d.m11089e();
                                break;
                        }
                        return dc9Var2;
                    }
                });
                return dc9Var;
        }
    }
}
