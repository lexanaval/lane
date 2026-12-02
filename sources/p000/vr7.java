package p000;

import com.skiy.lane.activity.ActivityDatabase;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vr7 {

    /* JADX INFO: renamed from: a */
    public final so1 f37486a;

    /* JADX INFO: renamed from: b */
    public final C0047b6 f37487b;

    /* JADX INFO: renamed from: c */
    public final xf5 f37488c;

    /* JADX INFO: renamed from: d */
    public String f37489d;

    /* JADX INFO: renamed from: e */
    public C0565p7 f37490e;

    public vr7(ActivityDatabase activityDatabase) {
        f22 f22Var = p92.f26968a;
        f22Var.getClass();
        this.f37486a = f22Var;
        this.f37487b = activityDatabase.mo1974l();
        this.f37488c = new xf5();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [nn1, q56] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX INFO: renamed from: a */
    public final Object m11101a(String str, pn1 pn1Var) {
        ur7 ur7Var;
        C0565p7 c0565p7;
        C0677s7 c0677s7;
        t06 t06Var;
        if (pn1Var instanceof ur7) {
            ur7Var = (ur7) pn1Var;
            int i = ur7Var.f36057o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ur7Var.f36057o = i - Integer.MIN_VALUE;
            } else {
                ur7Var = new ur7(this, pn1Var);
            }
        } else {
            ur7Var = new ur7(this, pn1Var);
        }
        Object objM2474P = ur7Var.f36055m;
        int i2 = ur7Var.f36057o;
        q56 q56Var = 0;
        q56Var = 0;
        if (i2 == 0) {
            yy4.m12769w(objM2474P);
            if (z14.m12812k(this.f37489d, str) && (c0565p7 = this.f37490e) != null) {
                return c0565p7;
            }
            ur7Var.f36054l = str;
            ur7Var.f36057o = 1;
            C0047b6 c0047b6 = this.f37487b;
            objM2474P = ds7.m2474P(ur7Var, new C0007a6(c0047b6, str, q56Var, (byte) 0), c0047b6.f2159a);
            ap1 ap1Var = ap1.f1423i;
            if (objM2474P == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = ur7Var.f36054l;
            yy4.m12769w(objM2474P);
        }
        bi8 bi8Var = (bi8) objM2474P;
        C0452m5 c0452m5 = bi8Var.f2705b;
        int i3 = 7;
        if (c0452m5 != null) {
            String str2 = c0452m5.f20864b;
            try {
                try {
                    l54 l54Var = AbstractC0454m7.f20948a;
                    l54Var.getClass();
                    c0677s7 = (C0677s7) l54Var.m2762b(C0677s7.Companion.serializer(), str2);
                } catch (m48 unused) {
                    c0677s7 = new C0677s7(q56Var, i3);
                }
            } catch (m48 unused2) {
                l54 l54Var2 = AbstractC0454m7.f20948a;
                l54Var2.getClass();
                c0677s7 = new C0677s7((q56) l54Var2.m2762b(q56.Companion.serializer(), str2), 6);
            }
            if (c0677s7 == null) {
                c0677s7 = new C0677s7(q56Var, i3);
            }
        } else {
            c0677s7 = new C0677s7(q56Var, i3);
        }
        List<C0564p6> list = bi8Var.f2704a;
        ArrayList arrayList = new ArrayList();
        for (C0564p6 c0564p6 : list) {
            String str3 = c0564p6.f26864d;
            String str4 = c0564p6.f26861a;
            try {
                t06Var = (t06) AbstractC0454m7.f20948a.m2762b(t06.Companion.serializer(), str3);
            } catch (m48 unused3) {
                t06Var = null;
            }
            if (t06Var == null) {
                t06Var = null;
            } else if (t06Var instanceof m06) {
                if (!z14.m12812k(((m06) t06Var).f20643a.mo3486b(), str4)) {
                    t06Var = null;
                }
            } else if (t06Var instanceof p06) {
                iz7 iz7Var = ((p06) t06Var).f26555a;
                if (!z14.m12812k(iz7Var.f15439e, str4) || iz7Var.f15441g == null) {
                    t06Var = null;
                }
            } else {
                if (!(t06Var instanceof s06)) {
                    fr2.m3615n();
                    return null;
                }
                if (!z14.m12812k(((s06) t06Var).f31384a, str4)) {
                    t06Var = null;
                }
            }
            if (t06Var != null) {
                arrayList.add(t06Var);
            }
        }
        q56 q56Var2 = c0677s7.f31712a;
        if (q56Var2 != null && z14.m12812k(q56Var2.f28382a, str)) {
            q56Var = q56Var2;
        }
        List list2 = c0677s7.f31713b;
        List list3 = c0677s7.f31714c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list3) {
            if (z14.m12812k(((q56) obj).f28382a, str)) {
                arrayList2.add(obj);
            }
        }
        C0565p7 c0565p8 = new C0565p7(arrayList, q56Var, list2, arrayList2);
        this.f37489d = str;
        this.f37490e = c0565p8;
        return c0565p8;
    }

    /* JADX INFO: renamed from: b */
    public final Object m11102b(String str, C0565p7 c0565p7, nn1 nn1Var) {
        Object objM2782O = e65.m2782O(this.f37486a, new cd0((Object) this, (Object) c0565p7, (Object) str, (nn1) null, (byte) 5), nn1Var);
        return objM2782O == ap1.f1423i ? objM2782O : dc9.f5870a;
    }
}
