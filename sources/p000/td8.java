package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class td8 implements Set, x64 {

    /* JADX INFO: renamed from: i */
    public final fe8 f33785i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f33786j;

    public td8(fe8 fe8Var, byte b) {
        this.f33786j = b;
        this.f33785i = fe8Var;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m10198a(Collection collection) {
        o16 o16Var;
        int i;
        nd8 nd8VarM9761h;
        boolean zM3483d;
        Set setM12046Y0 = xb1.m12046Y0(collection);
        fe8 fe8Var = this.f33785i;
        boolean z = false;
        do {
            synchronized (z14.f42700j) {
                ee8 ee8Var = (ee8) sd8.m9759f(fe8Var.f9288i);
                o16Var = ee8Var.f7596c;
                i = ee8Var.f7597d;
            }
            o16Var.getClass();
            q16 q16VarMo7401c = o16Var.mo7401c();
            Object it = fe8Var.f9289j.iterator();
            while (((AbstractC0855x0) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((rg8) it).next();
                if (!setM12046Y0.contains(entry.getKey())) {
                    q16VarMo7401c.remove(entry.getKey());
                    z = true;
                }
            }
            o16 o16VarMo7067c = q16VarMo7401c.mo7067c();
            if (z14.m12812k(o16VarMo7067c, o16Var)) {
                break;
            }
            ee8 ee8Var2 = fe8Var.f9288i;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                zM3483d = fe8.m3483d((ee8) sd8.m9776w(ee8Var2, fe8Var, nd8VarM9761h), i, o16VarMo7067c);
            }
            sd8.m9765l(nd8VarM9761h, fe8Var);
        } while (!zM3483d);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f33786j) {
            case 0:
                z14.m12802P();
                throw null;
            case 1:
                z14.m12802P();
                throw null;
            default:
                z14.m12802P();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f33786j) {
            case 0:
                z14.m12802P();
                throw null;
            case 1:
                z14.m12802P();
                throw null;
            default:
                z14.m12802P();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f33785i.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f33786j;
        fe8 fe8Var = this.f33785i;
        switch (b) {
            case 0:
                if (!o99.m7839J(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return z14.m12812k(fe8Var.get(entry.getKey()), entry.getValue());
            case 1:
                return fe8Var.containsKey(obj);
            default:
                return fe8Var.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.f33786j;
        fe8 fe8Var = this.f33785i;
        switch (b) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!fe8Var.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!fe8Var.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f33785i.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.f33786j;
        fe8 fe8Var = this.f33785i;
        switch (b) {
            case 0:
                return new rg8(fe8Var, ((qs3) fe8Var.m3484e().f7596c.entrySet()).iterator(), (byte) 0);
            case 1:
                return new rg8(fe8Var, ((qs3) fe8Var.m3484e().f7596c.entrySet()).iterator(), (byte) 1);
            default:
                return new rg8(fe8Var, ((qs3) fe8Var.m3484e().f7596c.entrySet()).iterator(), (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x002e: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:10:0x002d, B:26:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.f33786j
            r1 = 0
            r2 = 1
            fe8 r5 = r5.f33785i
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            td8 r0 = r5.f9289j
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r3 = r0
            x0 r3 = (p000.AbstractC0855x0) r3
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L2d
            r3 = r0
            rg8 r3 = (p000.rg8) r3
            java.lang.Object r3 = r3.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            boolean r4 = p000.z14.m12812k(r4, r6)
            if (r4 == 0) goto Lf
            goto L2e
        L2d:
            r3 = 0
        L2e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L3a
            java.lang.Object r6 = r3.getKey()
            r5.remove(r6)
            r1 = r2
        L3a:
            return r1
        L3b:
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L42
            r1 = r2
        L42:
            return r1
        L43:
            boolean r0 = p000.o99.m7839J(r6)
            if (r0 == 0) goto L56
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getKey()
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L56
            r1 = r2
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.td8.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        o16 o16Var;
        int i;
        nd8 nd8VarM9761h;
        boolean zM3483d;
        boolean z = false;
        switch (this.f33786j) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.f33785i.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.f33785i.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setM12046Y0 = xb1.m12046Y0(collection);
                fe8 fe8Var = this.f33785i;
                do {
                    synchronized (z14.f42700j) {
                        ee8 ee8Var = (ee8) sd8.m9759f(fe8Var.f9288i);
                        o16Var = ee8Var.f7596c;
                        i = ee8Var.f7597d;
                    }
                    o16Var.getClass();
                    q16 q16VarMo7401c = o16Var.mo7401c();
                    Object it3 = fe8Var.f9289j.iterator();
                    while (((AbstractC0855x0) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((rg8) it3).next();
                        if (setM12046Y0.contains(entry.getValue())) {
                            q16VarMo7401c.remove(entry.getKey());
                            z = true;
                        }
                    }
                    o16 o16VarMo7067c = q16VarMo7401c.mo7067c();
                    if (!z14.m12812k(o16VarMo7067c, o16Var)) {
                        ee8 ee8Var2 = fe8Var.f9288i;
                        synchronized (sd8.f32154c) {
                            nd8VarM9761h = sd8.m9761h();
                            zM3483d = fe8.m3483d((ee8) sd8.m9776w(ee8Var2, fe8Var, nd8VarM9761h), i, o16VarMo7067c);
                        }
                        sd8.m9765l(nd8VarM9761h, fe8Var);
                    }
                    return z;
                } while (!zM3483d);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        o16 o16Var;
        int i;
        nd8 nd8VarM9761h;
        boolean zM3483d;
        o16 o16Var2;
        int i2;
        nd8 nd8VarM9761h2;
        boolean zM3483d2;
        boolean z = false;
        switch (this.f33786j) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int iM9521t = s05.m9521t(yb1.m12566V(collection2, 10));
                if (iM9521t < 16) {
                    iM9521t = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                fe8 fe8Var = this.f33785i;
                do {
                    synchronized (z14.f42700j) {
                        ee8 ee8Var = (ee8) sd8.m9759f(fe8Var.f9288i);
                        o16Var = ee8Var.f7596c;
                        i = ee8Var.f7597d;
                    }
                    o16Var.getClass();
                    q16 q16VarMo7401c = o16Var.mo7401c();
                    Object it = fe8Var.f9289j.iterator();
                    while (((AbstractC0855x0) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((rg8) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !z14.m12812k(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            q16VarMo7401c.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    o16 o16VarMo7067c = q16VarMo7401c.mo7067c();
                    if (!z14.m12812k(o16VarMo7067c, o16Var)) {
                        ee8 ee8Var2 = fe8Var.f9288i;
                        synchronized (sd8.f32154c) {
                            nd8VarM9761h = sd8.m9761h();
                            zM3483d = fe8.m3483d((ee8) sd8.m9776w(ee8Var2, fe8Var, nd8VarM9761h), i, o16VarMo7067c);
                        }
                        sd8.m9765l(nd8VarM9761h, fe8Var);
                    }
                    return z;
                } while (!zM3483d);
                return z;
            case 1:
                return m10198a(collection);
            default:
                Set setM12046Y0 = xb1.m12046Y0(collection);
                fe8 fe8Var2 = this.f33785i;
                do {
                    synchronized (z14.f42700j) {
                        ee8 ee8Var3 = (ee8) sd8.m9759f(fe8Var2.f9288i);
                        o16Var2 = ee8Var3.f7596c;
                        i2 = ee8Var3.f7597d;
                    }
                    o16Var2.getClass();
                    q16 q16VarMo7401c2 = o16Var2.mo7401c();
                    Object it2 = fe8Var2.f9289j.iterator();
                    while (((AbstractC0855x0) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((rg8) it2).next();
                        if (!setM12046Y0.contains(entry3.getValue())) {
                            q16VarMo7401c2.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    o16 o16VarMo7067c2 = q16VarMo7401c2.mo7067c();
                    if (!z14.m12812k(o16VarMo7067c2, o16Var2)) {
                        ee8 ee8Var4 = fe8Var2.f9288i;
                        synchronized (sd8.f32154c) {
                            nd8VarM9761h2 = sd8.m9761h();
                            zM3483d2 = fe8.m3483d((ee8) sd8.m9776w(ee8Var4, fe8Var2, nd8VarM9761h2), i2, o16VarMo7067c2);
                        }
                        sd8.m9765l(nd8VarM9761h2, fe8Var2);
                    }
                    return z;
                } while (!zM3483d2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f33785i.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC0021ak.m327E(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC0021ak.m328F(this, objArr);
    }
}
