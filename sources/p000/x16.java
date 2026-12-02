package p000;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x16 extends AbstractC0893y1 implements qs3, Collection, s64 {

    /* JADX INFO: renamed from: l */
    public static final x16 f39583l;

    /* JADX INFO: renamed from: i */
    public final Object f39584i;

    /* JADX INFO: renamed from: j */
    public final Object f39585j;

    /* JADX INFO: renamed from: k */
    public final o16 f39586k;

    static {
        fv7 fv7Var = fv7.f10081L;
        f39583l = new x16(fv7Var, fv7Var, o16.f24674k);
    }

    public x16(Object obj, Object obj2, o16 o16Var) {
        this.f39584i = obj;
        this.f39585j = obj2;
        this.f39586k = o16Var;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        return this.f39586k.f24676j;
    }

    @Override // p000.AbstractC0854x, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f39586k.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new v93(this.f39584i, this.f39586k);
    }
}
