package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: uk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0764uk implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35804i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ArrayList f35805j;

    public /* synthetic */ C0764uk(ArrayList arrayList, byte b) {
        this.f35804i = b;
        this.f35805j = arrayList;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f35804i;
        dc9 dc9Var = dc9.f5870a;
        int i = 1;
        ArrayList arrayList = this.f35805j;
        switch (b) {
            case 0:
                k36 k36Var = (k36) obj;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    k36.m5998j(k36Var, (l36) arrayList.get(i2), 0, 0);
                }
                return dc9Var;
            case 1:
                k36 k36Var2 = (k36) obj;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    k36.m5998j(k36Var2, (l36) arrayList.get(i3), 0, 0);
                }
                return dc9Var;
            case 2:
                k36 k36Var3 = (k36) obj;
                int size3 = arrayList.size();
                int i4 = 0;
                while (i4 < size3) {
                    w15 w15Var = (w15) arrayList.get(i4);
                    List list = w15Var.f37953b;
                    boolean z = w15Var.f37958g;
                    if (w15Var.f37962k == Integer.MIN_VALUE) {
                        vy3.m11157a("position() should be called first");
                    }
                    int size4 = list.size();
                    int i5 = 0;
                    while (i5 < size4) {
                        l36 l36Var = (l36) list.get(i5);
                        int[] iArr = w15Var.f37960i;
                        int i6 = i5 << 1;
                        int i7 = size3;
                        long jM8248d = p04.m8248d((((long) iArr[i6]) << 32) | (((long) iArr[i6 + i]) & 4294967295L), w15Var.f37954c);
                        if (z) {
                            k36.m6002q(k36Var3, l36Var, jM8248d);
                        } else {
                            k36.m6000l(k36Var3, l36Var, jM8248d);
                        }
                        i5++;
                        size3 = i7;
                        i = 1;
                    }
                    i4++;
                    i = 1;
                }
                return dc9Var;
            case 3:
                k36 k36Var4 = (k36) obj;
                int size5 = arrayList.size();
                for (int i8 = 0; i8 < size5; i8++) {
                    k36.m5999k(k36Var4, (l36) arrayList.get(i8), 0, 0, null, 12);
                }
                return dc9Var;
            case 4:
                k36 k36Var5 = (k36) obj;
                int size6 = arrayList.size();
                for (int i9 = 0; i9 < size6; i9++) {
                    k36Var5.m6007f((l36) arrayList.get(i9), 0, 0, 0.0f);
                }
                return dc9Var;
            default:
                b15 b15Var = (b15) obj;
                b15Var.getClass();
                return (CharSequence) arrayList.get(Integer.parseInt((String) ((z05) b15Var.m822a()).get(1)) - 1);
        }
    }
}
