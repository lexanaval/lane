package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hv3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13372i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f13373j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ArrayList f13374k;

    public /* synthetic */ hv3(int i, ArrayList arrayList, byte b) {
        this.f13372i = b;
        this.f13373j = i;
        this.f13374k = arrayList;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f13372i;
        dc9 dc9Var = dc9.f5870a;
        int i = 0;
        ArrayList arrayList = this.f13374k;
        int i2 = this.f13373j;
        ar7 ar7Var = (ar7) obj;
        ar7Var.getClass();
        switch (b) {
            case 0:
                float fM7751j = 0.0f;
                if (i2 >= 0) {
                    while (true) {
                        fM7751j += nv4.m7751j(((Number) ((jg8) arrayList.get(i)).getValue()).floatValue(), 0.0f, 1.0f);
                        if (i != i2) {
                            i++;
                        }
                    }
                }
                ar7Var.m562c(fM7751j > 0.0f ? nv4.m7751j(((Number) ((jg8) arrayList.get(i2)).getValue()).floatValue() / fM7751j, 0.0f, 1.0f) : 0.0f);
                break;
            default:
                float fM7751j2 = 0.0f;
                if (i2 >= 0) {
                    while (true) {
                        fM7751j2 += nv4.m7751j(((Number) ((jg8) arrayList.get(i)).getValue()).floatValue(), 0.0f, 1.0f);
                        if (i != i2) {
                            i++;
                        }
                    }
                }
                ar7Var.m562c(fM7751j2 > 0.0f ? nv4.m7751j(nv4.m7751j(((Number) ((jg8) arrayList.get(i2)).getValue()).floatValue(), 0.0f, 1.0f) / fM7751j2, 0.0f, 1.0f) : 0.0f);
                break;
        }
        return dc9Var;
    }
}
