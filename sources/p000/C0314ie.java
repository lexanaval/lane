package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ie */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0314ie extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f14410m;

    /* JADX INFO: renamed from: n */
    public boolean f14411n;

    /* JADX INFO: renamed from: o */
    public Object f14412o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f14413p;

    /* JADX INFO: renamed from: q */
    public Object f14414q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f14415r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314ie(boolean z, String str, String str2, String str3, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14410m = (byte) 16;
        this.f14411n = z;
        this.f14412o = str;
        this.f14413p = str2;
        this.f14415r = str3;
        this.f14414q = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f14410m;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                ((C0314ie) mo6u((nn1) obj2, (C0322in) obj)).mo7w(dc9Var);
                return ap1Var;
            case 2:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 4:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0314ie) mo6u((nn1) obj2, (y73) obj)).mo7w(dc9Var);
            case 9:
                return ((C0314ie) mo6u((nn1) obj2, (cc8) obj)).mo7w(dc9Var);
            case 10:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 11:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 12:
                return ((C0314ie) mo6u((nn1) obj2, (ng2) obj)).mo7w(dc9Var);
            case 13:
                Object obj3 = ((g81) obj).f10693a;
                C0314ie c0314ie = new C0314ie((ck7) this.f14414q, (fx2) this.f14415r, (nn1) obj2, (byte) 13);
                c0314ie.f14413p = obj3;
                return c0314ie.mo7w(dc9Var);
            case 14:
                return ((C0314ie) mo6u((nn1) obj2, (m88) obj)).mo7w(dc9Var);
            case 15:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 16:
                ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 17:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                return ((C0314ie) mo6u((nn1) obj2, (fo7) obj)).mo7w(dc9Var);
            case 19:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 20:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 21:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 22:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 23:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 24:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 25:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 26:
                return ((C0314ie) mo6u((nn1) obj2, (qs7) obj)).mo7w(dc9Var);
            case 27:
                ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return ap1Var;
            case 28:
                return ((C0314ie) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0314ie) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f14410m;
        Object obj2 = this.f14415r;
        switch (b) {
            case 0:
                return new C0314ie((w73) this.f14412o, (yi4) this.f14413p, (ef5) this.f14414q, (ef5) obj2, nn1Var, (byte) 0);
            case 1:
                C0314ie c0314ie = new C0314ie((C0125d9) this.f14413p, (C0174em) this.f14414q, (lj4) obj2, nn1Var, (byte) 1);
                c0314ie.f14412o = obj;
                return c0314ie;
            case 2:
                return new C0314ie(this.f14412o, (C0585pr) this.f14413p, (ef5) this.f14414q, (ef5) obj2, nn1Var, (byte) 2);
            case 3:
                return new C0314ie((m83) this.f14412o, this.f14413p, (ef5) obj2, nn1Var);
            case 4:
                return new C0314ie((y60) this.f14412o, (String) this.f14413p, (o83) this.f14414q, (n83) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0314ie((ef5) obj2, (List) this.f14412o, (List) this.f14413p, nn1Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0314ie((byte) 6, nn1Var, (ef5) this.f14414q, (sq0) this.f14412o, (List) this.f14413p, (un0) obj2);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0314ie((y73) this.f14412o, (fs0) this.f14413p, (C0095ci) this.f14414q, (cs0) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0314ie c0314ie2 = new C0314ie((ck7) this.f14414q, (tc2) obj2, nn1Var, (byte) 8);
                c0314ie2.f14413p = obj;
                return c0314ie2;
            case 9:
                C0314ie c0314ie3 = new C0314ie((C0314ie) this.f14413p, (fd2) this.f14414q, (bv5) obj2, nn1Var, (byte) 9);
                c0314ie3.f14412o = obj;
                return c0314ie3;
            case 10:
                C0314ie c0314ie4 = new C0314ie((fd2) this.f14413p, (bc2) this.f14414q, (bv5) obj2, nn1Var, (byte) 10);
                c0314ie4.f14412o = obj;
                return c0314ie4;
            case 11:
                return new C0314ie((List) this.f14412o, (zi2) this.f14413p, (rg2) this.f14414q, (ei2) obj2, nn1Var, (byte) 11);
            case 12:
                C0314ie c0314ie5 = new C0314ie((xh2) this.f14413p, (Context) this.f14414q, (ff7) obj2, nn1Var, (byte) 12);
                c0314ie5.f14412o = obj;
                return c0314ie5;
            case 13:
                C0314ie c0314ie6 = new C0314ie((ck7) this.f14414q, (fx2) obj2, nn1Var, (byte) 13);
                c0314ie6.f14413p = ((g81) obj).f10693a;
                return c0314ie6;
            case 14:
                C0314ie c0314ie7 = new C0314ie((ex2) this.f14413p, (mg8) this.f14414q, this.f14415r, nn1Var, (byte) 14);
                c0314ie7.f14412o = obj;
                return c0314ie7;
            case 15:
                C0314ie c0314ie8 = new C0314ie((ArrayList) this.f14413p, (r03) this.f14414q, (C0356jl) obj2, nn1Var, (byte) 15);
                c0314ie8.f14412o = obj;
                return c0314ie8;
            case 16:
                return new C0314ie(this.f14411n, (String) this.f14412o, (String) this.f14413p, (String) obj2, (ef5) this.f14414q, nn1Var);
            case 17:
                C0314ie c0314ie9 = new C0314ie((ef5) this.f14414q, (eh6) this.f14413p, (C0585pr) obj2, nn1Var);
                c0314ie9.f14412o = obj;
                return c0314ie9;
            case 18:
                C0314ie c0314ie10 = new C0314ie((ae2) this.f14413p, (fo7) this.f14414q, (zz1) obj2, nn1Var, (byte) 18);
                c0314ie10.f14412o = obj;
                return c0314ie10;
            case 19:
                return new C0314ie((String) this.f14412o, (ef5) this.f14414q, (ef5) obj2, (ef5) this.f14413p, nn1Var);
            case 20:
                C0314ie c0314ie11 = new C0314ie((az0) this.f14413p, (bz0) this.f14414q, (c98) obj2, nn1Var, (byte) 20);
                c0314ie11.f14412o = obj;
                return c0314ie11;
            case 21:
                return new C0314ie((byte) 21, nn1Var, (ef5) this.f14414q, (dk4) this.f14412o, (um4) this.f14413p, (y73) obj2);
            case 22:
                return new C0314ie((ef5) this.f14414q, (oa1) this.f14412o, (ef5) obj2, (ef5) this.f14413p, nn1Var);
            case 23:
                return new C0314ie((hd4) this.f14413p, (InterfaceC0523o2) this.f14414q, (id4) obj2, nn1Var, (byte) 23);
            case 24:
                return new C0314ie((ae6) this.f14412o, (String) this.f14413p, (C0715t8) this.f14414q, (y73) obj2, nn1Var, (byte) 24);
            case 25:
                return new C0314ie((byte) 25, nn1Var, (ef5) this.f14414q, (hq5) this.f14412o, (List) this.f14413p, (Context) obj2);
            case 26:
                C0314ie c0314ie12 = new C0314ie((g76) this.f14413p, (sa6) this.f14414q, (l86) obj2, nn1Var, (byte) 26);
                c0314ie12.f14412o = obj;
                return c0314ie12;
            case 27:
                return new C0314ie((byte) 27, nn1Var, (ef5) this.f14414q, (se7) this.f14412o, (String) this.f14413p, (String) obj2);
            case 28:
                return new C0314ie((m83) this.f14412o, (ef5) obj2, (ef5) this.f14413p, nn1Var);
            default:
                C0314ie c0314ie13 = new C0314ie((sh6) this.f14413p, (String) this.f14414q, (List) obj2, nn1Var, (byte) 29);
                c0314ie13.f14412o = obj;
                return c0314ie13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x022a  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:193:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:343:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:517:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:356:0x06ee -> B:357:0x06f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:358:0x06f3 -> B:359:0x06f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v55 java.lang.Object, still in use, count: 2, list:
          (r2v55 java.lang.Object) from 0x03be: PHI (r2 I:??) = (r2v46 java.lang.Object), (r2v55 java.lang.Object) binds: [B:186:0x03bd, B:476:0x03be] A[DONT_GENERATE, DONT_INLINE]
          (r2v55 java.lang.Object) from 0x03b6: CHECK_CAST (sd7) (r2v55 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final java.lang.Object mo7w(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0314ie.mo7w(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314ie(m83 m83Var, ef5 ef5Var, ef5 ef5Var2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14410m = (byte) 28;
        this.f14412o = m83Var;
        this.f14415r = ef5Var;
        this.f14413p = ef5Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314ie(m83 m83Var, Object obj, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14410m = (byte) 3;
        this.f14412o = m83Var;
        this.f14413p = obj;
        this.f14415r = ef5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314ie(ef5 ef5Var, oa1 oa1Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14410m = (byte) 22;
        this.f14414q = ef5Var;
        this.f14412o = oa1Var;
        this.f14415r = ef5Var2;
        this.f14413p = ef5Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314ie(ef5 ef5Var, eh6 eh6Var, C0585pr c0585pr, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14410m = (byte) 17;
        this.f14414q = ef5Var;
        this.f14413p = eh6Var;
        this.f14415r = c0585pr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314ie(ef5 ef5Var, List list, List list2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14410m = (byte) 5;
        this.f14415r = ef5Var;
        this.f14412o = list;
        this.f14413p = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0314ie(ck7 ck7Var, Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f14410m = b;
        this.f14414q = ck7Var;
        this.f14415r = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0314ie(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f14410m = b;
        this.f14413p = obj;
        this.f14414q = obj2;
        this.f14415r = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0314ie(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f14410m = b;
        this.f14412o = obj;
        this.f14413p = obj2;
        this.f14414q = obj3;
        this.f14415r = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0314ie(String str, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f14410m = (byte) 19;
        this.f14412o = str;
        this.f14414q = ef5Var;
        this.f14415r = ef5Var2;
        this.f14413p = ef5Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0314ie(byte b, nn1 nn1Var, ef5 ef5Var, Object obj, Object obj2, Object obj3) {
        super(2, nn1Var);
        this.f14410m = b;
        this.f14412o = obj;
        this.f14413p = obj2;
        this.f14415r = obj3;
        this.f14414q = ef5Var;
    }
}
