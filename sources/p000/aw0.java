package p000;

import android.database.SQLException;
import com.skiy.lane.internal.C0103N;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class aw0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1734i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f1735j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f1736k;

    public /* synthetic */ aw0(Object obj, boolean z, byte b) {
        this.f1734i = b;
        this.f1736k = obj;
        this.f1735j = z;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        bf5 bf5VarM3011i;
        byte b = this.f1734i;
        boolean z = false;
        dc9 dc9Var = dc9.f5870a;
        Object obj = this.f1736k;
        boolean z2 = this.f1735j;
        switch (b) {
            case 0:
                bf5 bf5Var = (bf5) obj;
                if (z2) {
                    bf5Var.mo1154i(dc9Var);
                }
                return dc9Var;
            case 1:
                mk1 mk1Var = (mk1) obj;
                String str = z2 ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                mk1Var.f22360j.m1324d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                mk1Var.f22359i.m1324d(sb);
                try {
                    rq4.m9407y(5, sb.toString());
                    throw null;
                } catch (SQLException e) {
                    e.printStackTrace();
                    return dc9Var;
                }
            case 2:
                C0174em c0174em = (C0174em) obj;
                if (z2 && (bf5VarM3011i = c0174em.m3011i()) != null) {
                    ((e88) bf5VarM3011i).mo1154i(dc9Var);
                }
                return dc9Var;
            case 3:
                ((dp2) obj).f6483i = z2;
                return dc9Var;
            case 4:
                gy5 gy5Var = (gy5) obj;
                if (z2) {
                    if ((gy5Var != null ? ((Number) gy5Var.getValue()).floatValue() : 0.0f) == 0.0f) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0103N.f4874a.b04(((wh5) obj).m11518c(), 6, z2 ? 200L : 1000L, 0L, "");
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                l12 l12Var = (l12) obj;
                if (z2 && l12Var.m2599k() == 4) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                f17 f17Var = (f17) obj;
                if (z2) {
                    f17Var.m3277b();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ aw0(boolean z, Object obj, byte b) {
        this.f1734i = b;
        this.f1735j = z;
        this.f1736k = obj;
    }
}
