package p000;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fe8 implements sg8, Map, w64 {

    /* JADX INFO: renamed from: i */
    public ee8 f9288i;

    /* JADX INFO: renamed from: j */
    public final td8 f9289j;

    /* JADX INFO: renamed from: k */
    public final td8 f9290k;

    /* JADX INFO: renamed from: l */
    public final td8 f9291l;

    public fe8() {
        o16 o16Var = o16.f24674k;
        nd8 nd8VarM9761h = sd8.m9761h();
        ee8 ee8Var = new ee8(nd8VarM9761h.mo2857g(), o16Var);
        if (!(nd8VarM9761h instanceof wb3)) {
            ee8Var.f35653b = new ee8(1L, o16Var);
        }
        this.f9288i = ee8Var;
        this.f9289j = new td8(this, (byte) 0);
        this.f9290k = new td8(this, (byte) 1);
        this.f9291l = new td8(this, (byte) 2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3483d(ee8 ee8Var, int i, o16 o16Var) {
        boolean z;
        synchronized (z14.f42700j) {
            int i2 = ee8Var.f7597d;
            if (i2 == i) {
                ee8Var.f7596c = o16Var;
                z = true;
                ee8Var.f7597d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f9288i;
    }

    @Override // java.util.Map
    public final void clear() {
        nd8 nd8VarM9761h;
        o16 o16Var = ((ee8) sd8.m9759f(this.f9288i)).f7596c;
        o16 o16Var2 = o16.f24674k;
        if (o16Var2 != o16Var) {
            ee8 ee8Var = this.f9288i;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                ee8 ee8Var2 = (ee8) sd8.m9776w(ee8Var, this, nd8VarM9761h);
                synchronized (z14.f42700j) {
                    ee8Var2.f7596c = o16Var2;
                    ee8Var2.f7597d++;
                }
            }
            sd8.m9765l(nd8VarM9761h, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return m3484e().f7596c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return m3484e().f7596c.containsValue(obj);
    }

    /* JADX INFO: renamed from: e */
    public final ee8 m3484e() {
        return (ee8) sd8.m9772s(this.f9288i, this);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f9289j;
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: f */
    public final void mo2375f(ug8 ug8Var) {
        this.f9288i = (ee8) ug8Var;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return m3484e().f7596c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return m3484e().f7596c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f9290k;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        o16 o16Var;
        int i;
        Object objPut;
        nd8 nd8VarM9761h;
        boolean zM3483d;
        do {
            synchronized (z14.f42700j) {
                ee8 ee8Var = (ee8) sd8.m9759f(this.f9288i);
                o16Var = ee8Var.f7596c;
                i = ee8Var.f7597d;
            }
            o16Var.getClass();
            q16 q16VarMo7401c = o16Var.mo7401c();
            objPut = q16VarMo7401c.put(obj, obj2);
            o16 o16VarMo7067c = q16VarMo7401c.mo7067c();
            if (z14.m12812k(o16VarMo7067c, o16Var)) {
                break;
            }
            ee8 ee8Var2 = this.f9288i;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM3483d = m3483d((ee8) sd8.m9776w(ee8Var2, this, nd8VarM9761h), i, o16VarMo7067c);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM3483d);
        return objPut;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        o16 o16Var;
        int i;
        nd8 nd8VarM9761h;
        boolean zM3483d;
        do {
            synchronized (z14.f42700j) {
                ee8 ee8Var = (ee8) sd8.m9759f(this.f9288i);
                o16Var = ee8Var.f7596c;
                i = ee8Var.f7597d;
            }
            o16Var.getClass();
            q16 q16VarMo7401c = o16Var.mo7401c();
            q16VarMo7401c.putAll(map);
            o16 o16VarMo7067c = q16VarMo7401c.mo7067c();
            if (z14.m12812k(o16VarMo7067c, o16Var)) {
                return;
            }
            ee8 ee8Var2 = this.f9288i;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM3483d = m3483d((ee8) sd8.m9776w(ee8Var2, this, nd8VarM9761h), i, o16VarMo7067c);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM3483d);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        o16 o16Var;
        int i;
        V vRemove;
        nd8 nd8VarM9761h;
        boolean zM3483d;
        do {
            synchronized (z14.f42700j) {
                ee8 ee8Var = (ee8) sd8.m9759f(this.f9288i);
                o16Var = ee8Var.f7596c;
                i = ee8Var.f7597d;
            }
            o16Var.getClass();
            q16 q16VarMo7401c = o16Var.mo7401c();
            vRemove = q16VarMo7401c.remove(obj);
            o16 o16VarMo7067c = q16VarMo7401c.mo7067c();
            if (z14.m12812k(o16VarMo7067c, o16Var)) {
                break;
            }
            ee8 ee8Var2 = this.f9288i;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM3483d = m3483d((ee8) sd8.m9776w(ee8Var2, this, nd8VarM9761h), i, o16VarMo7067c);
            }
            sd8.m9765l(nd8VarM9761h, this);
        } while (!zM3483d);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return m3484e().f7596c.size();
    }

    public final String toString() {
        return "SnapshotStateMap(value=" + ((ee8) sd8.m9759f(this.f9288i)).f7596c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f9291l;
    }
}
