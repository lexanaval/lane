package p000;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class av7 implements Iterable {

    /* JADX INFO: renamed from: i */
    public xu7 f1723i;

    /* JADX INFO: renamed from: j */
    public xu7 f1724j;

    /* JADX INFO: renamed from: k */
    public final WeakHashMap f1725k = new WeakHashMap();

    /* JADX INFO: renamed from: l */
    public int f1726l = 0;

    /* JADX INFO: renamed from: a */
    public final Object m647a(hp5 hp5Var, lr4 lr4Var) {
        for (xu7 xu7Var = this.f1723i; xu7Var != null; xu7Var = xu7Var.f40918k) {
            if (xu7Var.f40916i.equals(hp5Var)) {
                return xu7Var.f40917j;
            }
        }
        xu7 xu7Var2 = new xu7(hp5Var, lr4Var);
        this.f1726l++;
        xu7 xu7Var3 = this.f1724j;
        if (xu7Var3 == null) {
            this.f1723i = xu7Var2;
            this.f1724j = xu7Var2;
            return null;
        }
        xu7Var3.f40918k = xu7Var2;
        xu7Var2.f40919l = xu7Var3;
        this.f1724j = xu7Var2;
        return null;
    }

    public final boolean equals(Object obj) {
        wu7 wu7Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof av7)) {
            return false;
        }
        av7 av7Var = (av7) obj;
        if (this.f1726l != av7Var.f1726l) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = av7Var.iterator();
        while (true) {
            wu7Var = (wu7) it;
            if (!wu7Var.hasNext()) {
                break;
            }
            wu7 wu7Var2 = (wu7) it2;
            if (!wu7Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) wu7Var.next();
            Object next = wu7Var2.next();
            if (entry == null) {
                if (next != null) {
                    return false;
                }
            } else if (!entry.equals(next)) {
                return false;
            }
        }
        return (wu7Var.hasNext() || ((wu7) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            wu7 wu7Var = (wu7) it;
            if (!wu7Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) wu7Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        xu7 xu7Var = this.f1723i;
        xu7 xu7Var2 = this.f1724j;
        wu7 wu7Var = new wu7();
        wu7Var.f39319i = xu7Var2;
        wu7Var.f39320j = xu7Var;
        this.f1725k.put(wu7Var, Boolean.FALSE);
        return wu7Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            wu7 wu7Var = (wu7) it;
            if (!wu7Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) wu7Var.next()).toString());
            if (wu7Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
