package p000;

import android.database.SQLException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ju6 implements h79, ge7 {

    /* JADX INFO: renamed from: a */
    public final C0431ll f16793a;

    /* JADX INFO: renamed from: b */
    public final yk1 f16794b;

    /* JADX INFO: renamed from: c */
    public final boolean f16795c;

    /* JADX INFO: renamed from: d */
    public final g00 f16796d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f16797e;

    public ju6(C0431ll c0431ll, yk1 yk1Var, boolean z) {
        c0431ll.getClass();
        this.f16793a = c0431ll;
        this.f16794b = yk1Var;
        this.f16795c = z;
        this.f16796d = new g00();
    }

    @Override // p000.h79
    /* JADX INFO: renamed from: a */
    public final Object mo3214a(g79 g79Var, m83 m83Var, zo8 zo8Var) {
        if (this.f16797e) {
            rq4.m9407y(21, "Connection is recycled");
            throw null;
        }
        qo1 qo1Var = zo8Var.f27540j;
        qo1Var.getClass();
        ik1 ik1Var = (ik1) qo1Var.mo89O(this.f16793a);
        if (ik1Var != null && ik1Var.f14700j == this) {
            return m5885g(g79Var, m83Var, zo8Var);
        }
        rq4.m9407y(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // p000.h79
    /* JADX INFO: renamed from: b */
    public final Boolean mo3215b(nn1 nn1Var) {
        if (this.f16797e) {
            rq4.m9407y(21, "Connection is recycled");
            throw null;
        }
        qo1 qo1Var = ((pn1) nn1Var).f27540j;
        qo1Var.getClass();
        ik1 ik1Var = (ik1) qo1Var.mo89O(this.f16793a);
        if (ik1Var != null && ik1Var.f14700j == this) {
            return Boolean.valueOf(!this.f16796d.isEmpty() || this.f16794b.f41979i.mo2193M());
        }
        rq4.m9407y(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.cu6
    /* JADX INFO: renamed from: c */
    public final Object mo716c(String str, y73 y73Var, pn1 pn1Var) {
        iu6 iu6Var;
        yk1 yk1Var;
        if (pn1Var instanceof iu6) {
            iu6Var = (iu6) pn1Var;
            int i = iu6Var.f15234q;
            if ((i & Integer.MIN_VALUE) != 0) {
                iu6Var.f15234q = i - Integer.MIN_VALUE;
            } else {
                iu6Var = new iu6(this, pn1Var);
            }
        } else {
            iu6Var = new iu6(this, pn1Var);
        }
        Object obj = iu6Var.f15232o;
        ap1 ap1Var = ap1.f1423i;
        int i2 = iu6Var.f15234q;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (this.f16797e) {
                rq4.m9407y(21, "Connection is recycled");
                throw null;
            }
            qo1 qo1Var = iu6Var.f27540j;
            qo1Var.getClass();
            ik1 ik1Var = (ik1) qo1Var.mo89O(this.f16793a);
            if (ik1Var == null || ik1Var.f14700j != this) {
                rq4.m9407y(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            yk1Var = this.f16794b;
            iu6Var.f15229l = str;
            iu6Var.f15230m = y73Var;
            iu6Var.f15231n = yk1Var;
            iu6Var.f15234q = 1;
            if (yk1Var.f41980j.mo11012f(iu6Var) == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yk1 yk1Var2 = iu6Var.f15231n;
            y73Var = iu6Var.f15230m;
            String str2 = iu6Var.f15229l;
            yy4.m12769w(obj);
            yk1Var = yk1Var2;
            str = str2;
        }
        try {
            du6 du6Var = new du6(this, this.f16794b.mo2194W(str));
            try {
                Object objMo37c = y73Var.mo37c(du6Var);
                kf2.m6232l(du6Var, null);
                yk1Var.mo11013g(null);
                return objMo37c;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kf2.m6232l(du6Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            yk1Var.mo11013g(null);
            throw th3;
        }
    }

    @Override // p000.ge7
    /* JADX INFO: renamed from: d */
    public final ku7 mo717d() {
        return this.f16794b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: e */
    public final Object m5883e(g79 g79Var, pn1 pn1Var) {
        fu6 fu6Var;
        yk1 yk1Var;
        g00 g00Var = this.f16796d;
        if (pn1Var instanceof fu6) {
            fu6Var = (fu6) pn1Var;
            int i = fu6Var.f10033p;
            if ((i & Integer.MIN_VALUE) != 0) {
                fu6Var.f10033p = i - Integer.MIN_VALUE;
            } else {
                fu6Var = new fu6(this, pn1Var);
            }
        } else {
            fu6Var = new fu6(this, pn1Var);
        }
        Object obj = fu6Var.f10031n;
        int i2 = fu6Var.f10033p;
        yk1 yk1Var2 = this.f16794b;
        if (i2 == 0) {
            yy4.m12769w(obj);
            fu6Var.f10029l = g79Var;
            fu6Var.f10030m = yk1Var2;
            fu6Var.f10033p = 1;
            Object objMo11012f = yk1Var2.f41980j.mo11012f(fu6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            yk1Var = yk1Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yk1 yk1Var3 = fu6Var.f10030m;
            g79 g79Var2 = fu6Var.f10029l;
            yy4.m12769w(obj);
            yk1Var = yk1Var3;
            g79Var = g79Var2;
        }
        try {
            int i3 = g00Var.f10289k;
            if (g00Var.isEmpty()) {
                int iOrdinal = g79Var.ordinal();
                if (iOrdinal == 0) {
                    cr4.m2073i(yk1Var2, "BEGIN DEFERRED TRANSACTION");
                } else if (iOrdinal == 1) {
                    cr4.m2073i(yk1Var2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (iOrdinal != 2) {
                        throw new sf1();
                    }
                    cr4.m2073i(yk1Var2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                cr4.m2073i(yk1Var2, "SAVEPOINT '" + i3 + '\'');
            }
            g00Var.addLast(new eu6(i3));
            dc9 dc9Var = dc9.f5870a;
            yk1Var.mo11013g(null);
            return dc9Var;
        } catch (Throwable th) {
            yk1Var.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: f */
    public final Object m5884f(boolean z, pn1 pn1Var) {
        gu6 gu6Var;
        yk1 yk1Var;
        g00 g00Var = this.f16796d;
        if (pn1Var instanceof gu6) {
            gu6Var = (gu6) pn1Var;
            int i = gu6Var.f11825p;
            if ((i & Integer.MIN_VALUE) != 0) {
                gu6Var.f11825p = i - Integer.MIN_VALUE;
            } else {
                gu6Var = new gu6(this, pn1Var);
            }
        } else {
            gu6Var = new gu6(this, pn1Var);
        }
        Object obj = gu6Var.f11823n;
        int i2 = gu6Var.f11825p;
        yk1 yk1Var2 = this.f16794b;
        if (i2 == 0) {
            yy4.m12769w(obj);
            gu6Var.f11822m = yk1Var2;
            gu6Var.f11821l = z;
            gu6Var.f11825p = 1;
            Object objMo11012f = yk1Var2.f41980j.mo11012f(gu6Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            yk1Var = yk1Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = gu6Var.f11821l;
            yk1Var = gu6Var.f11822m;
            yy4.m12769w(obj);
        }
        try {
            if (g00Var.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            eu6 eu6Var = (eu6) xb1.m12024D0(g00Var);
            if (z) {
                eu6Var.getClass();
                if (g00Var.isEmpty()) {
                    cr4.m2073i(yk1Var2, "END TRANSACTION");
                } else {
                    cr4.m2073i(yk1Var2, "RELEASE SAVEPOINT '" + eu6Var.f8414a + '\'');
                }
            } else if (g00Var.isEmpty()) {
                cr4.m2073i(yk1Var2, "ROLLBACK TRANSACTION");
            } else {
                cr4.m2073i(yk1Var2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + eu6Var.f8414a + '\'');
            }
            dc9 dc9Var = dc9.f5870a;
            yk1Var.mo11013g(null);
            return dc9Var;
        } catch (Throwable th) {
            yk1Var.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX INFO: renamed from: g */
    public final Object m5885g(g79 g79Var, m83 m83Var, pn1 pn1Var) throws Throwable {
        hu6 hu6Var;
        SQLException e;
        Throwable th;
        if (pn1Var instanceof hu6) {
            hu6Var = (hu6) pn1Var;
            int i = hu6Var.f13354q;
            if ((i & Integer.MIN_VALUE) != 0) {
                hu6Var.f13354q = i - Integer.MIN_VALUE;
            } else {
                hu6Var = new hu6(this, pn1Var);
            }
        } else {
            hu6Var = new hu6(this, pn1Var);
        }
        Object objMo5o = hu6Var.f13352o;
        int i2 = hu6Var.f13354q;
        boolean z = true;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo5o);
                if (g79Var == null) {
                    g79Var = g79.f10685i;
                }
                hu6Var.f13349l = m83Var;
                hu6Var.f13354q = 1;
                if (m5883e(g79Var, hu6Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 == 1) {
                m83Var = (m83) hu6Var.f13349l;
                yy4.m12769w(objMo5o);
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        Object obj = hu6Var.f13349l;
                        yy4.m12769w(objMo5o);
                        return obj;
                    }
                    if (i2 != 5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = hu6Var.f13350m;
                    th = (Throwable) hu6Var.f13349l;
                    try {
                        yy4.m12769w(objMo5o);
                        throw th;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th != null) {
                            throw e;
                        }
                        kf2.m6228h(th, e);
                        throw th;
                    }
                }
                z = hu6Var.f13351n;
                yy4.m12769w(objMo5o);
            }
            hu6Var.f13349l = objMo5o;
            hu6Var.f13354q = 3;
            this = m5884f(z, hu6Var);
            if (this != ap1Var) {
                return objMo5o;
            }
            return ap1Var;
            az5 az5Var = new az5(this, (byte) 1);
            hu6Var.f13349l = null;
            hu6Var.f13351n = true;
            hu6Var.f13354q = 2;
            objMo5o = m83Var.mo5o(az5Var, hu6Var);
            if (objMo5o != ap1Var) {
                hu6Var.f13349l = objMo5o;
                hu6Var.f13354q = 3;
                this = m5884f(z, hu6Var);
                if (this != ap1Var) {
                    return objMo5o;
                }
            }
            return ap1Var;
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                try {
                    hu6Var.f13349l = th;
                    hu6Var.f13350m = th3;
                    hu6Var.f13354q = 5;
                    if (this.m5884f(false, hu6Var) != ap1Var) {
                        throw th3;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th = th3;
                    if (th != null) {
                        throw e;
                    }
                    kf2.m6228h(th, e);
                    throw th;
                }
            }
        }
    }
}
