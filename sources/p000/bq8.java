package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bq8 {

    /* JADX INFO: renamed from: a */
    public final String f3134a;

    /* JADX INFO: renamed from: b */
    public final boolean f3135b;

    /* JADX INFO: renamed from: c */
    public final List f3136c;

    /* JADX INFO: renamed from: d */
    public final List f3137d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public bq8(String str, boolean z, List list, List list2) {
        str.getClass();
        this.f3134a = str;
        this.f3135b = z;
        this.f3136c = list;
        this.f3137d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                list2.add("ASC");
            }
        }
        this.f3137d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bq8) {
            bq8 bq8Var = (bq8) obj;
            String str = bq8Var.f3134a;
            if (this.f3135b == bq8Var.f3135b && this.f3136c.equals(bq8Var.f3136c) && z14.m12812k(this.f3137d, bq8Var.f3137d)) {
                String str2 = this.f3134a;
                return ul8.m10761Y(str2, "index_", false) ? ul8.m10761Y(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f3134a;
        return this.f3137d.hashCode() + wv8.m11682a((((ul8.m10761Y(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f3135b ? 1 : 0)) * 31, 31, this.f3136c);
    }

    public final String toString() {
        return ol8.m8083I(ol8.m8085K("\n            |Index {\n            |   name = '" + this.f3134a + "',\n            |   unique = '" + this.f3135b + "',\n            |   columns = {" + cr4.m2083t(this.f3136c) + "\n            |   orders = {" + cr4.m2082s(this.f3137d) + "\n            |}\n        "));
    }
}
