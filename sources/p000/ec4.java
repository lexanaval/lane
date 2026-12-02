package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ec4 {

    /* JADX INFO: renamed from: a */
    public static final we2 f7506a = new we2(new dc4((byte) 0), (byte) 1);

    /* JADX INFO: renamed from: a */
    public static final String m2880a(dl8 dl8Var, Object[] objArr, k93 k93Var) {
        Object rh6Var;
        dl8 dl8Var2;
        String str;
        dl8Var.getClass();
        k93Var.m6061a0(772792340, k93Var.m6078j(f7506a));
        int length = objArr.length;
        Object obj = ti1.f33974a;
        if (length == 0) {
            k93Var.m6065c0(772794368);
            Object objM3746d0 = fy4.m3746d0(tp7.f34510a, k93Var);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == obj) {
                objM6051Q = new sk8((byte) 7);
                k93Var.m6083l0(objM6051Q);
            }
            w73 w73Var = (w73) objM6051Q;
            boolean zM6070f = k93Var.m6070f(dl8Var) | k93Var.m6074h(objM3746d0);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f || objM6051Q2 == obj) {
                objM6051Q2 = new j27(dl8Var, objM3746d0, (nn1) null, (byte) 15);
                k93Var.m6083l0(objM6051Q2);
            }
            str = (String) sd5.m9722H(dl8Var, w73Var, (m83) objM6051Q2, k93Var).getValue();
        } else {
            k93Var.m6065c0(772795341);
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Object objM3746d1 = fy4.m3746d0(tp7.f34510a, k93Var);
            ArrayList arrayList = new ArrayList(objArrCopyOf.length);
            for (Object obj2 : objArrCopyOf) {
                arrayList.add(obj2.toString());
            }
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = new sk8((byte) 6);
                k93Var.m6083l0(objM6051Q3);
            }
            w73 w73Var2 = (w73) objM6051Q3;
            boolean zM6070f2 = k93Var.m6070f(dl8Var) | k93Var.m6074h(arrayList) | k93Var.m6074h(objM3746d1);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q4 == obj) {
                dl8Var2 = dl8Var;
                rh6Var = new rh6(dl8Var2, arrayList, objM3746d1, null, (byte) 10);
                k93Var.m6083l0(rh6Var);
            } else {
                rh6Var = objM6051Q4;
                dl8Var2 = dl8Var;
            }
            str = (String) sd5.m9723I(dl8Var2, arrayList, w73Var2, (m83) rh6Var, k93Var).getValue();
        }
        k93Var.m6090p(false);
        k93Var.m6090p(false);
        return str;
    }
}
