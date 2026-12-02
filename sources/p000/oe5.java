package p000;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oe5 implements List, u64 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25248i;

    /* JADX INFO: renamed from: j */
    public final List f25249j;

    /* JADX INFO: renamed from: k */
    public final int f25250k;

    /* JADX INFO: renamed from: l */
    public int f25251l;

    public /* synthetic */ oe5(List list, int i, int i2, byte b) {
        this.f25248i = b;
        this.f25249j = list;
        this.f25250k = i;
        this.f25251l = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.f25248i;
        int i2 = this.f25250k;
        List list = this.f25249j;
        int i3 = i + i2;
        switch (b) {
            case 0:
                list.add(i3, obj);
                this.f25251l++;
                break;
            default:
                list.add(i3, obj);
                this.f25251l++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.f25248i;
        int i2 = this.f25250k;
        List list = this.f25249j;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(i + i2, collection);
                this.f25251l = collection.size() + this.f25251l;
                return collection.size() > 0;
            default:
                list.addAll(i + i2, collection);
                int size = collection.size();
                this.f25251l += size;
                return size > 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.f25248i;
        List list = this.f25249j;
        int i = this.f25250k;
        switch (b) {
            case 0:
                int i2 = this.f25251l - 1;
                if (i <= i2) {
                    while (true) {
                        list.remove(i2);
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
                this.f25251l = i;
                break;
            default:
                int i3 = this.f25251l - 1;
                if (i <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                this.f25251l = i;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.f25248i;
        List list = this.f25249j;
        int i = this.f25250k;
        switch (b) {
            case 0:
                int i2 = this.f25251l;
                while (i < i2) {
                    if (z14.m12812k(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.f25251l;
                while (i < i3) {
                    if (z14.m12812k(list.get(i), obj)) {
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f25248i) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.f25248i;
        int i2 = this.f25250k;
        List list = this.f25249j;
        switch (b) {
            case 0:
                bp5.m1241a(i, this);
                break;
            default:
                lf5.m6802a(i, this);
                break;
        }
        return list.get(i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.f25248i;
        List list = this.f25249j;
        int i = this.f25250k;
        switch (b) {
            case 0:
                int i2 = this.f25251l;
                for (int i3 = i; i3 < i2; i3++) {
                    if (z14.m12812k(list.get(i3), obj)) {
                        return i3 - i;
                    }
                }
                return -1;
            default:
                int i4 = this.f25251l;
                for (int i5 = i; i5 < i4; i5++) {
                    if (z14.m12812k(list.get(i5), obj)) {
                        return i5 - i;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.f25248i) {
            case 0:
                return this.f25251l == this.f25250k;
            default:
                return this.f25251l == this.f25250k;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f25248i) {
            case 0:
                return new me5(this, 0, (byte) 0);
            default:
                return new me5(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        byte b = this.f25248i;
        List list = this.f25249j;
        int i = this.f25250k;
        switch (b) {
            case 0:
                int i2 = this.f25251l - 1;
                if (i > i2) {
                    return -1;
                }
                while (!z14.m12812k(list.get(i2), obj)) {
                    if (i2 == i) {
                        return -1;
                    }
                    i2--;
                }
                return i2 - i;
            default:
                int i3 = this.f25251l - 1;
                if (i > i3) {
                    return -1;
                }
                while (!z14.m12812k(list.get(i3), obj)) {
                    if (i3 == i) {
                        return -1;
                    }
                    i3--;
                }
                return i3 - i;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.f25248i) {
            case 0:
                return new me5(this, 0, (byte) 0);
            default:
                return new me5(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.f25248i;
        int i = this.f25250k;
        List list = this.f25249j;
        switch (b) {
            case 0:
                int i2 = this.f25251l;
                while (i < i2) {
                    if (z14.m12812k(list.get(i), obj)) {
                        list.remove(i);
                        this.f25251l--;
                        return true;
                    }
                    i++;
                }
                return false;
            default:
                int i3 = this.f25251l;
                while (i < i3) {
                    if (z14.m12812k(list.get(i), obj)) {
                        list.remove(i);
                        this.f25251l--;
                        return true;
                    }
                    i++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f25248i) {
            case 0:
                collection.getClass();
                int i = this.f25251l;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                return i != this.f25251l;
            default:
                int i2 = this.f25251l;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                return i2 != this.f25251l;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.f25248i;
        int i = this.f25250k;
        List list = this.f25249j;
        switch (b) {
            case 0:
                collection.getClass();
                int i2 = this.f25251l;
                int i3 = i2 - 1;
                if (i <= i3) {
                    while (true) {
                        if (!collection.contains(list.get(i3))) {
                            list.remove(i3);
                            this.f25251l--;
                        }
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                return i2 != this.f25251l;
            default:
                int i4 = this.f25251l;
                int i5 = i4 - 1;
                if (i <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.f25251l--;
                        }
                        if (i5 != i) {
                            i5--;
                        }
                    }
                }
                return i4 != this.f25251l;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.f25248i;
        int i2 = this.f25250k;
        List list = this.f25249j;
        switch (b) {
            case 0:
                bp5.m1241a(i, this);
                break;
            default:
                lf5.m6802a(i, this);
                break;
        }
        return list.set(i + i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.f25248i) {
            case 0:
                i = this.f25251l;
                i2 = this.f25250k;
                break;
            default:
                i = this.f25251l;
                i2 = this.f25250k;
                break;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.f25248i) {
            case 0:
                bp5.m1242b(i, i2, this);
                return new oe5(this, i, i2, (byte) 0);
            default:
                lf5.m6803b(i, i2, this);
                return new oe5(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f25248i) {
            case 0:
                objArr.getClass();
                break;
        }
        return AbstractC0021ak.m328F(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.f25248i) {
            case 0:
                break;
        }
        return AbstractC0021ak.m327E(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.f25248i) {
            case 0:
                return new me5(this, i, (byte) 0);
            default:
                return new me5(this, i, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.f25248i;
        List list = this.f25249j;
        switch (b) {
            case 0:
                int i = this.f25251l;
                this.f25251l = i + 1;
                list.add(i, obj);
                break;
            default:
                int i2 = this.f25251l;
                this.f25251l = i2 + 1;
                list.add(i2, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.f25248i;
        List list = this.f25249j;
        switch (b) {
            case 0:
                collection.getClass();
                list.addAll(this.f25251l, collection);
                this.f25251l = collection.size() + this.f25251l;
                return collection.size() > 0;
            default:
                list.addAll(this.f25251l, collection);
                int size = collection.size();
                this.f25251l += size;
                return size > 0;
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.f25248i;
        int i2 = this.f25250k;
        List list = this.f25249j;
        switch (b) {
            case 0:
                bp5.m1241a(i, this);
                Object objRemove = list.remove(i + i2);
                this.f25251l--;
                return objRemove;
            default:
                lf5.m6802a(i, this);
                Object objRemove2 = list.remove(i + i2);
                this.f25251l--;
                return objRemove2;
        }
    }
}
