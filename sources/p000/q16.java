package p000;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class q16 extends AbstractMap implements Map, w64 {

    /* JADX INFO: renamed from: i */
    public o16 f28219i;

    /* JADX INFO: renamed from: j */
    public C0431ll f28220j = new C0431ll((byte) 22);

    /* JADX INFO: renamed from: k */
    public s89 f28221k;

    /* JADX INFO: renamed from: l */
    public Object f28222l;

    /* JADX INFO: renamed from: m */
    public int f28223m;

    /* JADX INFO: renamed from: n */
    public int f28224n;

    public q16(o16 o16Var) {
        this.f28219i = o16Var;
        this.f28221k = o16Var.f24675i;
        this.f28224n = o16Var.f24676j;
    }

    /* JADX INFO: renamed from: a */
    public o16 mo7067c() {
        s89 s89Var = this.f28221k;
        o16 o16Var = this.f28219i;
        if (s89Var != o16Var.f24675i) {
            this.f28220j = new C0431ll((byte) 22);
            o16Var = new o16(this.f28221k, this.f28224n);
        }
        this.f28219i = o16Var;
        return o16Var;
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ o16 mo7067c() {
        return mo7067c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f28221k = s89.f31799e;
        m8598d(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f28221k.m9684d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* JADX INFO: renamed from: d */
    public final void m8598d(int i) {
        this.f28224n = i;
        this.f28223m++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new s16(this, (byte) 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f28221k.m9687g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new s16(this, (byte) 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f28222l = null;
        this.f28221k = this.f28221k.m9691l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f28222l;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        o16 o16VarMo7067c = null;
        o16 o16Var = map instanceof o16 ? (o16) map : null;
        if (o16Var == null) {
            q16 q16Var = map instanceof q16 ? (q16) map : null;
            if (q16Var != null) {
                o16VarMo7067c = q16Var.mo7067c();
            }
        } else {
            o16VarMo7067c = o16Var;
        }
        if (o16VarMo7067c == null) {
            super.putAll(map);
            return;
        }
        d42 d42Var = new d42();
        d42Var.f5496a = 0;
        int i = this.f28224n;
        s89 s89Var = this.f28221k;
        s89 s89Var2 = o16VarMo7067c.f24675i;
        s89Var2.getClass();
        this.f28221k = s89Var.m9692m(s89Var2, 0, d42Var, this);
        int i2 = (o16VarMo7067c.f24676j + i) - d42Var.f5496a;
        if (i != i2) {
            m8598d(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.f28224n;
        s89 s89VarM9694o = this.f28221k.m9694o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (s89VarM9694o == null) {
            s89VarM9694o = s89.f31799e;
        }
        this.f28221k = s89VarM9694o;
        return i != this.f28224n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f28224n;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new k71(this, (byte) 2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f28222l = null;
        s89 s89VarM9693n = this.f28221k.m9693n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (s89VarM9693n == null) {
            s89VarM9693n = s89.f31799e;
        }
        this.f28221k = s89VarM9693n;
        return this.f28222l;
    }
}
