package p000;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class me5 implements ListIterator, s64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22114i;

    /* JADX INFO: renamed from: j */
    public final List f22115j;

    /* JADX INFO: renamed from: k */
    public int f22116k;

    public me5(List list, int i, byte b) {
        this.f22114i = b;
        switch (b) {
            case 1:
                this.f22115j = list;
                this.f22116k = i;
                break;
            default:
                this.f22115j = list;
                this.f22116k = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.f22114i;
        List list = this.f22115j;
        switch (b) {
            case 0:
                int i = this.f22116k + 1;
                this.f22116k = i;
                list.add(i, obj);
                break;
            default:
                list.add(this.f22116k, obj);
                this.f22116k++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f22114i;
        List list = this.f22115j;
        switch (b) {
            case 0:
                return this.f22116k < list.size() - 1;
            default:
                return this.f22116k < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f22114i) {
            case 0:
                return this.f22116k >= 0;
            default:
                return this.f22116k > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.f22114i;
        List list = this.f22115j;
        switch (b) {
            case 0:
                int i = this.f22116k + 1;
                this.f22116k = i;
                return list.get(i);
            default:
                int i2 = this.f22116k;
                this.f22116k = i2 + 1;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f22114i) {
            case 0:
                return this.f22116k + 1;
            default:
                return this.f22116k;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.f22114i;
        List list = this.f22115j;
        switch (b) {
            case 0:
                int i = this.f22116k;
                this.f22116k = i - 1;
                return list.get(i);
            default:
                int i2 = this.f22116k - 1;
                this.f22116k = i2;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f22114i) {
            case 0:
                return this.f22116k;
            default:
                return this.f22116k - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.f22114i;
        List list = this.f22115j;
        switch (b) {
            case 0:
                list.remove(this.f22116k);
                this.f22116k--;
                break;
            default:
                int i = this.f22116k - 1;
                this.f22116k = i;
                list.remove(i);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.f22114i;
        List list = this.f22115j;
        switch (b) {
            case 0:
                list.set(this.f22116k, obj);
                break;
            default:
                list.set(this.f22116k, obj);
                break;
        }
    }
}
