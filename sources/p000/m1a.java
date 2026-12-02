package p000;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m1a extends i1a implements NavigableSet, Iterable {

    /* JADX INFO: renamed from: n */
    public final transient Comparator f20688n;

    /* JADX INFO: renamed from: o */
    public transient m1a f20689o;

    public m1a(Comparator comparator) {
        super((byte) 1);
        this.f20688n = comparator;
    }

    /* JADX INFO: renamed from: o */
    public static t1a m7069o(Comparator comparator) {
        if (p1a.f26653j == comparator) {
            return t1a.f33259q;
        }
        x0a x0aVar = g1a.f10361l;
        return new t1a(r1a.f29790o, comparator);
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f20688n;
    }

    @Override // java.util.SortedSet
    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        t1a t1aVar = (t1a) this;
        return t1aVar.m10018r(0, t1aVar.m10016p(obj, false));
    }

    @Override // java.util.SortedSet
    public abstract Object last();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: m */
    public final m1a descendingSet() {
        m1a m1aVarM7069o = this.f20689o;
        if (m1aVarM7069o == null) {
            t1a t1aVar = (t1a) this;
            Comparator comparatorReverseOrder = Collections.reverseOrder(t1aVar.f20688n);
            m1aVarM7069o = t1aVar.isEmpty() ? m7069o(comparatorReverseOrder) : new t1a(t1aVar.f33260p.mo2732k(), comparatorReverseOrder);
            this.f20689o = m1aVarM7069o;
            m1aVarM7069o.f20689o = this;
        }
        return m1aVarM7069o;
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: n */
    public final t1a subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.f20688n.compare(obj, obj2) > 0) {
            px7.m8572i();
            return null;
        }
        t1a t1aVar = (t1a) this;
        t1a t1aVarM10018r = t1aVar.m10018r(t1aVar.m10017q(obj, z), t1aVar.f33260p.size());
        return t1aVarM10018r.m10018r(0, t1aVarM10018r.m10016p(obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        t1a t1aVar = (t1a) this;
        return t1aVar.m10018r(t1aVar.m10017q(obj, true), t1aVar.f33260p.size());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        t1a t1aVar = (t1a) this;
        return t1aVar.m10018r(0, t1aVar.m10016p(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        t1a t1aVar = (t1a) this;
        return t1aVar.m10018r(t1aVar.m10017q(obj, z), t1aVar.f33260p.size());
    }
}
