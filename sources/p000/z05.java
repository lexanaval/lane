package p000;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z05 extends AbstractC0117d1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42570i = 0;

    /* JADX INFO: renamed from: j */
    public final Object f42571j;

    public z05(List list) {
        list.getClass();
        this.f42571j = list;
    }

    @Override // p000.AbstractC0854x
    /* JADX INFO: renamed from: a */
    public final int mo34a() {
        byte b = this.f42570i;
        Object obj = this.f42571j;
        switch (b) {
            case 0:
                return ((b15) obj).f1950a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // p000.AbstractC0854x, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        switch (this.f42570i) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.f42570i;
        Object obj = this.f42571j;
        switch (b) {
            case 0:
                String strGroup = ((b15) obj).f1950a.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) obj).get(xb1.m12026F0(i, this));
        }
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        switch (this.f42570i) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p000.AbstractC0117d1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        switch (this.f42570i) {
            case 1:
                return new cr7(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f42570i) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final ListIterator listIterator() {
        switch (this.f42570i) {
            case 1:
                return new cr7(this, 0);
            default:
                return super.listIterator();
        }
    }

    public z05(b15 b15Var) {
        this.f42571j = b15Var;
    }

    @Override // p000.AbstractC0117d1, java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.f42570i) {
            case 1:
                return new cr7(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
