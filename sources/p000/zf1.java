package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zf1 {

    /* JADX INFO: renamed from: a */
    public final String f43276a;

    /* JADX INFO: renamed from: b */
    public final Set f43277b;

    /* JADX INFO: renamed from: c */
    public final Set f43278c;

    /* JADX INFO: renamed from: d */
    public final boolean f43279d;

    /* JADX INFO: renamed from: e */
    public final boolean f43280e;

    /* JADX INFO: renamed from: f */
    public final qg1 f43281f;

    /* JADX INFO: renamed from: g */
    public final Set f43282g;

    /* JADX WARN: Multi-variable type inference failed */
    public zf1(String str, Set set, Set set2, int i, int i2, qg1 qg1Var, Set set3) {
        this.f43276a = str;
        this.f43277b = Collections.unmodifiableSet(set);
        this.f43278c = Collections.unmodifiableSet(set2);
        this.f43279d = i;
        this.f43280e = i2;
        this.f43281f = qg1Var;
        this.f43282g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: renamed from: a */
    public static yf1 m12926a(qd7 qd7Var) {
        return new yf1(qd7Var, new qd7[0]);
    }

    /* JADX INFO: renamed from: b */
    public static zf1 m12927b(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qd7.m8700a(cls));
        for (Class cls2 : clsArr) {
            qu4.m8953i(cls2, "Null interface");
            hashSet.add(qd7.m8700a(cls2));
        }
        return new zf1(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new xf1(obj, (byte) 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f43277b.toArray()) + ">{" + (this.f43279d ? 1 : 0) + ", type=" + (this.f43280e ? 1 : 0) + ", deps=" + Arrays.toString(this.f43278c.toArray()) + "}";
    }
}
