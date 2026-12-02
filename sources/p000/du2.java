package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class du2 {

    /* JADX INFO: renamed from: a */
    public final o64 f6695a;

    /* JADX INFO: renamed from: b */
    public final hz5 f6696b;

    /* JADX INFO: renamed from: c */
    public final so1 f6697c;

    /* JADX INFO: renamed from: d */
    public final xf5 f6698d;

    /* JADX INFO: renamed from: e */
    public final l54 f6699e;

    public du2(o64 o64Var, hz5 hz5Var, so1 so1Var) {
        o64Var.getClass();
        so1Var.getClass();
        this.f6695a = o64Var;
        this.f6696b = hz5Var;
        this.f6697c = so1Var;
        this.f6698d = new xf5();
        this.f6699e = yb4.m12578h(new iq2((byte) 5));
    }

    /* JADX INFO: renamed from: b */
    public static String m2527b(String str) {
        k41 k41Var = k41.f17258l;
        return C0769up.m10779s(str).mo1485c("SHA-256").mo1487e() + ".json";
    }

    /* JADX INFO: renamed from: a */
    public final Object m2528a(zo8 zo8Var) {
        o64 o64Var = this.f6695a;
        try {
            List listMo3981w = o64Var.mo3981w(this.f6696b);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listMo3981w;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hz5 hz5Var = (hz5) obj;
                qo1 qo1Var = zo8Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                String strM4801b = hz5Var.m4801b();
                if (strM4801b.length() == 69 && ul8.m10754R(strM4801b, ".json", false)) {
                    String strM7637J0 = nl8.m7637J0(64, strM4801b);
                    int i2 = 0;
                    while (true) {
                        if (i2 < strM7637J0.length()) {
                            char cCharAt = strM7637J0.charAt(i2);
                            if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                                break;
                            }
                            i2++;
                        } else {
                            try {
                                au2 au2VarMo3974B = o64Var.mo3974B(hz5Var);
                                if (au2VarMo3974B == null || !au2VarMo3974B.f1679b || ((hz5) au2VarMo3974B.f1681d) != null) {
                                    break;
                                }
                                arrayList.add(obj);
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (IOException unused2) {
            return wn2.f38991i;
        }
    }

    /* JADX INFO: renamed from: c */
    public final rf1 m2529c(hz5 hz5Var) {
        Throwable th;
        String strM9460J;
        try {
            l54 l54Var = this.f6699e;
            ze8 ze8VarMo3977K = this.f6695a.mo3977K(hz5Var);
            s01 s01Var = new s01();
            try {
                s01Var.m9465Y(ze8VarMo3977K);
                strM9460J = s01Var.m9460J();
                try {
                    ze8VarMo3977K.close();
                    s01Var.m9472f();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    ze8VarMo3977K.close();
                    s01Var.m9472f();
                } catch (Throwable th4) {
                    kf2.m6228h(th3, th4);
                }
                th = th3;
                strM9460J = null;
            }
            if (th != null) {
                throw th;
            }
            rf1 rf1Var = (rf1) l54Var.m2762b(rf1.Companion.serializer(), strM9460J);
            if (nl8.m7654p0(rf1Var.f30400a) || nl8.m7654p0(rf1Var.f30401b) || !hz5Var.m4801b().equals(m2527b(rf1Var.f30400a))) {
                return null;
            }
            return rf1Var;
        } catch (IOException | m48 unused) {
            return null;
        }
    }
}
