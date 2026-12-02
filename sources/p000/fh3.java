package p000;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fh3 {

    /* JADX INFO: renamed from: a */
    public final tx9 f9424a;

    /* JADX INFO: renamed from: b */
    public final C0850ww f9425b;

    /* JADX INFO: renamed from: c */
    public final C0850ww f9426c;

    /* JADX INFO: renamed from: d */
    public final w73 f9427d;

    /* JADX INFO: renamed from: e */
    public final y73 f9428e;

    /* JADX INFO: renamed from: f */
    public final w73 f9429f;

    /* JADX INFO: renamed from: g */
    public final w73 f9430g;

    /* JADX INFO: renamed from: h */
    public final w73 f9431h;

    /* JADX INFO: renamed from: i */
    public final xf5 f9432i;

    /* JADX INFO: renamed from: j */
    public final xf5 f9433j;

    /* JADX INFO: renamed from: k */
    public final long f9434k;

    /* JADX INFO: renamed from: l */
    public final mg8 f9435l;

    /* JADX INFO: renamed from: m */
    public final se7 f9436m;

    /* JADX INFO: renamed from: n */
    public lg3 f9437n;

    /* JADX INFO: renamed from: o */
    public long f9438o;

    /* JADX INFO: renamed from: p */
    public long f9439p;

    /* JADX INFO: renamed from: q */
    public long f9440q;

    /* JADX INFO: renamed from: r */
    public long f9441r;

    /* JADX INFO: renamed from: s */
    public p34 f9442s;

    /* JADX INFO: renamed from: t */
    public p34 f9443t;

    public fh3(tx9 tx9Var, id0 id0Var, f84 f84Var, p84 p84Var, f84 f84Var2) {
        C0850ww c0850ww = new C0850ww(id0Var, (byte) 25);
        C0850ww c0850ww2 = new C0850ww(id0Var, (byte) 26);
        C0850ww c0850ww3 = new C0850ww(id0Var, (byte) 27);
        xj2 xj2Var = new xj2((byte) 26);
        this.f9424a = tx9Var;
        this.f9425b = c0850ww;
        this.f9426c = c0850ww2;
        this.f9427d = f84Var;
        this.f9428e = p84Var;
        this.f9429f = xj2Var;
        this.f9430g = f84Var2;
        this.f9431h = c0850ww3;
        this.f9432i = new xf5();
        this.f9433j = new xf5();
        this.f9434k = vb5.m10982b();
        mg8 mg8VarM51e = a25.m51e(null);
        this.f9435l = mg8VarM51e;
        this.f9436m = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: m */
    public static Long m3505m(qq7 qq7Var) {
        nq7 nq7Var = qq7Var instanceof nq7 ? (nq7) qq7Var : null;
        uk5 uk5Var = nq7Var != null ? (uk5) nq7Var.f24238a : null;
        pk5 pk5Var = uk5Var instanceof pk5 ? (pk5) uk5Var : null;
        if (pk5Var != null) {
            if (pk5Var.f27406i != 429) {
                pk5Var = null;
            }
            if (pk5Var != null) {
                Long l = pk5Var.f27408k;
                long jLongValue = l != null ? l.longValue() : 1000L;
                return Long.valueOf(jLongValue >= 1000 ? jLongValue : 1000L);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final ng3 m3506a() {
        m3518n();
        return (ng3) this.f9435l.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final pk5 m3507b(long j) {
        long jM3515j = j - m3515j();
        if (jM3515j > 0) {
            return new pk5(429, "Feed request rate limited", Long.valueOf(jM3515j), null, 8);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final lg3 m3508c() {
        String strM5004m = this.f9425b.f39354j.m5004m();
        if (strM5004m == null) {
            return null;
        }
        mg3 mg3Var = (mg3) this.f9427d.mo240b();
        return new lg3(((Number) this.f9426c.mo240b()).longValue(), strM5004m, mg3Var.f22176a, mg3Var.f22177b);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX INFO: renamed from: d */
    public final void m3509d() {
        mg8 mg8Var;
        Object value;
        ng3 ng3Var;
        lg3 lg3VarM3518n = m3518n();
        if (lg3VarM3518n != null) {
            this.f9438o++;
            do {
                mg8Var = this.f9435l;
                value = mg8Var.getValue();
                ng3 ng3Var2 = (ng3) value;
                if (ng3Var2 == null) {
                    ng3Var2 = new ng3(lg3VarM3518n);
                } else {
                    if (!z14.m12812k(ng3Var2.f23782a, lg3VarM3518n)) {
                        ng3Var2 = null;
                    }
                    if (ng3Var2 == null) {
                        ng3Var2 = new ng3(lg3VarM3518n);
                    }
                }
                ng3Var = ng3Var2;
            } while (!mg8Var.m7179k(value, ng3.m7495a(ng3Var, null, null, null, null, true, false, ng3Var.f23789h + 1, 0L, null, null, 1887)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX INFO: renamed from: e */
    public final void m3510e() {
        mg8 mg8Var;
        Object value;
        ng3 ng3Var;
        lg3 lg3VarM3518n = m3518n();
        if (lg3VarM3518n != null) {
            this.f9439p++;
            do {
                mg8Var = this.f9435l;
                value = mg8Var.getValue();
                ng3 ng3Var2 = (ng3) value;
                if (ng3Var2 == null) {
                    ng3Var2 = new ng3(lg3VarM3518n);
                } else {
                    if (!z14.m12812k(ng3Var2.f23782a, lg3VarM3518n)) {
                        ng3Var2 = null;
                    }
                    if (ng3Var2 == null) {
                        ng3Var2 = new ng3(lg3VarM3518n);
                    }
                }
                ng3Var = ng3Var2;
            } while (!mg8Var.m7179k(value, ng3.m7495a(ng3Var, null, null, null, null, false, true, 0L, ng3Var.f23790i + 1, null, null, 1727)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m3511f(pn1 pn1Var) {
        xg3 xg3Var;
        if (pn1Var instanceof xg3) {
            xg3Var = (xg3) pn1Var;
            int i = xg3Var.f40275n;
            if ((i & Integer.MIN_VALUE) != 0) {
                xg3Var.f40275n = i - Integer.MIN_VALUE;
            } else {
                xg3Var = new xg3(this, pn1Var);
            }
        } else {
            xg3Var = new xg3(this, pn1Var);
        }
        Object objM3512g = xg3Var.f40273l;
        int i2 = xg3Var.f40275n;
        qh3 qh3Var = null;
        if (i2 == 0) {
            yy4.m12769w(objM3512g);
            xg3Var.f40275n = 1;
            objM3512g = m3512g(true, true, xg3Var);
            Object obj = ap1.f1423i;
            if (objM3512g == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM3512g);
        }
        qq7 qq7Var = (qq7) objM3512g;
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        qq7Var.getClass();
        Iterator it = ((oe9) ((pq7) qq7Var).f27693a).f25270i.iterator();
        while (it.hasNext()) {
            qh3 qh3Var2 = ((jh3) it.next()).f16242g;
            if (qh3Var2 != null) {
                qh3Var = qh3Var2;
                break;
            }
        }
        if (qh3Var != null) {
            zi7 zi7Var = qh3Var.f28814g;
            if (zi7Var.f43445a == bj7.f2766l && !nl8.m7654p0(zi7Var.f43446b) && qh3Var.f28813f > ((Number) this.f9429f.mo240b()).longValue() && z14.m12812k(qh3Var.f28810c, (String) this.f9430g.mo240b())) {
                return new pq7(qh3Var);
            }
        }
        return new nq7(new rk5("Home feed has no current personal wave"));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18421. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: g */
    public final java.lang.Object m3512g(boolean r32, boolean r33, p000.nn1 r34) {
        /*
            Method dump skipped, instruction units count: 1842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fh3.m3512g(boolean, boolean, nn1):java.lang.Object");
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x041f: INVOKE (r9 I:vf5), (r6 I:java.lang.Object) INTERFACE call: vf5.g(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:1056), block:B:239:0x041f */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 10781. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: h */
    public final java.lang.Object m3513h(java.lang.String r24, p000.nn1 r25) {
        /*
            Method dump skipped, instruction units count: 1078
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fh3.m3513h(java.lang.String, nn1):java.lang.Object");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11121. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: i */
    public final java.lang.Object m3514i(p000.pn1 r24) {
        /*
            Method dump skipped, instruction units count: 1112
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fh3.m3514i(pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: j */
    public final long m3515j() {
        return re2.m9258d(yy8.m12773a(this.f9434k));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m3516k(nn1 nn1Var) {
        dh3 dh3Var;
        if (nn1Var instanceof dh3) {
            dh3Var = (dh3) nn1Var;
            int i = dh3Var.f6159n;
            if ((i & Integer.MIN_VALUE) != 0) {
                dh3Var.f6159n = i - Integer.MIN_VALUE;
            } else {
                dh3Var = new dh3(this, nn1Var);
            }
        } else {
            dh3Var = new dh3(this, nn1Var);
        }
        Object obj = dh3Var.f6157l;
        int i2 = dh3Var.f6159n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            dh3Var.f6159n = 1;
            Object objMo37c = this.f9428e.mo37c(dh3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo37c == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qo1 qo1Var = dh3Var.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        m3518n();
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:68:0x0109  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0121  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    public final Object m3517l(nn1 nn1Var) {
        eh3 eh3Var;
        long jLongValue;
        Exception e;
        String str;
        qa1 e2;
        m58 e3;
        m48 e4;
        kd0 e5;
        qq7 nq7Var;
        long j;
        String message;
        nq7 nq7Var2;
        id0 id0Var = this.f9425b.f39354j;
        if (nn1Var instanceof eh3) {
            eh3Var = (eh3) nn1Var;
            int i = eh3Var.f7679p;
            if ((i & Integer.MIN_VALUE) != 0) {
                eh3Var.f7679p = i - Integer.MIN_VALUE;
            } else {
                eh3Var = new eh3(this, nn1Var);
            }
        } else {
            eh3Var = new eh3(this, nn1Var);
        }
        Object objM6409a = eh3Var.f7677n;
        int i2 = eh3Var.f7679p;
        C0850ww c0850ww = this.f9426c;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM6409a);
                String strM5004m = id0Var.m5004m();
                if (strM5004m != null) {
                    jLongValue = ((Number) c0850ww.mo240b()).longValue();
                    try {
                        eh3Var.f7675l = strM5004m;
                        eh3Var.f7676m = jLongValue;
                        eh3Var.f7679p = 1;
                        if (m3516k(eh3Var) != obj) {
                            str = strM5004m;
                        }
                    } catch (kd0 e6) {
                        e5 = e6;
                        str = strM5004m;
                        nq7Var = new nq7(e5.f17620i);
                    } catch (IOException unused) {
                        str = strM5004m;
                        nq7Var = new nq7(qk5.f28926i);
                    } catch (m48 e7) {
                        e4 = e7;
                        str = strM5004m;
                        message = e4.getMessage();
                        if (message == null) {
                            message = "Unknown serialization error";
                        }
                        nq7Var = new nq7(new rk5(message));
                    } catch (m58 e8) {
                        e3 = e8;
                        str = strM5004m;
                        eh3Var.f7675l = str;
                        eh3Var.f7676m = jLongValue;
                        eh3Var.f7679p = 3;
                        objM6409a = AbstractC0405kw.m6409a(e3.f13224i, null, eh3Var);
                        if (objM6409a != obj) {
                            j = jLongValue;
                            nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                            jLongValue = j;
                            qo1 qo1Var = eh3Var.f27540j;
                            qo1Var.getClass();
                            b04.m782t(qo1Var);
                            if (z14.m12812k(id0Var.m5004m(), str)) {
                                if (nq7Var instanceof nq7) {
                                    nq7Var2 = (nq7) nq7Var;
                                } else {
                                    nq7Var2 = null;
                                }
                                if (nq7Var2 != null) {
                                    return (uk5) nq7Var2.f24238a;
                                }
                                return null;
                            }
                            return sk5.f32500i;
                        }
                    } catch (qa1 e9) {
                        e2 = e9;
                        str = strM5004m;
                        eh3Var.f7675l = str;
                        eh3Var.f7676m = jLongValue;
                        eh3Var.f7679p = 2;
                        objM6409a = AbstractC0405kw.m6409a(e2.f13224i, null, eh3Var);
                        if (objM6409a != obj) {
                            j = jLongValue;
                            nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                            jLongValue = j;
                            qo1 qo1Var2 = eh3Var.f27540j;
                            qo1Var2.getClass();
                            b04.m782t(qo1Var2);
                            if (z14.m12812k(id0Var.m5004m(), str)) {
                                if (nq7Var instanceof nq7) {
                                    nq7Var2 = (nq7) nq7Var;
                                } else {
                                    nq7Var2 = null;
                                }
                                if (nq7Var2 != null) {
                                    return (uk5) nq7Var2.f24238a;
                                }
                                return null;
                            }
                            return sk5.f32500i;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        str = strM5004m;
                        nq7Var = new nq7(new tk5(e));
                    }
                    return obj;
                }
                return sk5.f32500i;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    j = eh3Var.f7676m;
                    str = eh3Var.f7675l;
                    yy4.m12769w(objM6409a);
                    nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                    jLongValue = j;
                    qo1 qo1Var3 = eh3Var.f27540j;
                    qo1Var3.getClass();
                    b04.m782t(qo1Var3);
                    if (z14.m12812k(id0Var.m5004m(), str)) {
                        if (nq7Var instanceof nq7) {
                            nq7Var2 = (nq7) nq7Var;
                        } else {
                            nq7Var2 = null;
                        }
                        if (nq7Var2 != null) {
                            return (uk5) nq7Var2.f24238a;
                        }
                        return null;
                    }
                    return sk5.f32500i;
                }
                if (i2 != 3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = eh3Var.f7676m;
                str = eh3Var.f7675l;
                yy4.m12769w(objM6409a);
                nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                jLongValue = j;
                qo1 qo1Var4 = eh3Var.f27540j;
                qo1Var4.getClass();
                b04.m782t(qo1Var4);
                if (z14.m12812k(id0Var.m5004m(), str) && ((Number) c0850ww.mo240b()).longValue() == jLongValue) {
                    if (nq7Var instanceof nq7) {
                        nq7Var2 = (nq7) nq7Var;
                    } else {
                        nq7Var2 = null;
                    }
                    if (nq7Var2 != null) {
                        return (uk5) nq7Var2.f24238a;
                    }
                    return null;
                }
                return sk5.f32500i;
            }
            jLongValue = eh3Var.f7676m;
            str = eh3Var.f7675l;
            try {
                yy4.m12769w(objM6409a);
            } catch (kd0 e11) {
                e5 = e11;
                nq7Var = new nq7(e5.f17620i);
            } catch (IOException unused2) {
                nq7Var = new nq7(qk5.f28926i);
            } catch (m48 e12) {
                e4 = e12;
                message = e4.getMessage();
                if (message == null) {
                    message = "Unknown serialization error";
                }
                nq7Var = new nq7(new rk5(message));
            } catch (m58 e13) {
                e3 = e13;
                eh3Var.f7675l = str;
                eh3Var.f7676m = jLongValue;
                eh3Var.f7679p = 3;
                objM6409a = AbstractC0405kw.m6409a(e3.f13224i, null, eh3Var);
                if (objM6409a != obj) {
                    j = jLongValue;
                    nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                    jLongValue = j;
                }
                return obj;
            } catch (qa1 e14) {
                e2 = e14;
                eh3Var.f7675l = str;
                eh3Var.f7676m = jLongValue;
                eh3Var.f7679p = 2;
                objM6409a = AbstractC0405kw.m6409a(e2.f13224i, null, eh3Var);
                if (objM6409a != obj) {
                    j = jLongValue;
                    nq7Var = new nq7((InterfaceC0518ny) objM6409a);
                    jLongValue = j;
                }
                return obj;
            } catch (Exception e15) {
                e = e15;
                nq7Var = new nq7(new tk5(e));
            }
            nq7Var = new pq7(dc9.f5870a);
            qo1 qo1Var5 = eh3Var.f27540j;
            qo1Var5.getClass();
            b04.m782t(qo1Var5);
            if (z14.m12812k(id0Var.m5004m(), str)) {
                if (nq7Var instanceof nq7) {
                    nq7Var2 = (nq7) nq7Var;
                } else {
                    nq7Var2 = null;
                }
                if (nq7Var2 != null) {
                    return (uk5) nq7Var2.f24238a;
                }
                return null;
            }
            return sk5.f32500i;
        } catch (CancellationException e16) {
            throw e16;
        }
    }

    /* JADX INFO: renamed from: n */
    public final lg3 m3518n() {
        lg3 lg3VarM3508c = m3508c();
        if (!z14.m12812k(this.f9437n, lg3VarM3508c)) {
            this.f9438o++;
            this.f9439p++;
            this.f9440q = 0L;
            this.f9441r = 0L;
            this.f9435l.m7180l(null);
            this.f9437n = lg3VarM3508c;
        }
        return lg3VarM3508c;
    }
}
