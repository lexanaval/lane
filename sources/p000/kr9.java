package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kr9 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18517i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ck7 f18518j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ue7 f18519k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ck7 f18520l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ck7 f18521m;

    public /* synthetic */ kr9(ue7 ue7Var, ck7 ck7Var, ck7 ck7Var2, ck7 ck7Var3) {
        this.f18519k = ue7Var;
        this.f18518j = ck7Var;
        this.f18520l = ck7Var2;
        this.f18521m = ck7Var3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws IOException {
        byte b = this.f18517i;
        dc9 dc9Var = dc9.f5870a;
        ck7 ck7Var = this.f18521m;
        ck7 ck7Var2 = this.f18520l;
        ue7 ue7Var = this.f18519k;
        ck7 ck7Var3 = this.f18518j;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue != 21589) {
                    return dc9Var;
                }
                if (jLongValue >= 1) {
                    byte b2 = ue7Var.readByte();
                    boolean z = (b2 & 1) == 1;
                    boolean z2 = (b2 & 2) == 2;
                    boolean z3 = (b2 & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue >= j) {
                        if (z) {
                            ck7Var3.f4584i = Integer.valueOf(ue7Var.m10704j());
                        }
                        if (z2) {
                            ck7Var2.f4584i = Integer.valueOf(ue7Var.m10704j());
                        }
                        if (!z3) {
                            return dc9Var;
                        }
                        ck7Var.f4584i = Integer.valueOf(ue7Var.m10704j());
                        return dc9Var;
                    }
                    bf2.m1141l("bad zip: extended timestamp extra too short");
                } else {
                    bf2.m1141l("bad zip: extended timestamp extra too short");
                }
                return null;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 != 1) {
                    return dc9Var;
                }
                if (ck7Var3.f4584i != null) {
                    bf2.m1141l("bad zip: NTFS extra attribute tag 0x0001 repeated");
                } else {
                    if (jLongValue2 == 24) {
                        ck7Var3.f4584i = Long.valueOf(ue7Var.m10705l());
                        ck7Var2.f4584i = Long.valueOf(ue7Var.m10705l());
                        ck7Var.f4584i = Long.valueOf(ue7Var.m10705l());
                        return dc9Var;
                    }
                    bf2.m1141l("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                }
                return null;
        }
    }

    public /* synthetic */ kr9(ck7 ck7Var, ue7 ue7Var, ck7 ck7Var2, ck7 ck7Var3) {
        this.f18518j = ck7Var;
        this.f18519k = ue7Var;
        this.f18520l = ck7Var2;
        this.f18521m = ck7Var3;
    }
}
