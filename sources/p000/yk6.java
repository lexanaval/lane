package p000;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yk6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f41997m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f41998n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f41999o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yk6(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41997m = b;
        this.f41998n = obj;
        this.f41999o = obj2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f41997m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 2:
                return ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 3:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 9:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 10:
                return ((yk6) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
            case 11:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 12:
                return ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 13:
                return ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 14:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            case 15:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                ((yk6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f41997m;
        Object obj2 = this.f41999o;
        switch (b) {
            case 0:
                return new yk6((al6) this.f41998n, (String) obj2, nn1Var, (byte) 0);
            case 1:
                return new yk6((fs6) this.f41998n, (w73) obj2, nn1Var, (byte) 1);
            case 2:
                return new yk6((ep3) this.f41998n, (C0104cp) obj2, nn1Var, (byte) 2);
            case 3:
                return new yk6((wv6) this.f41998n, (ef5) obj2, nn1Var, (byte) 3);
            case 4:
                return new yk6((db3) this.f41998n, (ef5) obj2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new yk6((jf5) this.f41998n, (jz6) obj2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new yk6((w73) this.f41998n, (ef5) obj2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new yk6((mm7) this.f41998n, (xm7) obj2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new yk6((ya2) this.f41998n, (ef5) obj2, nn1Var, (byte) 8);
            case 9:
                return new yk6((jg8) this.f41998n, (kz7) obj2, nn1Var, (byte) 9);
            case 10:
                yk6 yk6Var = new yk6((Set) obj2, nn1Var, (byte) 10);
                yk6Var.f41998n = obj;
                return yk6Var;
            case 11:
                return new yk6((ArrayList) this.f41998n, (ef5) obj2, nn1Var, (byte) 11);
            case 12:
                yk6 yk6Var2 = new yk6((pv8) obj2, nn1Var, (byte) 12);
                yk6Var2.f41998n = obj;
                return yk6Var2;
            case 13:
                yk6 yk6Var3 = new yk6((byte[]) obj2, nn1Var, (byte) 13);
                yk6Var3.f41998n = obj;
                return yk6Var3;
            case 14:
                return new yk6((qe8) this.f41998n, (ef5) obj2, nn1Var, (byte) 14);
            case 15:
                return new yk6((c29) this.f41998n, (jg8) obj2, nn1Var, (byte) 15);
            default:
                return new yk6((r39) this.f41998n, (String) obj2, nn1Var, (byte) 16);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte[] bArrM12275j;
        qe8 qe8Var;
        byte b = this.f41997m;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f41999o;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                ((al6) this.f41998n).m377c((String) obj2);
                return dc9Var;
            case 1:
                yy4.m12769w(obj);
                if (!((fs6) this.f41998n).f9932j) {
                    ((w73) obj2).mo240b();
                }
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                C0104cp c0104cp = (C0104cp) obj2;
                return Boolean.valueOf(((SharedPreferences) ((ep3) this.f41998n).f8166j).edit().putString("owner", c0104cp.f4888a).putBoolean("reset_pending", c0104cp.f4889b).commit());
            case 3:
                yy4.m12769w(obj);
                uw6 uw6Var = ((wv6) this.f41998n).f39344a;
                if (uw6Var != null) {
                    ((ef5) obj2).setValue(uw6Var);
                }
                return dc9Var;
            case 4:
                yy4.m12769w(obj);
                db3 db3Var = (db3) this.f41998n;
                if (db3Var != null) {
                    ((ef5) obj2).setValue(db3Var);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                ((jf5) this.f41998n).m5687H1(Boolean.valueOf(((jz6) obj2) != null));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                if (((y77) ((ef5) obj2).getValue()).f41475q) {
                    ((w73) this.f41998n).mo240b();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                yy4.m12769w(obj);
                ((mm7) this.f41998n).m7244f(((xm7) obj2).f40612c);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                yy4.m12769w(obj);
                if (((wv6) ((ef5) obj2).getValue()).f39344a != null) {
                    ((ya2) this.f41998n).m12557c();
                }
                return dc9Var;
            case 9:
                yy4.m12769w(obj);
                if (!((Boolean) ((jg8) this.f41998n).getValue()).booleanValue()) {
                    kz7 kz7Var = (kz7) obj2;
                    kz7Var.f18866c.setValue(Boolean.FALSE);
                    kz7Var.f18867d = 0.0f;
                }
                return dc9Var;
            case 10:
                yy4.m12769w(obj);
                Set setKeySet = ((te5) this.f41998n).m10257a().keySet();
                ArrayList arrayList = new ArrayList(yb1.m12566V(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((fv6) it.next()).f10069a);
                }
                Set set = (Set) obj2;
                if (set != j88.f15905a) {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it2 = set2.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList.contains((String) it2.next())) {
                                z = true;
                            }
                        }
                    }
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                yy4.m12769w(obj);
                ArrayList arrayList2 = (ArrayList) this.f41998n;
                ef5 ef5Var = (ef5) obj2;
                mt7 mt7Var = rn8.f30839d;
                if (!xb1.m12051b0(arrayList2, (qz6) ef5Var.getValue())) {
                    ef5Var.setValue((qz6) xb1.m12060k0(arrayList2));
                }
                return dc9Var;
            case 12:
                yy4.m12769w(obj);
                zo1 zo1Var = (zo1) this.f41998n;
                pv8 pv8Var = (pv8) obj2;
                e65.m2776G(zo1Var, null, null, new nt8(pv8Var, null, (byte) 1), 3);
                return e65.m2776G(zo1Var, null, null, new nt8(pv8Var, null, (byte) 2), 3);
            case 13:
                zo1 zo1Var2 = (zo1) this.f41998n;
                yy4.m12769w(obj);
                b04.m782t(zo1Var2.mo672f());
                byte[] bArr = (byte[]) obj2;
                if (bArr.length < 8 || bArr.length > 20971520) {
                    return null;
                }
                String strM11362Y = C0823w5.m11362Y(bArr);
                if (z14.m12812k(strM11362Y, "image/gif")) {
                    if (bArr.length > 5242880) {
                        bArr = null;
                    }
                    if (bArr != null) {
                        return new b45(bArr, strM11362Y);
                    }
                    return null;
                }
                if (strM11362Y != null && bArr.length <= 5242880) {
                    return new b45(bArr, strM11362Y);
                }
                try {
                    bArrM12275j = xo4.m12275j(bArr);
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    bArrM12275j = null;
                }
                b04.m782t(zo1Var2.mo672f());
                if (bArrM12275j == null) {
                    return null;
                }
                int length = bArrM12275j.length;
                if (8 > length || length >= 5242881 || !z14.m12812k(C0823w5.m11362Y(bArrM12275j), "image/jpeg")) {
                    bArrM12275j = null;
                }
                if (bArrM12275j != null) {
                    return new b45(bArrM12275j, "image/jpeg");
                }
                return null;
            case 14:
                yy4.m12769w(obj);
                if (((d39) ((ef5) obj2).getValue()).f5441E != null && (qe8Var = (qe8) this.f41998n) != null) {
                    ((u32) qe8Var).m10600a();
                }
                return dc9Var;
            case 15:
                yy4.m12769w(obj);
                k99 k99Var = s29.f31497b;
                if (((Boolean) ((jg8) obj2).getValue()).booleanValue()) {
                    ((c29) this.f41998n).mo1514o();
                }
                return dc9Var;
            default:
                yy4.m12769w(obj);
                r39 r39Var = (r39) this.f41998n;
                r39Var.m9199m();
                if (!r39Var.f29945w) {
                    r39Var.m9195i((String) obj2);
                }
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yk6(Object obj, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f41997m = b;
        this.f41999o = obj;
    }
}
