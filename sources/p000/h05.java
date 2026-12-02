package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h05 extends AbstractC0264h1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11985i;

    /* JADX INFO: renamed from: j */
    public final g05 f11986j;

    public /* synthetic */ h05(g05 g05Var, byte b) {
        this.f11985i = b;
        this.f11986j = g05Var;
    }

    @Override // p000.AbstractC0264h1
    /* JADX INFO: renamed from: a */
    public final int mo2805a() {
        switch (this.f11985i) {
            case 0:
                break;
        }
        return this.f11986j.f10312q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f11985i) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        byte b = this.f11985i;
        collection.getClass();
        switch (b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f11985i) {
            case 0:
                this.f11986j.clear();
                break;
            default:
                this.f11986j.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.f11985i;
        g05 g05Var = this.f11986j;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                g05Var.getClass();
                int iM3892h = g05Var.m3892h(entry.getKey());
                if (iM3892h < 0) {
                    return false;
                }
                Object[] objArr = g05Var.f10305j;
                objArr.getClass();
                return z14.m12812k(objArr[iM3892h], entry.getValue());
            default:
                return g05Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.f11985i) {
            case 0:
                collection.getClass();
                return this.f11986j.m3890f(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.f11985i) {
            case 0:
                break;
        }
        return this.f11986j.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f11985i;
        g05 g05Var = this.f11986j;
        switch (b) {
            case 0:
                g05Var.getClass();
                return new d05(g05Var, (byte) 0);
            default:
                g05Var.getClass();
                return new d05(g05Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.f11985i;
        g05 g05Var = this.f11986j;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    g05Var.getClass();
                    g05Var.m3888d();
                    int iM3892h = g05Var.m3892h(entry.getKey());
                    if (iM3892h >= 0) {
                        Object[] objArr = g05Var.f10305j;
                        objArr.getClass();
                        if (z14.m12812k(objArr[iM3892h], entry.getValue())) {
                            g05Var.m3896l(iM3892h);
                            return true;
                        }
                    }
                }
                return false;
            default:
                g05Var.m3888d();
                int iM3892h2 = g05Var.m3892h(obj);
                if (iM3892h2 < 0) {
                    return false;
                }
                g05Var.m3896l(iM3892h2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        byte b = this.f11985i;
        g05 g05Var = this.f11986j;
        collection.getClass();
        switch (b) {
            case 0:
                g05Var.m3888d();
                break;
            default:
                g05Var.m3888d();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        byte b = this.f11985i;
        g05 g05Var = this.f11986j;
        collection.getClass();
        switch (b) {
            case 0:
                g05Var.m3888d();
                break;
            default:
                g05Var.m3888d();
                break;
        }
        return super.retainAll(collection);
    }
}
