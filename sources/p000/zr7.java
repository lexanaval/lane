package p000;

import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zr7 {

    /* JADX INFO: renamed from: a */
    public final p91 f43818a;

    /* JADX INFO: renamed from: b */
    public final Context f43819b;

    /* JADX INFO: renamed from: c */
    public final String f43820c;

    /* JADX INFO: renamed from: d */
    public final w73 f43821d;

    /* JADX INFO: renamed from: g */
    public ExecutorC0779uz f43824g;

    /* JADX INFO: renamed from: h */
    public ExecutorC0779uz f43825h;

    /* JADX INFO: renamed from: m */
    public jl9 f43830m;

    /* JADX INFO: renamed from: n */
    public qo1 f43831n;

    /* JADX INFO: renamed from: e */
    public final ArrayList f43822e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f43823f = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final b0a f43826i = new b0a((byte) 21);

    /* JADX INFO: renamed from: j */
    public final LinkedHashSet f43827j = new LinkedHashSet();

    /* JADX INFO: renamed from: k */
    public final LinkedHashSet f43828k = new LinkedHashSet();

    /* JADX INFO: renamed from: l */
    public final ArrayList f43829l = new ArrayList();

    public zr7(p91 p91Var, String str, w73 w73Var, Context context) {
        this.f43818a = p91Var;
        this.f43819b = context;
        this.f43820c = str;
        this.f43821d = w73Var;
    }

    /* JADX INFO: renamed from: a */
    public final cs7 m13097a() {
        ks7 ks7VarMo1977c;
        Executor m92Var;
        qo1 qo1VarMo88J;
        boolean zContainsKey;
        ExecutorC0779uz executorC0779uz = this.f43824g;
        ExecutorC0779uz executorC0779uz2 = this.f43825h;
        if (executorC0779uz == null) {
            if (executorC0779uz2 == null) {
                ExecutorC0779uz executorC0779uz3 = C0816vz.f37836d;
                this.f43825h = executorC0779uz3;
                this.f43824g = executorC0779uz3;
            } else {
                this.f43824g = executorC0779uz2;
            }
        } else if (executorC0779uz2 == null) {
            this.f43825h = executorC0779uz;
        }
        LinkedHashSet linkedHashSet = this.f43828k;
        boolean zIsEmpty = linkedHashSet.isEmpty();
        LinkedHashSet linkedHashSet2 = this.f43827j;
        lo8 lo8Var = null;
        if (!zIsEmpty) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet2.contains(Integer.valueOf(iIntValue))) {
                    fr2.m3611j(ov6.m8185m(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "));
                    return null;
                }
            }
        }
        C0958zt c0958zt = this.f43830m == null ? new C0958zt((byte) 16) : null;
        C0958zt c0958zt2 = c0958zt != null ? c0958zt : null;
        Context context = this.f43819b;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        as7 as7Var = (activityManager == null || activityManager.isLowRamDevice()) ? as7.f1603i : as7.f1604j;
        ExecutorC0779uz executorC0779uz4 = this.f43824g;
        if (executorC0779uz4 == null) {
            fr2.m3618q("Required value was null.");
            return null;
        }
        ExecutorC0779uz executorC0779uz5 = this.f43825h;
        if (executorC0779uz5 == null) {
            fr2.m3618q("Required value was null.");
            return null;
        }
        jl9 jl9Var = this.f43830m;
        qo1 qo1Var = this.f43831n;
        sx1 sx1Var = new sx1(context, this.f43820c, c0958zt2, this.f43826i, this.f43822e, as7Var, executorC0779uz4, executorC0779uz5, linkedHashSet2, this.f43823f, this.f43829l, jl9Var, qo1Var);
        cs7 cs7Var = (cs7) this.f43821d.mo240b();
        if (cs7Var == null) {
            Class clsMo2152b = this.f43818a.mo2152b();
            clsMo2152b.getClass();
            cs7Var = (cs7) zl5.m13041t(clsMo2152b);
        }
        cs7 cs7Var2 = cs7Var;
        cs7Var2.getClass();
        cs7Var2.f5056j = true;
        try {
            ks7VarMo1977c = cs7Var2.mo1977c();
            ks7VarMo1977c.getClass();
        } catch (ym5 unused) {
            ks7VarMo1977c = null;
        }
        if (ks7VarMo1977c == null) {
            new au2(sx1Var, new oa7(cs7Var2, (byte) 22), new zh6(2, cs7Var2, ds7.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 26));
            throw null;
        }
        cs7Var2.f5051e = new au2(sx1Var, ks7VarMo1977c, new zh6(2, cs7Var2, ds7.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1, (byte) 27));
        cs7Var2.f5052f = cs7Var2.mo1976b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set setMo1978e = cs7Var2.mo1978e();
        List list = sx1Var.f33004k;
        int size = list.size();
        boolean[] zArr = new boolean[size];
        Iterator it2 = setMo1978e.iterator();
        while (true) {
            int i = -1;
            if (!it2.hasNext()) {
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        if (size2 >= size || !zArr[size2]) {
                            fr2.m3618q("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            return null;
                        }
                        if (i2 < 0) {
                            break;
                        }
                        size2 = i2;
                    }
                }
                for (gs7 gs7Var : cs7Var2.mo1975a(linkedHashMap)) {
                    byte b = gs7Var.f11754a;
                    byte b2 = gs7Var.f11755b;
                    b0a b0aVar = sx1Var.f32997d;
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) b0aVar.f1944i;
                    if (linkedHashMap2.containsKey(Integer.valueOf(b))) {
                        Map map = (Map) linkedHashMap2.get(Integer.valueOf(b));
                        if (map == null) {
                            map = xn2.f40641i;
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(b2));
                    } else {
                        zContainsKey = false;
                    }
                    if (!zContainsKey) {
                        b0aVar.m802h(gs7Var);
                    }
                }
                LinkedHashMap linkedHashMapMo1979f = cs7Var2.mo1979f();
                List list2 = sx1Var.f33003j;
                boolean[] zArr2 = new boolean[list2.size()];
                for (Map.Entry entry : linkedHashMapMo1979f.entrySet()) {
                    p91 p91Var = (p91) entry.getKey();
                    for (p91 p91Var2 : (List) entry.getValue()) {
                        int size3 = list2.size() - 1;
                        if (size3 < 0) {
                            size3 = -1;
                            break;
                        }
                        while (true) {
                            int i3 = size3 - 1;
                            if (p91Var2.m8339e(list2.get(size3))) {
                                zArr2[size3] = true;
                                break;
                            }
                            if (i3 < 0) {
                                size3 = -1;
                                break;
                            }
                            size3 = i3;
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + p91Var2.m8337c() + ") for " + p91Var.m8337c() + " is missing in the database configuration.").toString());
                        }
                        Object obj = list2.get(size3);
                        p91Var2.getClass();
                        obj.getClass();
                        cs7Var2.f5055i.put(p91Var2, obj);
                    }
                }
                int size4 = list2.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i4 = size4 - 1;
                        if (!zArr2[size4]) {
                            b85.m952v(list2.get(size4), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.", "Unexpected type converter ");
                            return null;
                        }
                        if (i4 < 0) {
                            break;
                        }
                        size4 = i4;
                    }
                }
                if (qo1Var != null) {
                    oo1 oo1VarMo89O = qo1Var.mo89O(fv7.f10078I);
                    oo1VarMo89O.getClass();
                    so1 so1Var = (so1) oo1VarMo89O;
                    xr2 xr2Var = so1Var instanceof xr2 ? (xr2) so1Var : null;
                    if (xr2Var == null || (m92Var = xr2Var.mo819c0()) == null) {
                        m92Var = new m92(so1Var);
                    }
                    cs7Var2.f5049c = m92Var;
                    cs7Var2.f5050d = new f79(m92Var);
                    cs7Var2.f5047a = iz1.m5358e(qo1Var.mo88J(new co8((p34) qo1Var.mo89O(ko3.f18367w))));
                    boolean zM2104g = cs7Var2.m2104g();
                    q41 q41Var = cs7Var2.f5047a;
                    if (zM2104g) {
                        if (q41Var == null) {
                            z14.m12800N("coroutineScope");
                            throw null;
                        }
                        qo1VarMo88J = q41Var.f28327j.mo88J(so1Var.mo818b0(1));
                    } else {
                        if (q41Var == null) {
                            z14.m12800N("coroutineScope");
                            throw null;
                        }
                        qo1VarMo88J = q41Var.f28327j;
                    }
                    cs7Var2.f5048b = qo1VarMo88J;
                } else {
                    cs7Var2.f5049c = sx1Var.f33000g;
                    cs7Var2.f5050d = new f79(sx1Var.f33001h);
                    Executor executor = cs7Var2.f5049c;
                    if (executor == null) {
                        z14.m12800N("internalQueryExecutor");
                        throw null;
                    }
                    q41 q41VarM5358e = iz1.m5358e(x11.m11770E(kg3.m6300w(executor), ka5.m6133c()));
                    cs7Var2.f5047a = q41VarM5358e;
                    qo1 qo1Var2 = q41VarM5358e.f28327j;
                    f79 f79Var = cs7Var2.f5050d;
                    if (f79Var == null) {
                        z14.m12800N("internalTransactionExecutor");
                        throw null;
                    }
                    cs7Var2.f5048b = qo1Var2.mo88J(kg3.m6300w(f79Var));
                }
                au2 au2Var = cs7Var2.f5051e;
                if (au2Var == null) {
                    z14.m12800N("connectionManager");
                    throw null;
                }
                lo8 lo8VarM6522f = (lo8) au2Var.f1685h;
                if (lo8VarM6522f == null) {
                    lo8VarM6522f = null;
                    break;
                }
                while (!(lo8VarM6522f instanceof su6)) {
                    if (!(lo8VarM6522f instanceof l32)) {
                        lo8VarM6522f = null;
                        break;
                    }
                    lo8VarM6522f = ((l32) lo8VarM6522f).m6522f();
                }
                au2 au2Var2 = cs7Var2.f5051e;
                if (au2Var2 == null) {
                    z14.m12800N("connectionManager");
                    throw null;
                }
                lo8 lo8VarM6522f2 = (lo8) au2Var2.f1685h;
                if (lo8VarM6522f2 != null) {
                    while (!(lo8VarM6522f2 instanceof pe0)) {
                        if (lo8VarM6522f2 instanceof l32) {
                            lo8VarM6522f2 = ((l32) lo8VarM6522f2).m6522f();
                        }
                    }
                    lo8Var = lo8VarM6522f2;
                }
                return cs7Var2;
            }
            p91 p91Var3 = (p91) it2.next();
            int size5 = list.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i5 = size5 - 1;
                    if (p91Var3.m8339e(list.get(size5))) {
                        zArr[size5] = true;
                        i = size5;
                        break;
                    }
                    if (i5 < 0) {
                        break;
                    }
                    size5 = i5;
                }
            }
            if (i < 0) {
                b85.m950t(p91Var3.m8337c(), ") is missing in the database configuration.", "A required auto migration spec (");
                return null;
            }
            linkedHashMap.put(p91Var3, list.get(i));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13098b(qo1 qo1Var) {
        if (this.f43824g != null || this.f43825h != null) {
            fr2.m3618q("This builder has already been configured with an Executor. A RoomDatabase canonly be configured with either an Executor or a CoroutineContext.");
        } else if (qo1Var.mo89O(fv7.f10078I) != null) {
            this.f43831n = qo1Var;
        } else {
            fr2.m3618q("It is required that the coroutine context contain a dispatcher.");
        }
    }
}
