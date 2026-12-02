package p000;

import android.content.Context;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5239i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xi5 f5240j;

    public /* synthetic */ cx4(xi5 xi5Var, byte b) {
        this.f5239i = b;
        this.f5240j = xi5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        int i;
        byte b = this.f5239i;
        dc9 dc9Var = dc9.f5870a;
        xi5 xi5Var = this.f5240j;
        switch (b) {
            case 0:
                xi5Var.m12195d();
                return dc9Var;
            case 1:
                xi5Var.m12194b(new dx4((byte) 12), jh8.INSTANCE);
                return dc9Var;
            case 2:
                xi5Var.m12195d();
                return dc9Var;
            case 3:
                xi5Var.m12195d();
                return dc9Var;
            case 4:
                xi5Var.m12195d();
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                xi5Var.m12195d();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                xi5Var.m12195d();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                xi5Var.m12194b(new gx4((byte) 23), e16.INSTANCE);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                xi5Var.m12194b(new gx4((byte) 25), sp5.INSTANCE);
                return dc9Var;
            case 9:
                fy4.m3780u0(xi5Var, null);
                return dc9Var;
            case 10:
                xi5Var.m12194b(new gx4((byte) 28), oq4.INSTANCE);
                return dc9Var;
            case 11:
                xi5Var.m12194b(new gx4((byte) 26), w68.INSTANCE);
                return dc9Var;
            case 12:
                wh0 wh0Var = xi5Var.f40375f;
                boolean z = false;
                if (xi5Var.f40376g) {
                    g00 g00Var = xi5Var.f40371b.f14641f;
                    if (g00Var == null || !g00Var.isEmpty()) {
                        Iterator it = g00Var.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!(((bi5) it.next()).f2691j instanceof ti5) && (i = i + 1) < 0) {
                                zl5.m13017Q();
                                throw null;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 1) {
                        z = true;
                    }
                }
                wh0Var.m11515e(z);
                return dc9Var;
            default:
                Context context = xi5Var.f40370a;
                uj5 uj5Var = xi5Var.f40371b.f14655t;
                context.getClass();
                uj5Var.getClass();
                return new dj5();
        }
    }
}
