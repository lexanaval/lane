package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: c9 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0086c9 extends z14 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f3908p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ig1 f3909q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f3910r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0863x8 f3911s;

    public /* synthetic */ C0086c9(ig1 ig1Var, String str, C0863x8 c0863x8, byte b) {
        this.f3908p = b;
        this.f3909q = ig1Var;
        this.f3910r = str;
        this.f3911s = c0863x8;
    }

    /* JADX INFO: renamed from: Q */
    public final void m1628Q(Object obj) {
        byte b = this.f3908p;
        C0863x8 c0863x8 = this.f3911s;
        String str = this.f3910r;
        ig1 ig1Var = this.f3909q;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = ig1Var.f14512b;
                ArrayList arrayList = ig1Var.f14514d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    b85.m941j("Attempting to launch an unregistered ActivityResultLauncher with contract ", c0863x8, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    ig1Var.m5057b(iIntValue, c0863x8, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = ig1Var.f14514d;
                Object obj3 = ig1Var.f14512b.get(str);
                if (obj3 == null) {
                    b85.m941j("Attempting to launch an unregistered ActivityResultLauncher with contract ", c0863x8, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    ig1Var.m5057b(iIntValue2, c0863x8, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m1629R() {
        this.f3909q.m5060e(this.f3910r);
    }
}
