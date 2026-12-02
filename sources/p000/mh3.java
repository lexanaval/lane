package p000;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mh3 {

    /* JADX INFO: renamed from: a */
    public int f22233a;

    /* JADX INFO: renamed from: b */
    public int f22234b;

    /* JADX INFO: renamed from: c */
    public boolean f22235c;

    /* JADX INFO: renamed from: d */
    public Object f22236d;

    /* JADX INFO: renamed from: e */
    public Serializable f22237e;

    /* JADX INFO: renamed from: f */
    public final Object f22238f;

    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Serializable, java.util.List[]] */
    public mh3(rv6 rv6Var, List list) {
        this.f22238f = rv6Var;
        this.f22236d = list;
        this.f22237e = new List[list.size()];
        if (list.isEmpty()) {
            vy3.m11157a("NestedPrefetchController shouldn't be created with no states");
        }
    }

    public mh3() {
        this.f22235c = true;
        this.f22238f = new LinkedHashSet();
    }
}
