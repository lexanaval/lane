package p000;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ck0 {

    /* JADX INFO: renamed from: a */
    public final zo1 f4518a;

    /* JADX INFO: renamed from: b */
    public final se7 f4519b;

    /* JADX INFO: renamed from: c */
    public final q84 f4520c;

    /* JADX INFO: renamed from: d */
    public final sn0 f4521d;

    /* JADX INFO: renamed from: e */
    public final d54 f4522e;

    /* JADX INFO: renamed from: f */
    public final d54 f4523f;

    /* JADX INFO: renamed from: g */
    public t07 f4524g;

    /* JADX INFO: renamed from: h */
    public final mg8 f4525h;

    /* JADX INFO: renamed from: i */
    public final se7 f4526i;

    /* JADX INFO: renamed from: j */
    public boolean f4527j;

    /* JADX INFO: renamed from: k */
    public long f4528k;

    /* JADX INFO: renamed from: l */
    public long f4529l;

    /* JADX INFO: renamed from: m */
    public long f4530m;

    /* JADX INFO: renamed from: n */
    public xf8 f4531n;

    /* JADX INFO: renamed from: o */
    public xf8 f4532o;

    /* JADX INFO: renamed from: p */
    public xf8 f4533p;

    /* JADX INFO: renamed from: q */
    public boolean f4534q;

    /* JADX INFO: renamed from: r */
    public final g00 f4535r;

    /* JADX INFO: renamed from: s */
    public final LinkedHashSet f4536s;

    /* JADX INFO: renamed from: t */
    public final LinkedHashSet f4537t;

    /* JADX INFO: renamed from: u */
    public final LinkedHashSet f4538u;

    /* JADX INFO: renamed from: v */
    public final LinkedHashSet f4539v;

    public ck0(zo1 zo1Var, se7 se7Var, q84 q84Var, sn0 sn0Var, d54 d54Var, d54 d54Var2) {
        this.f4518a = zo1Var;
        this.f4519b = se7Var;
        this.f4520c = q84Var;
        this.f4521d = sn0Var;
        this.f4522e = d54Var;
        this.f4523f = d54Var2;
        this.f4524g = (t07) se7Var.f32186i.getValue();
        mg8 mg8VarM51e = a25.m51e(new nk0(this.f4524g, 0L, null, 126));
        this.f4525h = mg8VarM51e;
        this.f4526i = ni0.m7572t(mg8VarM51e);
        this.f4535r = new g00();
        this.f4536s = new LinkedHashSet();
        this.f4537t = new LinkedHashSet();
        this.f4538u = new LinkedHashSet();
        this.f4539v = new LinkedHashSet();
        e65.m2776G(zo1Var, null, cp1.f4897l, new C0045b4(this, null, (byte) 6), 1);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m1773e(oj0 oj0Var, String str) {
        String str2 = oj0Var.f25515a;
        yp0 yp0Var = oj0Var.f25517c;
        if (nl8.m7654p0(str2) || oj0Var.f25516b <= 0) {
            return false;
        }
        vp0 vp0Var = yp0Var.f42175a;
        oo0 oo0Var = yp0Var.f42176b;
        return !nl8.m7654p0(vp0Var.f37393a) && z14.m12812k(vp0Var.f37399g, str) && z14.m12812k(vp0Var.f37404l, "owned") && z14.m12812k(vp0Var.f37394b, oo0Var.f25973a) && z14.m12812k(vp0Var.f37402j, oo0Var.f25982j);
    }

    /* JADX INFO: renamed from: a */
    public final void m1774a() {
        t07 t07Var = this.f4524g;
        if (t07Var != null && this.f4527j && z14.m12812k(this.f4519b.f32186i.getValue(), t07Var)) {
            xf8 xf8Var = this.f4533p;
            if (xf8Var == null || !xf8Var.mo892g()) {
                xf8 xf8VarM2776G = e65.m2776G(this.f4518a, null, cp1.f4895j, new C0572pe(this, t07Var, this.f4528k, (nn1) null), 1);
                xf8VarM2776G.start();
                this.f4533p = xf8VarM2776G;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1775b(long j) {
        return z14.m12812k(this.f4519b.f32186i.getValue(), this.f4524g) && ((nk0) this.f4525h.getValue()).f23963b == j;
    }

    /* JADX INFO: renamed from: c */
    public final void m1776c() {
        this.f4528k++;
        this.f4530m++;
        xf8 xf8Var = this.f4531n;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        xf8 xf8Var2 = this.f4532o;
        if (xf8Var2 != null) {
            xf8Var2.mo895i(null);
        }
        xf8 xf8Var3 = this.f4533p;
        if (xf8Var3 != null) {
            xf8Var3.mo895i(null);
        }
        this.f4531n = null;
        this.f4532o = null;
        this.f4533p = null;
        this.f4534q = false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1777d(long j, t07 t07Var) {
        return this.f4527j && this.f4528k == j && z14.m12812k(this.f4524g, t07Var) && z14.m12812k(this.f4519b.f32186i.getValue(), t07Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m1778f(oj0 oj0Var) {
        t07 t07Var = this.f4524g;
        if (t07Var == null) {
            return;
        }
        long j = this.f4528k;
        long j2 = this.f4530m + 1;
        this.f4530m = j2;
        mg8 mg8Var = this.f4525h;
        long j3 = ((nk0) mg8Var.getValue()).f23963b;
        xf8 xf8Var = this.f4532o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        mg8Var.m7181m(null, nk0.m7593a((nk0) mg8Var.getValue(), 0L, null, null, true, null, false, 15));
        xf8 xf8VarM2776G = e65.m2776G(this.f4518a, null, cp1.f4895j, new zj0(this, t07Var, j, j2, j3, oj0Var, null), 1);
        xf8VarM2776G.start();
        this.f4532o = xf8VarM2776G;
    }

    /* JADX INFO: renamed from: g */
    public final void m1779g(oj0 oj0Var) {
        this.f4530m++;
        xf8 xf8Var = this.f4532o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f4532o = null;
        t07 t07Var = this.f4524g;
        long j = this.f4529l + 1;
        this.f4529l = j;
        nk0 nk0Var = new nk0(t07Var, j, oj0Var, 120);
        mg8 mg8Var = this.f4525h;
        mg8Var.getClass();
        mg8Var.m7181m(null, nk0Var);
        if (oj0Var == null || !this.f4527j) {
            return;
        }
        m1778f(oj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:19:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: h */
    public final java.lang.Object m1780h(p000.t07 r9, long r10, p000.pn1 r12) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ck0.m1780h(t07, long, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    public final void m1781i(ArrayList arrayList) {
        oj0 oj0Var;
        Object obj;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            oj0 oj0Var2 = (oj0) obj2;
            String str = oj0Var2.f25515a;
            yp0 yp0Var = oj0Var2.f25517c;
            if (!this.f4536s.contains(str)) {
                if (!this.f4537t.contains(yp0Var.f42175a.f37393a) && linkedHashSet.add(oj0Var2.f25515a) && linkedHashSet2.add(yp0Var.f42175a.f37393a)) {
                    arrayList2.add(obj2);
                }
            }
        }
        mg8 mg8Var = this.f4525h;
        oj0 oj0Var3 = ((nk0) mg8Var.getValue()).f23964c;
        if (oj0Var3 != null) {
            int size2 = arrayList2.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList2.get(i3);
                i3++;
                oj0 oj0Var4 = (oj0) obj;
                if (z14.m12812k(oj0Var4.f25515a, oj0Var3.f25515a) && z14.m12812k(oj0Var4.f25517c.f42175a.f37393a, oj0Var3.f25517c.f42175a.f37393a)) {
                    break;
                }
            }
            oj0Var = (oj0) obj;
        } else {
            oj0Var = null;
        }
        g00 g00Var = this.f4535r;
        g00Var.clear();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (!z14.m12812k((oj0) obj3, oj0Var)) {
                arrayList3.add(obj3);
            }
        }
        g00Var.addAll(arrayList3);
        if (oj0Var != null && oj0Var3 != null && z14.m12812k(oj0Var.f25517c.f42175a.f37402j, oj0Var3.f25517c.f42175a.f37402j)) {
            mg8Var.m7181m(null, nk0.m7593a((nk0) mg8Var.getValue(), 0L, oj0Var, null, false, null, false, 123));
            return;
        }
        if (oj0Var == null) {
            oj0Var = (oj0) g00Var.m3885o();
        }
        m1779g(oj0Var);
    }

    /* JADX INFO: renamed from: j */
    public final void m1782j() {
        t07 t07Var = (t07) this.f4519b.f32186i.getValue();
        if (t07Var != null && this.f4527j && t07Var.equals(this.f4524g)) {
            xf8 xf8Var = this.f4531n;
            if (xf8Var != null && xf8Var.mo892g()) {
                this.f4534q = true;
                return;
            }
            xf8 xf8VarM2776G = e65.m2776G(this.f4518a, null, cp1.f4895j, new C0631r((Object) this, (Object) t07Var, this.f4528k, (nn1) null, (byte) 1), 1);
            xf8VarM2776G.start();
            this.f4531n = xf8VarM2776G;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m1783k(y73 y73Var, pn1 pn1Var) {
        bk0 bk0Var;
        if (pn1Var instanceof bk0) {
            bk0Var = (bk0) pn1Var;
            int i = bk0Var.f2773n;
            if ((i & Integer.MIN_VALUE) != 0) {
                bk0Var.f2773n = i - Integer.MIN_VALUE;
            } else {
                bk0Var = new bk0(this, pn1Var);
            }
        } else {
            bk0Var = new bk0(this, pn1Var);
        }
        Object objMo37c = bk0Var.f2771l;
        int i2 = bk0Var.f2773n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo37c);
                bk0Var.f2773n = 1;
                objMo37c = y73Var.mo37c(bk0Var);
                Object obj = ap1.f1423i;
                if (objMo37c == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objMo37c);
            }
            return (qq7) objMo37c;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new nq7(new xo0(new tk5(e2)));
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1784l(boolean z) {
        if (this.f4527j == z) {
            return;
        }
        this.f4527j = z;
        mg8 mg8Var = this.f4525h;
        if (!z) {
            m1776c();
            mg8Var.m7181m(null, nk0.m7593a((nk0) mg8Var.getValue(), 0L, null, null, false, null, false, 111));
            return;
        }
        this.f4539v.clear();
        oj0 oj0Var = ((nk0) mg8Var.getValue()).f23964c;
        if (oj0Var != null) {
            nk0 nk0Var = (nk0) mg8Var.getValue();
            long j = this.f4529l + 1;
            this.f4529l = j;
            mg8Var.m7181m(null, nk0.m7593a(nk0Var, j, null, null, false, null, false, 125));
            if (((nk0) mg8Var.getValue()).f23965d == null && !((nk0) mg8Var.getValue()).f23968g) {
                m1778f(oj0Var);
            }
        }
        m1782j();
        m1774a();
    }
}
