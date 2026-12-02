package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kn0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public LinkedHashMap f18290m;

    /* JADX INFO: renamed from: n */
    public Set f18291n;

    /* JADX INFO: renamed from: o */
    public String f18292o;

    /* JADX INFO: renamed from: p */
    public boolean f18293p;

    /* JADX INFO: renamed from: q */
    public boolean f18294q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f18295r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ rn0 f18296s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ qn0 f18297t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ long f18298u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ t07 f18299v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ long f18300w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn0(String str, rn0 rn0Var, qn0 qn0Var, long j, t07 t07Var, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f18295r = str;
        this.f18296s = rn0Var;
        this.f18297t = qn0Var;
        this.f18298u = j;
        this.f18299v = t07Var;
        this.f18300w = j2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((kn0) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new kn0(this.f18295r, this.f18296s, this.f18297t, this.f18298u, this.f18299v, this.f18300w, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Code duplicated, block: B:26:0x009d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    /* JADX WARN: Code duplicated, block: B:66:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x007b -> B:22:0x007c). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        LinkedHashMap linkedHashMap;
        String str;
        Set linkedHashSet;
        boolean z;
        String str2;
        Boolean bool;
        Object objMo359p;
        ap1 ap1Var;
        String str3;
        String str4;
        ArrayList arrayList;
        Iterator it;
        Set setM12046Y0;
        Object value;
        rn0 rn0Var;
        List listM12040T0;
        LinkedHashMap linkedHashMap2;
        boolean z2;
        ij0 ij0Var;
        String str5;
        qn0 qn0Var = this.f18297t;
        mg8 mg8Var = qn0Var.f29045l;
        boolean z3 = this.f18294q;
        rn0 rn0Var2 = this.f18296s;
        if (!z3) {
            yy4.m12769w(obj);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            String str6 = this.f18295r;
            if (str6 != null) {
                for (Object obj2 : rn0Var2.f30781e) {
                    linkedHashMap3.put(((lo0) obj2).f20106a, obj2);
                }
            }
            linkedHashMap = linkedHashMap3;
            str = str6;
            linkedHashSet = new LinkedHashSet();
            z = false;
            linkedHashSet.add(str);
            tn0 tn0Var = qn0Var.f29038e;
            str2 = rn0Var2.f30777a;
            bool = Boolean.TRUE;
            if (str2 != null) {
                bool = null;
            }
            fu0 fu0Var = rn0Var2.f30783g;
            this.f18290m = linkedHashMap;
            this.f18291n = linkedHashSet;
            this.f18292o = str;
            this.f18293p = z;
            this.f18294q = true;
            objMo359p = tn0Var.mo359p(str2, bool, fu0Var, str, this);
            ap1Var = ap1.f1423i;
            if (objMo359p == ap1Var) {
                return ap1Var;
            }
            str3 = str;
        } else {
            if (!z3) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z4 = this.f18293p;
            str3 = this.f18292o;
            Set set = this.f18291n;
            LinkedHashMap linkedHashMap4 = this.f18290m;
            yy4.m12769w(obj);
            z = z4;
            linkedHashSet = set;
            linkedHashMap = linkedHashMap4;
            objMo359p = obj;
        }
        qq7 qq7Var = (qq7) objMo359p;
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        b04.m782t(qo1Var);
        boolean zM8788e = qn0Var.m8788e(this.f18298u, this.f18299v);
        dc9 dc9Var = dc9.f5870a;
        if (zM8788e) {
            return dc9Var;
        }
        rn0 rn0Var3 = rn0Var2;
        if (qn0Var.f29051r != this.f18300w) {
            return dc9Var;
        }
        if (!(qq7Var instanceof pq7)) {
            uo0 uo0Var = (uo0) ((pq7) qq7Var).f27693a;
            for (lo0 lo0Var : uo0Var.f35939a) {
                str5 = lo0Var.f20106a;
                if (linkedHashMap.get(str5) == null) {
                    linkedHashMap.put(str5, lo0Var);
                }
            }
            str4 = uo0Var.f35940b;
            if (str4 != null || linkedHashSet.contains(str4)) {
                str4 = null;
            }
            qn0Var.f29054u = str4;
            z = true;
        } else {
            if (qq7Var instanceof nq7) {
                fr2.m3615n();
                return null;
            }
            qn0Var.f29020A = str3;
            qn0Var.f29058y = e65.m2790n((zo0) ((nq7) qq7Var).f24238a);
            str4 = str3;
        }
        if (str4 != null || qn0Var.f29058y != null || ((rn0) mg8Var.getValue()).f30784h == hn0.f13047i) {
            if (z) {
                Collection collectionValues = linkedHashMap.values();
                collectionValues.getClass();
                arrayList = new ArrayList();
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    ij0Var = ((lo0) it.next()).f20109d.f30860n;
                    if (ij0Var != null) {
                        arrayList.add(ij0Var);
                    }
                }
                setM12046Y0 = xb1.m12046Y0(arrayList);
                do {
                    value = mg8Var.getValue();
                    rn0Var = (rn0) value;
                    Collection collectionValues2 = linkedHashMap.values();
                    collectionValues2.getClass();
                    listM12040T0 = xb1.m12040T0(collectionValues2);
                    Map map = rn0Var.f30790n;
                    linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (setM12046Y0.contains((ij0) entry.getKey())) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (qn0Var.f29054u != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } while (!mg8Var.m7179k(value, rn0.m9332a(rn0Var, 0L, null, null, listM12040T0, null, null, null, false, false, false, z2, null, linkedHashMap2, null, null, 55279)));
            }
            qn0Var.f29056w = in0.f14880l;
            qn0Var.m8796m();
            return dc9Var;
        }
        rn0Var2 = rn0Var3;
        str = str4;
        linkedHashSet.add(str);
        tn0 tn0Var2 = qn0Var.f29038e;
        str2 = rn0Var2.f30777a;
        bool = Boolean.TRUE;
        if (str2 != null) {
            bool = null;
        }
        fu0 fu0Var2 = rn0Var2.f30783g;
        this.f18290m = linkedHashMap;
        this.f18291n = linkedHashSet;
        this.f18292o = str;
        this.f18293p = z;
        this.f18294q = true;
        objMo359p = tn0Var2.mo359p(str2, bool, fu0Var2, str, this);
        ap1Var = ap1.f1423i;
        if (objMo359p == ap1Var) {
            return ap1Var;
        }
        str3 = str;
        qq7 qq7Var2 = (qq7) objMo359p;
        qo1 qo1Var2 = this.f27540j;
        qo1Var2.getClass();
        b04.m782t(qo1Var2);
        boolean zM8788e2 = qn0Var.m8788e(this.f18298u, this.f18299v);
        dc9 dc9Var2 = dc9.f5870a;
        if (zM8788e2) {
            return dc9Var2;
        }
        rn0 rn0Var4 = rn0Var2;
        if (qn0Var.f29051r != this.f18300w) {
            return dc9Var2;
        }
        if (!(qq7Var2 instanceof pq7)) {
            uo0 uo0Var2 = (uo0) ((pq7) qq7Var2).f27693a;
            while (r1.hasNext()) {
                str5 = lo0Var.f20106a;
                if (linkedHashMap.get(str5) == null) {
                    linkedHashMap.put(str5, lo0Var);
                }
            }
            str4 = uo0Var2.f35940b;
            if (str4 != null) {
                str4 = null;
            } else {
                str4 = null;
            }
            qn0Var.f29054u = str4;
            z = true;
        } else {
            if (qq7Var2 instanceof nq7) {
                fr2.m3615n();
                return null;
            }
            qn0Var.f29020A = str3;
            qn0Var.f29058y = e65.m2790n((zo0) ((nq7) qq7Var2).f24238a);
            str4 = str3;
        }
        if (str4 != null) {
        }
        if (z) {
            Collection collectionValues3 = linkedHashMap.values();
            collectionValues3.getClass();
            arrayList = new ArrayList();
            it = collectionValues3.iterator();
            while (it.hasNext()) {
                ij0Var = ((lo0) it.next()).f20109d.f30860n;
                if (ij0Var != null) {
                    arrayList.add(ij0Var);
                }
            }
            setM12046Y0 = xb1.m12046Y0(arrayList);
            do {
                value = mg8Var.getValue();
                rn0Var = (rn0) value;
                Collection collectionValues4 = linkedHashMap.values();
                collectionValues4.getClass();
                listM12040T0 = xb1.m12040T0(collectionValues4);
                Map map2 = rn0Var.f30790n;
                linkedHashMap2 = new LinkedHashMap();
                while (r3.hasNext()) {
                    if (setM12046Y0.contains((ij0) entry.getKey())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (qn0Var.f29054u != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } while (!mg8Var.m7179k(value, rn0.m9332a(rn0Var, 0L, null, null, listM12040T0, null, null, null, false, false, false, z2, null, linkedHashMap2, null, null, 55279)));
        }
        qn0Var.f29056w = in0.f14880l;
        qn0Var.m8796m();
        return dc9Var2;
    }
}
