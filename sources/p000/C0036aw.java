package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: aw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0036aw extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f1731m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f1732n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f1733o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0036aw(C0147dw c0147dw, nn1 nn1Var) {
        super(3, nn1Var);
        this.f1731m = (byte) 0;
        this.f1733o = c0147dw;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) throws C0296hx {
        byte b = this.f1731m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                C0036aw c0036aw = new C0036aw((C0147dw) this.f1733o, (nn1) obj3);
                c0036aw.f1732n = (b36) obj;
                c0036aw.mo7w(dc9Var);
                return dc9Var;
            case 1:
                C0036aw c0036aw2 = new C0036aw(3, (nn1) obj3, (byte) 1);
                c0036aw2.f1732n = (C0561p3) obj;
                c0036aw2.f1733o = (wv6) obj2;
                return c0036aw2.mo7w(dc9Var);
            case 2:
                C0036aw c0036aw3 = new C0036aw(3, (nn1) obj3, (byte) 2);
                c0036aw3.f1732n = (ic4) obj;
                c0036aw3.f1733o = (Boolean) obj2;
                return c0036aw3.mo7w(dc9Var);
            default:
                C0036aw c0036aw4 = new C0036aw(3, (nn1) obj3, (byte) 3);
                c0036aw4.f1732n = (l88) obj;
                c0036aw4.f1733o = (te5) obj2;
                return c0036aw4.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws C0296hx {
        hc4 hc4Var;
        switch (this.f1731m) {
            case 0:
                b36 b36Var = (b36) this.f1732n;
                yy4.m12769w(obj);
                xt7 xt7Var = (xt7) ((ho3) b36Var.f2007i).f13113f.m12204d(AbstractC0221fw.f10131a);
                if (xt7Var != null) {
                    long j = xt7Var.f40882d;
                    C0147dw c0147dw = (C0147dw) this.f1733o;
                    C0431ll c0431ll = C0147dw.f6759d;
                    c0147dw.m2579a(j);
                    if (xt7Var.f40880b != ((mo2) c0147dw.f6761a.f26317o.getValue()).f22543a) {
                        throw new C0296hx(j);
                    }
                }
                return dc9.f5870a;
            case 1:
                C0561p3 c0561p3 = (C0561p3) this.f1732n;
                wv6 wv6Var = (wv6) this.f1733o;
                yy4.m12769w(obj);
                return new ox5(c0561p3, wv6Var);
            case 2:
                ic4 ic4Var = (ic4) this.f1732n;
                Boolean bool = (Boolean) this.f1733o;
                yy4.m12769w(obj);
                jc4 jc4Var = ic4Var.f14282a;
                if (jc4Var != null && (hc4Var = jc4Var.f16007a) != null) {
                    String strMo3385a = hc4Var.mo3385a();
                    if (!z14.m12812k(bool, Boolean.TRUE)) {
                        return strMo3385a;
                    }
                }
                return null;
            default:
                yy4.m12769w(obj);
                l88 l88Var = (l88) this.f1732n;
                te5 te5Var = (te5) this.f1733o;
                Set setKeySet = te5Var.m10257a().keySet();
                ArrayList arrayList = new ArrayList(yb1.m12566V(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fv6) it.next()).f10069a);
                }
                Map<String, ?> all = l88Var.f19403a.getAll();
                all.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(s05.m9521t(linkedHashMap.size()));
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            if (value instanceof Set) {
                                value = xb1.m12046Y0((Iterable) value);
                            }
                            linkedHashMap2.put(key, value);
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                            if (!arrayList.contains((String) entry2.getKey())) {
                                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        te5 te5Var2 = new te5(new LinkedHashMap(te5Var.m10257a()), false);
                        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                            String str = (String) entry3.getKey();
                            Object value2 = entry3.getValue();
                            if (value2 instanceof Boolean) {
                                str.getClass();
                                te5Var2.m10262f(new fv6(str), value2);
                            } else if (value2 instanceof Float) {
                                str.getClass();
                                te5Var2.m10262f(new fv6(str), value2);
                            } else if (value2 instanceof Integer) {
                                str.getClass();
                                te5Var2.m10262f(new fv6(str), value2);
                            } else if (value2 instanceof Long) {
                                str.getClass();
                                te5Var2.m10262f(new fv6(str), value2);
                            } else if (value2 instanceof String) {
                                str.getClass();
                                te5Var2.m10262f(new fv6(str), value2);
                            } else if (value2 instanceof Set) {
                                str.getClass();
                                te5Var2.m10262f(new fv6(str), (Set) value2);
                            }
                        }
                        return new te5(new LinkedHashMap(te5Var2.m10257a()), true);
                    }
                    Map.Entry<String, ?> next = it2.next();
                    String key2 = next.getKey();
                    Set set = l88Var.f19404b;
                    if (set != null ? set.contains(key2) : true) {
                        linkedHashMap.put(next.getKey(), next.getValue());
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0036aw(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f1731m = b;
    }
}
