package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ec8 extends mq7 implements m83 {

    /* JADX INFO: renamed from: k */
    public Object f7513k;

    /* JADX INFO: renamed from: l */
    public Iterator f7514l;

    /* JADX INFO: renamed from: m */
    public int f7515m;

    /* JADX INFO: renamed from: n */
    public int f7516n;

    /* JADX INFO: renamed from: o */
    public byte f7517o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ nn1 f7518p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ short f7519q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ short f7520r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Iterator f7521s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ec8(int i, int i2, Iterator it, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7519q = i;
        this.f7520r = i2;
        this.f7521s = it;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ec8) mo6u((nn1) obj2, (b48) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        ec8 ec8Var = new ec8(this.f7519q, this.f7520r, this.f7521s, nn1Var);
        ec8Var.f7518p = (nn1) obj;
        return ec8Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:51:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0081 A[SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int i;
        int i2;
        int i3;
        Iterator it;
        lr7 lr7Var;
        ArrayList arrayList;
        int i4;
        Iterator it2;
        int i5;
        Object next;
        int i6;
        Object[] objArr;
        int i7;
        lr7 lr7Var2;
        Object next2;
        boolean z;
        int i8;
        Object[] array;
        b48 b48Var = (b48) this.f7518p;
        byte b = this.f7517o;
        short s = this.f7520r;
        boolean z2 = true;
        short s2 = this.f7519q;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            int i9 = s2 <= 1024 ? s2 : 1024;
            i = s - s2;
            Iterator it3 = this.f7521s;
            if (i >= 0) {
                arrayList = new ArrayList(i9);
                i4 = i9;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i5 > 0) {
                        i5--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == s2) {
                            this.f7518p = b48Var;
                            this.f7513k = arrayList;
                            this.f7514l = it2;
                            this.f7515m = i4;
                            this.f7516n = i;
                            this.f7517o = (byte) 1;
                            b48Var.m912d(this, arrayList);
                            return ap1Var;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f7518p = null;
                    this.f7513k = null;
                    this.f7514l = null;
                    this.f7515m = i4;
                    this.f7516n = i;
                    this.f7517o = (byte) 2;
                    b48Var.m912d(this, arrayList);
                    return ap1Var;
                }
            } else {
                lr7 lr7Var3 = new lr7(0, new Object[i9]);
                i2 = i9;
                i3 = i;
                it = it3;
                lr7Var = lr7Var3;
                while (true) {
                    i6 = lr7Var.f20276j;
                    objArr = lr7Var.f20275i;
                    if (it.hasNext()) {
                        i7 = i2;
                        lr7Var2 = lr7Var;
                        break;
                    }
                    next2 = it.next();
                    z = z2;
                    if (lr7Var.mo34a() != i6) {
                        fr2.m3619r("ring buffer is full");
                        return null;
                    }
                    int i10 = lr7Var.f20277k;
                    int i11 = lr7Var.f20278l;
                    objArr[(i10 + i11) % i6] = next2;
                    lr7Var.f20278l = i11 + 1;
                    if (lr7Var.mo34a() != i6) {
                        if (lr7Var.f20278l < s2) {
                            ArrayList arrayList2 = new ArrayList(lr7Var);
                            this.f7518p = b48Var;
                            this.f7513k = lr7Var;
                            this.f7514l = it;
                            this.f7515m = i2;
                            this.f7516n = i3;
                            this.f7517o = (byte) 3;
                            b48Var.m912d(this, arrayList2);
                            return ap1Var;
                        }
                        i8 = i6 + (i6 >> 1) + 1;
                        if (i8 > s2) {
                            i8 = s2;
                        }
                        if (lr7Var.f20277k == 0) {
                            array = Arrays.copyOf(objArr, i8);
                        } else {
                            array = lr7Var.toArray(new Object[i8]);
                        }
                        lr7Var = new lr7(lr7Var.f20278l, array);
                    }
                    z2 = z;
                }
                if (lr7Var2.f20278l > s) {
                    ArrayList arrayList3 = new ArrayList(lr7Var2);
                    this.f7518p = b48Var;
                    this.f7513k = lr7Var2;
                    this.f7514l = null;
                    this.f7515m = i7;
                    this.f7516n = i3;
                    this.f7517o = (byte) 4;
                    b48Var.m912d(this, arrayList3);
                    return ap1Var;
                }
                if (!lr7Var2.isEmpty()) {
                    this.f7518p = null;
                    this.f7513k = null;
                    this.f7514l = null;
                    this.f7515m = i7;
                    this.f7516n = i3;
                    this.f7517o = (byte) 5;
                    b48Var.m912d(this, lr7Var2);
                    return ap1Var;
                }
            }
        } else if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    i3 = this.f7516n;
                    i2 = this.f7515m;
                    it = this.f7514l;
                    lr7Var = (lr7) this.f7513k;
                    yy4.m12769w(obj);
                    lr7Var.m6987c(s);
                    while (true) {
                        i6 = lr7Var.f20276j;
                        objArr = lr7Var.f20275i;
                        if (it.hasNext()) {
                            i7 = i2;
                            lr7Var2 = lr7Var;
                            break;
                        }
                        next2 = it.next();
                        z = z2;
                        if (lr7Var.mo34a() != i6) {
                            fr2.m3619r("ring buffer is full");
                            return null;
                        }
                        int i12 = lr7Var.f20277k;
                        int i13 = lr7Var.f20278l;
                        objArr[(i12 + i13) % i6] = next2;
                        lr7Var.f20278l = i13 + 1;
                        if (lr7Var.mo34a() != i6) {
                            if (lr7Var.f20278l < s2) {
                                ArrayList arrayList4 = new ArrayList(lr7Var);
                                this.f7518p = b48Var;
                                this.f7513k = lr7Var;
                                this.f7514l = it;
                                this.f7515m = i2;
                                this.f7516n = i3;
                                this.f7517o = (byte) 3;
                                b48Var.m912d(this, arrayList4);
                                return ap1Var;
                            }
                            i8 = i6 + (i6 >> 1) + 1;
                            if (i8 > s2) {
                                i8 = s2;
                            }
                            if (lr7Var.f20277k == 0) {
                                array = Arrays.copyOf(objArr, i8);
                            } else {
                                array = lr7Var.toArray(new Object[i8]);
                            }
                            lr7Var = new lr7(lr7Var.f20278l, array);
                        }
                        z2 = z;
                    }
                } else if (b == 4) {
                    i3 = this.f7516n;
                    i7 = this.f7515m;
                    lr7Var2 = (lr7) this.f7513k;
                    yy4.m12769w(obj);
                    lr7Var2.m6987c(s);
                } else {
                    if (b != 5) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                if (lr7Var2.f20278l > s) {
                    ArrayList arrayList5 = new ArrayList(lr7Var2);
                    this.f7518p = b48Var;
                    this.f7513k = lr7Var2;
                    this.f7514l = null;
                    this.f7515m = i7;
                    this.f7516n = i3;
                    this.f7517o = (byte) 4;
                    b48Var.m912d(this, arrayList5);
                    return ap1Var;
                }
                if (!lr7Var2.isEmpty()) {
                    this.f7518p = null;
                    this.f7513k = null;
                    this.f7514l = null;
                    this.f7515m = i7;
                    this.f7516n = i3;
                    this.f7517o = (byte) 5;
                    b48Var.m912d(this, lr7Var2);
                    return ap1Var;
                }
            }
            yy4.m12769w(obj);
        } else {
            i5 = this.f7516n;
            i4 = this.f7515m;
            it2 = this.f7514l;
            yy4.m12769w(obj);
            arrayList = new ArrayList(s2);
            i = i5;
            while (it2.hasNext()) {
                next = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == s2) {
                        this.f7518p = b48Var;
                        this.f7513k = arrayList;
                        this.f7514l = it2;
                        this.f7515m = i4;
                        this.f7516n = i;
                        this.f7517o = (byte) 1;
                        b48Var.m912d(this, arrayList);
                        return ap1Var;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.f7518p = null;
                this.f7513k = null;
                this.f7514l = null;
                this.f7515m = i4;
                this.f7516n = i;
                this.f7517o = (byte) 2;
                b48Var.m912d(this, arrayList);
                return ap1Var;
            }
        }
        return dc9.f5870a;
    }
}
