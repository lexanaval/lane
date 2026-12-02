package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pg7 {

    /* JADX INFO: renamed from: a */
    public final zj5 f27256a;

    /* JADX INFO: renamed from: b */
    public final v57 f27257b;

    /* JADX INFO: renamed from: c */
    public final v57 f27258c;

    /* JADX INFO: renamed from: d */
    public final v57 f27259d;

    /* JADX INFO: renamed from: e */
    public final v57 f27260e;

    /* JADX INFO: renamed from: f */
    public final c52 f27261f;

    /* JADX INFO: renamed from: g */
    public final xf5 f27262g;

    /* JADX INFO: renamed from: h */
    public final LinkedHashMap f27263h;

    public pg7(C0715t8 c0715t8) {
        zj5 zj5Var = new zj5(c0715t8, (byte) 23);
        v57 v57Var = new v57(0, c0715t8, C0715t8.class, "newEventId", "newEventId()Ljava/lang/String;", 0, (byte) 21);
        v57 v57Var2 = new v57(0, c0715t8, C0715t8.class, "nowMs", "nowMs()J", 0, (byte) 22);
        v57 v57Var3 = new v57(0, c0715t8, C0715t8.class, "currentOwnerKey", "currentOwnerKey()Ljava/lang/String;", 0, (byte) 23);
        v57 v57Var4 = new v57(0, c0715t8, C0715t8.class, "captureAdmissionIdentity", "captureAdmissionIdentity()Lcom/skiy/lane/activity/ActivityAdmissionIdentity;", 0, (byte) 20);
        c52 c52Var = new c52(c0715t8, null, (byte) 1);
        this.f27256a = zj5Var;
        this.f27257b = v57Var;
        this.f27258c = v57Var2;
        this.f27259d = v57Var3;
        this.f27260e = v57Var4;
        this.f27261f = c52Var;
        this.f27262g = new xf5();
        this.f27263h = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final ig7 m8420a() {
        C0785v4 c0785v4;
        String str = (String) this.f27259d.mo240b();
        if (str != null) {
            String str2 = ((C0715t8) this.f27256a.f43463j).f33509j;
            if (nl8.m7654p0(str2)) {
                str2 = null;
            }
            if (str2 != null && (c0785v4 = (C0785v4) this.f27260e.mo240b()) != null && c0785v4.f36515a.equals(str)) {
                return new ig7(str, str2, c0785v4);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m8421b(nn1 nn1Var) {
        ng7 ng7Var;
        xf5 xf5Var;
        if (nn1Var instanceof ng7) {
            ng7Var = (ng7) nn1Var;
            int i = ng7Var.f23807o;
            if ((i & Integer.MIN_VALUE) != 0) {
                ng7Var.f23807o = i - Integer.MIN_VALUE;
            } else {
                ng7Var = new ng7(this, nn1Var);
            }
        } else {
            ng7Var = new ng7(this, nn1Var);
        }
        Object obj = ng7Var.f23805m;
        int i2 = ng7Var.f23807o;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xf5 xf5Var2 = this.f27262g;
            ng7Var.f23804l = xf5Var2;
            ng7Var.f23807o = 1;
            Object objMo11012f = xf5Var2.mo11012f(ng7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xf5Var = ng7Var.f23804l;
            yy4.m12769w(obj);
        }
        try {
            this.f27263h.clear();
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010f A[Catch: all -> 0x0119, TryCatch #0 {all -> 0x0119, blocks: (B:13:0x0035, B:48:0x0107, B:50:0x010f, B:51:0x0111), top: B:62:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: c */
    public final Object m8422c(String str, String str2, ri7 ri7Var, long j, ig7 ig7Var, pn1 pn1Var) throws Throwable {
        og7 og7Var;
        long j2;
        String str3;
        xf5 xf5Var;
        String str4;
        xf5 xf5Var2;
        Object obj;
        lg7 lg7Var;
        ri7 ri7Var2 = ri7Var;
        ig7 ig7Var2 = ig7Var;
        if (pn1Var instanceof og7) {
            og7Var = (og7) pn1Var;
            int i = og7Var.f25366u;
            if ((i & Integer.MIN_VALUE) != 0) {
                og7Var.f25366u = i - Integer.MIN_VALUE;
            } else {
                og7Var = new og7(this, pn1Var);
            }
        } else {
            og7Var = new og7(this, pn1Var);
        }
        Object objMo25g = og7Var.f25364s;
        int i2 = og7Var.f25366u;
        boolean zBooleanValue = true;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objMo25g);
                if (ig7Var2 == null || j < 1000 || nl8.m7654p0(str) || nl8.m7654p0(str2) || ri7Var2.f30602b < 0 || nl8.m7654p0(ri7Var2.f30601a)) {
                    return Boolean.FALSE;
                }
                og7Var.f25357l = str;
                og7Var.f25358m = str2;
                og7Var.f25359n = ri7Var2;
                og7Var.f25360o = ig7Var2;
                xf5 xf5Var3 = this.f27262g;
                og7Var.f25361p = xf5Var3;
                og7Var.f25363r = j;
                og7Var.f25366u = 1;
                if (xf5Var3.mo11012f(og7Var) != ap1Var) {
                    j2 = j;
                    str3 = str;
                    xf5Var = xf5Var3;
                    str4 = str2;
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lg7Var = og7Var.f25362q;
                xf5Var2 = og7Var.f25361p;
                try {
                    yy4.m12769w(objMo25g);
                    zBooleanValue = ((Boolean) objMo25g).booleanValue();
                    if (zBooleanValue) {
                        lg7Var.f19742a = null;
                    }
                    Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                    xf5Var2.mo11013g(null);
                    return boolValueOf;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            long j3 = og7Var.f25363r;
            xf5Var = og7Var.f25361p;
            ig7Var2 = og7Var.f25360o;
            ri7 ri7Var3 = og7Var.f25359n;
            str4 = og7Var.f25358m;
            str3 = og7Var.f25357l;
            yy4.m12769w(objMo25g);
            j2 = j3;
            ri7Var2 = ri7Var3;
            if (z14.m12812k(ig7Var2, m8420a())) {
                mg7 mg7Var = new mg7(ig7Var2, str3, str4, ri7Var2.f30602b);
                LinkedHashMap linkedHashMap = this.f27263h;
                Object obj2 = linkedHashMap.get(mg7Var);
                if (obj2 == null) {
                    qh7 qh7Var = new qh7((String) this.f27257b.mo240b(), ig7Var2.f14548b, ((Number) this.f27258c.mo240b()).longValue(), ri7Var2.f30601a, j2);
                    lg7 lg7Var2 = new lg7();
                    lg7Var2.f19742a = qh7Var;
                    linkedHashMap.put(mg7Var, lg7Var2);
                    obj = lg7Var2;
                } else {
                    obj = obj2;
                }
                lg7 lg7Var3 = (lg7) obj;
                qh7 qh7Var2 = lg7Var3.f19742a;
                if (qh7Var2 != null) {
                    c52 c52Var = this.f27261f;
                    og7Var.f25357l = null;
                    og7Var.f25358m = null;
                    og7Var.f25359n = null;
                    og7Var.f25360o = null;
                    og7Var.f25361p = xf5Var;
                    og7Var.f25362q = lg7Var3;
                    og7Var.f25363r = j2;
                    og7Var.f25366u = 2;
                    objMo25g = c52Var.mo25g(qh7Var2, ig7Var2, og7Var);
                    if (objMo25g != ap1Var) {
                        lg7Var = lg7Var3;
                        xf5Var2 = xf5Var;
                        zBooleanValue = ((Boolean) objMo25g).booleanValue();
                        if (zBooleanValue) {
                            lg7Var.f19742a = null;
                        }
                    }
                    return ap1Var;
                }
                Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
                xf5Var2.mo11013g(null);
                return boolValueOf2;
            }
            zBooleanValue = false;
            xf5Var2 = xf5Var;
            Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue);
            xf5Var2.mo11013g(null);
            return boolValueOf3;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }
}
