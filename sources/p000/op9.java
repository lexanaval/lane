package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class op9 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final C0554ox f26049b;

    /* JADX INFO: renamed from: c */
    public final se7 f26050c;

    /* JADX INFO: renamed from: d */
    public final se7 f26051d;

    /* JADX INFO: renamed from: e */
    public final kg8 f26052e;

    /* JADX INFO: renamed from: f */
    public t07 f26053f = m8112u();

    /* JADX INFO: renamed from: g */
    public final mg8 f26054g;

    /* JADX INFO: renamed from: h */
    public final se7 f26055h;

    /* JADX INFO: renamed from: i */
    public String f26056i;

    /* JADX INFO: renamed from: j */
    public long f26057j;

    /* JADX INFO: renamed from: k */
    public xf8 f26058k;

    /* JADX INFO: renamed from: l */
    public xf8 f26059l;

    /* JADX INFO: renamed from: m */
    public boolean f26060m;

    /* JADX INFO: renamed from: n */
    public mp9 f26061n;

    public op9(C0554ox c0554ox, se7 se7Var, se7 se7Var2, kg8 kg8Var) {
        this.f26049b = c0554ox;
        this.f26050c = se7Var;
        this.f26051d = se7Var2;
        this.f26052e = kg8Var;
        mg8 mg8VarM51e = a25.m51e(new kp9(this.f26053f == null));
        this.f26054g = mg8VarM51e;
        this.f26055h = ni0.m7572t(mg8VarM51e);
        e65.m2776G(r00.m9066R(this), null, null, new so9(this, null), 3);
    }

    /* JADX INFO: renamed from: A */
    public final t07 m8110A() {
        t07 t07VarM8112u = m8112u();
        if (!z14.m12812k(t07VarM8112u, this.f26053f)) {
            this.f26053f = t07VarM8112u;
            this.f26057j++;
            xf8 xf8Var = this.f26058k;
            if (xf8Var != null) {
                xf8Var.mo895i(null);
            }
            xf8 xf8Var2 = this.f26059l;
            if (xf8Var2 != null) {
                xf8Var2.mo895i(null);
            }
            this.f26060m = false;
            this.f26056i = null;
            this.f26061n = null;
            kp9 kp9Var = new kp9(this.f26053f == null);
            mg8 mg8Var = this.f26054g;
            mg8Var.getClass();
            mg8Var.m7181m(null, kp9Var);
        }
        return t07VarM8112u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: t */
    public final void m8111t(wo9 wo9Var, wo9 wo9Var2) {
        mg8 mg8Var;
        Object value;
        kp9 kp9Var;
        ?? arrayList;
        long j;
        do {
            mg8Var = this.f26054g;
            value = mg8Var.getValue();
            kp9Var = (kp9) value;
            boolean z = wo9Var2.f39086c;
            String str = wo9Var2.f39084a;
            if (!z) {
                arrayList = kp9Var.f18440a;
                if (arrayList == 0 || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (z14.m12812k(((wo9) it.next()).f39084a, str)) {
                            ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
                            for (wo9 wo9Var3 : arrayList) {
                                if (z14.m12812k(wo9Var3.f39084a, str)) {
                                    wo9Var3 = wo9Var2;
                                }
                                arrayList2.add(wo9Var3);
                            }
                            arrayList = arrayList2;
                            break;
                        }
                    }
                }
            } else {
                List list = kp9Var.f18440a;
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!z14.m12812k(((wo9) obj).f39084a, str)) {
                        arrayList.add(obj);
                    }
                }
            }
            int i = 0;
            if (wo9Var != 0 && !wo9Var.f39086c) {
                i = 1;
            }
            j = (kp9Var.f18442c + ((long) (!wo9Var2.f39086c ? 1 : 0))) - ((long) i);
            if (j < 0) {
                j = 0;
            }
        } while (!mg8Var.m7179k(value, kp9.m6375a(kp9Var, arrayList, wo9Var2, j, null, false, false, false, false, null, false, false, null, null, false, null, 65528)));
    }

    /* JADX INFO: renamed from: u */
    public final t07 m8112u() {
        Object value = this.f26050c.f32186i.getValue();
        if (!((Boolean) this.f26051d.f32186i.getValue()).booleanValue() || ((Boolean) this.f26052e.getValue()).booleanValue()) {
            value = null;
        }
        return (t07) value;
    }

    /* JADX INFO: renamed from: v */
    public final void m8113v() {
        no9 no9Var;
        if (m8110A() != null) {
            se7 se7Var = this.f26055h;
            if (((kp9) se7Var.f32186i.getValue()).f18453n || (no9Var = ((kp9) se7Var.f32186i.getValue()).f18452m) == null || no9Var.f24170b) {
                return;
            }
            m8115x(true);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8114w() {
        if (m8110A() != null) {
            se7 se7Var = this.f26055h;
            if (((kp9) se7Var.f32186i.getValue()).f18444e || ((kp9) se7Var.f32186i.getValue()).f18445f || m8110A() == null || ((kp9) se7Var.f32186i.getValue()).f18445f) {
                return;
            }
            m8116y(false);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m8115x(boolean z) {
        t07 t07VarM8110A = m8110A();
        if (t07VarM8110A == null) {
            return;
        }
        boolean z2 = z;
        this.f26060m = z2;
        while (true) {
            mg8 mg8Var = this.f26054g;
            Object value = mg8Var.getValue();
            if (mg8Var.m7179k(value, kp9.m6375a((kp9) value, null, null, 0L, null, false, false, false, false, null, false, false, null, null, true, null, 40959))) {
                this.f26059l = e65.m2776G(r00.m9066R(this), null, null, new w60(this, z2, t07VarM8110A, (nn1) null, (byte) 10), 3);
                return;
            }
            z2 = z;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m8116y(boolean z) {
        mg8 mg8Var;
        Object value;
        t07 t07VarM8110A = m8110A();
        if (t07VarM8110A == null) {
            return;
        }
        ep9 ep9Var = ((kp9) this.f26055h.f32186i.getValue()).f18443d;
        String str = z ? this.f26056i : null;
        xf8 xf8Var = this.f26058k;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        do {
            mg8Var = this.f26054g;
            value = mg8Var.getValue();
        } while (!mg8Var.m7179k(value, kp9.m6375a((kp9) value, null, null, 0L, null, false, !z, z, false, null, false, false, null, null, false, null, 64671)));
        this.f26058k = e65.m2776G(r00.m9066R(this), null, null, new q72(this, ep9Var, str, t07VarM8110A, z, (nn1) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ff A[Catch: all -> 0x0274, TryCatch #1 {all -> 0x0274, blocks: (B:37:0x00e4, B:40:0x00ec, B:42:0x00f0, B:44:0x00f8, B:49:0x010e, B:48:0x00ff, B:54:0x0125), top: B:127:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cf A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:13:0x0033, B:58:0x0138, B:59:0x013a, B:61:0x014c, B:63:0x0152, B:65:0x0157, B:67:0x018e, B:69:0x0196, B:72:0x019c, B:75:0x01a2, B:81:0x01b5, B:89:0x01cf, B:84:0x01be, B:87:0x01c7, B:94:0x01ea, B:91:0x01d6, B:93:0x01da, B:102:0x022c, B:103:0x0231, B:104:0x0232, B:18:0x0044, B:52:0x0122), top: B:126:0x0027 }] */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0274, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0275, code lost:
    
        r4 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x027e, code lost:
    
        if (p000.z14.m12812k(m8110A(), r9) != false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0286, code lost:
    
        r1 = r7.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02b4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m8117z(java.lang.String r32, boolean r33, p000.pn1 r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.op9.m8117z(java.lang.String, boolean, pn1):java.lang.Object");
    }
}
