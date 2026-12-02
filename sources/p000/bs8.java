package p000;

import android.graphics.drawable.Drawable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bs8 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3208i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f3209j;

    public /* synthetic */ bs8(Object obj, byte b) {
        this.f3208i = b;
        this.f3209j = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        byte b = this.f3208i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f3209j;
        switch (b) {
            case 0:
                long j = ((bc1) obj).f2457a;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    ko3.f18349I.m6362k((Drawable) obj4, k93Var, 48);
                }
                break;
            case 1:
                long j2 = ((bc1) obj).f2457a;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    ko3.f18349I.m6362k((Drawable) obj4, k93Var2, 48);
                }
                break;
            default:
                long j3 = ((bc1) obj).f2457a;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= k93Var3.m6068e(j3) ? 4 : 2;
                }
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    k93Var3.m6056W();
                } else {
                    r22.m9140b(((cs8) obj4).f5058c, j3, k93Var3, (iIntValue3 << 3) & 112);
                }
                break;
        }
        return dc9Var;
    }
}
