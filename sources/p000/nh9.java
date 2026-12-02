package p000;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nh9 {

    /* JADX INFO: renamed from: a */
    public static final long f23839a = ol1.m8072b(0, 0, 0, 0, 5);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f23840b = 0;

    /* JADX INFO: renamed from: a */
    public static final l80 m7509a(k93 k93Var) {
        if (!((Boolean) k93Var.m6078j(xz3.f41080a)).booleanValue()) {
            k93Var.m6065c0(2019088453);
            k93Var.m6090p(false);
            return null;
        }
        k93Var.m6065c0(2019030948);
        l80 l80Var = (l80) k93Var.m6078j(yr4.f42278a);
        k93Var.m6090p(false);
        return l80Var;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    /* JADX INFO: renamed from: b */
    public static final qb8 m7510b(um1 um1Var, k93 k93Var) {
        Object obj;
        Object obj2;
        boolean zM12812k = z14.m12812k(um1Var, tm1.f34375e);
        boolean zM6072g = k93Var.m6072g(zM12812k);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6072g) {
            if (zM12812k) {
                obj = qb8.f28581g;
            } else {
                ql1 ql1Var = new ql1();
                ql1Var.f28934i = f23839a;
                ql1Var.f28935j = new ArrayList();
                obj = ql1Var;
            }
            Object obj3 = obj;
            k93Var.m6083l0(obj3);
            obj2 = obj3;
        } else {
            obj2 = objM6051Q;
            if (objM6051Q == ti1.f33974a) {
                if (zM12812k) {
                    obj = qb8.f28581g;
                } else {
                    ql1 ql1Var2 = new ql1();
                    ql1Var2.f28934i = f23839a;
                    ql1Var2.f28935j = new ArrayList();
                    obj = ql1Var2;
                }
                Object obj4 = obj;
                k93Var.m6083l0(obj4);
                obj2 = obj4;
            }
        }
        return (qb8) obj2;
    }

    /* JADX INFO: renamed from: c */
    public static final br3 m7511c(Object obj, k93 k93Var) {
        k93Var.m6065c0(1319639034);
        if (obj instanceof br3) {
            k93Var.m6065c0(1530875884);
            br3 br3Var = (br3) obj;
            k93Var.m6090p(false);
            k93Var.m6090p(false);
            return br3Var;
        }
        k93Var.m6065c0(1530915130);
        Context context = (Context) k93Var.m6078j(AbstractC0097ck.f4513b);
        boolean zM6070f = k93Var.m6070f(context) | k93Var.m6070f(obj);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            yq3 yq3Var = new yq3(context);
            yq3Var.f42225c = obj;
            objM6051Q = yq3Var.m12708a();
            k93Var.m6083l0(objM6051Q);
        }
        br3 br3Var2 = (br3) objM6051Q;
        k93Var.m6090p(false);
        k93Var.m6090p(false);
        return br3Var2;
    }

    /* JADX INFO: renamed from: d */
    public static final long m7512d(long j) {
        return (((long) j15.m5435C(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) j15.m5435C(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
    }

    /* JADX INFO: renamed from: e */
    public static void m7513e(String str) {
        throw new IllegalArgumentException(wv8.m11687f("Unsupported type: ", str, ". ", ml1.m7224l("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }

    /* JADX INFO: renamed from: f */
    public static final void m7514f(br3 br3Var) {
        Object obj = br3Var.f3158b;
        if (obj instanceof yq3) {
            fr2.m3618q("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
            return;
        }
        if (obj instanceof C0765ul) {
            m7513e("ImageBitmap");
            throw null;
        }
        if (obj instanceof pr3) {
            m7513e("ImageVector");
            throw null;
        }
        if (obj instanceof lx5) {
            m7513e("Painter");
            throw null;
        }
        if (br3Var.f3159c != null) {
            fr2.m3618q("request.target must be null.");
        } else {
            if (((qn4) C0863x8.m11932G(br3Var, er3.f8262e)) == null) {
                return;
            }
            fr2.m3618q("request.lifecycle must be null.");
        }
    }
}
