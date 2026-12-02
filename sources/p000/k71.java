package p000;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k71 extends AbstractCollection implements Collection, t64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17380i;

    /* JADX INFO: renamed from: j */
    public final Object f17381j;

    public k71(l71 l71Var) {
        this.f17380i = (byte) 0;
        this.f17381j = l71Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f17380i) {
            case 0:
                obj.getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.values does not support add");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f17380i) {
            case 1:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f17380i) {
            case 1:
                ((g05) this.f17381j).clear();
                break;
            case 2:
                ((q16) this.f17381j).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f17380i) {
            case 1:
                return ((g05) this.f17381j).containsValue(obj);
            case 2:
                return ((q16) this.f17381j).containsValue(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f17380i) {
            case 1:
                return ((g05) this.f17381j).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.f17380i;
        Object obj = this.f17381j;
        switch (b) {
            case 0:
                return new h71((l71) obj, (byte) 2);
            case 1:
                g05 g05Var = (g05) obj;
                g05Var.getClass();
                return new d05(g05Var, (byte) 2);
            default:
                q16 q16Var = (q16) obj;
                t89[] t89VarArr = new t89[8];
                for (int i = 0; i < 8; i++) {
                    t89VarArr[i] = new u89((byte) 2);
                }
                return new u16(q16Var, t89VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f17380i) {
            case 1:
                g05 g05Var = (g05) this.f17381j;
                g05Var.m3888d();
                int iM3893i = g05Var.m3893i(obj);
                if (iM3893i < 0) {
                    return false;
                }
                g05Var.m3896l(iM3893i);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f17380i) {
            case 1:
                collection.getClass();
                ((g05) this.f17381j).m3888d();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f17380i) {
            case 1:
                collection.getClass();
                ((g05) this.f17381j).m3888d();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.f17380i;
        Object obj = this.f17381j;
        switch (b) {
            case 0:
                return ((l71) obj).f19246k;
            case 1:
                return ((g05) obj).f10312q;
            default:
                return ((q16) obj).f28224n;
        }
    }

    public /* synthetic */ k71(Object obj, byte b) {
        this.f17380i = b;
        this.f17381j = obj;
    }
}
