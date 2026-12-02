package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t26 {

    /* JADX INFO: renamed from: e */
    public static final ArrayList f33277e = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final hn2 f33278a;

    /* JADX INFO: renamed from: b */
    public final xo4 f33279b;

    /* JADX INFO: renamed from: c */
    public List f33280c;

    /* JADX INFO: renamed from: d */
    public boolean f33281d;

    public t26(hn2 hn2Var, xo4 xo4Var) {
        hn2Var.getClass();
        ArrayList arrayList = f33277e;
        arrayList.getClass();
        if ((arrayList instanceof s64) && !(arrayList instanceof u64)) {
            o99.m7850U(arrayList, "kotlin.collections.MutableList");
            throw null;
        }
        this.f33278a = hn2Var;
        this.f33279b = xo4Var;
        this.f33280c = arrayList;
        this.f33281d = true;
        if (arrayList.isEmpty()) {
            return;
        }
        fr2.m3619r("The shared empty array list has been modified");
        throw null;
    }

    public final String toString() {
        return "Phase `" + this.f33278a.f13054j + "`, " + this.f33280c.size() + " handlers";
    }
}
