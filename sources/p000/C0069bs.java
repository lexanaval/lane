package p000;

/* JADX INFO: renamed from: bs */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0069bs extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f3189j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0107cs f3190k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0069bs(C0107cs c0107cs, byte b) {
        super(1);
        this.f3189j = b;
        this.f3190k = c0107cs;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f3189j;
        dc9 dc9Var = dc9.f5870a;
        int i = 0;
        C0107cs c0107cs = this.f3190k;
        switch (b) {
            case 0:
                k36 k36Var = (k36) obj;
                l36[] l36VarArr = c0107cs.f5012c;
                l36VarArr.getClass();
                int i2 = c0107cs.f5014e;
                int i3 = c0107cs.f5016g;
                int length = l36VarArr.length;
                while (i < length) {
                    l36 l36Var = l36VarArr[i];
                    if (l36Var != null) {
                        long jMo5889a = c0107cs.f5010a.f18523b.mo5889a((((long) l36Var.f19043i) << 32) | (((long) l36Var.f19044j) & 4294967295L), (((long) i2) << 32) | (((long) i3) & 4294967295L), ce4.f4130i);
                        k36Var.m6007f(l36Var, (int) (jMo5889a >> 32), (int) (jMo5889a & 4294967295L), 0.0f);
                    }
                    i++;
                    l36VarArr = l36VarArr;
                }
                break;
            default:
                k36 k36Var2 = (k36) obj;
                l36[] l36VarArr2 = c0107cs.f5011b;
                l36VarArr2.getClass();
                int i4 = c0107cs.f5013d;
                int i5 = c0107cs.f5015f;
                int length2 = l36VarArr2.length;
                while (i < length2) {
                    l36 l36Var2 = l36VarArr2[i];
                    if (l36Var2 != null) {
                        mx0 mx0Var = c0107cs.f5010a.f18523b;
                        int i6 = l36Var2.f19043i;
                        long jMo5889a2 = mx0Var.mo5889a((((long) l36Var2.f19044j) & 4294967295L) | (((long) i6) << 32), (((long) i4) << 32) | (((long) i5) & 4294967295L), ce4.f4130i);
                        k36Var2.m6007f(l36Var2, (int) (jMo5889a2 >> 32), (int) (jMo5889a2 & 4294967295L), 0.0f);
                    }
                    i++;
                    dc9Var = dc9Var;
                }
                break;
        }
        return dc9Var;
    }
}
