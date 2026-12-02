package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vs1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: b */
    public static final vs1 f37502b = new vs1(0);

    /* JADX INFO: renamed from: c */
    public static final vs1 f37503c = new vs1(1);

    /* JADX INFO: renamed from: d */
    public static final vs1 f37504d = new vs1(2);

    /* JADX INFO: renamed from: e */
    public static final vs1 f37505e = new vs1(3);

    /* JADX INFO: renamed from: f */
    public static final vs1 f37506f = new vs1(4);

    /* JADX INFO: renamed from: g */
    public static final vs1 f37507g = new vs1(5);

    /* JADX INFO: renamed from: h */
    public static final vs1 f37508h = new vs1(6);

    /* JADX INFO: renamed from: i */
    public static final vs1 f37509i = new vs1(7);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f37510a;

    public /* synthetic */ vs1(byte b) {
        this.f37510a = b;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f37510a;
        ap1 ap1Var = ap1.f1423i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                Object objM3602n1 = ((fp8) rt6Var).m3602n1(new us1(2, null, (byte) 0), nn1Var);
                return objM3602n1 == ap1Var ? objM3602n1 : dc9Var;
            case 1:
                return pq8.m8468d(rt6Var, null, null, new iq2((byte) 3), nn1Var, 7);
            case 2:
                Object objM3602n2 = ((fp8) rt6Var).m3602n1(new us1(2, null, (byte) 1), nn1Var);
                return objM3602n2 == ap1Var ? objM3602n2 : dc9Var;
            case 3:
                return z14.m12816o(rt6Var, new kw3(2, null, (byte) 0), nn1Var);
            case 4:
                Object objM3602n3 = ((fp8) rt6Var).m3602n1(new us1(2, null, (byte) 2), nn1Var);
                return objM3602n3 == ap1Var ? objM3602n3 : dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return z14.m12816o(rt6Var, new kw3(2, null, (byte) 1), nn1Var);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return pq8.m8468d(rt6Var, null, null, new lk6((byte) 29), nn1Var, 7);
            default:
                return dc9Var;
        }
    }
}
