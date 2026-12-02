package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qx7 {

    /* JADX INFO: renamed from: a */
    public final rd7 f29530a;

    /* JADX INFO: renamed from: b */
    public final String f29531b;

    /* JADX INFO: renamed from: c */
    public final boolean f29532c;

    /* JADX INFO: renamed from: d */
    public final q99 f29533d;

    /* JADX INFO: renamed from: e */
    public final dc1 f29534e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f29535f;

    /* JADX INFO: renamed from: g */
    public volatile ThreadLocal f29536g;

    public qx7(rd7 rd7Var, String str, q99 q99Var, dc1 dc1Var, int i) {
        boolean z = (i & 4) == 0;
        q99Var = (i & 8) != 0 ? null : q99Var;
        rd7Var.getClass();
        this.f29530a = rd7Var;
        this.f29531b = str;
        this.f29532c = z;
        this.f29533d = q99Var;
        this.f29534e = dc1Var;
        this.f29535f = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m9024a(g00 g00Var) {
        g00Var.m3885o();
        if (g00Var.isEmpty()) {
            m9026c().remove();
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m9025b(p91 p91Var) {
        yj4 yj4Var = yj4.f41963i;
        try {
            return m9028e(p91Var, null, null);
        } catch (am5 unused) {
            iv0 iv0Var = (iv0) this.f29534e.f5823i;
            String str = "* No instance found for type '" + q64.m8660a(p91Var) + "' on scope '" + this + '\'';
            iv0Var.getClass();
            iv0Var.m5302n1(yj4Var, str);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final ThreadLocal m9026c() {
        ThreadLocal threadLocal;
        ThreadLocal threadLocal2 = this.f29536g;
        if (threadLocal2 != null) {
            return threadLocal2;
        }
        synchronized (this) {
            threadLocal = this.f29536g;
            if (threadLocal == null) {
                threadLocal = new ThreadLocal();
                this.f29536g = threadLocal;
            }
        }
        return threadLocal;
    }

    /* JADX INFO: renamed from: d */
    public final g00 m9027d(by5 by5Var) {
        by5Var.getClass();
        g00 g00Var = (g00) m9026c().get();
        if (g00Var == null) {
            g00Var = new g00();
            m9026c().set(g00Var);
        }
        g00Var.addFirst(by5Var);
        return g00Var;
    }

    /* JADX INFO: renamed from: e */
    public final Object m9028e(p91 p91Var, by5 by5Var, cl8 cl8Var) {
        String str;
        dc1 dc1Var = this.f29534e;
        yj4 yj4Var = (yj4) ((iv0) dc1Var.f5823i).f15247i;
        yj4 yj4Var2 = yj4.f41963i;
        if (yj4Var.compareTo(yj4Var2) > 0) {
            return m9030g(p91Var, by5Var, cl8Var);
        }
        if (cl8Var != null) {
            str = " with qualifier '" + cl8Var + '\'';
        } else {
            str = "";
        }
        String strM10172o = this.f29532c ? "" : tc5.m10172o(new StringBuilder(" - scope:'"), this.f29531b, '\'');
        ((iv0) dc1Var.f5823i).mo4613Z0(yj4Var2, "|- '" + q64.m8660a(p91Var) + '\'' + str + strM10172o + "...");
        long jM10982b = vb5.m10982b();
        Object objM9030g = m9030g(p91Var, by5Var, cl8Var);
        long jM12773a = yy8.m12773a(jM10982b);
        iv0 iv0Var = (iv0) dc1Var.f5823i;
        StringBuilder sb = new StringBuilder("|- '");
        sb.append(q64.m8660a(p91Var));
        sb.append("' in ");
        C0769up c0769up = re2.f30351j;
        sb.append(re2.m9264j(jM12773a, ve2.MICROSECONDS) / 1000.0d);
        sb.append(" ms");
        iv0Var.mo4613Z0(yj4Var2, sb.toString());
        return objM9030g;
    }

    /* JADX WARN: Code duplicated, block: B:95:0x01ad A[PHI: r1
  0x01ad: PHI (r1v4 java.lang.Object) = (r1v3 java.lang.Object), (r1v12 java.lang.Object), (r1v17 java.lang.Object) binds: [B:8:0x0026, B:21:0x0052, B:90:0x0192] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: f */
    public final Object m9029f(dc1 dc1Var) throws am5 {
        String str;
        String str2;
        String str3;
        zz3 zz3VarM7900R;
        Object objMo10132b;
        ThreadLocal threadLocal;
        g00 g00Var;
        by5 by5Var;
        q99 q99Var;
        ThreadLocal threadLocal2;
        g00 g00Var2;
        by5 by5Var2;
        d65 d65Var = (d65) this.f29534e.f5824j;
        d65Var.getClass();
        by5 by5Var3 = (by5) dc1Var.f5827m;
        Object obj = null;
        Object objMo1372b = (by5Var3 == null || by5Var3.f3444a.isEmpty()) ? null : ((by5) dc1Var.f5827m).mo1372b((p91) dc1Var.f5825k);
        if (objMo1372b != null) {
            obj = objMo1372b;
        } else {
            objMo1372b = (((cl8) dc1Var.f5826l) != null || (threadLocal2 = this.f29536g) == null || (g00Var2 = (g00) threadLocal2.get()) == null || g00Var2.isEmpty() || (by5Var2 = (by5) g00Var2.m3878h()) == null) ? null : by5Var2.mo1372b((p91) dc1Var.f5825k);
            if (objMo1372b == null) {
                dc1 dc1Var2 = (dc1) d65Var.f5580j;
                oa1 oa1Var = (oa1) dc1Var2.f5826l;
                p91 p91Var = (p91) dc1Var.f5825k;
                cl8 cl8Var = (cl8) dc1Var.f5826l;
                zz3 zz3VarM7900R2 = oa1Var.m7900R(p91Var, cl8Var, this.f29530a);
                if (zz3VarM7900R2 == null) {
                    zz3VarM7900R2 = (this.f29532c || (q99Var = this.f29533d) == null) ? null : ((oa1) dc1Var2.f5826l).m7900R((p91) dc1Var.f5825k, cl8Var, q99Var);
                }
                objMo1372b = zz3VarM7900R2 != null ? zz3VarM7900R2.mo10132b(dc1Var) : null;
                if (objMo1372b == null) {
                    if (!this.f29532c && ((cl8) dc1Var.f5826l) == null) {
                        ((p91) dc1Var.f5825k).m8339e(null);
                    }
                    ArrayList arrayList = this.f29535f;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    g00 g00Var3 = new g00(new z05(arrayList));
                    while (!g00Var3.isEmpty()) {
                        qx7 qx7Var = (qx7) g00Var3.removeLast();
                        if (linkedHashSet.add(qx7Var)) {
                            Iterator it = qx7Var.f29535f.iterator();
                            it.getClass();
                            while (it.hasNext()) {
                                Object next = it.next();
                                next.getClass();
                                qx7 qx7Var2 = (qx7) next;
                                if (!linkedHashSet.contains(qx7Var2)) {
                                    g00Var3.addLast(qx7Var2);
                                }
                            }
                        }
                    }
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it2 = linkedHashSet.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                objMo1372b = null;
                                break;
                            }
                            qx7 qx7Var3 = (qx7) it2.next();
                            dc1 dc1Var3 = (dc1) d65Var.f5580j;
                            q99 q99Var2 = qx7Var3.f29533d;
                            if (q99Var2 == null || (zz3VarM7900R = ((oa1) dc1Var3.f5826l).m7900R((p91) dc1Var.f5825k, (cl8) dc1Var.f5826l, q99Var2)) == null) {
                                zz3VarM7900R = ((oa1) dc1Var3.f5826l).m7900R((p91) dc1Var.f5825k, (cl8) dc1Var.f5826l, qx7Var3.f29530a);
                            }
                            zz3 zz3Var = zz3VarM7900R;
                            if (zz3Var == null) {
                                objMo10132b = (((cl8) dc1Var.f5826l) != null || (threadLocal = qx7Var3.f29536g) == null || (g00Var = (g00) threadLocal.get()) == null || g00Var.isEmpty() || (by5Var = (by5) g00Var.m3878h()) == null) ? null : by5Var.mo1372b((p91) dc1Var.f5825k);
                                if (objMo10132b != null) {
                                }
                            } else {
                                if (qx7Var3.f29532c && !(zz3Var instanceof ta8)) {
                                    objMo1372b = zz3Var.mo10132b(dc1Var);
                                    break;
                                }
                                iv0 iv0Var = (iv0) dc1Var.f5823i;
                                p91 p91Var2 = (p91) dc1Var.f5825k;
                                cl8 cl8Var2 = (cl8) dc1Var.f5826l;
                                by5 by5Var4 = (by5) dc1Var.f5827m;
                                dc1 dc1Var4 = new dc1(iv0Var, qx7Var3, p91Var2, cl8Var2, by5Var4);
                                g00 g00VarM9027d = by5Var4 != null ? qx7Var3.m9027d(by5Var4) : null;
                                objMo10132b = zz3Var.mo10132b(dc1Var4);
                                if (g00VarM9027d != null) {
                                    qx7Var3.m9024a(g00VarM9027d);
                                }
                            }
                            objMo1372b = objMo10132b;
                            break;
                        }
                    }
                    objMo1372b = null;
                    break;
                }
                if (objMo1372b == null) {
                    Iterator it3 = ((ArrayList) d65Var.f5581k).iterator();
                    if (it3.hasNext()) {
                        it3.next().getClass();
                        px7.m8567c();
                        return null;
                    }
                } else {
                    obj = objMo1372b;
                }
            } else {
                obj = objMo1372b;
            }
        }
        if (obj != null) {
            return obj;
        }
        cl8 cl8Var3 = (cl8) dc1Var.f5826l;
        String string = "";
        if (cl8Var3 != null) {
            str = " and qualifier '" + cl8Var3 + '\'';
        } else {
            str = "";
        }
        if (((qx7) dc1Var.f5824j) != this) {
            str2 = "scope '" + this + "' (resolution context scope: '" + ((qx7) dc1Var.f5824j) + "')";
        } else {
            str2 = "scope '" + this + '\'';
        }
        ArrayList arrayList2 = this.f29535f;
        ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            arrayList3.add(((qx7) obj2).f29531b);
        }
        if (!arrayList3.isEmpty()) {
            StringBuilder sb = new StringBuilder(" Searched scopes: ['");
            sb.append(this.f29531b);
            sb.append("'] -> ");
            ArrayList arrayList4 = new ArrayList(yb1.m12566V(arrayList3, 10));
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj3 = arrayList3.get(i);
                i++;
                arrayList4.add("['" + ((String) obj3) + "']");
            }
            sb.append(arrayList4);
            string = sb.toString();
        }
        String strM8660a = q64.m8660a((p91) dc1Var.f5825k);
        if (nl8.m7633F0('.', strM8660a, strM8660a).equals("SavedStateHandle")) {
            str3 = " SavedStateHandle is provided by the ViewModel's CreationExtras during creation, not by a module definition — resolve the ViewModel via koinViewModel()/koinNavViewModel() with a proper owner and inject SavedStateHandle in its constructor (do not resolve it lazily or outside construction).";
        } else {
            str3 = " Check or add definition for type '" + strM8660a + '\'' + str + " in scope '" + this.f29530a + "'.";
        }
        throw new am5("No definition found for type '" + strM8660a + '\'' + str + " on " + str2 + '.' + string + '.' + str3);
    }

    /* JADX INFO: renamed from: g */
    public final Object m9030g(p91 p91Var, by5 by5Var, cl8 cl8Var) {
        dc1 dc1Var = this.f29534e;
        dc1 dc1Var2 = new dc1((iv0) dc1Var.f5823i, this, p91Var, cl8Var, by5Var);
        if (by5Var == null) {
            return m9029f(dc1Var2);
        }
        iv0 iv0Var = (iv0) dc1Var.f5823i;
        yj4 yj4Var = (yj4) iv0Var.f15247i;
        yj4 yj4Var2 = yj4.f41963i;
        if (yj4Var.compareTo(yj4Var2) <= 0) {
            iv0Var.mo4613Z0(yj4Var2, "| >> parameters " + by5Var);
        }
        g00 g00VarM9027d = m9027d(by5Var);
        try {
            return m9029f(dc1Var2);
        } finally {
            iv0 iv0Var2 = (iv0) dc1Var.f5823i;
            iv0Var2.getClass();
            iv0Var2.m5302n1(yj4Var2, "| << parameters");
            m9024a(g00VarM9027d);
        }
    }

    public final String toString() {
        return ov6.m8187o(new StringBuilder("['"), this.f29531b, "']");
    }
}
