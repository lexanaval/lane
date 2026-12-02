package p000;

import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qp0 {

    /* JADX INFO: renamed from: a */
    public static final long f29173a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f29174b = jo7.m5801h(4287664272L);

    /* JADX INFO: renamed from: c */
    public static final long f29175c = bc1.m1005c(0.075f, bc1.f2451e);

    /* JADX INFO: renamed from: d */
    public static final List f29176d = zl5.m13005E(new pe8(jo7.m5801h(4286017653L), 4544672456482477834L, 1.15f, 0.35f, 0.27f), new pe8(jo7.m5801h(4282661950L), 4428659729074780897L, 0.95f, 0.34f, 0.11f));

    /* JADX INFO: renamed from: a */
    public static final void m8823a(sp0 sp0Var, w73 w73Var, y73 y73Var, ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        bp0 bp0Var;
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(-61842938);
        int i2 = i | (k93Var.m6066d(sp0Var.ordinal()) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | 3072;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            k93Var.m6061a0(698488568, sp0Var);
            boolean z = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                bp0 bp0Var2 = cp0.f4890a;
                int iOrdinal = sp0Var.ordinal();
                if (iOrdinal == 0) {
                    bp0Var = cp0.f4890a;
                } else if (iOrdinal == 1) {
                    bp0Var = cp0.f4891b;
                } else if (iOrdinal == 2) {
                    bp0Var = cp0.f4892c;
                } else {
                    if (iOrdinal != 3) {
                        fr2.m3615n();
                        return;
                    }
                    bp0Var = cp0.f4893d;
                }
                objM6051Q = bp0Var;
                k93Var.m6083l0(objM6051Q);
            }
            bp0 bp0Var3 = (bp0) objM6051Q;
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
            String strM2880a = ec4.m2880a(bp0Var3.f3059b, new Object[0], k93Var);
            lb5 lb5Var = lb5.f19503i;
            m8825c(yi4VarM322a, strM2880a, w73Var, ds7.m2477S(lb5Var, "badge_guide_article"), e72.m2831y(547011613, new fo0(yi4VarM322a, bp0Var3, y73Var, (byte) 1), k93Var), k93Var, ((i2 << 3) & 896) | 24576);
            k93Var.m6090p(false);
            ob5Var2 = lb5Var;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d20((Object) sp0Var, w73Var, (Object) y73Var, (Object) ob5Var2, i, (byte) 5);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8824b(int i, w73 w73Var, y73 y73Var, k93 k93Var, ob5 ob5Var) {
        ob5 ob5Var2;
        w73Var.getClass();
        y73Var.getClass();
        k93Var.m6067d0(981967551);
        int i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i | (k93Var.m6074h(y73Var) ? 32 : 16) | 384;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
            ob5Var2 = lb5.f19503i;
            m8825c(yi4VarM322a, null, w73Var, ds7.m2477S(ob5Var2, "badge_guide_overview"), e72.m2831y(-985540631, new sj0(yi4VarM322a, y73Var, (byte) 1), k93Var), k93Var, ((i2 << 6) & 896) | 24624);
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new kp0(w73Var, y73Var, ob5Var2, i);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r42v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r42v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 8 more
     */
    /* JADX WARN: Failed to set immutable type for var: r42v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r42v0 ??, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v0 k93, new type: k93
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    /* JADX INFO: renamed from: c */
    public static final void m8825c(yi4 yi4Var, String str, w73 w73Var, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        k93 k93Var2;
        lb5 lb5Var;
        k93 k93Var3;
        boolean z;
        w73 w73Var2 = w73Var;
        k93 k93Var4 = k93Var;
        k93Var4.m6067d0(-1232655884);
        if ((i & 6) == 0) {
            i2 = (k93Var4.m6070f(yi4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var4.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var4.m6074h(w73Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var4.m6070f(ob5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var4.m6074h(bh1Var) ? 16384 : 8192;
        }
        int i3 = i2;
        if (k93Var4.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            WeakHashMap weakHashMap = nn9.f24117w;
            float fM11163d = z14.m12814m(s05.m9513l(k93Var4).f24123f, k93Var4).m11163d();
            float fMo1367a = z14.m12814m(s05.m9513l(k93Var4).f24122e, k93Var4).mo1367a() + 30.0f;
            float f = fM11163d + 110.0f;
            float fMo859r0 = ((e42) k93Var4.m6078j(oj1.f25525h)).mo859r0(64.0f);
            int i4 = i3 & 14;
            boolean zM6064c = (i4 == 4) | k93Var4.m6064c(fMo859r0);
            Object objM6051Q = k93Var4.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6064c || objM6051Q == obj) {
                objM6051Q = ae8.m271b(new C0089cc(yi4Var, fMo859r0, (byte) 1));
                k93Var4.m6083l0(objM6051Q);
            }
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((Boolean) ((jg8) objM6051Q).getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11780Q(180, 0, null, 6), "badgeGuideHeaderTitle", k93Var4, 3120, 20);
            ob5 ob5VarM7960d = ob8.m7960d(ob5Var, 1.0f);
            nk3 nk3Var = e65.f7205r;
            long j = f29173a;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, j, nk3Var);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l = k93Var4.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var4.m6071f0();
            boolean z2 = k93Var4.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var4, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var4, numValueOf);
            tt4.m10369D(k93Var4);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P);
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var2, 1.0f);
            boolean z3 = i4 == 4;
            Object objM6051Q2 = k93Var4.m6051Q();
            if (z3 || objM6051Q2 == obj) {
                objM6051Q2 = new C0128dc(yi4Var, (byte) 8);
                k93Var4.m6083l0(objM6051Q2);
            }
            w73 w73Var3 = (w73) objM6051Q2;
            boolean zM6064c2 = (i4 == 4) | k93Var4.m6064c(fMo859r0);
            Object objM6051Q3 = k93Var4.m6051Q();
            if (zM6064c2 || objM6051Q3 == obj) {
                objM6051Q3 = new C0089cc(yi4Var, fMo859r0, (byte) 2);
                k93Var4.m6083l0(objM6051Q3);
            }
            float f2 = fM11163d + 112.0f;
            ob5 ob5VarM9648C = s85.m9648C(ob5VarM7960d2, w73Var3, (w73) objM6051Q3, f2, j, (fM11163d + 66.0f) / f2, null, bc1.m1005c(0.1f, bc1.f2448b), 80);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l2 = k93Var4.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, ob5VarM9648C);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var4, qh1Var3, k93Var4);
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P2);
            qz0.m9034a(k15.m5965v(uz0.f36301a.mo10593a(lb5Var2), j, f29176d, null, 12), k93Var4, 0);
            int i5 = i3 >> 6;
            bh1Var.mo272m(new gb2(f), new gb2(fMo1367a), k93Var4, Integer.valueOf(i5 & 896));
            k93Var4.m6090p(true);
            ob5 ob5VarM2477S = ds7.m2477S(ni0.m7533T(ni0.m7531R(j15.m5440H(ob8.m7962f(lb5Var2, 1.0f)), 20.0f, 0.0f, 2), 0.0f, 24.0f, 0.0f, 0.0f, 13), "badge_guide_header");
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var4, 48);
            int iHashCode3 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l3 = k93Var4.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var4, ob5VarM2477S);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var4, qh1Var3, k93Var4);
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P3);
            w73Var2 = w73Var;
            gn0.m4167c(w73Var2, null, k93Var4, i5 & 14, 2);
            if4 if4Var = new if4(1.0f, true);
            s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode4 = Long.hashCode(k93Var4.f17470T);
            n16 n16VarM6082l4 = k93Var4.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var4, if4Var);
            k93Var4.m6071f0();
            if (k93Var4.f17469S) {
                k93Var4.m6080k(dc4Var);
            } else {
                k93Var4.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var4, s15VarM9036c3);
            tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var4, qh1Var3, k93Var4);
            tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P4);
            if (str != null) {
                k93Var4.m6065c0(2132436593);
                mt7 mt7VarM8135a = ot7.m8135a(50);
                ob5 ob5VarM7966j = ob8.m7966j(lb5Var2, 44.0f, 0.0f, 2);
                boolean zM6070f = k93Var4.m6070f(jg8VarM8873b);
                Object objM6051Q4 = k93Var4.m6051Q();
                if (zM6070f || objM6051Q4 == obj) {
                    z = false;
                    objM6051Q4 = new ip0(jg8VarM8873b, (byte) 0);
                    k93Var4.m6083l0(objM6051Q4);
                } else {
                    z = false;
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7966j, (y73) objM6051Q4);
                Object objM6051Q5 = k93Var4.m6051Q();
                if (objM6051Q5 == obj) {
                    objM6051Q5 = new x50((byte) 27);
                    k93Var4.m6083l0(objM6051Q5);
                }
                lb5Var = lb5Var2;
                e72.m2809c(null, mt7VarM8135a, e38.m2743a(ob5VarM12788B, (y73) objM6051Q5), null, bc1.m1005c(0.72f, jo7.m5801h(4280623909L)), e72.m2831y(2138556175, new C0793vc(str, (byte) 5), k93Var4), k93Var, 221190, 8);
                k93 k93Var5 = k93Var;
                k93Var5.m6090p(z);
                k93Var3 = k93Var5;
            } else {
                lb5Var = lb5Var2;
                k93Var4.m6065c0(2133064126);
                k93Var4.m6090p(false);
                k93Var3 = k93Var4;
            }
            k93Var3.m6090p(r2);
            xo4.m12268c(k93Var3, ob8.m7970n(lb5Var, 48.0f));
            k93Var3.m6090p(r2);
            k93Var3.m6090p(true);
            k93Var2 = k93Var3;
        } else {
            k93Var4.m6056W();
            k93Var2 = k93Var4;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(yi4Var, str, w73Var2, ob5Var, bh1Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m8826d(final String str, final ob5 ob5Var, long j, long j2, k93 k93Var, final int i, final int i2) {
        long j3;
        int i3;
        long j4;
        int i4;
        boolean z;
        final long j5;
        final long j6;
        hj7 hj7VarM6095u;
        long jM8959o;
        long jM8959o2;
        Object objM6051Q;
        k93Var.m6067d0(745645219);
        int i5 = (k93Var.m6070f(str) ? 4 : 2) | i;
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                j3 = j;
                i5 |= k93Var.m6068e(j3) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                if ((i & 3072) == 0) {
                    j4 = j2;
                    if (k93Var.m6068e(j4)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                    i5 |= i4;
                }
                if ((i5 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (k93Var.m6053T(i5 & 1, z)) {
                    if (i6 != 0) {
                        jM8959o = qu4.m8959o(26);
                    } else {
                        jM8959o = j3;
                    }
                    if (i3 != 0) {
                        jM8959o2 = qu4.m8959o(36);
                    } else {
                        jM8959o2 = j4;
                    }
                    objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == ti1.f33974a) {
                        objM6051Q = new x50((byte) 28);
                        k93Var.m6083l0(objM6051Q);
                    }
                    int i7 = i5;
                    pw8.m8565b(str, e38.m2744b(ob5Var, false, (y73) objM6051Q), bc1.f2451e, jM8959o, null, null, cp4.m1996C(k93Var), 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i7 & 14) | 384 | ((i7 << 6) & 57344), (i7 >> 6) & 112, 259944);
                    j5 = jM8959o;
                    j6 = jM8959o2;
                } else {
                    k93Var.m6056W();
                    j5 = j3;
                    j6 = j4;
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: mp0
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            qp0.m8826d(str, ob5Var, j5, j6, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i5 |= 3072;
            j4 = j2;
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i5 & 1, z)) {
                if (i6 != 0) {
                    jM8959o = qu4.m8959o(26);
                } else {
                    jM8959o = j3;
                }
                if (i3 != 0) {
                    jM8959o2 = qu4.m8959o(36);
                } else {
                    jM8959o2 = j4;
                }
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new x50((byte) 28);
                    k93Var.m6083l0(objM6051Q);
                }
                int i8 = i5;
                pw8.m8565b(str, e38.m2744b(ob5Var, false, (y73) objM6051Q), bc1.f2451e, jM8959o, null, null, cp4.m1996C(k93Var), 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i8 & 14) | 384 | ((i8 << 6) & 57344), (i8 >> 6) & 112, 259944);
                j5 = jM8959o;
                j6 = jM8959o2;
            } else {
                k93Var.m6056W();
                j5 = j3;
                j6 = j4;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: mp0
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        qp0.m8826d(str, ob5Var, j5, j6, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i5 |= 384;
        j3 = j;
        i3 = i2 & 8;
        if (i3 != 0) {
            if ((i & 3072) == 0) {
                j4 = j2;
                if (k93Var.m6068e(j4)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i5 |= i4;
            }
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i5 & 1, z)) {
                if (i6 != 0) {
                    jM8959o = qu4.m8959o(26);
                } else {
                    jM8959o = j3;
                }
                if (i3 != 0) {
                    jM8959o2 = qu4.m8959o(36);
                } else {
                    jM8959o2 = j4;
                }
                objM6051Q = k93Var.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new x50((byte) 28);
                    k93Var.m6083l0(objM6051Q);
                }
                int i9 = i5;
                pw8.m8565b(str, e38.m2744b(ob5Var, false, (y73) objM6051Q), bc1.f2451e, jM8959o, null, null, cp4.m1996C(k93Var), 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i9 & 14) | 384 | ((i9 << 6) & 57344), (i9 >> 6) & 112, 259944);
                j5 = jM8959o;
                j6 = jM8959o2;
            } else {
                k93Var.m6056W();
                j5 = j3;
                j6 = j4;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: mp0
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        qp0.m8826d(str, ob5Var, j5, j6, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i5 |= 3072;
        j4 = j2;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i5 & 1, z)) {
            if (i6 != 0) {
                jM8959o = qu4.m8959o(26);
            } else {
                jM8959o = j3;
            }
            if (i3 != 0) {
                jM8959o2 = qu4.m8959o(36);
            } else {
                jM8959o2 = j4;
            }
            objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 28);
                k93Var.m6083l0(objM6051Q);
            }
            int i10 = i5;
            pw8.m8565b(str, e38.m2744b(ob5Var, false, (y73) objM6051Q), bc1.f2451e, jM8959o, null, null, cp4.m1996C(k93Var), 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, (i10 & 14) | 384 | ((i10 << 6) & 57344), (i10 >> 6) & 112, 259944);
            j5 = jM8959o;
            j6 = jM8959o2;
        } else {
            k93Var.m6056W();
            j5 = j3;
            j6 = j4;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: mp0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    qp0.m8826d(str, ob5Var, j5, j6, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m8827e(int i, int i2, k93 k93Var, ob5 ob5Var, String str) {
        int i3;
        ob5 ob5Var2;
        k93Var.m6067d0(1898484335);
        if ((i & 6) == 0) {
            i3 = i | (k93Var.m6070f(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            ob5 ob5Var3 = i4 != 0 ? lb5.f19503i : ob5Var;
            pw8.m8565b(str, ob5Var3, f29174b, qu4.m8959o(15), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 24960 | (i3 & 112), 48, 259944);
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new lp0(str, ob5Var2, i, i2, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m8828f(List list, ob5 ob5Var, k93 k93Var, int i, int i2) {
        ob5 ob5Var2;
        k93Var.m6067d0(102134709);
        int i3 = (k93Var.m6070f(list) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            ob5Var2 = i4 != 0 ? lb5.f19503i : ob5Var;
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(26.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var2);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            Iterator itM8190r = ov6.m8190r(k93Var, ob5VarM11941P, fv7.f10073D, 449754429, list);
            while (itM8190r.hasNext()) {
                m8827e(0, 2, k93Var, null, ec4.m2880a((dl8) itM8190r.next(), new Object[0], k93Var));
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new lp0(list, ob5Var2, i, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m8829g(sp0 sp0Var, y73 y73Var, k93 k93Var, int i) {
        String strM5641b;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(111564025);
        int i2 = i | (k93Var2.m6066d(sp0Var.ordinal()) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 68.0f, 0.0f, 2);
            tr7 tr7Var = new tr7(0);
            boolean z = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objM6051Q = k93Var2.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new np0(y73Var, sp0Var, (byte) 1);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(qp4.m8834C(ob5VarM7966j, 0.985f, false, null, tr7Var, (w73) objM6051Q, 6), 14.0f, 14.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z2 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            if4 if4VarM10164g = tc5.m10164g(k93Var2, ob5VarM11941P, qh1Var4, 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(5.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4VarM10164g);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            k93Var2.m6065c0(1324238732);
            C0624qt c0624qt = new C0624qt();
            if (sp0Var == sp0.f32666k) {
                k93Var2.m6065c0(912699586);
                c0624qt.m8930b(jd4.m5641b(mc4.f21698h0, new Object[0]));
                int iM8932d = c0624qt.m8932d(new ff8(0L, 0L, null, null, null, cp4.m1996C(k93Var2), null, 0L, null, null, null, 0L, null, null, 65503));
                try {
                    c0624qt.m8930b("1/3/5");
                    c0624qt.m8931c(iM8932d);
                    k93Var2.m6090p(false);
                } catch (Throwable th) {
                    c0624qt.m8931c(iM8932d);
                    throw th;
                }
            } else {
                k93Var2.m6065c0(2107657923);
                k93Var2.m6090p(false);
                c0624qt.m8930b(m8830h(sp0Var));
            }
            C0699st c0699stM8933e = c0624qt.m8933e();
            k93Var2.m6090p(false);
            long j = bc1.f2451e;
            pw8.m8566c(c0699stM8933e, null, j, qu4.m8959o(16), null, cp4.m1997D(k93Var2), 0L, null, qu4.m8959o(23), 0, false, 0, 0, null, null, null, k93Var, 24960, 48, 522090);
            int iOrdinal = sp0Var.ordinal();
            if (iOrdinal == 0) {
                strM5641b = jd4.m5641b(mc4.f21395Mb, new Object[0]);
            } else if (iOrdinal == 1) {
                strM5641b = jd4.m5641b(mc4.f21509U5, new Object[0]);
            } else if (iOrdinal == 2) {
                strM5641b = jd4.m5641b(mc4.f21969y6, new Object[0]);
            } else {
                if (iOrdinal != 3) {
                    fr2.m3615n();
                    return;
                }
                strM5641b = jd4.m5641b(mc4.f21918v0, new Object[0]);
            }
            pw8.m8565b(strM5641b, null, f29174b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            lq3.m6935a(ni0.m7519F(), null, ob8.m7970n(lb5Var, 26.0f), j, k93Var2, 3504, 0);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0090cd(sp0Var, y73Var, i, (byte) 6);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final String m8830h(sp0 sp0Var) {
        int iOrdinal = sp0Var.ordinal();
        if (iOrdinal == 0) {
            return jd4.m5641b(mc4.f21598a5, new Object[0]);
        }
        if (iOrdinal == 1) {
            return jd4.m5641b(mc4.f21989zb, new Object[0]);
        }
        if (iOrdinal == 2) {
            return jd4.m5641b(mc4.f21705h7, new Object[0]);
        }
        if (iOrdinal == 3) {
            return jd4.m5641b(mc4.f21601a8, new Object[0]);
        }
        fr2.m3615n();
        return null;
    }
}
