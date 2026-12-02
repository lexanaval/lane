package p000;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ge */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0240ge extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f10953m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10954n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f10955o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f10956p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f10957q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0240ge(byte b, nn1 nn1Var, ef5 ef5Var, Object obj, Object obj2, Object obj3) {
        super(2, nn1Var);
        this.f10953m = b;
        this.f10954n = obj;
        this.f10955o = obj2;
        this.f10957q = ef5Var;
        this.f10956p = obj3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10953m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                ((C0240ge) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((C0240ge) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                ((C0240ge) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f10953m;
        Object obj2 = this.f10956p;
        Object obj3 = this.f10957q;
        Object obj4 = this.f10955o;
        switch (b) {
            case 0:
                return new C0240ge((C0943ze) this.f10954n, (w73) obj4, (jg8) obj2, (ef5) obj3, nn1Var, (byte) 0);
            case 1:
                C0240ge c0240ge = new C0240ge((rt6) obj4, (rs8) obj2, (yu8) obj3, nn1Var, (byte) 1);
                c0240ge.f10954n = obj;
                return c0240ge;
            case 2:
                return new C0240ge((ox5) this.f10954n, (id0) obj2, (eq1) obj3, (w73) obj4, nn1Var);
            case 3:
                C0240ge c0240ge2 = new C0240ge((ww1) obj4, (String) obj2, (String) obj3, nn1Var, (byte) 3);
                c0240ge2.f10954n = obj;
                return c0240ge2;
            case 4:
                C0240ge c0240ge3 = new C0240ge((xq2) obj4, (xj7) obj2, (r86) obj3, nn1Var, (byte) 4);
                c0240ge3.f10954n = obj;
                return c0240ge3;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0240ge((xi5) this.f10954n, (bi5) obj4, (bv3) obj2, (ef5) obj3, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0240ge((byte) 6, nn1Var, (ef5) obj3, (bz0) this.f10954n, (w73) obj4, (ef5) obj2);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                C0240ge c0240ge4 = new C0240ge((List) obj4, (ca7) obj2, (sq0) obj3, nn1Var, (byte) 7);
                c0240ge4.f10954n = obj;
                return c0240ge4;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0240ge((ff7) this.f10954n, (so1) obj4, (op7) obj2, (Context) obj3, nn1Var, (byte) 8);
            default:
                return new C0240ge((byte) 9, nn1Var, (ef5) obj3, (pd4) this.f10954n, (bz0) obj4, (pd4) obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str;
        hz5 hz5Var;
        hz5 hz5VarM4802c;
        byte b = this.f10953m;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f10955o;
        Object obj3 = this.f10956p;
        Object obj4 = this.f10957q;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                int i = AbstractC0498ne.f23709c;
                if (((Boolean) ((jg8) obj3).getValue()).booleanValue() && !((Boolean) ((ef5) obj4).getValue()).booleanValue()) {
                    C0943ze c0943ze = (C0943ze) this.f10954n;
                    if (c0943ze.f43209g && !c0943ze.f43207e && !c0943ze.f43208f && !c0943ze.f43210h) {
                        ((w73) obj2).mo240b();
                    }
                }
                return dc9Var;
            case 1:
                yy4.m12769w(obj);
                zo1 zo1Var = (zo1) this.f10954n;
                rt6 rt6Var = (rt6) obj2;
                ho1 ho1Var = new ho1(rt6Var, (rs8) obj3, null, (byte) 0);
                cp1 cp1Var = cp1.f4897l;
                e65.m2776G(zo1Var, null, cp1Var, ho1Var, 1);
                e65.m2776G(zo1Var, null, cp1Var, new eo1(rt6Var, (yu8) obj4, (nn1) null), 1);
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                id0 id0Var = (id0) obj3;
                if (!z14.m12812k((ox5) this.f10954n, new ox5(id0Var.m5004m(), new Long(id0Var.m5005n())))) {
                    ((eq1) obj4).f8193b.m2050f();
                    ((w73) obj2).mo240b();
                }
                return dc9Var;
            case 3:
                te5 te5Var = (te5) this.f10954n;
                yy4.m12769w(obj);
                te5Var.getClass();
                te5Var.m10262f(ww1.m11694b((String) obj3), (String) obj4);
                return dc9Var;
            case 4:
                xj7 xj7Var = (xj7) obj3;
                te5 te5Var2 = (te5) this.f10954n;
                yy4.m12769w(obj);
                fv6 fv6Var = xq2.f40763e;
                ((xq2) obj2).getClass();
                List listM12299g = xq2.m12299g(te5Var2);
                r86 r86Var = (r86) obj4;
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : listM12299g) {
                    pq2 pq2Var = (pq2) obj5;
                    pq2Var.getClass();
                    if (!new r86(pq2Var.f27671a, new s86(pq2Var.f27672b)).equals(r86Var)) {
                        arrayList.add(obj5);
                    }
                }
                boolean z = arrayList.size() != listM12299g.size();
                xj7Var.f40405i = z;
                if (z) {
                    fv6 fv6Var2 = xq2.f40763e;
                    d44 d44Var = e44.f7100d;
                    d44Var.getClass();
                    te5Var2.m10261e(fv6Var2, d44Var.m2764d(new h00(pq2.Companion.serializer(), (byte) 0), arrayList));
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                xi5 xi5Var = (xi5) this.f10954n;
                yy4.m12769w(obj);
                ef5 ef5Var = (ef5) obj4;
                if (!((pv3) ef5Var.getValue()).f27923e && ((pv3) ef5Var.getValue()).f27919a == null) {
                    bi5 bi5VarM5113f = xi5Var.f40371b.m5113f();
                    if (z14.m12812k(bi5VarM5113f != null ? bi5VarM5113f.f2695n : null, ((bi5) obj2).f2695n)) {
                        xi5Var.m12194b(new yx4((byte) 0), gv3.INSTANCE);
                    } else if (((pv3) ef5Var.getValue()).m8514c()) {
                        xi5Var.m12194b(new yx4((byte) 1), new ru3(str));
                    }
                } else if (((pv3) ef5Var.getValue()).m8514c() && z14.m12812k(((pv3) ef5Var.getValue()).f27919a, ((bv3) obj3).f3291a) && (str = ((pv3) ef5Var.getValue()).f27919a) != null) {
                    xi5Var.m12194b(new yx4((byte) 1), new ru3(str));
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                if (z14.m12812k(((bl6) ((ef5) obj4).getValue()).f2919c, sk5.f32500i) && ((bz0) this.f10954n).m1383c(true, new lx4((ef5) obj3, (byte) 19))) {
                    ((w73) obj2).mo240b();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                zo1 zo1Var2 = (zo1) this.f10954n;
                yy4.m12769w(obj);
                ca7 ca7Var = (ca7) obj3;
                sq0 sq0Var = (sq0) obj4;
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    e65.m2776G(zo1Var2, null, null, new C0177ep(ca7Var, (yp0) it.next(), sq0Var, null, (byte) 19), 3);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                yy4.m12769w(obj);
                ff7 ff7Var = (ff7) this.f10954n;
                cf7 cf7Var = (cf7) ff7Var.f9312a.f6061e.getValue();
                if (cf7Var == null || (hz5Var = cf7Var.f4203a) == null || (hz5VarM4802c = hz5Var.m4802c()) == null) {
                    return null;
                }
                so1 so1Var = (so1) obj2;
                return new sp7((op7) obj3, new oa1((Context) obj4, ff7Var, so1Var), new du2(ku2.f18597i, hz5VarM4802c.m4804e("lane_resource_preload_versions"), so1Var));
            default:
                ef5 ef5Var2 = (ef5) obj4;
                yy4.m12769w(obj);
                pd4 pd4Var = (pd4) this.f10954n;
                if (pd4Var != null) {
                    ef5Var2.setValue(pd4Var);
                } else {
                    ((bz0) obj2).m1383c(true, new my6((pd4) obj3, ef5Var2, (byte) 28));
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0240ge(ox5 ox5Var, id0 id0Var, eq1 eq1Var, w73 w73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f10953m = (byte) 2;
        this.f10954n = ox5Var;
        this.f10956p = id0Var;
        this.f10957q = eq1Var;
        this.f10955o = w73Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0240ge(Object obj, Object obj2, Object obj3, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f10953m = b;
        this.f10955o = obj;
        this.f10956p = obj2;
        this.f10957q = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0240ge(Object obj, Object obj2, Object obj3, Object obj4, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f10953m = b;
        this.f10954n = obj;
        this.f10955o = obj2;
        this.f10956p = obj3;
        this.f10957q = obj4;
    }
}
