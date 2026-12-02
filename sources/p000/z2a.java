package p000;

import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z2a extends c3a {

    /* JADX INFO: renamed from: i */
    public final int f42772i;

    /* JADX INFO: renamed from: j */
    public final l1a f42773j;

    public z2a(l1a l1aVar) throws eb1 {
        l1aVar.getClass();
        this.f42773j = l1aVar;
        kc9 kc9VarMo3909h = l1aVar.entrySet().mo3909h();
        int i = 0;
        while (kc9VarMo3909h.hasNext()) {
            Map.Entry entry = (Map.Entry) kc9VarMo3909h.next();
            int iMo1551b = ((c3a) entry.getKey()).mo1551b();
            i = i < iMo1551b ? iMo1551b : i;
            int iMo1551b2 = ((c3a) entry.getValue()).mo1551b();
            if (i < iMo1551b2) {
                i = iMo1551b2;
            }
        }
        int i2 = i + 1;
        this.f42772i = i2;
        if (i2 > 8) {
            throw new eb1("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // p000.c3a
    /* JADX INFO: renamed from: a */
    public final int mo100a() {
        return c3a.m1549d((byte) -96);
    }

    @Override // p000.c3a
    /* JADX INFO: renamed from: b */
    public final int mo1551b() {
        return this.f42772i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int iCompareTo;
        c3a c3aVar = (c3a) obj;
        int iMo100a = c3aVar.mo100a();
        int iM1549d = c3a.m1549d((byte) -96);
        if (iM1549d != iMo100a) {
            return iM1549d - c3aVar.mo100a();
        }
        l1a l1aVar = ((z2a) c3aVar).f42773j;
        l1a l1aVar2 = this.f42773j;
        if (l1aVar2.f18952l.size() != l1aVar.f18952l.size()) {
            return l1aVar2.f18952l.size() - l1aVar.f18952l.size();
        }
        kc9 kc9VarMo3909h = l1aVar2.entrySet().mo3909h();
        kc9 kc9VarMo3909h2 = l1aVar.entrySet().mo3909h();
        do {
            if (!kc9VarMo3909h.hasNext() && !kc9VarMo3909h2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) kc9VarMo3909h.next();
            Map.Entry entry2 = (Map.Entry) kc9VarMo3909h2.next();
            int iCompareTo2 = ((c3a) entry.getKey()).compareTo((c3a) entry2.getKey());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            iCompareTo = ((c3a) entry.getValue()).compareTo((c3a) entry2.getValue());
        } while (iCompareTo == 0);
        return iCompareTo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z2a.class == obj.getClass()) {
            return this.f42773j.equals(((z2a) obj).f42773j);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(c3a.m1549d((byte) -96)), this.f42773j});
    }

    public final String toString() {
        l1a l1aVar = this.f42773j;
        if (l1aVar.isEmpty()) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kc9 kc9VarMo3909h = l1aVar.entrySet().mo3909h();
        while (kc9VarMo3909h.hasNext()) {
            Map.Entry entry = (Map.Entry) kc9VarMo3909h.next();
            linkedHashMap.put(((c3a) entry.getKey()).toString().replace("\n", "\n  "), ((c3a) entry.getValue()).toString().replace("\n", "\n  "));
        }
        kj7 kj7Var = new kj7((byte) 14);
        StringBuilder sb = new StringBuilder("{\n  ");
        try {
            cr4.m2064C(sb, linkedHashMap.entrySet().iterator(), kj7Var);
            sb.append("\n}");
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
