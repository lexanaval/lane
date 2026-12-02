package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wh3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38727i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f38728j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f38729k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f38730l;

    public /* synthetic */ wh3(int i, int i2, tx9 tx9Var, String str) {
        this.f38727i = (byte) 2;
        this.f38730l = str;
        this.f38728j = i;
        this.f38729k = i2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f38727i;
        int i = this.f38729k;
        int i2 = this.f38728j;
        Object obj2 = this.f38730l;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                k36 k36Var = (k36) obj;
                k36Var.getClass();
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj3 = arrayList.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    if (i3 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    l36 l36Var = (l36) obj3;
                    k36.m5998j(k36Var, l36Var, i2 - l36Var.f19043i, i3 * i);
                    i3 = i5;
                }
                return dc9Var;
            case 1:
                C0951zm c0951zm = (C0951zm) obj2;
                tx5 tx5Var = (tx5) obj;
                C0692sm c0692sm = tx5Var.f34823a;
                int iM10429b = tx5Var.m10429b(i2);
                int iM10429b2 = tx5Var.m10429b(i);
                CharSequence charSequence = c0692sm.f32533e;
                if (iM10429b < 0 || iM10429b > iM10429b2 || iM10429b2 > charSequence.length()) {
                    int length = charSequence.length();
                    StringBuilder sbM10178u = tc5.m10178u("start(", iM10429b, ") or end(", iM10429b2, ") is out of range [0..");
                    sbM10178u.append(length);
                    sbM10178u.append("], or start > end!");
                    ty3.m10581a(sbM10178u.toString());
                }
                Path path = new Path();
                qw8 qw8Var = c0692sm.f32532d;
                qw8Var.f29478f.getSelectionPath(iM10429b, iM10429b2, path);
                int i6 = qw8Var.f29480h;
                if (i6 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i6);
                }
                long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(tx5Var.f34828f)) & 4294967295L;
                Matrix matrix = new Matrix();
                matrix.setTranslate(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                path.transform(matrix);
                c0951zm.f43576a.addPath(path, 0.0f, 0.0f);
                return dc9Var;
            default:
                String str = (String) obj2;
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/platforms/album");
                if (str != null) {
                    k15.m5961r(ho3Var, "albumId", str);
                }
                k15.m5961r(ho3Var, "page", String.valueOf(i2));
                k15.m5961r(ho3Var, "pageSize", String.valueOf(i));
                return dc9Var;
        }
    }

    public /* synthetic */ wh3(Object obj, int i, int i2, byte b) {
        this.f38727i = b;
        this.f38730l = obj;
        this.f38728j = i;
        this.f38729k = i2;
    }
}
