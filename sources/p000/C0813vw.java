package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: vw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0813vw {

    /* JADX INFO: renamed from: a */
    public final Set f37695a;

    public C0813vw(Collection collection) {
        String str;
        collection.getClass();
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(yb1.m12566V(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            vd9 vd9VarM8844c = qp4.m8844c((String) it.next());
            String str2 = vd9VarM8844c.f36919i;
            eb9 eb9Var = vd9VarM8844c.f36928r;
            if (!r00.m9108q0(new String[]{"http", "https"}).contains(eb9Var.f7443i) || nl8.m7654p0(str2)) {
                fr2.m3618q("Failed requirement.");
                throw null;
            }
            String str3 = vd9VarM8844c.f36923m;
            if ((str3 != null && str3.length() != 0) || ((str = vd9VarM8844c.f36924n) != null && str.length() != 0)) {
                fr2.m3618q("Failed requirement.");
                throw null;
            }
            if (!r00.m9108q0(new String[]{"", "/"}).contains(vd9VarM8844c.m11001a()) || !vd9VarM8844c.f36921k.isEmpty() || vd9VarM8844c.f36922l.length() != 0) {
                fr2.m3618q("Failed requirement.");
                throw null;
            }
            String str4 = eb9Var.f7443i;
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(new C0776uw(vd9VarM8844c.m11002b(), str4, lowerCase));
        }
        this.f37695a = xb1.m12046Y0(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11147a(vd9 vd9Var) {
        vd9Var.getClass();
        String str = vd9Var.f36923m;
        if (str != null && str.length() != 0) {
            return false;
        }
        String str2 = vd9Var.f36924n;
        if (str2 != null && str2.length() != 0) {
            return false;
        }
        String str3 = vd9Var.f36928r.f7443i;
        String lowerCase = vd9Var.f36919i.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return this.f37695a.contains(new C0776uw(vd9Var.m11002b(), str3, lowerCase));
    }
}
