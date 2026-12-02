package p000;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qm1 {

    /* JADX INFO: renamed from: a */
    public static final qt4 f28982a = st4.m9925b("io.ktor.client.plugins.contentnegotiation.ContentNegotiation");

    /* JADX INFO: renamed from: b */
    public static final Set f28983b = r00.m9108q0(new p91[]{fk7.m3566a(byte[].class), fk7.m3566a(String.class), fk7.m3566a(fp3.class), fk7.m3566a(n31.class), fk7.m3566a(gv5.class), fk7.m3566a(ra1.class), fk7.m3566a(sa1.class)});

    /* JADX INFO: renamed from: c */
    public static final i90 f28984c;

    /* JADX INFO: renamed from: d */
    public static final oa1 f28985d;

    static {
        r99 r99VarM3569d;
        p91 p91VarM3566a = fk7.m3566a(List.class);
        try {
            d74 d74Var = d74.f5629c;
            r99VarM3569d = fk7.m3569d(List.class, fy5.m3799I(fk7.m3568c(an1.class)));
        } catch (Throwable unused) {
            r99VarM3569d = null;
        }
        f28984c = new i90("ExcludedContentTypesAttr", new n99(p91VarM3566a, r99VarM3569d));
        f28985d = new oa1("ContentNegotiation", lm1.f20043p, new md1((byte) 25));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0200  */
    /* JADX WARN: Code duplicated, block: B:84:0x020e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0227  */
    /* JADX WARN: Code duplicated, block: B:88:0x0229  */
    /* JADX WARN: Code duplicated, block: B:91:0x0242 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0243  */
    /* JADX WARN: Code duplicated, block: B:95:0x024a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0269  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0243 -> B:93:0x0246). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m8768a(java.util.ArrayList r18, java.util.Set r19, p000.na1 r20, p000.ho3 r21, java.lang.Object r22, p000.pn1 r23) throws p000.ri0 {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qm1.m8768a(java.util.ArrayList, java.util.Set, na1, ho3, java.lang.Object, pn1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: b */
    public static final Object m8769b(Set set, ArrayList arrayList, vd9 vd9Var, n99 n99Var, Object obj, an1 an1Var, Charset charset, pn1 pn1Var) throws yl1 {
        pm1 pm1Var;
        vd9 vd9Var2 = vd9Var;
        if (pn1Var instanceof pm1) {
            pm1Var = (pm1) pn1Var;
            int i = pm1Var.f27491n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pm1Var.f27491n = i - Integer.MIN_VALUE;
            } else {
                pm1Var = new pm1(pn1Var);
            }
        } else {
            pm1Var = new pm1(pn1Var);
        }
        Object objM13038q = pm1Var.f27490m;
        int i2 = pm1Var.f27491n;
        qt4 qt4Var = f28982a;
        if (i2 == 0) {
            yy4.m12769w(objM13038q);
            if (!(obj instanceof n31)) {
                qt4Var.mo7288h("Response body is already transformed. Skipping ContentNegotiation for " + vd9Var2 + '.');
                return null;
            }
            if (set.contains(n99Var.f23463a)) {
                qt4Var.mo7288h("Response body type " + n99Var.f23463a + " is in ignored types. Skipping ContentNegotiation for " + vd9Var2 + '.');
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                if (((jm1) obj2).f16424c.mo1820i(an1Var)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
            int size2 = arrayList2.size();
            while (i3 < size2) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                arrayList3.add(((jm1) obj3).f16422a);
            }
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            if (arrayList3 == null) {
                qt4Var.mo7288h("None of the registered converters match response with Content-Type=" + an1Var + ". Skipping ContentNegotiation for " + vd9Var2 + '.');
                return null;
            }
            pm1Var.f27489l = vd9Var2;
            pm1Var.f27491n = 1;
            objM13038q = zl5.m13038q(arrayList3, (n31) obj, n99Var, charset, pm1Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM13038q == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vd9Var2 = pm1Var.f27489l;
            yy4.m12769w(objM13038q);
        }
        if (!(objM13038q instanceof n31)) {
            qt4Var.mo7288h("Response body was converted to " + fk7.m3566a(objM13038q.getClass()) + " for " + vd9Var2 + '.');
        }
        return objM13038q;
    }
}
