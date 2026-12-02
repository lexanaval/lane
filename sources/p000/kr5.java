package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kr5 implements bf3 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ af3 f18508c;

    public kr5(af3 af3Var) {
        this.f18508c = af3Var;
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: a */
    public final Set mo5729a() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        af3 af3Var = this.f18508c;
        int size = af3Var.size();
        for (int i = 0; i < size; i++) {
            String strM8852k = qp4.m8852k(af3Var, i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strM8852k.toLowerCase(locale);
            lowerCase.getClass();
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(qp4.m8854m(af3Var, i));
        }
        return treeMap.entrySet();
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: c */
    public final boolean mo5731c() {
        return true;
    }

    @Override // p000.jl8
    /* JADX INFO: renamed from: d */
    public final List mo5732d(String str) {
        str.getClass();
        List listM275c = this.f18508c.m275c(str);
        if (listM275c.isEmpty()) {
            return null;
        }
        return listM275c;
    }

    @Override // p000.jl8
    public final Set names() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        af3 af3Var = this.f18508c;
        int size = af3Var.size();
        for (int i = 0; i < size; i++) {
            treeSet.add(qp4.m8852k(af3Var, i));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }
}
