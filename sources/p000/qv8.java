package p000;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qv8 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f29411m;

    /* JADX INFO: renamed from: n */
    public boolean f29412n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f29413o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f29414p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f29415q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f29416r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qv8(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f29411m = b;
        this.f29415q = obj;
        this.f29416r = obj2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f29411m;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f29416r;
        Object obj5 = this.f29415q;
        switch (b) {
            case 0:
                long j = ((nq5) obj2).f24231a;
                qv8 qv8Var = new qv8((ee5) obj5, (pv8) obj4, (nn1) obj3, (byte) 0);
                qv8Var.f29414p = (b37) obj;
                qv8Var.f29413o = j;
                return qv8Var.mo7w(dc9Var);
            default:
                long jLongValue = ((Number) obj2).longValue();
                qv8 qv8Var2 = new qv8((r39) obj5, (s39) obj4, (nn1) obj3, (byte) 1);
                qv8Var2.f29414p = (k39) obj;
                qv8Var2.f29413o = jLongValue;
                return qv8Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Map mapSingletonMap;
        Object objM9192f;
        byte b = this.f29411m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj2 = this.f29415q;
        Object obj3 = this.f29416r;
        switch (b) {
            case 0:
                boolean z = this.f29412n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                b37 b37Var = (b37) this.f29414p;
                long j = this.f29413o;
                ee5 ee5Var = (ee5) obj2;
                if (ee5Var == null) {
                    return dc9Var;
                }
                jn0 jn0Var = new jn0(b37Var, (pv8) obj3, j, ee5Var, (nn1) null);
                this.f29412n = true;
                return iz1.m5370t(jn0Var, this) == ap1Var ? ap1Var : dc9Var;
            default:
                s39 s39Var = (s39) obj3;
                r39 r39Var = (r39) obj2;
                k39 k39Var = (k39) this.f29414p;
                long j2 = this.f29413o;
                boolean z2 = this.f29412n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        objM9192f = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                mg8 mg8Var = r39Var.f29935m;
                Map map = (Map) mg8Var.getValue();
                u39 u39Var = (u39) ((Map) mg8Var.getValue()).get(s39Var);
                if (u39Var == null) {
                    u39Var = new u39();
                }
                u39 u39VarM10602a = u39.m10602a(u39Var, false, true, false, false, null, 13);
                map.getClass();
                if (map.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap(s39Var, u39VarM10602a);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put(s39Var, u39VarM10602a);
                    mapSingletonMap = linkedHashMap;
                }
                mg8Var.m7181m(null, mapSingletonMap);
                s39 s39Var2 = (s39) obj3;
                o39 o39Var = new o39(r39Var, s39Var2, null, (byte) 2);
                this.f29414p = null;
                this.f29413o = j2;
                this.f29412n = true;
                objM9192f = r39Var.m9192f(s39Var2, k39Var, j2, o39Var, this);
                if (objM9192f == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) objM9192f;
                if (qq7Var instanceof pq7) {
                    r39Var.m9200n(s39Var, new es8((pq7) qq7Var, (byte) 8));
                    return dc9Var;
                }
                if (qq7Var instanceof nq7) {
                    r39Var.m9200n(s39Var, new co5((nq7) qq7Var, (byte) 3));
                    return dc9Var;
                }
                if (qq7Var == null) {
                    return dc9Var;
                }
                fr2.m3615n();
                return null;
        }
    }
}
