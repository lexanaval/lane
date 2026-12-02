package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class we3 {

    /* JADX INFO: renamed from: a */
    public final String f38610a;

    /* JADX INFO: renamed from: b */
    public final List f38611b;

    public we3(String str, List list) {
        Object next;
        String str2;
        str.getClass();
        list.getClass();
        this.f38610a = str;
        this.f38611b = list;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!z14.m12812k(((xe3) next).f40181a, "q"));
        xe3 xe3Var = (xe3) next;
        if (xe3Var == null || (str2 = xe3Var.f40182b) == null) {
            return;
        }
        try {
            if (tl8.m10337L(str2)) {
                Double.parseDouble(str2);
            }
        } catch (NumberFormatException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof we3)) {
            return false;
        }
        we3 we3Var = (we3) obj;
        return z14.m12812k(this.f38610a, we3Var.f38610a) && z14.m12812k(this.f38611b, we3Var.f38611b);
    }

    public final int hashCode() {
        return this.f38611b.hashCode() + (this.f38610a.hashCode() * 31);
    }

    public final String toString() {
        return "HeaderValue(value=" + this.f38610a + ", params=" + this.f38611b + ')';
    }
}
