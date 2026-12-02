package p000;

import java.util.List;

/* JADX INFO: renamed from: b7 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0048b7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f2189m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0565p7 f2190n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0048b7(C0565p7 c0565p7, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f2189m = b;
        this.f2190n = c0565p7;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2189m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0048b7) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f2189m;
        C0565p7 c0565p7 = this.f2190n;
        switch (b) {
            case 0:
                return new C0048b7(c0565p7, nn1Var, (byte) 0);
            default:
                return new C0048b7(c0565p7, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f2189m;
        C0565p7 c0565p7 = this.f2190n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                l54 l54Var = AbstractC0454m7.f20948a;
                C0677s7 c0677s7 = new C0677s7(c0565p7.f26891b, c0565p7.f26892c, c0565p7.f26893d);
                l54Var.getClass();
                return new Integer(ul8.m10753Q(l54Var.m2764d(C0677s7.Companion.serializer(), c0677s7)).length);
            default:
                yy4.m12769w(obj);
                List list = c0565p7.f26890a;
                List list2 = c0565p7.f26892c;
                boolean z = false;
                if (list.size() <= 2000 && list2.size() <= 32 && c0565p7.m8318b().size() <= 2) {
                    l54 l54Var2 = AbstractC0454m7.f20948a;
                    List list3 = c0565p7.f26890a;
                    l54Var2.getClass();
                    if (ul8.m10753Q(l54Var2.m2764d(new h00(t06.Companion.serializer(), (byte) 0), list3)).length <= 8388608) {
                        if (ul8.m10753Q(l54Var2.m2764d(C0677s7.Companion.serializer(), new C0677s7(c0565p7.f26891b, list2, c0565p7.f26893d))).length <= 1048576) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
