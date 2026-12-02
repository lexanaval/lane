package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: je */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0349je extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f16084m;

    /* JADX INFO: renamed from: n */
    public byte f16085n;

    /* JADX INFO: renamed from: o */
    public Object f16086o;

    /* JADX INFO: renamed from: p */
    public Object f16087p;

    /* JADX INFO: renamed from: q */
    public Object f16088q;

    /* JADX INFO: renamed from: r */
    public Object f16089r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f16090s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f16091t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349je(vm6 vm6Var, String str, String str2, sm6 sm6Var, qh5 qh5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f16084m = (byte) 10;
        this.f16087p = vm6Var;
        this.f16088q = str;
        this.f16089r = str2;
        this.f16090s = sm6Var;
        this.f16091t = qh5Var;
    }

    /* JADX INFO: renamed from: A */
    public static final boolean m5647A(zg5 zg5Var, t07 t07Var) {
        mg8 mg8Var = zg5Var.f43364o;
        id0 id0Var = zg5Var.f43351b;
        return !((Boolean) mg8Var.getValue()).booleanValue() && !id0Var.f14301A && z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var) && id0Var.m5005n() == t07Var.f33185b && z14.m12812k(id0Var.m5004m(), t07Var.f33184a);
    }

    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0186  */
    /* JADX WARN: Code duplicated, block: B:86:0x018c  */
    /* JADX WARN: Code duplicated, block: B:87:0x018f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0195  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x01af  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x01d2 -> B:101:0x01d5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: y */
    private final java.lang.Object m5648y(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0349je.m5648y(java.lang.Object):java.lang.Object");
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f16084m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0349je) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0349je) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 2:
                return ((C0349je) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
            case 3:
                return ((C0349je) mo6u((nn1) obj2, obj)).mo7w(dc9Var);
            case 4:
                return ((C0349je) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0349je) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0349je) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0349je) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0349je) mo6u((nn1) obj2, (dl5) obj)).mo7w(dc9Var);
            case 9:
                return ((C0349je) mo6u((nn1) obj2, (sa6) obj)).mo7w(dc9Var);
            case 10:
                return ((C0349je) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0349je) mo6u((nn1) obj2, (t07) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f16084m;
        Object obj2 = this.f16091t;
        Object obj3 = this.f16090s;
        switch (b) {
            case 0:
                return new C0349je((ef5) this.f16087p, (e42) obj3, (ce4) obj2, (ef5) this.f16088q, (ef5) this.f16089r, nn1Var);
            case 1:
                return new C0349je((cb0) this.f16086o, (za0) this.f16087p, (C0053bc) this.f16088q, (t07) this.f16089r, (db0) obj3, (r90) obj2, nn1Var, (byte) 1);
            case 2:
                C0349je c0349je = new C0349je((zt0) obj3, (ij0) obj2, nn1Var, (byte) 2);
                c0349je.f16089r = obj;
                return c0349je;
            case 3:
                C0349je c0349je2 = new C0349je((List) obj3, (ArrayList) obj2, nn1Var, (byte) 3);
                c0349je2.f16089r = obj;
                return c0349je2;
            case 4:
                return new C0349je((Context) this.f16086o, (String) this.f16087p, (ff7) this.f16088q, (db2) this.f16089r, (cf7) obj3, (cf7) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0349je((t38) this.f16089r, (List) obj3, (C0314ie) obj2, nn1Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0349je c0349je3 = new C0349je((uf5) obj3, (y73) obj2, nn1Var, (byte) 6);
                c0349je3.f16089r = obj;
                return c0349je3;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0349je((zg5) obj3, (t07) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0349je c0349je4 = new C0349je((ck7) this.f16088q, (al5) this.f16089r, (ck7) obj3, (cl5) obj2, nn1Var);
                c0349je4.f16087p = obj;
                return c0349je4;
            case 9:
                C0349je c0349je5 = new C0349je((String) this.f16089r, (String) obj3, (pf6) obj2, (ef5) this.f16086o, nn1Var);
                c0349je5.f16088q = obj;
                return c0349je5;
            case 10:
                return new C0349je((vm6) this.f16087p, (String) this.f16088q, (String) this.f16089r, (sm6) obj3, (qh5) obj2, nn1Var);
            default:
                C0349je c0349je6 = new C0349je((l57) obj3, (c67) obj2, nn1Var, (byte) 11);
                c0349je6.f16089r = obj;
                return c0349je6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:268:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:272:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:357:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:385:0x084c  */
    /* JADX WARN: Code duplicated, block: B:463:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v103, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v104 */
    /* JADX WARN: Type inference failed for: r1v105, types: [vf5] */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v123 */
    /* JADX WARN: Type inference failed for: r1v126 */
    /* JADX WARN: Type inference failed for: r1v129 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, ny, sk5, vf5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, mg8] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [vf5] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:271:0x05e2 -> B:266:0x05c0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:273:0x060b -> B:266:0x05c0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 2178
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0349je.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349je(ef5 ef5Var, e42 e42Var, ce4 ce4Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f16084m = (byte) 0;
        this.f16087p = ef5Var;
        this.f16090s = e42Var;
        this.f16091t = ce4Var;
        this.f16088q = ef5Var2;
        this.f16089r = ef5Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349je(ck7 ck7Var, al5 al5Var, ck7 ck7Var2, cl5 cl5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f16084m = (byte) 8;
        this.f16088q = ck7Var;
        this.f16089r = al5Var;
        this.f16090s = ck7Var2;
        this.f16091t = cl5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349je(t38 t38Var, List list, C0314ie c0314ie, nn1 nn1Var) {
        super(2, nn1Var);
        this.f16084m = (byte) 5;
        this.f16089r = t38Var;
        this.f16090s = list;
        this.f16091t = c0314ie;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0349je(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f16084m = b;
        this.f16090s = obj;
        this.f16091t = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0349je(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f16084m = b;
        this.f16086o = obj;
        this.f16087p = obj2;
        this.f16088q = obj3;
        this.f16089r = obj4;
        this.f16090s = obj5;
        this.f16091t = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349je(String str, String str2, pf6 pf6Var, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f16084m = (byte) 9;
        this.f16089r = str;
        this.f16090s = str2;
        this.f16091t = pf6Var;
        this.f16086o = ef5Var;
    }
}
