package p000;

import android.view.Choreographer;

/* JADX INFO: renamed from: a5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0006a5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f159m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0006a5(int i, nn1 nn1Var, byte b) {
        super(i, nn1Var);
        this.f159m = b;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f159m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((C0006a5) mo6u((nn1) obj2, (dc9) obj)).mo7w(dc9Var);
                return dc9Var;
            case 1:
                ((C0006a5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
                return dc9Var;
            case 2:
                ((C0006a5) mo6u((nn1) obj2, (dc9) obj)).mo7w(dc9Var);
                return dc9Var;
            case 3:
                ((C0006a5) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
                return dc9Var;
            case 4:
                ((C0006a5) mo6u((nn1) obj2, (dc9) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((C0006a5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((C0006a5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((C0006a5) mo6u((nn1) obj2, (C0663ru) obj)).mo7w(dc9Var);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((C0006a5) mo6u((nn1) obj2, (dc9) obj)).mo7w(dc9Var);
                return dc9Var;
            case 9:
                ((C0006a5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
                return dc9Var;
            case 10:
                ((C0006a5) mo6u((nn1) obj2, (dc9) obj)).mo7w(dc9Var);
                return dc9Var;
            case 11:
                ((C0006a5) mo6u((nn1) obj2, Long.valueOf(((Number) obj).longValue()))).mo7w(dc9Var);
                return dc9Var;
            case 12:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            case 13:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            case 14:
                ((C0006a5) mo6u((nn1) obj2, (ex2) obj)).mo7w(dc9Var);
                return dc9Var;
            case 15:
                ((C0006a5) mo6u((nn1) obj2, (dc9) obj)).mo7w(dc9Var);
                return dc9Var;
            case 16:
                ((C0006a5) mo6u((nn1) obj2, (x38) obj)).mo7w(dc9Var);
                return Boolean.TRUE;
            case 17:
                return ((C0006a5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 18:
                ((C0006a5) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9Var);
                return dc9Var;
            case 19:
                ((C0006a5) mo6u((nn1) obj2, (dc9) obj)).mo7w(dc9Var);
                return dc9Var;
            case 20:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            case 21:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            case 22:
                ((C0006a5) mo6u((nn1) obj2, (cb6) obj)).mo7w(dc9Var);
                return null;
            case 23:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            case 24:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            case 25:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            case 26:
                ((C0006a5) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9Var);
                return dc9Var;
            case 27:
                ((C0006a5) mo6u((nn1) obj2, (fx2) obj)).mo7w(dc9Var);
                return dc9Var;
            case 28:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
            default:
                ((C0006a5) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f159m) {
            case 0:
                return new C0006a5(2, nn1Var, (byte) 0);
            case 1:
                return new C0006a5(2, nn1Var, (byte) 1);
            case 2:
                return new C0006a5(2, nn1Var, (byte) 2);
            case 3:
                return new C0006a5(2, nn1Var, (byte) 3);
            case 4:
                return new C0006a5(2, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0006a5(2, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0006a5(2, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0006a5(2, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0006a5(2, nn1Var, (byte) 8);
            case 9:
                return new C0006a5(2, nn1Var, (byte) 9);
            case 10:
                return new C0006a5(2, nn1Var, (byte) 10);
            case 11:
                return new C0006a5(2, nn1Var, (byte) 11);
            case 12:
                return new C0006a5(2, nn1Var, (byte) 12);
            case 13:
                return new C0006a5(2, nn1Var, (byte) 13);
            case 14:
                return new C0006a5(2, nn1Var, (byte) 14);
            case 15:
                return new C0006a5(2, nn1Var, (byte) 15);
            case 16:
                return new C0006a5(2, nn1Var, (byte) 16);
            case 17:
                return new C0006a5(2, nn1Var, (byte) 17);
            case 18:
                return new C0006a5(2, nn1Var, (byte) 18);
            case 19:
                return new C0006a5(2, nn1Var, (byte) 19);
            case 20:
                return new C0006a5(2, nn1Var, (byte) 20);
            case 21:
                return new C0006a5(2, nn1Var, (byte) 21);
            case 22:
                return new C0006a5(2, nn1Var, (byte) 22);
            case 23:
                return new C0006a5(2, nn1Var, (byte) 23);
            case 24:
                return new C0006a5(2, nn1Var, (byte) 24);
            case 25:
                return new C0006a5(2, nn1Var, (byte) 25);
            case 26:
                return new C0006a5(2, nn1Var, (byte) 26);
            case 27:
                return new C0006a5(2, nn1Var, (byte) 27);
            case 28:
                return new C0006a5(2, nn1Var, (byte) 28);
            default:
                return new C0006a5(2, nn1Var, (byte) 29);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f159m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                return dc9Var;
            case 1:
                yy4.m12769w(obj);
                return dc9Var;
            case 2:
                yy4.m12769w(obj);
                return dc9Var;
            case 3:
                yy4.m12769w(obj);
                return dc9Var;
            case 4:
                yy4.m12769w(obj);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                yy4.m12769w(obj);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yy4.m12769w(obj);
                return Choreographer.getInstance();
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                yy4.m12769w(obj);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                yy4.m12769w(obj);
                return dc9Var;
            case 9:
                yy4.m12769w(obj);
                return dc9Var;
            case 10:
                yy4.m12769w(obj);
                return dc9Var;
            case 11:
                yy4.m12769w(obj);
                return dc9Var;
            case 12:
                yy4.m12769w(obj);
                return dc9Var;
            case 13:
                yy4.m12769w(obj);
                return dc9Var;
            case 14:
                yy4.m12769w(obj);
                return dc9Var;
            case 15:
                yy4.m12769w(obj);
                return dc9Var;
            case 16:
                yy4.m12769w(obj);
                return Boolean.TRUE;
            case 17:
                yy4.m12769w(obj);
                return (fo7) io7.f14950c.mo240b();
            case 18:
                yy4.m12769w(obj);
                return dc9Var;
            case 19:
                yy4.m12769w(obj);
                return dc9Var;
            case 20:
                yy4.m12769w(obj);
                return dc9Var;
            case 21:
                yy4.m12769w(obj);
                return dc9Var;
            case 22:
                yy4.m12769w(obj);
                return null;
            case 23:
                yy4.m12769w(obj);
                return dc9Var;
            case 24:
                yy4.m12769w(obj);
                return dc9Var;
            case 25:
                yy4.m12769w(obj);
                return dc9Var;
            case 26:
                yy4.m12769w(obj);
                return dc9Var;
            case 27:
                yy4.m12769w(obj);
                return dc9Var;
            case 28:
                yy4.m12769w(obj);
                return dc9Var;
            default:
                yy4.m12769w(obj);
                return dc9Var;
        }
    }
}
