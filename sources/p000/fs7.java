package p000;

import com.skiy.lane.data.local.PlaylistMetadataDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fs7 {

    /* JADX INFO: renamed from: a */
    public final ql4 f9949a;

    /* JADX INFO: renamed from: b */
    public final l54 f9950b = yb4.m12578h(new oa7(23));

    public fs7(PlaylistMetadataDatabase playlistMetadataDatabase) {
        this.f9949a = playlistMetadataDatabase.mo1980l();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3653a(String str, nn1 nn1Var) {
        es7 es7Var;
        if (nn1Var instanceof es7) {
            es7Var = (es7) nn1Var;
            int i = es7Var.f8346n;
            if ((i & Integer.MIN_VALUE) != 0) {
                es7Var.f8346n = i - Integer.MIN_VALUE;
            } else {
                es7Var = new es7(this, nn1Var);
            }
        } else {
            es7Var = new es7(this, nn1Var);
        }
        Object objM2474P = es7Var.f8344l;
        int i2 = es7Var.f8346n;
        nn1 nn1Var2 = null;
        if (i2 == 0) {
            yy4.m12769w(objM2474P);
            if (!nl8.m7654p0(str)) {
                es7Var.f8346n = 1;
                ql4 ql4Var = this.f9949a;
                objM2474P = ds7.m2474P(es7Var, new C0007a6(ql4Var, str, nn1Var2, (byte) 18), ql4Var.f28944a);
                ap1 ap1Var = ap1.f1423i;
                if (objM2474P == ap1Var) {
                    return ap1Var;
                }
            }
            return null;
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(objM2474P);
        ii8 ii8Var = (ii8) objM2474P;
        if (ii8Var != null) {
            try {
                List list = ii8Var.f14677b;
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((ul4) this.f9950b.m2762b(ul4.Companion.serializer(), (String) it.next()));
                }
                return new zl4(ii8Var.f14676a.f30700b, arrayList);
            } catch (m48 unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final Object m3654b(String str, nn1 nn1Var) {
        if (!nl8.m7654p0(str)) {
            Object objM2475Q = ds7.m2475Q(nn1Var, new li4(str, (byte) 1), this.f9949a.f28944a, false, true);
            if (objM2475Q == ap1.f1423i) {
                return objM2475Q;
            }
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m3655c(String str, zl4 zl4Var, nn1 nn1Var) {
        if (nl8.m7654p0(str)) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        rl4 rl4Var = new rl4(zl4Var.f43538b, str);
        List list = zl4Var.f43537a;
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            nn1 nn1Var2 = null;
            if (!it.hasNext()) {
                ql4 ql4Var = this.f9949a;
                Object objM2474P = ds7.m2474P(nn1Var, new C0649rg(ql4Var, rl4Var, arrayList, nn1Var2, (byte) 9), ql4Var.f28944a);
                return objM2474P == ap1.f1423i ? objM2474P : dc9.f5870a;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                zl5.m13018R();
                throw null;
            }
            arrayList.add(new vl4(i, str, this.f9950b.m2764d(ul4.Companion.serializer(), (ul4) next)));
            i = i2;
        }
    }
}
