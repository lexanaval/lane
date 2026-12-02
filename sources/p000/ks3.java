package p000;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ks3 extends ms3 {

    /* JADX INFO: renamed from: k */
    public final transient int f18532k;

    /* JADX INFO: renamed from: l */
    public final transient int f18533l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ms3 f18534m;

    public ks3(ms3 ms3Var, int i, int i2) {
        this.f18534m = ms3Var;
        this.f18532k = i;
        this.f18533l = i2;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: c */
    public final Object[] mo3573c() {
        return this.f18534m.mo3573c();
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: f */
    public final int mo3574f() {
        return this.f18534m.mo3575g() + this.f18532k + this.f18533l;
    }

    @Override // p000.gs3
    /* JADX INFO: renamed from: g */
    public final int mo3575g() {
        return this.f18534m.mo3575g() + this.f18532k;
    }

    @Override // java.util.List
    public final Object get(int i) {
        du4.m2556p(i, this.f18533l);
        return this.f18534m.get(i + this.f18532k);
    }

    @Override // p000.ms3, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // p000.ms3, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p000.ms3, java.util.List
    /* JADX INFO: renamed from: o */
    public final ms3 subList(int i, int i2) {
        du4.m2559s(i, i2, this.f18533l);
        int i3 = this.f18532k;
        return this.f18534m.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18533l;
    }

    @Override // p000.ms3, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
