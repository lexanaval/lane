package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rt1 {

    /* JADX INFO: renamed from: c */
    public static final n21 f31112c = new n21(new qt1((byte) 0), zh5.f43396i);

    /* JADX INFO: renamed from: d */
    public static final rt1 f31113d;

    /* JADX INFO: renamed from: e */
    public static final String f31114e;

    /* JADX INFO: renamed from: f */
    public static final String f31115f;

    /* JADX INFO: renamed from: a */
    public final fl7 f31116a;

    /* JADX INFO: renamed from: b */
    public final long f31117b;

    static {
        js3 js3Var = ms3.f22705j;
        f31113d = new rt1(fl7.f9570m, 0L);
        String str = fh9.f9454a;
        f31114e = "0";
        f31115f = "1";
    }

    public rt1(fl7 fl7Var, long j) {
        js3 js3Var = ms3.f22705j;
        n21 n21Var = f31112c;
        n21Var.getClass();
        Collection collection = fl7Var;
        if (fl7Var == null) {
            js3 js3VarListIterator = fl7Var.listIterator(0);
            ArrayList arrayList = new ArrayList();
            js3VarListIterator.getClass();
            while (js3VarListIterator.hasNext()) {
                arrayList.add(js3VarListIterator.next());
            }
            collection = arrayList;
        }
        Object[] array = collection.toArray();
        fy4.m3731Q(array);
        Arrays.sort(array, n21Var);
        this.f31116a = ms3.m7320j(array.length, array);
        this.f31117b = j;
    }
}
