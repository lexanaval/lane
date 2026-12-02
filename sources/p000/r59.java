package p000;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r59 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f30035m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f30036n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ wo6 f30037o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f30038p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f30039q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f30040r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ id0 f30041s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ long f30042t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f30043u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f30044v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r59(String str, wo6 wo6Var, ef5 ef5Var, ef5 ef5Var2, String str2, id0 id0Var, long j, ef5 ef5Var3, ef5 ef5Var4, nn1 nn1Var) {
        super(2, nn1Var);
        this.f30036n = str;
        this.f30037o = wo6Var;
        this.f30038p = ef5Var;
        this.f30039q = ef5Var2;
        this.f30040r = str2;
        this.f30041s = id0Var;
        this.f30042t = j;
        this.f30043u = ef5Var3;
        this.f30044v = ef5Var4;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((r59) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new r59(this.f30036n, this.f30037o, this.f30038p, this.f30039q, this.f30040r, this.f30041s, this.f30042t, this.f30043u, this.f30044v, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2 A[LOOP:0: B:28:0x009c->B:30:0x00a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        qq7 nq7Var;
        int iM9521t;
        LinkedHashMap linkedHashMap;
        boolean z = this.f30035m;
        long j = this.f30042t;
        id0 id0Var = this.f30041s;
        String str = this.f30040r;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f30038p;
        ef5 ef5Var2 = this.f30039q;
        if (!z) {
            yy4.m12769w(obj);
            ef5Var.setValue(Boolean.TRUE);
            ef5Var2.setValue(null);
            String str2 = this.f30036n;
            if (nl8.m7654p0(str2)) {
                ef5Var2.setValue(jd4.m5641b(mc4.f21516Uc, new Object[0]));
                ef5Var.setValue(Boolean.FALSE);
                return dc9Var;
            }
            if (du4.m2548h(str, id0Var, j)) {
                this.f30035m = true;
                obj = this.f30037o.m11651g(str2, this);
                ap1 ap1Var = ap1.f1423i;
                if (obj == ap1Var) {
                    return ap1Var;
                }
            } else {
                nq7Var = new nq7(sk5.f32500i);
            }
            if (!du4.m2548h(str, id0Var, j)) {
                ef5Var2.setValue(jd4.m5641b(mc4.f21960xc, new Object[0]));
            } else if (nq7Var instanceof pq7) {
                Object obj2 = ((pq7) nq7Var).f27693a;
                this.f30043u.setValue((List) obj2);
                Iterable<gr6> iterable = (Iterable) obj2;
                iM9521t = s05.m9521t(yb1.m12566V(iterable, 10));
                if (iM9521t < 16) {
                    iM9521t = 16;
                }
                linkedHashMap = new LinkedHashMap(iM9521t);
                for (gr6 gr6Var : iterable) {
                    linkedHashMap.put(gr6Var.f11689a, Boolean.valueOf(gr6Var.f11691c));
                }
                this.f30044v.setValue(linkedHashMap);
            } else if (nq7Var instanceof nq7) {
                ef5Var2.setValue(du4.m2535F((uk5) ((nq7) nq7Var).f24238a, jd4.m5641b(mc4.f21935w2, new Object[0])));
            }
            ef5Var.setValue(Boolean.FALSE);
            return dc9Var;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        nq7Var = (qq7) obj;
        if (!du4.m2548h(str, id0Var, j)) {
            ef5Var2.setValue(jd4.m5641b(mc4.f21960xc, new Object[0]));
        } else if (nq7Var instanceof pq7) {
            Object obj3 = ((pq7) nq7Var).f27693a;
            this.f30043u.setValue((List) obj3);
            Iterable<gr6> iterable2 = (Iterable) obj3;
            iM9521t = s05.m9521t(yb1.m12566V(iterable2, 10));
            if (iM9521t < 16) {
                iM9521t = 16;
            }
            linkedHashMap = new LinkedHashMap(iM9521t);
            while (r12.hasNext()) {
                linkedHashMap.put(gr6Var.f11689a, Boolean.valueOf(gr6Var.f11691c));
            }
            this.f30044v.setValue(linkedHashMap);
        } else if (nq7Var instanceof nq7) {
            ef5Var2.setValue(du4.m2535F((uk5) ((nq7) nq7Var).f24238a, jd4.m5641b(mc4.f21935w2, new Object[0])));
        }
        ef5Var.setValue(Boolean.FALSE);
        return dc9Var;
    }
}
