package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ql1 implements qb8, ie4 {

    /* JADX INFO: renamed from: i */
    public long f28934i;

    /* JADX INFO: renamed from: j */
    public ArrayList f28935j;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.qb8
    /* JADX INFO: renamed from: a */
    public final Object mo7170a(nn1 nn1Var) throws Throwable {
        pl1 pl1Var;
        ck7 ck7Var;
        Throwable th;
        w82 u82Var;
        if (nn1Var instanceof pl1) {
            pl1Var = (pl1) nn1Var;
            int i = pl1Var.f27424o;
            if ((i & Integer.MIN_VALUE) != 0) {
                pl1Var.f27424o = i - Integer.MIN_VALUE;
            } else {
                pl1Var = new pl1(this, (pn1) nn1Var);
            }
        } else {
            pl1Var = new pl1(this, (pn1) nn1Var);
        }
        Object obj = pl1Var.f27422m;
        int i2 = pl1Var.f27424o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (nl1.m7606k(this.f28934i)) {
                ck7 ck7Var2 = new ck7();
                try {
                    pl1Var.f27421l = ck7Var2;
                    pl1Var.f27424o = 1;
                    t61 t61Var = new t61(1, iz1.m5335C(pl1Var));
                    t61Var.m10088v();
                    ck7Var2.f4584i = t61Var;
                    this.f28935j.add(t61Var);
                    Object objM10086t = t61Var.m10086t();
                    ap1 ap1Var = ap1.f1423i;
                    if (objM10086t == ap1Var) {
                        return ap1Var;
                    }
                    ck7Var = ck7Var2;
                    ArrayList arrayList = this.f28935j;
                    o99.m7875u(arrayList).remove(ck7Var.f4584i);
                } catch (Throwable th2) {
                    ck7Var = ck7Var2;
                    th = th2;
                    ArrayList arrayList2 = this.f28935j;
                    o99.m7875u(arrayList2).remove(ck7Var.f4584i);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck7Var = pl1Var.f27421l;
            try {
                yy4.m12769w(obj);
                ArrayList arrayList3 = this.f28935j;
                o99.m7875u(arrayList3).remove(ck7Var.f4584i);
            } catch (Throwable th3) {
                th = th3;
                ArrayList arrayList4 = this.f28935j;
                o99.m7875u(arrayList4).remove(ck7Var.f4584i);
                throw th;
            }
        }
        long j = this.f28934i;
        int iM7603h = nl1.m7603h(j);
        w82 u82Var2 = v82.f36747a;
        if (iM7603h != Integer.MAX_VALUE) {
            u82.m10658a(iM7603h);
            u82Var = new u82(iM7603h);
        } else {
            u82Var = u82Var2;
        }
        int iM7602g = nl1.m7602g(j);
        if (iM7602g != Integer.MAX_VALUE) {
            u82.m10658a(iM7602g);
            u82Var2 = new u82(iM7602g);
        }
        return new hb8(u82Var, u82Var2);
    }

    /* JADX INFO: renamed from: b */
    public final void m8745b(long j) {
        this.f28934i = j;
        if (nl1.m7606k(j)) {
            return;
        }
        ArrayList arrayList = this.f28935j;
        if (arrayList.isEmpty()) {
            return;
        }
        this.f28935j = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((nn1) obj).mo913k(dc9.f5870a);
        }
    }

    @Override // p000.ie4
    /* JADX INFO: renamed from: e */
    public final t15 mo5043e(u15 u15Var, o15 o15Var, long j) {
        m8745b(j);
        l36 l36VarMo30s = o15Var.mo30s(j);
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0077c0(l36VarMo30s, (byte) 5));
    }
}
