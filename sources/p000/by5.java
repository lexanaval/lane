package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class by5 {

    /* JADX INFO: renamed from: a */
    public final List f3444a;

    /* JADX INFO: renamed from: b */
    public int f3445b;

    public by5(int i, ArrayList arrayList) {
        this.f3444a = (i & 1) != 0 ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: a */
    public Object mo1371a(p91 p91Var) throws ri0 {
        List list = this.f3444a;
        if (list.size() > 0) {
            return list.get(0);
        }
        StringBuilder sb = new StringBuilder("Can't get injected parameter #0 from ");
        sb.append(this);
        String strM8660a = q64.m8660a(p91Var);
        sb.append(" for type '");
        sb.append(strM8660a);
        sb.append('\'');
        throw new ri0(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a A[RETURN] */
    /* JADX INFO: renamed from: b */
    public Object mo1372b(p91 p91Var) {
        p91Var.getClass();
        List list = this.f3444a;
        if (list.isEmpty()) {
            return null;
        }
        Object obj = list.get(this.f3445b);
        if (!p91Var.m8339e(obj)) {
            obj = null;
        }
        if (obj == null) {
            obj = null;
        }
        if (obj != null && this.f3445b < list.size() - 1) {
            this.f3445b++;
        }
        if (obj != null) {
            return obj;
        }
        for (Object obj2 : list) {
            if (p91Var.m8339e(obj2)) {
                if (obj2 == null) {
                    return null;
                }
                return obj2;
            }
        }
        obj2 = null;
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof by5) {
            return this.f3444a.equals(((by5) obj).f3444a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3444a.hashCode() * 31;
    }

    public final String toString() {
        return "DefinitionParameters" + xb1.m12040T0(this.f3444a);
    }
}
