package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q00 implements a48 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f28178a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28179b;

    public /* synthetic */ q00(Object obj, byte b) {
        this.f28178a = b;
        this.f28179b = obj;
    }

    @Override // p000.a48
    public final Iterator iterator() {
        byte b = this.f28178a;
        Object obj = this.f28179b;
        switch (b) {
            case 0:
                return new C0002a1((Object[]) obj, (byte) 1);
            case 1:
                return ((Iterable) obj).iterator();
            case 2:
                return fy4.m3764m0((m83) obj);
            case 3:
                a48 a48Var = (a48) obj;
                a48Var.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it = a48Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                ac1.m223W(arrayList);
                return arrayList.iterator();
            default:
                return new ro4((CharSequence) obj);
        }
    }
}
