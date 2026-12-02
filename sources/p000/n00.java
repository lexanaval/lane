package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n00 extends fa8 implements Map {

    /* JADX INFO: renamed from: l */
    public i00 f23068l;

    /* JADX INFO: renamed from: m */
    public k00 f23069m;

    /* JADX INFO: renamed from: n */
    public m00 f23070n;

    @Override // java.util.Map
    public final Set entrySet() {
        i00 i00Var = this.f23068l;
        if (i00Var != null) {
            return i00Var;
        }
        i00 i00Var2 = new i00(this, (byte) 0);
        this.f23068l = i00Var2;
        return i00Var2;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7388j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7389k(Collection collection) {
        int i = this.f9090k;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.f9090k;
    }

    @Override // java.util.Map
    public final Set keySet() {
        k00 k00Var = this.f23069m;
        if (k00Var != null) {
            return k00Var;
        }
        k00 k00Var2 = new k00(this);
        this.f23069m = k00Var2;
        return k00Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f9090k;
        int i = this.f9090k;
        int[] iArr = this.f9088i;
        if (iArr.length < size) {
            this.f9088i = Arrays.copyOf(iArr, size);
            this.f9089j = Arrays.copyOf(this.f9089j, size << 1);
        }
        if (this.f9090k != i) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        m00 m00Var = this.f23070n;
        if (m00Var != null) {
            return m00Var;
        }
        m00 m00Var2 = new m00(this);
        this.f23070n = m00Var2;
        return m00Var2;
    }
}
