package p000;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: renamed from: vm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0803vm implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37258i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f37259j;

    public /* synthetic */ C0803vm(Object obj, byte b) {
        this.f37258i = b;
        this.f37259j = obj;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        long jM5801h;
        byte b = this.f37258i;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f37259j;
        switch (b) {
            case 0:
                C0840wm c0840wm = (C0840wm) obj5;
                da9 da9VarM7394c = ((n03) c0840wm.f38947m).m7394c((k03) obj, (p13) obj2, ((j13) obj3).f15492a, ((k13) obj4).f17131a);
                if (da9VarM7394c instanceof ca9) {
                    Object obj6 = ((ca9) da9VarM7394c).f3990i;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                j05 j05Var = new j05(da9VarM7394c, c0840wm.f38952r);
                c0840wm.f38952r = j05Var;
                Object obj7 = j05Var.f15464l;
                obj7.getClass();
                return (Typeface) obj7;
            case 1:
                w73 w73Var = (w73) obj5;
                ob5 ob5Var = (ob5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ob5Var.getClass();
                int i = (iIntValue & 6) == 0 ? (k93Var.m6070f(ob5Var) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= k93Var.m6072g(zBooleanValue) ? 32 : 16;
                }
                if (k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    ho0.m4628a(i & 112, w73Var, k93Var, ob8.m7962f(ob5Var, 1.0f), zBooleanValue);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 2:
                SQLiteCursorDriver sQLiteCursorDriver = (SQLiteCursorDriver) obj2;
                String str = (String) obj3;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                s33 s33Var = new s33(sQLiteQuery);
                po8 po8Var = (po8) ((rg2) obj5).f30433j;
                int length = po8Var.f27606l.length;
                for (int i2 = 1; i2 < length; i2++) {
                    int i3 = po8Var.f27606l[i2];
                    if (i3 == 1) {
                        s33Var.mo7266d(i2, po8Var.f27607m[i2]);
                    } else if (i3 == 2) {
                        s33Var.mo7269o(i2, po8Var.f27608n[i2]);
                    } else if (i3 == 3) {
                        String str2 = po8Var.f27609o[i2];
                        str2.getClass();
                        s33Var.mo7268m(i2, str2);
                    } else if (i3 == 4) {
                        byte[] bArr = po8Var.f27610p[i2];
                        bArr.getClass();
                        s33Var.mo7264C(i2, bArr);
                    } else if (i3 == 5) {
                        s33Var.mo7265I(i2);
                    }
                }
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            case 3:
                String str3 = (String) obj5;
                ih6 ih6Var = (ih6) obj;
                ob5 ob5Var2 = (ob5) obj2;
                k93 k93Var2 = (k93) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ih6Var.getClass();
                ob5Var2.getClass();
                int i4 = (iIntValue2 & 6) == 0 ? (k93Var2.m6070f(ih6Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i4 |= k93Var2.m6070f(ob5Var2) ? 32 : 16;
                }
                if (k93Var2.m6053T(i4 & 1, (i4 & 147) != 146)) {
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var2);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    o99.m7862h(ih6Var.f14588c, k93Var2, 0);
                    if (str3 == null) {
                        str3 = ih6Var.f14587b;
                        jM5801h = bc1.m1005c(0.56f, bc1.f2451e);
                    } else {
                        jM5801h = jo7.m5801h(4294948277L);
                    }
                    pw8.m8565b(str3, null, jM5801h, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var2, 24576, 24960, 241514);
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 4:
                bh1 bh1Var = (bh1) obj5;
                vf4 vf4Var = (vf4) obj;
                ((Integer) obj2).getClass();
                k93 k93Var3 = (k93) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= k93Var3.m6070f(vf4Var) ? 4 : 2;
                }
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                    bh1Var.mo25g(vf4Var, k93Var3, Integer.valueOf(iIntValue3 & 14));
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                n83 n83Var = (n83) obj5;
                pg4 pg4Var = (pg4) obj;
                ((Integer) obj2).intValue();
                k93 k93Var4 = (k93) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= k93Var4.m6070f(pg4Var) ? 4 : 2;
                }
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                    n83Var.mo25g(pg4Var, k93Var4, Integer.valueOf(iIntValue4 & 14));
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                ((bi5) obj2).getClass();
                fy4.m3739a(null, null, null, (vw3) obj5, null, null, null, null, null, null, (k93) obj3, 4096);
                return dc9Var;
            default:
                f08 f08Var = (f08) obj5;
                ((Integer) obj2).getClass();
                k93 k93Var5 = (k93) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((pg4) obj).getClass();
                if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 129) != 128)) {
                    c18.m1432n(f08Var, k93Var5, 0);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
        }
    }
}
