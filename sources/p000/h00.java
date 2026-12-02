package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h00 extends vb1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte f11979b;

    /* JADX INFO: renamed from: c */
    public final hp4 f11980c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(a74 a74Var, byte b) {
        super(a74Var);
        this.f11979b = b;
        a74Var.getClass();
        switch (b) {
            case 1:
                super(a74Var);
                g48 g48VarMo24e = a74Var.mo24e();
                g48VarMo24e.getClass();
                this.f11980c = new f00(g48VarMo24e, (byte) 2);
                break;
            case 2:
                super(a74Var);
                g48 g48VarMo24e2 = a74Var.mo24e();
                g48VarMo24e2.getClass();
                this.f11980c = new f00(g48VarMo24e2, (byte) 3);
                break;
            default:
                g48 g48VarMo24e3 = a74Var.mo24e();
                g48VarMo24e3.getClass();
                this.f11980c = new f00(g48VarMo24e3, (byte) 1);
                break;
        }
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        byte b = this.f11979b;
        hp4 hp4Var = this.f11980c;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return (f00) hp4Var;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: f */
    public final Object mo4341f() {
        switch (this.f11979b) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: g */
    public final int mo2983g(Object obj) {
        switch (this.f11979b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet.size();
        }
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: l */
    public final Object mo2986l(Object obj) {
        switch (this.f11979b) {
            case 0:
                throw null;
            case 1:
                throw null;
            default:
                throw null;
        }
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: m */
    public final Object mo2987m(Object obj) {
        switch (this.f11979b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                return linkedHashSet;
        }
    }

    @Override // p000.vb1
    /* JADX INFO: renamed from: n */
    public final void mo2988n(int i, Object obj, Object obj2) {
        switch (this.f11979b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                arrayList.add(i, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                hashSet.getClass();
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                linkedHashSet.getClass();
                linkedHashSet.add(obj2);
                break;
        }
    }
}
