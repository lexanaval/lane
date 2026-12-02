package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nc8 implements Iterator {

    /* JADX INFO: renamed from: i */
    public int f23659i = -1;

    /* JADX INFO: renamed from: j */
    public boolean f23660j;

    /* JADX INFO: renamed from: k */
    public Iterator f23661k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ lc8 f23662l;

    public nc8(lc8 lc8Var) {
        this.f23662l = lc8Var;
    }

    /* JADX INFO: renamed from: a */
    public final Iterator m7466a() {
        Iterator it = this.f23661k;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.f23662l.f19540j.entrySet().iterator();
        this.f23661k = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f23659i + 1;
        lc8 lc8Var = this.f23662l;
        return i < lc8Var.f19539i.size() || (!lc8Var.f19540j.isEmpty() && m7466a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.f23660j = true;
        int i = this.f23659i + 1;
        this.f23659i = i;
        lc8 lc8Var = this.f23662l;
        return i < lc8Var.f19539i.size() ? (Map.Entry) lc8Var.f19539i.get(this.f23659i) : (Map.Entry) m7466a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f23660j) {
            fr2.m3619r("remove() was called before next()");
            return;
        }
        this.f23660j = false;
        int i = lc8.f19538n;
        lc8 lc8Var = this.f23662l;
        lc8Var.m6729c();
        if (this.f23659i >= lc8Var.f19539i.size()) {
            m7466a().remove();
            return;
        }
        int i2 = this.f23659i;
        this.f23659i = i2 - 1;
        lc8Var.m6734i(i2);
    }
}
