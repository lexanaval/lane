package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c22 implements op7 {

    /* JADX INFO: renamed from: a */
    public final tx9 f3549a;

    /* JADX INFO: renamed from: b */
    public final nx1 f3550b;

    /* JADX INFO: renamed from: c */
    public final C0850ww f3551c;

    /* JADX INFO: renamed from: d */
    public final C0557p f3552d;

    /* JADX INFO: renamed from: e */
    public final C0850ww f3553e;

    /* JADX INFO: renamed from: f */
    public final h84 f3554f;

    /* JADX INFO: renamed from: g */
    public final l54 f3555g;

    /* JADX INFO: renamed from: h */
    public final xf5 f3556h;

    /* JADX INFO: renamed from: i */
    public t12 f3557i;

    /* JADX INFO: renamed from: j */
    public long f3558j;

    /* JADX INFO: renamed from: k */
    public final mg8 f3559k;

    public c22(tx9 tx9Var, id0 id0Var, nx1 nx1Var, h84 h84Var) {
        C0850ww c0850ww = new C0850ww(id0Var, (byte) 15);
        C0557p c0557p = new C0557p(1, id0Var, ld0.class, "authorizationForSession", "authorizationForSession(Lcom/skiy/lane/data/repository/AuthRepository;Ljava/lang/String;)Ljava/lang/String;", 1, (byte) 27);
        C0850ww c0850ww2 = new C0850ww(id0Var, (byte) 16);
        this.f3549a = tx9Var;
        this.f3550b = nx1Var;
        this.f3551c = c0850ww;
        this.f3552d = c0557p;
        this.f3553e = c0850ww2;
        this.f3554f = h84Var;
        this.f3555g = yb4.m12578h(new xp1((byte) 10));
        this.f3556h = new xf5();
        this.f3559k = a25.m51e(null);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1436c(fp7 fp7Var) {
        if (fp7Var.f9774a != 1 || nl8.m7654p0(fp7Var.f9775b)) {
            return false;
        }
        List<cp7> list = fp7Var.f9776c;
        if (list == null || !list.isEmpty()) {
            for (cp7 cp7Var : list) {
                if (nl8.m7654p0(cp7Var.f4912a) || nl8.m7654p0(cp7Var.f4913b) || nl8.m7654p0(cp7Var.f4914c)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m1437a(v02 v02Var, pn1 pn1Var) {
        u12 u12Var;
        l54 l54Var;
        cp7 cp7Var;
        if (pn1Var instanceof u12) {
            u12Var = (u12) pn1Var;
            int i = u12Var.f34965o;
            if ((i & Integer.MIN_VALUE) != 0) {
                u12Var.f34965o = i - Integer.MIN_VALUE;
            } else {
                u12Var = new u12(this, pn1Var);
            }
        } else {
            u12Var = new u12(this, pn1Var);
        }
        Object objM6230j = u12Var.f34963m;
        int i2 = u12Var.f34965o;
        l54 l54Var2 = this.f3555g;
        if (i2 == 0) {
            yy4.m12769w(objM6230j);
            u12Var.f34962l = l54Var2;
            u12Var.f34965o = 1;
            objM6230j = kf2.m6230j(v02Var, z81.f43002a, u12Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM6230j == ap1Var) {
                return ap1Var;
            }
            l54Var = l54Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l54Var = u12Var.f34962l;
            yy4.m12769w(objM6230j);
        }
        l54Var.getClass();
        ip7 ip7Var = (ip7) l54Var.m2762b(ip7.Companion.serializer(), (String) objM6230j);
        int i3 = ip7Var.f15003a;
        String str = ip7Var.f15004b;
        if (i3 != 1 || nl8.m7654p0(str)) {
            px7.m8574k("Invalid preload manifest");
            return null;
        }
        List list = ip7Var.f15005c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                Object objM2761a = l54Var2.m2761a(cp7.Companion.serializer(), (b54) it.next());
                cp7 cp7Var2 = (cp7) objM2761a;
                if (nl8.m7654p0(cp7Var2.f4912a) || nl8.m7654p0(cp7Var2.f4913b) || nl8.m7654p0(cp7Var2.f4914c)) {
                    objM2761a = null;
                }
                cp7Var = (cp7) objM2761a;
            } catch (m48 unused) {
                cp7Var = null;
            }
            if (cp7Var != null) {
                arrayList.add(cp7Var);
            }
        }
        return new fp7(ip7Var.f15003a, str, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1438b(t07 t07Var) {
        return !((Boolean) this.f3553e.mo240b()).booleanValue() && z14.m12812k(this.f3551c.mo240b(), t07Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m1439d(String str, pn1 pn1Var) throws Throwable {
        v12 v12Var;
        String str2;
        xf5 xf5Var;
        Throwable th;
        xf5 xf5Var2;
        if (pn1Var instanceof v12) {
            v12Var = (v12) pn1Var;
            int i = v12Var.f36399p;
            if ((i & Integer.MIN_VALUE) != 0) {
                v12Var.f36399p = i - Integer.MIN_VALUE;
            } else {
                v12Var = new v12(this, pn1Var);
            }
        } else {
            v12Var = new v12(this, pn1Var);
        }
        Object objM1443h = v12Var.f36397n;
        int i2 = v12Var.f36399p;
        Object obj = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM1443h);
                v12Var.f36395l = str;
                xf5 xf5Var3 = this.f3556h;
                v12Var.f36396m = xf5Var3;
                v12Var.f36399p = 1;
                if (xf5Var3.mo11012f(v12Var) != obj) {
                    str2 = str;
                    xf5Var = xf5Var3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xf5Var2 = v12Var.f36396m;
                try {
                    yy4.m12769w(objM1443h);
                    qq7 qq7Var = (qq7) objM1443h;
                    xf5Var2.mo11013g(null);
                    return qq7Var;
                } catch (Throwable th2) {
                    th = th2;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5Var = v12Var.f36396m;
            str2 = v12Var.f36395l;
            yy4.m12769w(objM1443h);
            v12Var.f36395l = null;
            v12Var.f36396m = xf5Var;
            v12Var.f36399p = 2;
            objM1443h = m1443h(str2, v12Var);
            if (objM1443h != obj) {
                xf5Var2 = xf5Var;
                qq7 qq7Var2 = (qq7) objM1443h;
                xf5Var2.mo11013g(null);
                return qq7Var2;
            }
            return obj;
        } catch (Throwable th3) {
            xf5 xf5Var4 = xf5Var;
            th = th3;
            xf5Var2 = xf5Var4;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01f0 A[Catch: IOException -> 0x01db, Exception -> 0x01f8, m48 -> 0x01fa, m58 -> 0x01fc, qa1 -> 0x01fe, kd0 -> 0x0200, CancellationException -> 0x0436, TRY_ENTER, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0219  */
    /* JADX WARN: Code duplicated, block: B:131:0x022e A[Catch: Exception -> 0x02e0, m48 -> 0x02e6, IOException -> 0x02ec, m58 -> 0x02f0, qa1 -> 0x02f6, kd0 -> 0x02fc, CancellationException -> 0x0436, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x023a A[Catch: Exception -> 0x02e0, m48 -> 0x02e6, IOException -> 0x02ec, m58 -> 0x02f0, qa1 -> 0x02f6, kd0 -> 0x02fc, CancellationException -> 0x0436, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0253  */
    /* JADX WARN: Code duplicated, block: B:138:0x025e A[Catch: Exception -> 0x02e0, m48 -> 0x02e6, IOException -> 0x02ec, m58 -> 0x02f0, qa1 -> 0x02f6, kd0 -> 0x02fc, CancellationException -> 0x0436, TRY_ENTER, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x027d  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:157:0x02d8 A[Catch: Exception -> 0x02e0, m48 -> 0x02e6, IOException -> 0x02ec, m58 -> 0x02f0, qa1 -> 0x02f6, kd0 -> 0x02fc, CancellationException -> 0x0436, TRY_ENTER, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0302 A[Catch: Exception -> 0x033e, m48 -> 0x0342, IOException -> 0x0347, m58 -> 0x034a, qa1 -> 0x034f, kd0 -> 0x0354, CancellationException -> 0x0436, TRY_ENTER, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0318  */
    /* JADX WARN: Code duplicated, block: B:221:0x038f  */
    /* JADX WARN: Code duplicated, block: B:242:0x041b  */
    /* JADX WARN: Code duplicated, block: B:244:0x0421  */
    /* JADX WARN: Code duplicated, block: B:246:0x0425  */
    /* JADX WARN: Code duplicated, block: B:247:0x042d  */
    /* JADX WARN: Code duplicated, block: B:250:0x0432  */
    /* JADX WARN: Code duplicated, block: B:271:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0136 A[Catch: Exception -> 0x0359, m48 -> 0x035d, IOException -> 0x0361, m58 -> 0x0363, qa1 -> 0x0367, kd0 -> 0x036b, CancellationException -> 0x0436, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0162 A[Catch: Exception -> 0x033e, m48 -> 0x0342, IOException -> 0x0347, m58 -> 0x034a, qa1 -> 0x034f, kd0 -> 0x0354, CancellationException -> 0x0436, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x017a A[Catch: Exception -> 0x033e, m48 -> 0x0342, IOException -> 0x0347, m58 -> 0x034a, qa1 -> 0x034f, kd0 -> 0x0354, CancellationException -> 0x0436, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0182  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184 A[Catch: Exception -> 0x033e, m48 -> 0x0342, IOException -> 0x0347, m58 -> 0x034a, qa1 -> 0x034f, kd0 -> 0x0354, CancellationException -> 0x0436, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x018e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0191 A[PHI: r0 r4 r5 r14 r15
  0x0191: PHI (r0v57 ??) = (r0v48 ??), (r0v78 ??) binds: [B:85:0x018f, B:76:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x0191: PHI (r4v13 t07) = (r4v11 t07), (r4v15 t07) binds: [B:85:0x018f, B:76:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x0191: PHI (r5v8 v02) = (r5v5 v02), (r5v10 v02) binds: [B:85:0x018f, B:76:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x0191: PHI (r14v48 ??) = (r14v44 ??), (r14v49 ??) binds: [B:85:0x018f, B:76:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x0191: PHI (r15v62 fp7) = (r15v57 fp7), (r15v73 fp7) binds: [B:85:0x018f, B:76:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x01a2 A[Catch: IOException -> 0x01db, Exception -> 0x01f8, m48 -> 0x01fa, m58 -> 0x01fc, qa1 -> 0x01fe, kd0 -> 0x0200, CancellationException -> 0x0436, TRY_LEAVE, TryCatch #18 {CancellationException -> 0x0436, blocks: (B:16:0x0051, B:95:0x01ca, B:175:0x0321, B:19:0x005a, B:173:0x0319, B:22:0x0063, B:144:0x02b8, B:25:0x0076, B:141:0x0285, B:39:0x00a7, B:136:0x0255, B:42:0x00b4, B:129:0x021d, B:131:0x022e, B:133:0x023a, B:138:0x025e, B:157:0x02d8, B:158:0x02df, B:45:0x00c4, B:76:0x0177, B:87:0x0196, B:89:0x01a2, B:91:0x01c2, B:114:0x01f0, B:48:0x00d5, B:72:0x0151, B:74:0x0162, B:77:0x017a, B:80:0x0184, B:82:0x0188, B:126:0x0202, B:170:0x0302, B:51:0x00e8, B:65:0x012f, B:67:0x0136, B:69:0x013a, B:62:0x0112), top: B:258:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01c9  */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03c9, code lost:
    
        if (r15 != r10) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x03fb, code lost:
    
        if (r15 == r10) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0175, code lost:
    
        if (r15 != r10) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v114 */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v116 */
    /* JADX WARN: Type inference failed for: r0v117 */
    /* JADX WARN: Type inference failed for: r0v118 */
    /* JADX WARN: Type inference failed for: r0v119 */
    /* JADX WARN: Type inference failed for: r0v120 */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v122 */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20, types: [t07] */
    /* JADX WARN: Type inference failed for: r0v21, types: [t07] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v56 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v80, types: [c22] */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r13v0, types: [c22] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [c22] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v50 */
    /* JADX WARN: Type inference failed for: r13v51 */
    /* JADX WARN: Type inference failed for: r13v52 */
    /* JADX WARN: Type inference failed for: r13v53 */
    /* JADX WARN: Type inference failed for: r13v54 */
    /* JADX WARN: Type inference failed for: r13v55 */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r13v57 */
    /* JADX WARN: Type inference failed for: r13v58 */
    /* JADX WARN: Type inference failed for: r13v59 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v60 */
    /* JADX WARN: Type inference failed for: r13v61 */
    /* JADX WARN: Type inference failed for: r13v62 */
    /* JADX WARN: Type inference failed for: r13v63 */
    /* JADX WARN: Type inference failed for: r13v64 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r13v66 */
    /* JADX WARN: Type inference failed for: r13v67 */
    /* JADX WARN: Type inference failed for: r13v68 */
    /* JADX WARN: Type inference failed for: r13v69 */
    /* JADX WARN: Type inference failed for: r13v70 */
    /* JADX WARN: Type inference failed for: r13v71 */
    /* JADX WARN: Type inference failed for: r13v72 */
    /* JADX WARN: Type inference failed for: r13v73 */
    /* JADX WARN: Type inference failed for: r13v74 */
    /* JADX WARN: Type inference failed for: r13v75 */
    /* JADX WARN: Type inference failed for: r13v76 */
    /* JADX WARN: Type inference failed for: r13v77 */
    /* JADX WARN: Type inference failed for: r13v78 */
    /* JADX WARN: Type inference failed for: r13v79 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v80 */
    /* JADX WARN: Type inference failed for: r13v81 */
    /* JADX WARN: Type inference failed for: r13v82 */
    /* JADX WARN: Type inference failed for: r13v83 */
    /* JADX WARN: Type inference failed for: r13v84 */
    /* JADX WARN: Type inference failed for: r13v85 */
    /* JADX WARN: Type inference failed for: r13v86 */
    /* JADX WARN: Type inference failed for: r13v87 */
    /* JADX WARN: Type inference failed for: r13v88 */
    /* JADX WARN: Type inference failed for: r13v89 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r13v90 */
    /* JADX WARN: Type inference failed for: r13v91 */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v100 */
    /* JADX WARN: Type inference failed for: r14v101 */
    /* JADX WARN: Type inference failed for: r14v102 */
    /* JADX WARN: Type inference failed for: r14v103 */
    /* JADX WARN: Type inference failed for: r14v104 */
    /* JADX WARN: Type inference failed for: r14v105 */
    /* JADX WARN: Type inference failed for: r14v106 */
    /* JADX WARN: Type inference failed for: r14v107 */
    /* JADX WARN: Type inference failed for: r14v108 */
    /* JADX WARN: Type inference failed for: r14v109 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v110 */
    /* JADX WARN: Type inference failed for: r14v111 */
    /* JADX WARN: Type inference failed for: r14v112 */
    /* JADX WARN: Type inference failed for: r14v113 */
    /* JADX WARN: Type inference failed for: r14v114 */
    /* JADX WARN: Type inference failed for: r14v115 */
    /* JADX WARN: Type inference failed for: r14v116 */
    /* JADX WARN: Type inference failed for: r14v117 */
    /* JADX WARN: Type inference failed for: r14v118 */
    /* JADX WARN: Type inference failed for: r14v119 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v120 */
    /* JADX WARN: Type inference failed for: r14v121 */
    /* JADX WARN: Type inference failed for: r14v122 */
    /* JADX WARN: Type inference failed for: r14v123 */
    /* JADX WARN: Type inference failed for: r14v124 */
    /* JADX WARN: Type inference failed for: r14v125 */
    /* JADX WARN: Type inference failed for: r14v126 */
    /* JADX WARN: Type inference failed for: r14v127 */
    /* JADX WARN: Type inference failed for: r14v128 */
    /* JADX WARN: Type inference failed for: r14v129 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v130 */
    /* JADX WARN: Type inference failed for: r14v131 */
    /* JADX WARN: Type inference failed for: r14v132 */
    /* JADX WARN: Type inference failed for: r14v133 */
    /* JADX WARN: Type inference failed for: r14v134 */
    /* JADX WARN: Type inference failed for: r14v135 */
    /* JADX WARN: Type inference failed for: r14v136 */
    /* JADX WARN: Type inference failed for: r14v137 */
    /* JADX WARN: Type inference failed for: r14v138 */
    /* JADX WARN: Type inference failed for: r14v139 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v140 */
    /* JADX WARN: Type inference failed for: r14v141 */
    /* JADX WARN: Type inference failed for: r14v142 */
    /* JADX WARN: Type inference failed for: r14v143 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20, types: [qo1] */
    /* JADX WARN: Type inference failed for: r14v21, types: [qo1] */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26, types: [qo1] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v40, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v44, types: [qo1] */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v48, types: [qo1] */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v51 */
    /* JADX WARN: Type inference failed for: r14v52, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v58 */
    /* JADX WARN: Type inference failed for: r14v59 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v60 */
    /* JADX WARN: Type inference failed for: r14v61 */
    /* JADX WARN: Type inference failed for: r14v62 */
    /* JADX WARN: Type inference failed for: r14v63 */
    /* JADX WARN: Type inference failed for: r14v64 */
    /* JADX WARN: Type inference failed for: r14v65 */
    /* JADX WARN: Type inference failed for: r14v67, types: [qo1] */
    /* JADX WARN: Type inference failed for: r14v69 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v70 */
    /* JADX WARN: Type inference failed for: r14v71 */
    /* JADX WARN: Type inference failed for: r14v72 */
    /* JADX WARN: Type inference failed for: r14v73 */
    /* JADX WARN: Type inference failed for: r14v74 */
    /* JADX WARN: Type inference failed for: r14v75 */
    /* JADX WARN: Type inference failed for: r14v76 */
    /* JADX WARN: Type inference failed for: r14v78 */
    /* JADX WARN: Type inference failed for: r14v79 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v81 */
    /* JADX WARN: Type inference failed for: r14v82 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r14v92 */
    /* JADX WARN: Type inference failed for: r14v93 */
    /* JADX WARN: Type inference failed for: r14v94 */
    /* JADX WARN: Type inference failed for: r14v95 */
    /* JADX WARN: Type inference failed for: r14v96 */
    /* JADX WARN: Type inference failed for: r14v97 */
    /* JADX WARN: Type inference failed for: r14v98 */
    /* JADX WARN: Type inference failed for: r14v99 */
    /* JADX WARN: Type inference failed for: r1v18, types: [t07] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v46, types: [c22] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5, types: [qo1] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [c22] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m1440e(final java.lang.String r14, p000.pn1 r15) {
        /*
            Method dump skipped, instruction units count: 1110
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.c22.m1440e(java.lang.String, pn1):java.lang.Object");
    }

    /* JADX INFO: renamed from: f */
    public final void m1441f(s12 s12Var) {
        mg8 mg8Var = this.f3559k;
        if (mg8Var.getValue() == s12Var) {
            t07 t07Var = s12Var.f31414a;
            String str = s12Var.f31415b;
            long j = s12Var.f31416c;
            qq7 qq7Var = s12Var.f31417d;
            str.getClass();
            qq7Var.getClass();
            mg8Var.m7181m(null, new s12(t07Var, str, j, qq7Var, true));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m1442g(String str, String str2, pn1 pn1Var) {
        x12 x12Var;
        if (pn1Var instanceof x12) {
            x12Var = (x12) pn1Var;
            int i = x12Var.f39577p;
            if ((i & Integer.MIN_VALUE) != 0) {
                x12Var.f39577p = i - Integer.MIN_VALUE;
            } else {
                x12Var = new x12(this, pn1Var);
            }
        } else {
            x12Var = new x12(this, pn1Var);
        }
        Object objM7770b = x12Var.f39575n;
        int i2 = x12Var.f39577p;
        if (i2 == 0) {
            yy4.m12769w(objM7770b);
            t12 t12Var = this.f3557i;
            if (t12Var != null) {
                if (!z14.m12812k(t12Var.f33219a, str) || !z14.m12812k(t12Var.f33220b, str2)) {
                    t12Var = null;
                }
                if (t12Var != null) {
                    return t12Var.f33221c;
                }
            }
            x12Var.f39573l = str;
            x12Var.f39574m = str2;
            x12Var.f39577p = 1;
            objM7770b = this.f3550b.m7770b(str, str2, x12Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM7770b == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = x12Var.f39574m;
            str = x12Var.f39573l;
            yy4.m12769w(objM7770b);
        }
        p51 p51Var = (p51) objM7770b;
        if (p51Var == null) {
            return null;
        }
        this.f3557i = new t12(str, str2, p51Var);
        return p51Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m1443h(String str, pn1 pn1Var) {
        y12 y12Var;
        String str2;
        t07 t07Var;
        if (pn1Var instanceof y12) {
            y12Var = (y12) pn1Var;
            int i = y12Var.f41128p;
            if ((i & Integer.MIN_VALUE) != 0) {
                y12Var.f41128p = i - Integer.MIN_VALUE;
            } else {
                y12Var = new y12(this, pn1Var);
            }
        } else {
            y12Var = new y12(this, pn1Var);
        }
        Object obj = y12Var.f41126n;
        int i2 = y12Var.f41128p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            t07 t07Var2 = (t07) this.f3551c.mo240b();
            y12Var.f41124l = str;
            y12Var.f41125m = t07Var2;
            y12Var.f41128p = 1;
            Object objM1440e = m1440e(str, y12Var);
            Object obj2 = ap1.f1423i;
            if (objM1440e == obj2) {
                return obj2;
            }
            str2 = str;
            t07Var = t07Var2;
            obj = objM1440e;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t07 t07Var3 = y12Var.f41125m;
            String str3 = y12Var.f41124l;
            yy4.m12769w(obj);
            t07Var = t07Var3;
            str2 = str3;
        }
        qq7 qq7Var = (qq7) obj;
        if (t07Var != null && m1438b(t07Var)) {
            long j = this.f3558j + 1;
            this.f3558j = j;
            this.f3559k.m7181m(null, new s12(t07Var, str2, j, qq7Var, false));
        }
        return qq7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m1444i(t07 t07Var, String str, String str2, pn1 pn1Var) throws kd0 {
        z12 z12Var;
        if (pn1Var instanceof z12) {
            z12Var = (z12) pn1Var;
            int i = z12Var.f42603n;
            if ((i & Integer.MIN_VALUE) != 0) {
                z12Var.f42603n = i - Integer.MIN_VALUE;
            } else {
                z12Var = new z12(this, pn1Var);
            }
        } else {
            z12Var = new z12(this, pn1Var);
        }
        Object objM10466L0 = z12Var.f42601l;
        int i2 = z12Var.f42603n;
        try {
            if (i2 == 0) {
                yy4.m12769w(objM10466L0);
                qo1 qo1Var = z12Var.f27540j;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                m1445j(t07Var);
                tx9 tx9Var = this.f3549a;
                String str3 = (String) this.f3552d.mo37c(t07Var.f33184a);
                z12Var.f42603n = 1;
                objM10466L0 = tx9Var.m10466L0(str3, str, str2, z12Var);
                ap1 ap1Var = ap1.f1423i;
                if (objM10466L0 == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (i2 != 1) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(objM10466L0);
            }
            return (v02) objM10466L0;
        } catch (hq7 e) {
            return e.f13224i;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1445j(t07 t07Var) throws kd0 {
        if (!m1438b(t07Var)) {
            throw new kd0(sk5.f32500i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d8 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01dc A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01e7 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x0200  */
    /* JADX WARN: Code duplicated, block: B:112:0x0204 A[Catch: all -> 0x0216, TRY_LEAVE, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x020e A[Catch: all -> 0x0216, TRY_ENTER, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0106 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x0124 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0128 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x012f A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0159 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0165 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0169 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:82:0x0179  */
    /* JADX WARN: Code duplicated, block: B:86:0x0198  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a8 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bb A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01c8 A[Catch: all -> 0x0216, TryCatch #1 {all -> 0x0216, blocks: (B:87:0x019d, B:89:0x01a8, B:91:0x01b0, B:95:0x01bb, B:96:0x01be, B:97:0x01c4, B:99:0x01c8, B:108:0x01f4, B:112:0x0204, B:100:0x01d8, B:102:0x01dc, B:104:0x01e7, B:106:0x01ed, B:116:0x020e, B:117:0x0213, B:46:0x00f8, B:48:0x0106, B:50:0x010f, B:52:0x0113, B:56:0x011c, B:59:0x0124, B:61:0x0128, B:62:0x012f, B:64:0x0137, B:66:0x013f, B:69:0x0148, B:72:0x0159, B:73:0x015c, B:75:0x0165, B:77:0x0169, B:81:0x0172, B:83:0x017a), top: B:128:0x00f8 }] */
    /* JADX INFO: renamed from: k */
    public final Object m1446k(String str, Set set, boolean z, pn1 pn1Var) throws Throwable {
        a22 a22Var;
        String str2;
        xf5 xf5Var;
        long j;
        boolean z2;
        Set set2;
        xf5 xf5Var2;
        t07 t07Var;
        Object objM1442g;
        qq7 nq7Var;
        Object obj;
        p51 p51Var;
        Map mapM1448m;
        s12 s12Var;
        qo1 qo1Var;
        Set set3;
        Object objM1443h;
        Map map;
        t07 t07Var2;
        String str3;
        Set set4;
        qq7 qq7Var;
        Set set5;
        qq7 pq7Var;
        fp7 fp7Var;
        s12 s12Var2;
        if (pn1Var instanceof a22) {
            a22Var = (a22) pn1Var;
            int i = a22Var.f62v;
            if ((i & Integer.MIN_VALUE) != 0) {
                a22Var.f62v = i - Integer.MIN_VALUE;
            } else {
                a22Var = new a22(this, pn1Var);
            }
        } else {
            a22Var = new a22(this, pn1Var);
        }
        qo1 qo1Var2 = a22Var.f27540j;
        Object obj2 = a22Var.f60t;
        int i2 = a22Var.f62v;
        mg8 mg8Var = this.f3559k;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        long j2 = a22Var.f59s;
                        z2 = a22Var.f58r;
                        t07 t07Var3 = a22Var.f55o;
                        xf5Var = a22Var.f54n;
                        set2 = a22Var.f53m;
                        String str4 = a22Var.f52l;
                        try {
                            yy4.m12769w(obj2);
                            objM1442g = obj2;
                            ap1Var = ap1Var;
                            j = j2;
                            t07Var = t07Var3;
                            str2 = str4;
                            xf5Var2 = xf5Var;
                            try {
                                p51Var = (p51) objM1442g;
                                qo1Var2.getClass();
                                b04.m782t(qo1Var2);
                                if (m1438b(t07Var)) {
                                    if (p51Var != null || (fp7Var = p51Var.f26824a) == null) {
                                        mapM1448m = null;
                                    } else {
                                        if (!m1436c(fp7Var)) {
                                            fp7Var = null;
                                        }
                                        if (fp7Var != null) {
                                            mapM1448m = m1448m(fp7Var, set2);
                                        } else {
                                            mapM1448m = null;
                                        }
                                    }
                                    if (mapM1448m == null) {
                                        mapM1448m = xn2.f40641i;
                                    }
                                    if (z2) {
                                        s12Var = (s12) mg8Var.getValue();
                                        if (s12Var != null || !s12Var.f31414a.equals(t07Var) || !z14.m12812k(s12Var.f31415b, str2)) {
                                            s12Var = null;
                                        }
                                        qo1Var = qo1Var2;
                                        if (mapM1448m.keySet().containsAll(set2)) {
                                            if (s12Var != null) {
                                                m1441f(s12Var);
                                            }
                                            pq7Var = new pq7(mapM1448m);
                                        } else {
                                            if (s12Var != null) {
                                                if (s12Var.f31418e) {
                                                    set3 = set2;
                                                    if (s12Var.f31416c > j) {
                                                    }
                                                } else {
                                                    set3 = set2;
                                                }
                                                m1441f(s12Var);
                                                qq7Var = s12Var.f31417d;
                                                set5 = set3;
                                                if (qq7Var instanceof pq7) {
                                                    pq7Var = new pq7(m1448m((fp7) ((pq7) qq7Var).f27693a, set5));
                                                } else {
                                                    if (qq7Var instanceof nq7) {
                                                        throw new sf1();
                                                    }
                                                    if (!z14.m12812k(((nq7) qq7Var).f24238a, sk5Var) || mapM1448m.isEmpty()) {
                                                        pq7Var = qq7Var;
                                                    } else {
                                                        pq7Var = new pq7(mapM1448m);
                                                    }
                                                }
                                            } else {
                                                set3 = set2;
                                            }
                                            a22Var.f52l = str2;
                                            a22Var.f53m = set3;
                                            a22Var.f54n = xf5Var2;
                                            a22Var.f55o = null;
                                            a22Var.f56p = t07Var;
                                            a22Var.f57q = mapM1448m;
                                            a22Var.f58r = z2;
                                            a22Var.f59s = j;
                                            a22Var.f62v = 3;
                                            objM1443h = m1443h(str2, a22Var);
                                            if (objM1443h == ap1Var) {
                                                return ap1Var;
                                            }
                                            obj2 = objM1443h;
                                            map = mapM1448m;
                                            t07Var2 = t07Var;
                                            str3 = str2;
                                            set4 = set3;
                                        }
                                        qo1Var.getClass();
                                        b04.m782t(qo1Var);
                                        if (m1438b(t07Var)) {
                                            nq7Var = pq7Var;
                                        } else {
                                            nq7Var = new nq7(sk5Var);
                                        }
                                    } else {
                                        nq7Var = new pq7(mapM1448m);
                                    }
                                } else {
                                    nq7Var = new nq7(sk5Var);
                                }
                                xf5Var = xf5Var2;
                                xf5Var.mo11013g(null);
                                return nq7Var;
                            } catch (Throwable th) {
                                th = th;
                                obj = null;
                                xf5Var2.mo11013g(obj);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            xf5Var2 = xf5Var;
                        }
                    } else {
                        if (i2 != 3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        map = (Map) a22Var.f57q;
                        t07Var2 = a22Var.f56p;
                        xf5Var2 = a22Var.f54n;
                        set4 = a22Var.f53m;
                        str3 = a22Var.f52l;
                        try {
                            yy4.m12769w(obj2);
                            qo1Var = qo1Var2;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    obj = null;
                    xf5Var2.mo11013g(obj);
                    throw th;
                }
                long j3 = a22Var.f59s;
                z2 = a22Var.f58r;
                xf5 xf5Var3 = a22Var.f54n;
                set2 = a22Var.f53m;
                String str5 = a22Var.f52l;
                yy4.m12769w(obj2);
                j = j3;
                str2 = str5;
                xf5Var = xf5Var3;
                s12Var2 = (s12) mg8Var.getValue();
                if (s12Var2 != null) {
                    if (s12Var2.f31414a.equals(t07Var2) || !z14.m12812k(s12Var2.f31415b, str3)) {
                        s12Var2 = null;
                    }
                    if (s12Var2 != null) {
                        m1441f(s12Var2);
                    }
                }
                qq7Var = (qq7) obj2;
                set5 = set4;
                t07Var = t07Var2;
                mapM1448m = map;
                if (qq7Var instanceof pq7) {
                    pq7Var = new pq7(m1448m((fp7) ((pq7) qq7Var).f27693a, set5));
                } else {
                    if (qq7Var instanceof nq7) {
                        throw new sf1();
                    }
                    if (z14.m12812k(((nq7) qq7Var).f24238a, sk5Var)) {
                        pq7Var = qq7Var;
                    } else {
                        pq7Var = qq7Var;
                    }
                }
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (m1438b(t07Var)) {
                    nq7Var = pq7Var;
                } else {
                    nq7Var = new nq7(sk5Var);
                }
                xf5Var = xf5Var2;
                xf5Var.mo11013g(null);
                return nq7Var;
            }
            yy4.m12769w(obj2);
            s12 s12Var3 = (s12) mg8Var.getValue();
            long j4 = s12Var3 != null ? s12Var3.f31416c : 0L;
            str2 = str;
            a22Var.f52l = str2;
            a22Var.f53m = set;
            xf5Var = this.f3556h;
            a22Var.f54n = xf5Var;
            a22Var.f58r = z;
            a22Var.f59s = j4;
            a22Var.f62v = 1;
            if (xf5Var.mo11012f(a22Var) == ap1Var) {
                return ap1Var;
            }
            j = j4;
            z2 = z;
            set2 = set;
            t07Var = (t07) this.f3551c.mo240b();
            if (t07Var != null && m1438b(t07Var)) {
                String str6 = t07Var.f33186c;
                a22Var.f52l = str2;
                a22Var.f53m = set2;
                a22Var.f54n = xf5Var;
                a22Var.f55o = t07Var;
                a22Var.f58r = z2;
                a22Var.f59s = j;
                a22Var.f62v = 2;
                objM1442g = m1442g(str6, str2, a22Var);
                if (objM1442g == ap1Var) {
                    return ap1Var;
                }
                xf5Var2 = xf5Var;
                p51Var = (p51) objM1442g;
                qo1Var2.getClass();
                b04.m782t(qo1Var2);
                if (m1438b(t07Var)) {
                    nq7Var = new nq7(sk5Var);
                } else {
                    if (p51Var != null) {
                        mapM1448m = null;
                    } else {
                        mapM1448m = null;
                    }
                    if (mapM1448m == null) {
                        mapM1448m = xn2.f40641i;
                    }
                    if (z2) {
                        nq7Var = new pq7(mapM1448m);
                    } else {
                        s12Var = (s12) mg8Var.getValue();
                        if (s12Var != null) {
                            s12Var = null;
                        } else {
                            s12Var = null;
                        }
                        qo1Var = qo1Var2;
                        if (mapM1448m.keySet().containsAll(set2)) {
                            if (s12Var != null) {
                                m1441f(s12Var);
                            }
                            pq7Var = new pq7(mapM1448m);
                        } else {
                            if (s12Var != null) {
                                if (s12Var.f31418e) {
                                    set3 = set2;
                                    if (s12Var.f31416c > j) {
                                    }
                                } else {
                                    set3 = set2;
                                }
                                m1441f(s12Var);
                                qq7Var = s12Var.f31417d;
                                set5 = set3;
                                if (qq7Var instanceof pq7) {
                                    pq7Var = new pq7(m1448m((fp7) ((pq7) qq7Var).f27693a, set5));
                                } else {
                                    if (qq7Var instanceof nq7) {
                                        throw new sf1();
                                    }
                                    if (z14.m12812k(((nq7) qq7Var).f24238a, sk5Var)) {
                                        pq7Var = qq7Var;
                                    } else {
                                        pq7Var = qq7Var;
                                    }
                                }
                            } else {
                                set3 = set2;
                            }
                            a22Var.f52l = str2;
                            a22Var.f53m = set3;
                            a22Var.f54n = xf5Var2;
                            a22Var.f55o = null;
                            a22Var.f56p = t07Var;
                            a22Var.f57q = mapM1448m;
                            a22Var.f58r = z2;
                            a22Var.f59s = j;
                            a22Var.f62v = 3;
                            objM1443h = m1443h(str2, a22Var);
                            if (objM1443h == ap1Var) {
                                return ap1Var;
                            }
                            obj2 = objM1443h;
                            map = mapM1448m;
                            t07Var2 = t07Var;
                            str3 = str2;
                            set4 = set3;
                            s12Var2 = (s12) mg8Var.getValue();
                            if (s12Var2 != null) {
                                if (s12Var2.f31414a.equals(t07Var2)) {
                                    s12Var2 = null;
                                } else {
                                    s12Var2 = null;
                                }
                                if (s12Var2 != null) {
                                    m1441f(s12Var2);
                                }
                            }
                            qq7Var = (qq7) obj2;
                            set5 = set4;
                            t07Var = t07Var2;
                            mapM1448m = map;
                            if (qq7Var instanceof pq7) {
                                pq7Var = new pq7(m1448m((fp7) ((pq7) qq7Var).f27693a, set5));
                            } else {
                                if (qq7Var instanceof nq7) {
                                    throw new sf1();
                                }
                                if (z14.m12812k(((nq7) qq7Var).f24238a, sk5Var)) {
                                    pq7Var = qq7Var;
                                } else {
                                    pq7Var = qq7Var;
                                }
                            }
                        }
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        if (m1438b(t07Var)) {
                            nq7Var = pq7Var;
                        } else {
                            nq7Var = new nq7(sk5Var);
                        }
                    }
                }
                xf5Var = xf5Var2;
            } else {
                nq7Var = new nq7(sk5Var);
            }
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th4) {
            th = th4;
            xf5Var2 = xf5Var;
            obj = null;
            xf5Var2.mo11013g(obj);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: l */
    public final Object m1447l(t07 t07Var, String str, fp7 fp7Var, String str2, w73 w73Var, pn1 pn1Var) throws kd0 {
        b22 b22Var;
        p51 p51Var;
        String str3;
        if (pn1Var instanceof b22) {
            b22Var = (b22) pn1Var;
            int i = b22Var.f1967r;
            if ((i & Integer.MIN_VALUE) != 0) {
                b22Var.f1967r = i - Integer.MIN_VALUE;
            } else {
                b22Var = new b22(this, pn1Var);
            }
        } else {
            b22Var = new b22(this, pn1Var);
        }
        b22 b22Var2 = b22Var;
        qo1 qo1Var = b22Var2.f27540j;
        Object objM7771c = b22Var2.f1965p;
        int i2 = b22Var2.f1967r;
        if (i2 == 0) {
            yy4.m12769w(objM7771c);
            qo1Var.getClass();
            b04.m782t(qo1Var);
            m1445j(t07Var);
            p51Var = new p51(fp7Var, str2);
            String str4 = t07Var.f33186c;
            b22Var2.f1961l = t07Var;
            b22Var2.f1962m = str;
            b22Var2.f1963n = fp7Var;
            b22Var2.f1964o = p51Var;
            b22Var2.f1967r = 1;
            objM7771c = this.f3550b.m7771c(str4, str, p51Var, w73Var, b22Var2);
            ap1 ap1Var = ap1.f1423i;
            if (objM7771c == ap1Var) {
                return ap1Var;
            }
            str3 = str;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p51 p51Var2 = b22Var2.f1964o;
            fp7Var = b22Var2.f1963n;
            str3 = b22Var2.f1962m;
            t07 t07Var2 = b22Var2.f1961l;
            yy4.m12769w(objM7771c);
            p51Var = p51Var2;
            t07Var = t07Var2;
        }
        boolean zBooleanValue = ((Boolean) objM7771c).booleanValue();
        qo1Var.getClass();
        b04.m782t(qo1Var);
        if (!zBooleanValue || !m1438b(t07Var)) {
            return new nq7(sk5.f32500i);
        }
        this.f3557i = new t12(t07Var.f33186c, str3, p51Var);
        return new pq7(fp7Var);
    }

    /* JADX INFO: renamed from: m */
    public final LinkedHashMap m1448m(fp7 fp7Var, Set set) {
        zu2 zu2Var = new zu2(xb1.m12047Z(fp7Var.f9776c), true, new s11(set, this, (byte) 11));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        yu2 yu2Var = new yu2(zu2Var);
        while (yu2Var.hasNext()) {
            Object next = yu2Var.next();
            linkedHashMap.put(((cp7) next).f4912a, next);
        }
        return linkedHashMap;
    }
}
