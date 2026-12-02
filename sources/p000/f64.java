package p000;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class f64 extends AbstractC0892y0 {

    /* JADX INFO: renamed from: f */
    public final u54 f8886f;

    /* JADX INFO: renamed from: g */
    public final g48 f8887g;

    /* JADX INFO: renamed from: h */
    public int f8888h;

    /* JADX INFO: renamed from: i */
    public boolean f8889i;

    public f64(e44 e44Var, u54 u54Var, String str, int i) {
        super(e44Var, (i & 4) != 0 ? null : str);
        this.f8886f = u54Var;
        this.f8887g = null;
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: F */
    public b54 mo3313F(String str) {
        str.getClass();
        return (b54) s05.m9516o(str, mo3315T());
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: R */
    public String mo3314R(g48 g48Var, int i) {
        g48Var.getClass();
        e44 e44Var = this.f41093c;
        ld0.m6739G(e44Var, g48Var);
        String strMo3928g = g48Var.mo3928g(i);
        if (this.f41095e.f20840i && !mo3315T().f35127i.keySet().contains(strMo3928g)) {
            jl9 jl9Var = e44Var.f7103c;
            C0431ll c0431ll = ld0.f19577l;
            nt3 nt3Var = new nt3(g48Var, e44Var, (byte) 5);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) jl9Var.f16407j;
            Map map = (Map) concurrentHashMap.get(g48Var);
            Object obj = null;
            Object objMo240b = map != null ? map.get(c0431ll) : null;
            if (objMo240b == null) {
                objMo240b = null;
            }
            if (objMo240b == null) {
                objMo240b = nt3Var.mo240b();
                Object concurrentHashMap2 = concurrentHashMap.get(g48Var);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(g48Var, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(c0431ll, objMo240b);
            }
            Map map2 = (Map) objMo240b;
            for (Object obj2 : mo3315T().f35127i.keySet()) {
                Integer num = (Integer) map2.get((String) obj2);
                if (num != null && num.intValue() == i) {
                    obj = obj2;
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
        }
        return strMo3928g;
    }

    @Override // p000.AbstractC0892y0
    /* JADX INFO: renamed from: Y */
    public u54 mo3315T() {
        return this.f8886f;
    }

    @Override // p000.AbstractC0892y0, p000.yi1
    /* JADX INFO: renamed from: a */
    public void mo2660a(g48 g48Var) {
        Set setM4848r;
        g48Var.getClass();
        e44 e44Var = this.f41093c;
        if (ld0.m6738F(e44Var, g48Var) || (g48Var.mo536e() instanceof xt6)) {
            return;
        }
        ld0.m6739G(e44Var, g48Var);
        if (this.f41095e.f20840i) {
            Set setM5365l = iz1.m5365l(g48Var);
            jl9 jl9Var = e44Var.f7103c;
            C0431ll c0431ll = ld0.f19577l;
            Map map = (Map) ((ConcurrentHashMap) jl9Var.f16407j).get(g48Var);
            Object obj = map != null ? map.get(c0431ll) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set setKeySet = map2 != null ? map2.keySet() : null;
            if (setKeySet == null) {
                setKeySet = co2.f4694i;
            }
            setM4848r = i15.m4848r(setM5365l, setKeySet);
        } else {
            setM4848r = iz1.m5365l(g48Var);
        }
        for (String str : mo3315T().f35127i.keySet()) {
            if (!setM4848r.contains(str) && !z14.m12812k(str, this.f41094d)) {
                throw new u44(z14.m12823w(-1, tc5.m10166i('\'', "Encountered an unknown key '", str), m12369V(), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.", e44Var.f7101a.f20842k ? z14.m12795I(mo3315T().toString(), -1).toString() : null));
            }
        }
    }

    @Override // p000.AbstractC0892y0, p000.rz1
    /* JADX INFO: renamed from: c */
    public final yi1 mo2661c(g48 g48Var) {
        g48Var.getClass();
        g48 g48Var2 = this.f8887g;
        if (g48Var != g48Var2) {
            return super.mo2661c(g48Var);
        }
        b54 b54VarM12356G = m12356G();
        String strMo3220a = g48Var2.mo3220a();
        boolean z = b54VarM12356G instanceof u54;
        e44 e44Var = this.f41093c;
        if (z) {
            return new f64(e44Var, (u54) b54VarM12356G, this.f41094d, g48Var2);
        }
        throw new u44(z14.m12823w(-1, "Expected " + fk7.m3566a(u54.class).m8338d() + ", but had " + fk7.m3566a(b54VarM12356G.getClass()).m8338d() + " as the serialized body of " + strMo3220a, m12369V(), null, e44Var.f7101a.f20842k ? z14.m12795I(b54VarM12356G.toString(), -1).toString() : null));
    }

    @Override // p000.yi1
    /* JADX INFO: renamed from: j */
    public int mo3317j(g48 g48Var) {
        g48Var.getClass();
        while (this.f8888h < g48Var.mo3927f()) {
            int i = this.f8888h;
            this.f8888h = i + 1;
            String strM12367S = m12367S(g48Var, i);
            int i2 = this.f8888h - 1;
            this.f8889i = false;
            if (!mo3315T().containsKey(strM12367S)) {
                boolean z = (this.f41093c.f7101a.f20836e || g48Var.mo3931k(i2) || !g48Var.mo537j(i2).mo3925c()) ? false : true;
                this.f8889i = z;
                if (z) {
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // p000.AbstractC0892y0, p000.rz1
    /* JADX INFO: renamed from: w */
    public final boolean mo2677w() {
        return !this.f8889i && super.mo2677w();
    }

    public f64(e44 e44Var, u54 u54Var, String str, g48 g48Var) {
        super(e44Var, str);
        this.f8886f = u54Var;
        this.f8887g = g48Var;
    }
}
