package p000;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xg1 implements mg1, hb7 {

    /* JADX INFO: renamed from: q */
    public static final vg1 f40261q = new vg1((byte) 0);

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40262i;

    /* JADX INFO: renamed from: j */
    public Object f40263j;

    /* JADX INFO: renamed from: k */
    public Object f40264k;

    /* JADX INFO: renamed from: l */
    public final Object f40265l;

    /* JADX INFO: renamed from: m */
    public final Object f40266m;

    /* JADX INFO: renamed from: n */
    public final Object f40267n;

    /* JADX INFO: renamed from: o */
    public final Object f40268o;

    /* JADX INFO: renamed from: p */
    public Object f40269p;

    public xg1(ArrayList arrayList, ArrayList arrayList2, C0431ll c0431ll) {
        int i = 0;
        this.f40262i = (byte) 0;
        mb9 mb9Var = mb9.f21164i;
        this.f40263j = new HashMap();
        this.f40264k = new HashMap();
        this.f40265l = new HashMap();
        this.f40266m = new HashSet();
        this.f40268o = new AtomicReference();
        er2 er2Var = new er2();
        this.f40267n = er2Var;
        this.f40269p = c0431ll;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(zf1.m12927b(er2Var, er2.class, cn8.class, rb7.class));
        arrayList3.add(zf1.m12927b(this, xg1.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            zf1 zf1Var = (zf1) obj;
            if (zf1Var != null) {
                arrayList3.add(zf1Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((gb7) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((C0431ll) this.f40269p).m6879v(componentRegistrar));
                        it.remove();
                    }
                } catch (l24 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                for (Object obj3 : ((zf1) it2.next()).f43277b.toArray()) {
                    if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (((HashSet) this.f40266m).contains(obj3.toString())) {
                            it2.remove();
                            break;
                        }
                        ((HashSet) this.f40266m).add(obj3.toString());
                    }
                }
            }
            if (((HashMap) this.f40263j).isEmpty()) {
                vv6.m11128n(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.f40263j).keySet());
                arrayList6.addAll(arrayList3);
                vv6.m11128n(arrayList6);
            }
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                zf1 zf1Var2 = (zf1) obj4;
                ((HashMap) this.f40263j).put(zf1Var2, new lf4(new wg1(this, zf1Var2, (byte) 0)));
            }
            arrayList5.addAll(m12135o(arrayList3));
            arrayList5.addAll(m12136p());
            m12134n();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f40268o).get();
        if (bool != null) {
            m12131j((HashMap) this.f40263j, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: l */
    public static nq7 m12126l() {
        return new nq7(new pk5(400, "Invalid recommendation exclusion item", null, null, 12));
    }

    /* JADX INFO: renamed from: u */
    public static boolean m12127u(String str) {
        return !nl8.m7654p0(str) && str.length() <= 512;
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: d */
    public final synchronized gb7 mo2307d(qd7 qd7Var) {
        ej4 ej4Var = (ej4) ((HashMap) this.f40265l).get(qd7Var);
        if (ej4Var != null) {
            return ej4Var;
        }
        return f40261q;
    }

    @Override // p000.mg1
    /* JADX INFO: renamed from: e */
    public final synchronized gb7 mo2308e(qd7 qd7Var) {
        qu4.m8953i(qd7Var, "Null interface requested.");
        return (gb7) ((HashMap) this.f40264k).get(qd7Var);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d8 A[Catch: all -> 0x013f, TryCatch #1 {all -> 0x013f, blocks: (B:13:0x0035, B:36:0x00d0, B:38:0x00d8, B:39:0x00e0, B:52:0x012c, B:42:0x00e6, B:44:0x00ea, B:46:0x00f5, B:49:0x0105, B:50:0x0116, B:51:0x011e, B:56:0x0139, B:57:0x013e), top: B:66:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e0 A[Catch: all -> 0x013f, TryCatch #1 {all -> 0x013f, blocks: (B:13:0x0035, B:36:0x00d0, B:38:0x00d8, B:39:0x00e0, B:52:0x012c, B:42:0x00e6, B:44:0x00ea, B:46:0x00f5, B:49:0x0105, B:50:0x0116, B:51:0x011e, B:56:0x0139, B:57:0x013e), top: B:66:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6 A[Catch: all -> 0x013f, TryCatch #1 {all -> 0x013f, blocks: (B:13:0x0035, B:36:0x00d0, B:38:0x00d8, B:39:0x00e0, B:52:0x012c, B:42:0x00e6, B:44:0x00ea, B:46:0x00f5, B:49:0x0105, B:50:0x0116, B:51:0x011e, B:56:0x0139, B:57:0x013e), top: B:66:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ea A[Catch: all -> 0x013f, TryCatch #1 {all -> 0x013f, blocks: (B:13:0x0035, B:36:0x00d0, B:38:0x00d8, B:39:0x00e0, B:52:0x012c, B:42:0x00e6, B:44:0x00ea, B:46:0x00f5, B:49:0x0105, B:50:0x0116, B:51:0x011e, B:56:0x0139, B:57:0x013e), top: B:66:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x011e A[Catch: all -> 0x013f, TryCatch #1 {all -> 0x013f, blocks: (B:13:0x0035, B:36:0x00d0, B:38:0x00d8, B:39:0x00e0, B:52:0x012c, B:42:0x00e6, B:44:0x00ea, B:46:0x00f5, B:49:0x0105, B:50:0x0116, B:51:0x011e, B:56:0x0139, B:57:0x013e), top: B:66:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0139 A[Catch: all -> 0x013f, TRY_ENTER, TryCatch #1 {all -> 0x013f, blocks: (B:13:0x0035, B:36:0x00d0, B:38:0x00d8, B:39:0x00e0, B:52:0x012c, B:42:0x00e6, B:44:0x00ea, B:46:0x00f5, B:49:0x0105, B:50:0x0116, B:51:0x011e, B:56:0x0139, B:57:0x013e), top: B:66:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m12128g(dg7 dg7Var, String str, t07 t07Var, pn1 pn1Var) {
        fg7 fg7Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        String str2;
        eg7 eg7VarM12130i;
        dg7 dg7Var2;
        String str3;
        long j;
        qq7 nq7Var;
        qq7 qq7Var;
        if (pn1Var instanceof fg7) {
            fg7Var = (fg7) pn1Var;
            int i = fg7Var.f9399u;
            if ((i & Integer.MIN_VALUE) != 0) {
                fg7Var.f9399u = i - Integer.MIN_VALUE;
            } else {
                fg7Var = new fg7(this, pn1Var);
            }
        } else {
            fg7Var = new fg7(this, pn1Var);
        }
        Object obj = fg7Var.f9397s;
        int i2 = fg7Var.f9399u;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f40268o;
                fg7Var.f9390l = dg7Var;
                fg7Var.f9391m = str;
                fg7Var.f9392n = t07Var;
                fg7Var.f9393o = xf5Var;
                fg7Var.f9399u = 1;
                if (xf5Var.mo11012f(fg7Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = fg7Var.f9396r;
                eg7VarM12130i = fg7Var.f9395q;
                str2 = fg7Var.f9394p;
                xf5Var2 = fg7Var.f9393o;
                str3 = fg7Var.f9391m;
                dg7Var2 = fg7Var.f9390l;
                try {
                    yy4.m12769w(obj);
                    qq7Var = (qq7) obj;
                    if (m12140t(j, str2)) {
                        if (qq7Var instanceof nq7) {
                            nq7Var = qq7Var;
                        } else {
                            if (qq7Var instanceof pq7) {
                                throw new sf1();
                            }
                            if (((ag7) ((pq7) qq7Var).f27693a).f745a == dg7Var2 || !z14.m12812k(((ag7) ((pq7) qq7Var).f27693a).f746b, str3)) {
                                this.f40269p = null;
                                nq7Var = new nq7(new rk5("Unexpected recommendation exclusion"));
                            } else {
                                if (eg7VarM12130i != null) {
                                    this.f40269p = eg7.m2894a(eg7VarM12130i, i15.m4849s(eg7VarM12130i.f7655c, new ox5(dg7Var2, str3)));
                                }
                                nq7Var = new pq7(dc9.f5870a);
                            }
                        }
                        qo1 qo1Var = fg7Var.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                    } else {
                        this.f40269p = null;
                        nq7Var = new nq7(sk5Var);
                    }
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return nq7Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = fg7Var.f9393o;
            t07Var = fg7Var.f9392n;
            str = fg7Var.f9391m;
            dg7 dg7Var3 = fg7Var.f9390l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            dg7Var = dg7Var3;
            if (m12127u(str)) {
                str2 = (String) ((gf9) this.f40263j).mo240b();
                long jLongValue = ((Number) ((gf9) this.f40267n).mo240b()).longValue();
                if (t07Var != null && (!z14.m12812k(t07Var.f33184a, str2) || t07Var.f33185b != jLongValue)) {
                    nq7Var = new nq7(sk5Var);
                } else {
                    if (str2 != null) {
                        eg7VarM12130i = m12130i(jLongValue, str2);
                        xf9 xf9Var = (xf9) this.f40265l;
                        fg7Var.f9390l = dg7Var;
                        fg7Var.f9391m = str;
                        fg7Var.f9392n = null;
                        fg7Var.f9393o = xf5Var;
                        fg7Var.f9394p = str2;
                        fg7Var.f9395q = eg7VarM12130i;
                        fg7Var.f9396r = jLongValue;
                        fg7Var.f9399u = 2;
                        Object objMo272m = xf9Var.mo272m(dg7Var, str, str2, fg7Var);
                        if (objMo272m != ap1Var) {
                            xf5Var2 = xf5Var;
                            obj = objMo272m;
                            dg7Var2 = dg7Var;
                            str3 = str;
                            j = jLongValue;
                            qq7Var = (qq7) obj;
                            if (m12140t(j, str2)) {
                                this.f40269p = null;
                                nq7Var = new nq7(sk5Var);
                            } else {
                                if (qq7Var instanceof nq7) {
                                    nq7Var = qq7Var;
                                } else {
                                    if (qq7Var instanceof pq7) {
                                        throw new sf1();
                                    }
                                    if (((ag7) ((pq7) qq7Var).f27693a).f745a == dg7Var2) {
                                        this.f40269p = null;
                                        nq7Var = new nq7(new rk5("Unexpected recommendation exclusion"));
                                    } else {
                                        this.f40269p = null;
                                        nq7Var = new nq7(new rk5("Unexpected recommendation exclusion"));
                                    }
                                }
                                qo1 qo1Var2 = fg7Var.f27540j;
                                qo1Var2.getClass();
                                b04.m782t(qo1Var2);
                            }
                            xf5Var = xf5Var2;
                        }
                        return ap1Var;
                    }
                    this.f40269p = null;
                    nq7Var = new nq7(sk5Var);
                }
            } else {
                nq7Var = m12126l();
            }
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    @Override // p000.hb7
    public final Object get() {
        Context context = (Context) ((ct7) this.f40263j).f5083j;
        ha5 ha5Var = (ha5) ((hb7) this.f40264k).get();
        pu7 pu7Var = (pu7) ((hb7) this.f40265l).get();
        oa1 oa1Var = (oa1) ((j05) this.f40266m).get();
        Executor executor = (Executor) ((hb7) this.f40267n).get();
        pu7 pu7Var2 = (pu7) ((hb7) this.f40268o).get();
        de7 de7Var = new de7((byte) 12);
        gm7 gm7Var = new gm7((byte) 10);
        pu7 pu7Var3 = (pu7) ((hb7) this.f40269p).get();
        sf0 sf0Var = new sf0();
        sf0Var.f32190a = context;
        sf0Var.f32191b = ha5Var;
        sf0Var.f32192c = pu7Var;
        sf0Var.f32193d = oa1Var;
        sf0Var.f32194e = executor;
        sf0Var.f32195f = pu7Var2;
        sf0Var.f32196g = de7Var;
        sf0Var.f32197h = gm7Var;
        sf0Var.f32198i = pu7Var3;
        return sf0Var;
    }

    /* JADX INFO: renamed from: h */
    public final s45 m12129h() {
        n45 n45Var;
        j45 j45Var = (j45) this.f40266m;
        UUID uuid = (UUID) j45Var.f15693d;
        du4.m2560t(((Uri) j45Var.f15694e) == null || uuid != null);
        Uri uri = (Uri) this.f40264k;
        if (uri != null) {
            n45Var = new n45(uri, null, uuid != null ? new k45(j45Var) : null, null, Collections.EMPTY_LIST, null, (fl7) this.f40267n, -9223372036854775807L);
        } else {
            n45Var = null;
        }
        String str = (String) this.f40263j;
        if (str == null) {
            str = "";
        }
        return new s45(str, new i45((g45) this.f40265l), n45Var, new m45((l45) this.f40268o), w45.f38114M, (o45) this.f40269p);
    }

    /* JADX INFO: renamed from: i */
    public final eg7 m12130i(long j, String str) {
        eg7 eg7Var = (eg7) this.f40269p;
        if (eg7Var == null || !z14.m12812k(eg7Var.f7653a, str) || eg7Var.f7654b != j) {
            eg7Var = null;
        }
        this.f40269p = eg7Var;
        return eg7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m12131j(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            zf1 zf1Var = (zf1) entry.getKey();
            gb7 gb7Var = (gb7) entry.getValue();
            boolean z2 = zf1Var.f43279d;
            if (z2 == 1 || (z2 == 2 && z)) {
                gb7Var.get();
            }
        }
        er2 er2Var = (er2) this.f40267n;
        synchronized (er2Var) {
            arrayDeque = er2Var.f8257b;
            if (arrayDeque != null) {
                er2Var.f8257b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                px7.m8567c();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m12132k() {
        Map map = (Map) ((xj1) this.f40268o).m12204d(vm3.f37278a);
        if (map != null) {
            return map.get(gp3.f11596a);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00cf A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0033, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:46:0x0122, B:39:0x00dd, B:41:0x00e1, B:42:0x00f0, B:44:0x00f6, B:45:0x0109, B:50:0x012f, B:51:0x0134), top: B:59:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0033, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:46:0x0122, B:39:0x00dd, B:41:0x00e1, B:42:0x00f0, B:44:0x00f6, B:45:0x0109, B:50:0x012f, B:51:0x0134), top: B:59:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00db  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0033, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:46:0x0122, B:39:0x00dd, B:41:0x00e1, B:42:0x00f0, B:44:0x00f6, B:45:0x0109, B:50:0x012f, B:51:0x0134), top: B:59:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0033, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:46:0x0122, B:39:0x00dd, B:41:0x00e1, B:42:0x00f0, B:44:0x00f6, B:45:0x0109, B:50:0x012f, B:51:0x0134), top: B:59:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6 A[Catch: all -> 0x0135, LOOP:0: B:42:0x00f0->B:44:0x00f6, LOOP_END, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0033, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:46:0x0122, B:39:0x00dd, B:41:0x00e1, B:42:0x00f0, B:44:0x00f6, B:45:0x0109, B:50:0x012f, B:51:0x0134), top: B:59:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x012f A[Catch: all -> 0x0135, TRY_ENTER, TryCatch #0 {all -> 0x0135, blocks: (B:13:0x0033, B:33:0x00c7, B:35:0x00cf, B:36:0x00d7, B:46:0x0122, B:39:0x00dd, B:41:0x00e1, B:42:0x00f0, B:44:0x00f6, B:45:0x0109, B:50:0x012f, B:51:0x0134), top: B:59:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m12133m(dg7 dg7Var, String str, nn1 nn1Var) throws Throwable {
        gg7 gg7Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        String str2;
        dg7 dg7Var2;
        String str3;
        long j;
        qq7 pq7Var;
        qq7 qq7Var;
        LinkedHashSet linkedHashSet;
        if (nn1Var instanceof gg7) {
            gg7Var = (gg7) nn1Var;
            int i = gg7Var.f11087s;
            if ((i & Integer.MIN_VALUE) != 0) {
                gg7Var.f11087s = i - Integer.MIN_VALUE;
            } else {
                gg7Var = new gg7(this, nn1Var);
            }
        } else {
            gg7Var = new gg7(this, nn1Var);
        }
        Object obj = gg7Var.f11085q;
        int i2 = gg7Var.f11087s;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f40268o;
                gg7Var.f11080l = dg7Var;
                gg7Var.f11081m = str;
                gg7Var.f11082n = xf5Var;
                gg7Var.f11087s = 1;
                if (xf5Var.mo11012f(gg7Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = gg7Var.f11084p;
                str2 = gg7Var.f11083o;
                xf5Var2 = gg7Var.f11082n;
                str3 = gg7Var.f11081m;
                dg7Var2 = gg7Var.f11080l;
                try {
                    yy4.m12769w(obj);
                    qq7Var = (qq7) obj;
                    if (m12140t(j, str2)) {
                        if (qq7Var instanceof nq7) {
                            pq7Var = qq7Var;
                        } else {
                            if (qq7Var instanceof pq7) {
                                throw new sf1();
                            }
                            Iterable<ag7> iterable = (Iterable) ((pq7) qq7Var).f27693a;
                            linkedHashSet = new LinkedHashSet();
                            for (ag7 ag7Var : iterable) {
                                linkedHashSet.add(new ox5(ag7Var.f745a, ag7Var.f746b));
                            }
                            this.f40269p = new eg7(str2, j, linkedHashSet);
                            pq7Var = new pq7(Boolean.valueOf(linkedHashSet.contains(new ox5(dg7Var2, str3))));
                        }
                        qo1 qo1Var = gg7Var.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                    } else {
                        this.f40269p = null;
                        pq7Var = new nq7(sk5Var);
                    }
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return pq7Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = gg7Var.f11082n;
            str = gg7Var.f11081m;
            dg7 dg7Var3 = gg7Var.f11080l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            dg7Var = dg7Var3;
            if (m12127u(str)) {
                str2 = (String) ((gf9) this.f40263j).mo240b();
                long jLongValue = ((Number) ((gf9) this.f40267n).mo240b()).longValue();
                if (str2 == null) {
                    this.f40269p = null;
                    pq7Var = new nq7(sk5Var);
                } else {
                    eg7 eg7VarM12130i = m12130i(jLongValue, str2);
                    if (eg7VarM12130i == null) {
                        C0868xd c0868xd = (C0868xd) this.f40264k;
                        gg7Var.f11080l = dg7Var;
                        gg7Var.f11081m = str;
                        gg7Var.f11082n = xf5Var;
                        gg7Var.f11083o = str2;
                        gg7Var.f11084p = jLongValue;
                        gg7Var.f11087s = 2;
                        Object objMo5o = c0868xd.mo5o(str2, gg7Var);
                        if (objMo5o != ap1Var) {
                            xf5Var2 = xf5Var;
                            obj = objMo5o;
                            dg7Var2 = dg7Var;
                            str3 = str;
                            j = jLongValue;
                            qq7Var = (qq7) obj;
                            if (m12140t(j, str2)) {
                                this.f40269p = null;
                                pq7Var = new nq7(sk5Var);
                            } else {
                                if (qq7Var instanceof nq7) {
                                    pq7Var = qq7Var;
                                } else {
                                    if (qq7Var instanceof pq7) {
                                        throw new sf1();
                                    }
                                    Iterable<ag7> iterable2 = (Iterable) ((pq7) qq7Var).f27693a;
                                    linkedHashSet = new LinkedHashSet();
                                    while (r13.hasNext()) {
                                        linkedHashSet.add(new ox5(ag7Var.f745a, ag7Var.f746b));
                                    }
                                    this.f40269p = new eg7(str2, j, linkedHashSet);
                                    pq7Var = new pq7(Boolean.valueOf(linkedHashSet.contains(new ox5(dg7Var2, str3))));
                                }
                                qo1 qo1Var2 = gg7Var.f27540j;
                                qo1Var2.getClass();
                                b04.m782t(qo1Var2);
                            }
                            xf5Var = xf5Var2;
                        }
                        return ap1Var;
                    }
                    pq7Var = new pq7(Boolean.valueOf(eg7VarM12130i.f7655c.contains(new ox5(dg7Var, str))));
                }
            } else {
                pq7Var = m12126l();
            }
            xf5Var.mo11013g(null);
            return pq7Var;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m12134n() {
        for (zf1 zf1Var : ((HashMap) this.f40263j).keySet()) {
            for (k42 k42Var : zf1Var.f43278c) {
                if (k42Var.f17263b == 2 && !((HashMap) this.f40265l).containsKey(k42Var.f17262a)) {
                    HashMap map = (HashMap) this.f40265l;
                    qd7 qd7Var = k42Var.f17262a;
                    Set set = Collections.EMPTY_SET;
                    ej4 ej4Var = new ej4();
                    ej4Var.f7837b = null;
                    ej4Var.f7836a = Collections.newSetFromMap(new ConcurrentHashMap());
                    ej4Var.f7836a.addAll(set);
                    map.put(qd7Var, ej4Var);
                } else if (((HashMap) this.f40264k).containsKey(k42Var.f17262a)) {
                    continue;
                } else {
                    byte b = k42Var.f17263b;
                    if (b == 1) {
                        throw new l42("Unsatisfied dependency for component " + zf1Var + ": " + k42Var.f17262a);
                    }
                    if (b != 2) {
                        HashMap map2 = (HashMap) this.f40264k;
                        qd7 qd7Var2 = k42Var.f17262a;
                        b85 b85Var = xu5.f40912c;
                        vg1 vg1Var = xu5.f40913d;
                        xu5 xu5Var = new xu5();
                        xu5Var.f40914a = b85Var;
                        xu5Var.f40915b = vg1Var;
                        map2.put(qd7Var2, xu5Var);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final ArrayList m12135o(ArrayList arrayList) {
        HashMap map = (HashMap) this.f40264k;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zf1 zf1Var = (zf1) obj;
            if (!zf1Var.f43280e) {
                gb7 gb7Var = (gb7) ((HashMap) this.f40263j).get(zf1Var);
                for (qd7 qd7Var : zf1Var.f43277b) {
                    if (map.containsKey(qd7Var)) {
                        arrayList2.add(new RunnableC0172ek((xu5) ((gb7) map.get(qd7Var)), gb7Var, (byte) 3));
                    } else {
                        map.put(qd7Var, gb7Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: p */
    public final ArrayList m12136p() {
        HashMap map = (HashMap) this.f40265l;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.f40263j).entrySet()) {
            zf1 zf1Var = (zf1) entry.getKey();
            if (zf1Var.f43280e) {
                gb7 gb7Var = (gb7) entry.getValue();
                for (qd7 qd7Var : zf1Var.f43277b) {
                    if (!map2.containsKey(qd7Var)) {
                        map2.put(qd7Var, new HashSet());
                    }
                    ((Set) map2.get(qd7Var)).add(gb7Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                ej4 ej4Var = (ej4) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new RunnableC0172ek(ej4Var, (gb7) it.next(), (byte) 4));
                }
            } else {
                qd7 qd7Var2 = (qd7) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                ej4 ej4Var2 = new ej4();
                ej4Var2.f7837b = null;
                ej4Var2.f7836a = Collections.newSetFromMap(new ConcurrentHashMap());
                ej4Var2.f7836a.addAll(set);
                map.put(qd7Var2, ej4Var2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public final void m12137q(pg2 pg2Var, Long l) {
        int i;
        u62 u62Var = (u62) ((xh2) this.f40264k).mo240b();
        if (u62Var != null && u62Var.f35181c == ((t07) this.f40263j).f33185b && u62Var.f35180b.equals((String) ((rp8) this.f40267n).getValue())) {
            C0308i8 c0308i8 = (C0308i8) this.f40265l;
            qg2 qg2Var = pg2Var.f27244a;
            Integer num = pg2Var.f27245b;
            byte b = qg2Var.f28784j;
            if ((num != null && num.intValue() == 15) || qg2Var.f28784j == 13) {
                i = 4;
            } else if (num != null) {
                i = 3;
            } else {
                i = qg2Var.f28785k ? 2 : 1;
            }
            int i2 = i;
            String str = (String) ((rp8) this.f40266m).getValue();
            short s = qg2Var.f28783i;
            c0308i8.mo5o(new s62(0L, 4, b, i2, str, (String) null, (String) null, (String) null, (Integer) null, pg2Var.f27246c, pg2Var.f27245b, Integer.valueOf(s), l != null ? Long.valueOf(nv4.m7754m(l.longValue(), 0L, 86400000L)) : null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (b72) null, 2081731), u62Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d6 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:13:0x0035, B:36:0x00ce, B:38:0x00d6, B:40:0x00df, B:43:0x00e5, B:44:0x00f6), top: B:55:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:13:0x0035, B:36:0x00ce, B:38:0x00d6, B:40:0x00df, B:43:0x00e5, B:44:0x00f6), top: B:55:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public final Object m12138r(dg7 dg7Var, String str, t07 t07Var, pn1 pn1Var) {
        hg7 hg7Var;
        xf5 xf5Var;
        xf5 xf5Var2;
        String str2;
        eg7 eg7VarM12130i;
        dg7 dg7Var2;
        String str3;
        long j;
        qq7 nq7Var;
        qq7 qq7Var;
        if (pn1Var instanceof hg7) {
            hg7Var = (hg7) pn1Var;
            int i = hg7Var.f12781u;
            if ((i & Integer.MIN_VALUE) != 0) {
                hg7Var.f12781u = i - Integer.MIN_VALUE;
            } else {
                hg7Var = new hg7(this, pn1Var);
            }
        } else {
            hg7Var = new hg7(this, pn1Var);
        }
        Object obj = hg7Var.f12779s;
        int i2 = hg7Var.f12781u;
        sk5 sk5Var = sk5.f32500i;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                xf5Var = (xf5) this.f40268o;
                hg7Var.f12772l = dg7Var;
                hg7Var.f12773m = str;
                hg7Var.f12774n = t07Var;
                hg7Var.f12775o = xf5Var;
                hg7Var.f12781u = 1;
                if (xf5Var.mo11012f(hg7Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = hg7Var.f12778r;
                eg7VarM12130i = hg7Var.f12777q;
                str2 = hg7Var.f12776p;
                xf5Var2 = hg7Var.f12775o;
                str3 = hg7Var.f12773m;
                dg7Var2 = hg7Var.f12772l;
                try {
                    yy4.m12769w(obj);
                    qq7Var = (qq7) obj;
                    if (m12140t(j, str2)) {
                        if ((qq7Var instanceof pq7) && eg7VarM12130i != null) {
                            this.f40269p = eg7.m2894a(eg7VarM12130i, i15.m4845o(eg7VarM12130i.f7655c, new ox5(dg7Var2, str3)));
                        }
                        qo1 qo1Var = hg7Var.f27540j;
                        qo1Var.getClass();
                        b04.m782t(qo1Var);
                        nq7Var = qq7Var;
                    } else {
                        this.f40269p = null;
                        nq7Var = new nq7(sk5Var);
                    }
                    xf5Var = xf5Var2;
                    xf5Var.mo11013g(null);
                    return nq7Var;
                } catch (Throwable th) {
                    th = th;
                    xf5Var2.mo11013g(null);
                    throw th;
                }
            }
            xf5 xf5Var3 = hg7Var.f12775o;
            t07Var = hg7Var.f12774n;
            str = hg7Var.f12773m;
            dg7 dg7Var3 = hg7Var.f12772l;
            yy4.m12769w(obj);
            xf5Var = xf5Var3;
            dg7Var = dg7Var3;
            if (m12127u(str)) {
                str2 = (String) ((gf9) this.f40263j).mo240b();
                long jLongValue = ((Number) ((gf9) this.f40267n).mo240b()).longValue();
                if (t07Var != null && (!z14.m12812k(t07Var.f33184a, str2) || t07Var.f33185b != jLongValue)) {
                    nq7Var = new nq7(sk5Var);
                } else {
                    if (str2 != null) {
                        eg7VarM12130i = m12130i(jLongValue, str2);
                        xf9 xf9Var = (xf9) this.f40266m;
                        hg7Var.f12772l = dg7Var;
                        hg7Var.f12773m = str;
                        hg7Var.f12774n = null;
                        hg7Var.f12775o = xf5Var;
                        hg7Var.f12776p = str2;
                        hg7Var.f12777q = eg7VarM12130i;
                        hg7Var.f12778r = jLongValue;
                        hg7Var.f12781u = 2;
                        Object objMo272m = xf9Var.mo272m(dg7Var, str, str2, hg7Var);
                        if (objMo272m != ap1Var) {
                            xf5Var2 = xf5Var;
                            obj = objMo272m;
                            dg7Var2 = dg7Var;
                            str3 = str;
                            j = jLongValue;
                            qq7Var = (qq7) obj;
                            if (m12140t(j, str2)) {
                                this.f40269p = null;
                                nq7Var = new nq7(sk5Var);
                            } else {
                                if (qq7Var instanceof pq7) {
                                    this.f40269p = eg7.m2894a(eg7VarM12130i, i15.m4845o(eg7VarM12130i.f7655c, new ox5(dg7Var2, str3)));
                                }
                                qo1 qo1Var2 = hg7Var.f27540j;
                                qo1Var2.getClass();
                                b04.m782t(qo1Var2);
                                nq7Var = qq7Var;
                            }
                            xf5Var = xf5Var2;
                        }
                        return ap1Var;
                    }
                    this.f40269p = null;
                    nq7Var = new nq7(sk5Var);
                }
            } else {
                nq7Var = m12126l();
            }
            xf5Var.mo11013g(null);
            return nq7Var;
        } catch (Throwable th2) {
            th = th2;
            xf5Var2 = xf5Var;
            xf5Var2.mo11013g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[PHI: r0
  0x003c: PHI (r0v5 pg2) = (r0v4 pg2), (r0v7 pg2) binds: [B:17:0x002f, B:21:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: s */
    public final void m12139s() {
        qg2 qg2Var;
        og2 og2Var = (og2) ((mg8) this.f40268o).getValue();
        pg2 pg2Var = og2Var.f25339a;
        if (pg2Var == null) {
            return;
        }
        int iOrdinal = pg2Var.f27244a.ordinal();
        if (iOrdinal != 41) {
            if (iOrdinal == 43 && og2Var.f25342d) {
                qg2Var = qg2.ARTWORK_STARTED;
            } else {
                qg2Var = null;
            }
        } else if (og2Var.f25341c) {
            qg2Var = qg2.AUDIO_STARTED;
        } else {
            qg2Var = null;
        }
        pg2 pg2Var2 = og2Var.f25340b;
        if (pg2Var2 != null) {
            pg2Var = pg2Var2;
        } else {
            pg2Var2 = qg2Var != null ? new pg2(qg2Var, null, null) : null;
            if (pg2Var2 != null) {
                pg2Var = pg2Var2;
            }
        }
        m12137q(pg2Var, null);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m12140t(long j, String str) {
        return z14.m12812k(((gf9) this.f40263j).mo240b(), str) && ((Number) ((gf9) this.f40267n).mo240b()).longValue() == j;
    }

    public final String toString() {
        switch (this.f40262i) {
            case 2:
                return "HttpRequestData(url=" + ((vd9) this.f40263j) + ", method=" + ((rn3) this.f40264k) + ')';
            default:
                return super.toString();
        }
    }

    public xg1(t07 t07Var, xh2 xh2Var, C0308i8 c0308i8) {
        this.f40262i = (byte) 1;
        t07Var.getClass();
        this.f40263j = t07Var;
        this.f40264k = xh2Var;
        this.f40265l = c0308i8;
        this.f40266m = new rp8(new td2((byte) 9));
        this.f40267n = new rp8(new C0083c6(this, (byte) 29));
        this.f40268o = a25.m51e(new og2(null, null, false, false));
        this.f40269p = new rg2(new C0867xc(this, (byte) 12), (byte) 0);
    }

    public xg1(ct7 ct7Var, hb7 hb7Var, hb7 hb7Var2, j05 j05Var, hb7 hb7Var3, hb7 hb7Var4, hb7 hb7Var5) {
        this.f40262i = (byte) 5;
        this.f40263j = ct7Var;
        this.f40264k = hb7Var;
        this.f40265l = hb7Var2;
        this.f40266m = j05Var;
        this.f40267n = hb7Var3;
        this.f40268o = hb7Var4;
        this.f40269p = hb7Var5;
    }

    public xg1(gf9 gf9Var, C0868xd c0868xd, xf9 xf9Var, xf9 xf9Var2, gf9 gf9Var2) {
        this.f40262i = (byte) 4;
        this.f40263j = gf9Var;
        this.f40264k = c0868xd;
        this.f40265l = xf9Var;
        this.f40266m = xf9Var2;
        this.f40267n = gf9Var2;
        this.f40268o = new xf5();
    }

    public xg1() {
        this.f40262i = (byte) 3;
        this.f40265l = new g45();
        this.f40266m = new j45();
        List list = Collections.EMPTY_LIST;
        js3 js3Var = ms3.f22705j;
        this.f40267n = fl7.f9570m;
        this.f40268o = new l45();
        this.f40269p = o45.f24819d;
    }

    public xg1(vd9 vd9Var, rn3 rn3Var, ff3 ff3Var, gv5 gv5Var, co8 co8Var, xj1 xj1Var) {
        Object objKeySet;
        this.f40262i = (byte) 2;
        rn3Var.getClass();
        this.f40263j = vd9Var;
        this.f40264k = rn3Var;
        this.f40265l = ff3Var;
        this.f40266m = gv5Var;
        this.f40267n = co8Var;
        this.f40268o = xj1Var;
        Map map = (Map) xj1Var.m12204d(vm3.f37278a);
        this.f40269p = (map == null || (objKeySet = map.keySet()) == null) ? co2.f4694i : objKeySet;
    }
}
