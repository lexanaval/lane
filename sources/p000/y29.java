package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y29 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f41234m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ c39 f41235n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f41236o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f41237p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f41238q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f41239r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f41240s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y29(c39 c39Var, String str, int i, long j, long j2, boolean z, nn1 nn1Var) {
        super(2, nn1Var);
        this.f41235n = c39Var;
        this.f41236o = str;
        this.f41237p = i;
        this.f41238q = j;
        this.f41239r = j2;
        this.f41240s = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((y29) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new y29(this.f41235n, this.f41236o, this.f41237p, this.f41238q, this.f41239r, this.f41240s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM839a;
        Long l;
        c39 c39Var = this.f41235n;
        LinkedHashMap linkedHashMap = c39Var.f3648R;
        LinkedHashMap linkedHashMap2 = c39Var.f3643M;
        boolean z = this.f41234m;
        int i = this.f41237p;
        String str = this.f41236o;
        if (!z) {
            yy4.m12769w(obj);
            t29 t29Var = c39Var.f3650b;
            this.f41234m = true;
            a29 a29Var = (a29) t29Var;
            xk7 xk7Var = b29.f1992a;
            objM839a = (nl8.m7654p0(str) || i <= 0 || (((long) i) - 1) * 5 > 2147483647L) ? b29.m839a() : a29Var.m79e(new u19(i, str, null, true), new bd1(a29Var, str, i, (nn1) null), this);
            ap1 ap1Var = ap1.f1423i;
            if (objM839a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
            objM839a = obj;
        }
        qq7 qq7Var = (qq7) objM839a;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM1545w = c39Var.m1545w(this.f41238q);
        dc9 dc9Var = dc9.f5870a;
        if (zM1545w && (l = (Long) c39Var.f3642L.get(str)) != null && l.longValue() == this.f41239r) {
            c39Var.f3640J.remove(str);
            l19 l19Var = (l19) ((d39) c39Var.f3658j.getValue()).f5457k.get(str);
            if (l19Var != null) {
                boolean z2 = qq7Var instanceof pq7;
                boolean z3 = this.f41240s;
                if (!z2) {
                    if (!(qq7Var instanceof nq7)) {
                        fr2.m3615n();
                        return null;
                    }
                    linkedHashMap2.put(str, Boolean.valueOf(z3));
                    c39Var.m1521C(str, l19.m6488a(l19Var, false, null, false, false, qp4.m8865x((uk5) ((nq7) qq7Var).f24238a, jd4.m5641b(mc4.f21206A2, new Object[0])), false, 35));
                    return dc9Var;
                }
                linkedHashMap2.remove(str);
                c39Var.f3641K.put(str, new Integer(i));
                kx5 kx5Var = (kx5) ((pq7) qq7Var).f27693a;
                List<pd4> list = kx5Var.f18780a;
                for (pd4 pd4Var : list) {
                    LinkedHashMap linkedHashMap3 = (LinkedHashMap) linkedHashMap.get(str);
                    if (linkedHashMap3 != null) {
                    }
                }
                LinkedHashMap linkedHashMap4 = (LinkedHashMap) linkedHashMap.get(str);
                Collection collectionValues = linkedHashMap4 != null ? linkedHashMap4.values() : null;
                Collection collection = wn2.f38991i;
                if (collectionValues == null) {
                    collectionValues = collection;
                }
                if (!z3) {
                    collection = l19Var.f18945b;
                }
                ArrayList arrayListM12073x0 = xb1.m12073x0(xb1.m12073x0(collection, list), collectionValues);
                ArrayList arrayList = new ArrayList();
                int size = arrayListM12073x0.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayListM12073x0.get(i2);
                    i2++;
                    if (!c39Var.m1546x((pd4) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                List listM8849h = qp4.m8849h(arrayList);
                ArrayList arrayList2 = new ArrayList(yb1.m12566V(listM8849h, 10));
                Iterator it = listM8849h.iterator();
                while (it.hasNext()) {
                    arrayList2.add(c39Var.m1537S((pd4) it.next()));
                }
                c39Var.m1521C(str, l19.m6488a(l19Var, false, arrayList2, false, false, null, !list.isEmpty() && i < kx5Var.f18784e, 17));
                return dc9Var;
            }
        }
        return dc9Var;
    }
}
